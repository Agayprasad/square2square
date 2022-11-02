package com.stackroute;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.EnableEurekaClient;
import org.springframework.web.bind.annotation.RestController;



@SpringBootApplication
@EnableEurekaClient
public class EmailServiceApplication {



	public static void main(String[] args) {

		SpringApplication.run(EmailServiceApplication.class, args);
	}
}