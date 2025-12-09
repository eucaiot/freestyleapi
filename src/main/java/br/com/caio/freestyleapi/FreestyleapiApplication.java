package br.com.caio.freestyleapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class FreestyleapiApplication {

	public static void main(String[] args) {
		SpringApplication.run(FreestyleapiApplication.class, args);
	}

}
