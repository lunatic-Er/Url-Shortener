package com.lunatic.er.url.shortner.service;

import com.lunatic.er.url.shortner.constant.ShortUrlConstants;
import com.lunatic.er.url.shortner.entity.ShortUrl;
import com.lunatic.er.url.shortner.intf.ShortUrlIntf;
import com.lunatic.er.url.shortner.repository.ShortUrlRepository;
import com.lunatic.er.url.shortner.util.Base62Encoder;
import jakarta.transaction.SystemException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@Slf4j
public class ShortUrlService implements ShortUrlIntf {

    @Autowired
    ShortUrlRepository repository;

    @Override
    public String generateShortUrl(String longUrl) throws Exception {
        log.info("Entering ShortUrlService :: generateShortUrl");
        try {
            ShortUrl shortUrl = new ShortUrl();
            shortUrl.setLongUrl(longUrl);
            shortUrl.setExpiresAt(shortUrl.getCreatedAt().plusDays(Long.parseLong(System.getProperty("TTL", ShortUrlConstants.TTL))));
            ShortUrl save = repository.save(shortUrl);
            log.info("Exiting ShortUrlService :: generateShortUrl");
            return Base62Encoder.encode(save.getId());
        } catch (Exception e) {
            log.error("Error while creating short url", e);
            throw new SystemException("Exception in generating short url");
        }
    }

    @Override
    public String getLongUrl(String shorturl) {
        log.info("Entering ShortUrlService :: getLongUrl");
        try {
            Long id = Base62Encoder.decode(shorturl);
            Optional<ShortUrl> optional = repository.findByIdAndIsActiveTrue(id);

            if (optional.isEmpty()) {
                return ShortUrlConstants.URL_NOT_FOUND;
            }

            ShortUrl url = optional.get();

            if (url.getExpiresAt().isBefore(LocalDateTime.now())) {
                return ShortUrlConstants.URL_EXPIRED;
            }
            log.info("Exiting ShortUrlService :: getLongUrl");
            return url.getLongUrl();
        } catch (Exception e) {
            log.error("Exception while fetching long url {}", e.getMessage());
            return ShortUrlConstants.URL_NOT_FOUND;
        }
    }
}
