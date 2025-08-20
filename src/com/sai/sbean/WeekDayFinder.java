package com.sai.sbean;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("wdf")
public class WeekDayFinder 
{
	@Autowired
	private LocalDate date;
	@Autowired
	private LocalTime time;
	
	public WeekDayFinder()
	{
		System.out.println("0 - param :WeekDayFinder.WeekDayFinder()");
	}
	
	public String findAMonthInAYear(String user)
	{
		int month=date.getMonth().getValue();
		if(month==8)
			return user+" current month is"+month;
		else 
			return null;
	}
}
