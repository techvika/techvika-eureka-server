package com.techvika.eureka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@EnableEurekaServer
@SpringBootApplication
public class TechvikaEurekaServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(TechvikaEurekaServerApplication.class, args);
	}

}
