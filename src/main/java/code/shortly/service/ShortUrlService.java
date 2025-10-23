package code.shortly.service;

import org.springframework.stereotype.Service;

import code.shortly.dto.ShortUrlRequest;
import code.shortly.entity.ShortUrl;
import code.shortly.repository.ShortUrlRepository;
import code.shortly.util.Base62;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ShortUrlService {
    private final Base62 base62;
    private final ShortUrlRepository shortUrlRepository;
    private final CounterService counterService;

    public String shortUrl(ShortUrlRequest request, HttpServletRequest servletRequest) {
        
        String baseUrl = getBasrUrl(servletRequest);
        String shortedUrl = base62.encode(counterService.increment());
        
        ShortUrl shortUrl = new ShortUrl();
        shortUrl.setLongUrl(request.longUrl());
        shortUrl.setShortUrl(shortedUrl);

        shortUrlRepository.save(shortUrl);

        String fullUrl = baseUrl+"/"+shortedUrl;
        System.out.println("client short url" + fullUrl);
        return fullUrl;
    }

    public String redirect(String shortUrl) {
        return shortUrlRepository.findByShortUrl(shortUrl)
            .orElseThrow(() -> new RuntimeException("Short url not founf"))
            .getLongUrl();
    }

    private String getBasrUrl(HttpServletRequest request){
        return request
            .getRequestURL()
            .toString()
            .replace(request.getRequestURI(), "");
    }
}
