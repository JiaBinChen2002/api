package com.cjb.apiclientsdk.utils;

import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * nonce的存储类
 */
@Component
public class NonceUtil {
    private final ConcurrentHashMap<String, Long> nonceCache = new ConcurrentHashMap<>();
    private final ScheduledExecutorService scheduledExecutorService = Executors.newScheduledThreadPool(1);

    // 过期时间 5分钟
    private static final long EXPIRE_TIME = 60 * 5;

    @PostConstruct
    public void init() {
        scheduledExecutorService.scheduleAtFixedRate(this::cleanExpiredNonces, 1, 1, TimeUnit.MINUTES);
    }

    public boolean hasMember(String nonce) {
        return nonceCache.containsKey(nonce);
    }

    public void add(String nonce) {
        nonceCache.put(nonce, System.currentTimeMillis() / 1000);
    }

    /**
     * 清理过期的nonce
     */
    public void cleanExpiredNonces() {
        long currentTime = System.currentTimeMillis() / 1000;
        nonceCache.entrySet().removeIf(entry -> currentTime - entry.getValue() > EXPIRE_TIME);
    }

    @PreDestroy
    public void destroy() {
        scheduledExecutorService.shutdown();
    }
}
