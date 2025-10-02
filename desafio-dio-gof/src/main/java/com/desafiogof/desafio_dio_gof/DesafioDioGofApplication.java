package com.desafiogof.desafio_dio_gof;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class DesafioDioGofApplication {

	public static void main(String[] args) {
		SpringApplication.run(DesafioDioGofApplication.class, args);
	}

}
