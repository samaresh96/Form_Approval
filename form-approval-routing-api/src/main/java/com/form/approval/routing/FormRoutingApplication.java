/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableCaching
@EnableScheduling
/*
 * 
 * Date: 02-June-2025 Class: FormRoutingApplication.java Purpose: Main
 * method used to execute the Springboot API project.
 *
 */
public class FormRoutingApplication extends SpringBootServletInitializer {

	public static void main(String[] args) {
		SpringApplication.run(FormRoutingApplication.class, args);
	}

}
