package io.github.aumkar.statementtrail;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/v1")
public class PDController {

    private final PDService pdService;

    public PDController(PDService pdService) {
        this.pdService = pdService;
    }

    @GetMapping(path = {"", "/"})
    public String test() {
        return "Hello, world!";
    }

    @PostMapping("/upload")
    public ResponseEntity<String> upload(@RequestParam MultipartFile file) {

        System.out.println("Upload name: " + file.getName() +
            "\nFile Original Name: " + file.getOriginalFilename() +
            "\nFile content type: " + file.getContentType() +
            "\nFile size: " + file.getSize());

        pdService.extractAndSaveTransactions(file);

        return ResponseEntity.status(HttpStatus.CREATED).body("File uploaded and parsed successfully.");
    }
}
