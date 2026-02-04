package br.gov.rj.pcapacitacao.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.CacheManager;
import org.springframework.cache.caffeine.CaffeineCache;
import org.springframework.stereotype.Service;

@Service
public class CacheStatsService {

    @Autowired
    private CacheManager cacheManager;

    public void printParametrosStats() {
        CaffeineCache cache =
            (CaffeineCache) cacheManager.getCache("parametros");

        if (cache == null) {
            System.out.println("Cache 'parametros' não encontrado");
            return;
        }

        System.out.println(cache.getNativeCache().stats());
    }
}
