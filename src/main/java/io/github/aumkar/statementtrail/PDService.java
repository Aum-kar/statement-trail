package io.github.aumkar.statementtrail;

import io.github.aumkar.statementtrail.entity.Transaction;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import technology.tabula.ObjectExtractor;
import technology.tabula.RectangularTextContainer;
import technology.tabula.Table;
import technology.tabula.extractors.SpreadsheetExtractionAlgorithm;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Service
public class PDService {

    private final TransactionRepository transactionRepository;

    public PDService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public void extractAndSaveTransactions(MultipartFile document) throws DataIntegrityViolationException {
        List<Transaction> transactions = new ArrayList<>();
        try {
            PDDocument pdf = Loader.loadPDF(document.getBytes());
            ObjectExtractor extractor = new ObjectExtractor(pdf);
            SpreadsheetExtractionAlgorithm sea = new SpreadsheetExtractionAlgorithm();
            int totalPages = pdf.getNumberOfPages();

            for (int i = 1; i <= totalPages; i++) {
                List<Table> tables = sea.extract(extractor.extract(i));

                for (Table table : tables) {
                    List<List<RectangularTextContainer>> rows = table.getRows();

                    for (List<RectangularTextContainer> row : rows) {
                        List<String> cells = extractCells(row);
                        if (cells == null) continue;

                        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyyy", Locale.ENGLISH);
                        LocalDate date, valueDate;
                        String description, cheque;
                        BigDecimal deposit, withdrawal, balance;

                        try {
                            date = LocalDate.parse(cells.get(0), formatter);
                            valueDate = LocalDate.parse(cells.get(1), formatter);
                            description = cells.get(2);
                            cheque = cells.get(3).isEmpty() ? null : cells.get(3);
                            deposit = cells.get(4).isEmpty() ? BigDecimal.ZERO : new BigDecimal(cells.get(4));
                            withdrawal = cells.get(5).isEmpty() ? BigDecimal.ZERO : new BigDecimal(cells.get(5));
                            balance = cells.get(6).isEmpty() ? BigDecimal.ZERO : new BigDecimal(cells.get(6));

                            transactions.add(new Transaction(
                                    date, valueDate, description, cheque, deposit, withdrawal, balance)
                            );
                        } catch (Exception e) {
                            System.err.println("Failed to parse data: " + cells);
                        }
                    }
                    transactionRepository.saveAll(transactions);
                }
            }
            pdf.close();
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }

    private List<String> extractCells(List<RectangularTextContainer> row) {
        List<String> cells = new ArrayList<>();

        /*
         * Build complete row first
         */
        for (RectangularTextContainer<?> cell : row) {
            String text = cell.getText()
                    .replace("\r", "")
                    .replace("\n", "")
                    .trim();

            // remove commas only from numeric values
            if (text.matches("[0-9,]+\\.?[0-9]*"))
                text = text.replace(",", "");
            cells.add(text);
        }

        /*
         * Skip repeated page headers
         */
        boolean isHeader = (cells.contains("Value Date") || cells.contains("ValueDate"))
                && cells.contains("Description")
                && cells.contains("Withdrawal")
                || cells.contains("BALANCE FORWARD");

        if (isHeader)
            return null;

        /*
         * Skip TOTAL row
         */
        boolean isTotal = cells
                .stream()
                .anyMatch(c -> c.equalsIgnoreCase("Total"));

        if (isTotal)
            return null;

        /*
         * Merge split balance column
         */
        if (cells.size() >= 8) {
            String secondLast = cells.get(cells.size() - 2);
            String last = cells.getLast();

            if (secondLast.matches("\\d+")
                    && last.matches("\\d+\\.\\d+")) {

                String mergedBalance = secondLast + last;

                cells.removeLast();
                cells.set(cells.size() - 1, mergedBalance);
            }
        }

        /*
         * Ensure exactly 7 columns
         */
        while (cells.size() < 7)
            cells.add("");

        return cells;
    }
}
