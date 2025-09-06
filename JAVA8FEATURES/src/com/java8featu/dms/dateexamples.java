package com.java8featu.dms;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class dateexamples {

	public static void main(String[] args) {

		
//		TIME
		
		LocalTime today = LocalTime.now();
		System.out.println(today);
		
//		DATE
		LocalDate todaydate = LocalDate.now();
		System.out.println(todaydate);
		
//		date&time/
		LocalDateTime todaydt = LocalDateTime.now();
		System.out.println(todaydt);
		
		
	}

}
