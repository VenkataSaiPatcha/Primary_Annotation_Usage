package com.sai.config;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@ComponentScan(basePackages = "com.sai")
@Configuration
public class AppConfig
{
	public AppConfig()
	{
		System.out.println("0 - param :AppConfig.AppConfig()");
	}
	
	@Bean(name = "lDate")
	@Primary
	public LocalDate createLDate()
	{
		System.out.println("AppConfig.createLDate()");
		return LocalDate.now();
	}
	
	@Bean(name = "lDate1")
	public LocalDate createLDate1()
	{
		System.out.println("AppConfig.createLDate1()");
		return LocalDate.of(2024, 7, 14);
	}
	
	@Bean(name = "lTime")
	public LocalTime createLocalTime()
	{
		System.out.println("AppConfig.createLocalTime()");
		return LocalTime.now();
	}
}
