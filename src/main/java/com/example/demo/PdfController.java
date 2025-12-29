package com.example.demo;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.http.MediaType.APPLICATION_PDF;

@Slf4j
@RestController
@RequestMapping("/pdf")
public class PdfController {

    @GetMapping
    public ResponseEntity<byte[]> getPdfFile(@RequestParam(defaultValue = "100") int sizeKb) throws InterruptedException {
        log.info("Request received for {} KB", sizeKb);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(APPLICATION_PDF);
        headers.setContentDispositionFormData("inline", "document.pdf");

        Thread.sleep(2000);

        int size = sizeKb * 1024;
        byte[] bytes = new byte[size];

        log.error("Sending {} KB", sizeKb);

        return ResponseEntity.ok()
                .headers(headers)
                .body(bytes);
    }
}
