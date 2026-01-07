package com.divyansh.eureka_server_micro;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class EurekaServerMicroApplication {

	public static void main(String[] args) {
		SpringApplication.run(EurekaServerMicroApplication.class, args);
	}

}
