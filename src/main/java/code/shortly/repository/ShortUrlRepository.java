package code.shortly.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import code.shortly.entity.ShortUrl;
import java.util.Optional;

@Repository
public interface ShortUrlRepository extends JpaRepository<ShortUrl, Long>{
    Optional<ShortUrl> findByShortUrl(String shortUrl);
}
