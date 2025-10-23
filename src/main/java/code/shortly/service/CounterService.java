package code.shortly.service;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CounterService {
    private final StringRedisTemplate redisTemplate;
    private static final String COUNTER_KEY = "counter";

    @SuppressWarnings("null")
    long increment(){
        return redisTemplate.opsForValue().increment(COUNTER_KEY);
    }

    long getValue(){
        String value = redisTemplate.opsForValue().get(COUNTER_KEY) ;
        return value == null ? 0 : Long.parseLong(value);
    }
}
