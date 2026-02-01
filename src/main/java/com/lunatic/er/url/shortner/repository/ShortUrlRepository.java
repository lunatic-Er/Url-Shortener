package com.lunatic.er.url.shortner.repository;

import com.lunatic.er.url.shortner.entity.ShortUrl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ShortUrlRepository extends JpaRepository<ShortUrl, Long> {
    Optional<ShortUrl> findByIdAndIsActiveTrue(Long id);
}
