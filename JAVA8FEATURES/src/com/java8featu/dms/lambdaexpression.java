package com.java8featu.dms;

import java.util.ArrayList;

interface add2Number
{
	static int add(int a,int b)
	{
		return a+b;
	}
}


interface Greetings {
	void greet();
}
public class lambdaexpression {

	public static void main(String[] args) {

//		Greetings g=()->System.out.println("hii brooo");
//	
//	
//	ArrayList<String> arl = new ArrayList<>();
//	arl.add("dms1");
//	arl.add("dms2");
//	arl.add("dms3");
//	arl.add("dms4");
//	
//	for(String s : arl) {
//		System.out.println(arl);
//	}
//	
	add2Number a1=(x,y)->x+y;
	System.out.println(a.add(7,9));
	 
	
		int result=	add2Number.add(3, 5);
			System.out.print(result);
		}
	 
	
	
	
	
}
