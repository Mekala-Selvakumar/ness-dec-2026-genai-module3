package com.learn.springai.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.http.codec.json.Jackson2JsonEncoder;
import org.springframework.http.codec.json.Jackson2JsonDecoder;

import org.springframework.web.reactive.function.client.ExchangeStrategies;

//@Configuration
//public class WebClientConfig {

//    @Bean
//    public WebClient webClient() {
//        return WebClient.builder().build();
//    }
//}

	@Configuration
	public class WebClientConfig {

//	    @Bean
//	    public WebClient webClient() {
//	        // Explicitly wire Jackson encoder so Map -> JSON works correctly
//	        Jackson2JsonEncoder encoder = new Jackson2JsonEncoder();
//	        Jackson2JsonDecoder decoder = new Jackson2JsonDecoder();
//
//	        return WebClient.builder()
//	                .codecs(configurer -> {
//	                    configurer.defaultCodecs().jackson2JsonEncoder(encoder);
//	                    configurer.defaultCodecs().jackson2JsonDecoder(decoder);
//	                    configurer.defaultCodecs().maxInMemorySize(1024 * 1024);
//	                })
//	                .build();
//	    }
		@Bean
		public WebClient webClient() {
	        return WebClient.builder()
	                .exchangeStrategies(ExchangeStrategies.builder()
	                        .codecs(configurer -> 
	                            configurer.defaultCodecs().maxInMemorySize(1024 * 1024))
	                        .build())
	                .build();
	    }

	}

