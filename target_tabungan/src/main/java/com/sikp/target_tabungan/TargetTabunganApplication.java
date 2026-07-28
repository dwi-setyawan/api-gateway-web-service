package com.sikp.target_tabungan;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@EnableDiscoveryClient
@SpringBootApplication
public class TargetTabunganApplication {

	public static void main(String[] args) {
		SpringApplication.run(TargetTabunganApplication.class, args);
	}

}
