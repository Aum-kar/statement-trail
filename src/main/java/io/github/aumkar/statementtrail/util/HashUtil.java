package io.github.aumkar.statementtrail.util;

import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDate;

public class HashUtil {
    public static String generateSHA256(byte[] fileData) {

        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = digest.digest(fileData);
            StringBuilder hexString = new StringBuilder();

            for (byte b : hashBytes)
                hexString.append(String.format("%02x", b));

            return hexString.toString();

        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    public static String hashTransactionRow(
            LocalDate date,
            LocalDate valueDate,
            String normalizedDescription,
            BigDecimal withdrawal,
            BigDecimal balance,
            BigDecimal deposit,
            String cheque
    ) {

        /*
        This method generates hash for each transaction row for uniqueness.
         */

        String rowData =
                String.valueOf(date) +
                        "|" +
                        String.valueOf(valueDate) +
                        "|" +
                        String.valueOf(normalizedDescription) +
                        "|" +
                        String.valueOf(withdrawal) +
                        "|" +
                        String.valueOf(balance) +
                        "|" +
                        String.valueOf(deposit) +
                        "|" +
                        String.valueOf(cheque);

        return generateSHA256(rowData.getBytes(StandardCharsets.UTF_8));
    }
}
