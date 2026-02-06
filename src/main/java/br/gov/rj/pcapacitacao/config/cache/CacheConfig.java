package br.gov.rj.pcapacitacao.config.cache;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.springframework.cache.CacheManager;
import org.springframework.cache.caffeine.CaffeineCache;
import org.springframework.cache.support.SimpleCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.github.benmanes.caffeine.cache.Caffeine;

@Configuration
public class CacheConfig {

    @Bean
    public Caffeine<Object, Object> caffeineConfig() {
        return Caffeine.newBuilder()
            .initialCapacity(100)
            .maximumSize(1000)
            .expireAfterWrite(10, TimeUnit.MINUTES)
            .recordStats();
    }

    @Bean
    public CacheManager cacheManager(Caffeine<Object, Object> caffeine) {
    	
    	SimpleCacheManager manager = new SimpleCacheManager();
    	
    	manager.setCaches(List.of(
				new CaffeineCache(
						"cursos",
						Caffeine.newBuilder()
								.expireAfterWrite(3, TimeUnit.MINUTES)
								.expireAfterAccess(10, TimeUnit.MINUTES)
								.maximumSize(50)
								.build()
				),

    	        new CaffeineCache(
    	            "quem-somos",
    	            Caffeine.newBuilder()
    	                .expireAfterWrite(60, TimeUnit.MINUTES)
    	                .expireAfterAccess(60, TimeUnit.MINUTES)
    	                .maximumSize(50)
    	                .build()
    	        ),
    	        new CaffeineCache(
    	            "parametros",
    	            Caffeine.newBuilder()
    	                .expireAfterWrite(120, TimeUnit.MINUTES)
    	                .maximumSize(10)
    	                .build()
    	        ),
    	        new CaffeineCache(
    	            "dominios",
    	            Caffeine.newBuilder()
    	            	.expireAfterWrite(120, TimeUnit.MINUTES)
    	            	.expireAfterAccess(120, TimeUnit.MINUTES)
    	                .maximumSize(1000)
    	                .build()
        	    ),
    	        new CaffeineCache(
        	            "catalogo-cursos",
        	            Caffeine.newBuilder()
        	            	.expireAfterWrite(120, TimeUnit.MINUTES)
        	            	.expireAfterAccess(120, TimeUnit.MINUTES)
        	                .maximumSize(1000)
        	                .build()
    	        ),
    	        new CaffeineCache(
        	            "lista-carga-horaria",
        	            Caffeine.newBuilder()
        	            	.expireAfterWrite(120, TimeUnit.MINUTES)
        	            	.expireAfterAccess(120, TimeUnit.MINUTES)
        	                .maximumSize(10)
        	                .build()
    	        ),
    	        new CaffeineCache(
        	            "lista-trilhas-publicadas",
        	            Caffeine.newBuilder()
        	            	.expireAfterWrite(120, TimeUnit.MINUTES)
        	            	.expireAfterAccess(120, TimeUnit.MINUTES)
        	                .maximumSize(10)
        	                .build()
    	        ),
    	        new CaffeineCache(
        	            "cursos",
        	            Caffeine.newBuilder()
        	            	.expireAfterWrite(120, TimeUnit.MINUTES)
        	            	.expireAfterAccess(120, TimeUnit.MINUTES)
        	                .maximumSize(1000)
        	                .build()
            	),
    	        new CaffeineCache(
        	            "trilha-aprendizagem",
        	            Caffeine.newBuilder()
        	            	.expireAfterWrite(120, TimeUnit.MINUTES)
        	            	.expireAfterAccess(120, TimeUnit.MINUTES)
        	                .maximumSize(1000)
        	                .build()
            	),
    	        new CaffeineCache(
        	            "tipologia",
        	            Caffeine.newBuilder()
        	            	.expireAfterWrite(120, TimeUnit.MINUTES)
        	            	.expireAfterAccess(120, TimeUnit.MINUTES)
        	                .maximumSize(1000)
        	                .build()
            	),
    	        new CaffeineCache(
        	            "perguntas-frequentes",
        	            Caffeine.newBuilder()
        	            	.expireAfterWrite(120, TimeUnit.MINUTES)
        	            	.expireAfterAccess(120, TimeUnit.MINUTES)
        	                .maximumSize(1000)
        	                .build()
            	),
    	        new CaffeineCache(
        	            "quadro-avisos",
        	            Caffeine.newBuilder()
        	            	.expireAfterWrite(120, TimeUnit.MINUTES)
        	            	.expireAfterAccess(120, TimeUnit.MINUTES)
        	                .maximumSize(1000)
        	                .build()
            	)
    	));
        return manager;
    }
}
