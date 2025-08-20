package com.sai.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.sai.config.AppConfig;
import com.sai.sbean.WeekDayFinder;

public class ApplicationContext 
{
	public static void main(String[] args) 
	{
		System.out.println("main method started ");
		AnnotationConfigApplicationContext ctx = 
				new AnnotationConfigApplicationContext(AppConfig.class); // object was created for config class
		
		WeekDayFinder message=	ctx.getBean("wdf",WeekDayFinder.class); //  WeekDayFinder object was created
						String month=message.findAMonthInAYear("Sai");
						System.out.println(month);
						ctx.close();
		System.out.println("main method ended");
		
	}

}
