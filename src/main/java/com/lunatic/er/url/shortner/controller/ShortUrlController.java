package com.lunatic.er.url.shortner.controller;

import com.lunatic.er.url.shortner.constant.ShortUrlConstants;
import com.lunatic.er.url.shortner.service.ShortUrlService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/")
@Slf4j
public class ShortUrlController {

    @Autowired
    ShortUrlService service;

    @PostMapping("/short-url")
    public ResponseEntity<String> generateShortUrl(@RequestParam("url") String longUrl) throws Exception {
        log.info("Entering ShortUrlController::generateShortUrl");
        if (StringUtils.isBlank(longUrl)) {
            return ResponseEntity.badRequest().body("URL cannot be empty");
        }
        try {
            String response = service.generateShortUrl(longUrl);
            log.info("Exiting ShortUrlController::generateShortUrl");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error generating short url {}", e.getMessage());
            return ResponseEntity.internalServerError().body("Failed to generate short url");
        }
    }

    @GetMapping("/{short-url}")
    public ResponseEntity<Void> getShortUrl(@PathVariable("short-url") String shortUrl) {
        log.info("Entering ShortUrlController::getShortUrl");
        try {
            String longUrl = service.getLongUrl(shortUrl);
            log.info("Exiting ShortUrlController::getShortUrl");
            if(ShortUrlConstants.URL_NOT_FOUND.equals(longUrl)){
                return ResponseEntity.notFound().build();
            }

            if (ShortUrlConstants.URL_EXPIRED.equals(longUrl)) {
                return ResponseEntity.status(HttpStatus.GONE).build();
            }
                return ResponseEntity.status(HttpStatus.FOUND).header("Location",longUrl).build();
        } catch (Exception e) {
            log.error("Redirection failed {}", e.getMessage());
            return ResponseEntity.internalServerError().build();
        }
    }
}
