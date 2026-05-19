package br.gov.rj.pcapacitacao.config.cache;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.caffeine.CaffeineCache;
import org.springframework.cache.support.SimpleCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.github.benmanes.caffeine.cache.Caffeine;

@Configuration
@EnableCaching
public class CacheConfig {

	@Value("${cache.expirarApos}")
	protected int CACHE_DURACAO_EM_MINUTOS;

	@Bean
    public CacheManager cacheManager() {
    	
    	SimpleCacheManager manager = new SimpleCacheManager();

		manager.setCaches(List.of(
				new CaffeineCache(
						"cursos",
						Caffeine.newBuilder()
								.expireAfterWrite(CACHE_DURACAO_EM_MINUTOS, TimeUnit.MINUTES)
								.expireAfterAccess(CACHE_DURACAO_EM_MINUTOS, TimeUnit.MINUTES)
								.maximumSize(50)
								.build()
				),
    	        new CaffeineCache(
    	            "quem-somos",
    	            Caffeine.newBuilder()
    	                .expireAfterWrite(CACHE_DURACAO_EM_MINUTOS, TimeUnit.MINUTES)
    	                .expireAfterAccess(CACHE_DURACAO_EM_MINUTOS, TimeUnit.MINUTES)
    	                .maximumSize(50)
    	                .build()
    	        ),
    	        new CaffeineCache(
    	            "pagina-aula",
    	            Caffeine.newBuilder()
    	                .expireAfterWrite(CACHE_DURACAO_EM_MINUTOS, TimeUnit.MINUTES)
    	                .expireAfterAccess(CACHE_DURACAO_EM_MINUTOS, TimeUnit.MINUTES)
    	                .maximumSize(100)
    	                .build()
    	        ),
    	        new CaffeineCache(
    	            "parametros",
    	            Caffeine.newBuilder()
    	                .expireAfterWrite(CACHE_DURACAO_EM_MINUTOS, TimeUnit.MINUTES)
    	                .maximumSize(10)
    	                .build()
    	        ),
    	        new CaffeineCache(
    	            "dominios",
    	            Caffeine.newBuilder()
    	            	.expireAfterWrite(CACHE_DURACAO_EM_MINUTOS, TimeUnit.MINUTES)
    	            	.expireAfterAccess(CACHE_DURACAO_EM_MINUTOS, TimeUnit.MINUTES)
    	                .maximumSize(1000)
    	                .build()
        	    ),
    	        new CaffeineCache(
        	            "catalogo-cursos",
        	            Caffeine.newBuilder()
        	            	.expireAfterWrite(CACHE_DURACAO_EM_MINUTOS, TimeUnit.MINUTES)
        	            	.expireAfterAccess(CACHE_DURACAO_EM_MINUTOS, TimeUnit.MINUTES)
        	                .maximumSize(1000)
        	                .build()
    	        ),
    	        new CaffeineCache(
        	            "lista-carga-horaria",
        	            Caffeine.newBuilder()
        	            	.expireAfterWrite(CACHE_DURACAO_EM_MINUTOS, TimeUnit.MINUTES)
        	            	.expireAfterAccess(CACHE_DURACAO_EM_MINUTOS, TimeUnit.MINUTES)
        	                .maximumSize(10)
        	                .build()
    	        ),
    	        new CaffeineCache(
        	            "lista-trilhas-publicadas",
        	            Caffeine.newBuilder()
        	            	.expireAfterWrite(CACHE_DURACAO_EM_MINUTOS, TimeUnit.MINUTES)
        	            	.expireAfterAccess(CACHE_DURACAO_EM_MINUTOS, TimeUnit.MINUTES)
        	                .maximumSize(10)
        	                .build()
    	        ),
    	        new CaffeineCache(
        	            "trilha-aprendizagem",
        	            Caffeine.newBuilder()
        	            	.expireAfterWrite(CACHE_DURACAO_EM_MINUTOS, TimeUnit.MINUTES)
        	            	.expireAfterAccess(CACHE_DURACAO_EM_MINUTOS, TimeUnit.MINUTES)
        	                .maximumSize(1000)
        	                .build()
            	),
    	        new CaffeineCache(
        	            "tipologia",
        	            Caffeine.newBuilder()
        	            	.expireAfterWrite(CACHE_DURACAO_EM_MINUTOS, TimeUnit.MINUTES)
        	            	.expireAfterAccess(CACHE_DURACAO_EM_MINUTOS, TimeUnit.MINUTES)
        	                .maximumSize(1000)
        	                .build()
            	),
    	        new CaffeineCache(
        	            "perguntas-frequentes",
        	            Caffeine.newBuilder()
        	            	.expireAfterWrite(CACHE_DURACAO_EM_MINUTOS, TimeUnit.MINUTES)
        	            	.expireAfterAccess(CACHE_DURACAO_EM_MINUTOS, TimeUnit.MINUTES)
        	                .maximumSize(1000)
        	                .build()
            	),
    	        new CaffeineCache(
        	            "quadro-avisos",
        	            Caffeine.newBuilder()
        	            	.expireAfterWrite(CACHE_DURACAO_EM_MINUTOS, TimeUnit.MINUTES)
        	            	.expireAfterAccess(CACHE_DURACAO_EM_MINUTOS, TimeUnit.MINUTES)
        	                .maximumSize(1000)
        	                .build()
            	),
    	        new CaffeineCache(
        	            "arquivo",
        	            Caffeine.newBuilder()
        	            	.expireAfterWrite(CACHE_DURACAO_EM_MINUTOS, TimeUnit.MINUTES)
        	            	.expireAfterAccess(CACHE_DURACAO_EM_MINUTOS, TimeUnit.MINUTES)
        	                .maximumSize(1000)
        	                .build()
            	)
    	        
    	));
    	manager.afterPropertiesSet();
        return manager;
    }
}
