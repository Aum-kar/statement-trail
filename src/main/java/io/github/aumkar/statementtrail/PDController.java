package io.github.aumkar.statementtrail;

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
    public String upload(@RequestParam MultipartFile file) {

        System.out.println("Upload name: " + file.getName());
        System.out.println("File Original Name: " + file.getOriginalFilename());
        System.out.println("File content type: " + file.getContentType());
        System.out.println("File size: " + file.getSize());

        pdService.extractAndSaveTransactions(file);

        return "file uploaded";
    }
}
