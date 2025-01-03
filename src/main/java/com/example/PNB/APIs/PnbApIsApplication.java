package com.example.PNB.APIs;

import org.springframework.boot.SpringApplication;




import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;



@SpringBootApplication


@ComponentScan(basePackages = "com.example")
public class PnbApIsApplication {

	public static void main(String[] args) {
		SpringApplication.run(PnbApIsApplication.class, args);
	}

}  //chnages1