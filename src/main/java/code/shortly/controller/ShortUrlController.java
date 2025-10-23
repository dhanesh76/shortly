package code.shortly.controller;


import java.io.IOException;
import java.net.URI;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import code.shortly.dto.ShortUrlRequest;
import code.shortly.dto.ShortUrlResponse;
import code.shortly.service.ShortUrlService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class ShortUrlController {    

    @Autowired
    private ShortUrlService shortUrlService;

    @PostMapping("/short")
    ResponseEntity<ShortUrlResponse> shortUrl(@RequestBody ShortUrlRequest request, 
    HttpServletRequest servletRequest){
        
        String shortUrl = shortUrlService.shortUrl(request, servletRequest);
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(new ShortUrlResponse(request.longUrl(), shortUrl));
    }

    @GetMapping("/{shortUrl}")
    ResponseEntity<Void> redirect(@PathVariable String shortUrl) throws IOException{
        String longUrl = shortUrlService.redirect(shortUrl);

        HttpHeaders headers = new HttpHeaders();
        headers.setLocation(URI.create(longUrl));

        return ResponseEntity.status(HttpStatus.TEMPORARY_REDIRECT).headers(headers).build();
    }
}