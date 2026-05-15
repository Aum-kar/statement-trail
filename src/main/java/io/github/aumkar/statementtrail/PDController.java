package io.github.aumkar.statementtrail;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class PDController {
    @GetMapping(path = {"", "/"})
    public String test() {
        return "Hello, world!";
    }
}
