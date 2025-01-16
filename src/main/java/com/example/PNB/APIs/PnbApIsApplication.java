package com.example.PNB.APIs;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;



import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

@SpringBootApplication
public class PnbApIsApplication extends SpringBootServletInitializer{
	public static void main(String[] args) {

		 SpringApplication.run(PnbApIsApplication.class, args);

	}
}