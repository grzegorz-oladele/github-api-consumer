package com.example.github_api_consumer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class GithubApiConsumerApplication {

	public static void main(String[] args) {
		SpringApplication.run(GithubApiConsumerApplication.class, args);
	}

}
