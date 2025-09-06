package com.java8featu.dms;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;


public class stream_api_example {
	public static void main(String[] args) {
		List<Integer> nums=Arrays.asList(4,5,6,1,0,7,15);
		//creating stream
		Stream<Integer> data=nums.stream();
		
		//count fucntion
		 //Long countElements=  data.count();
		// System.out.println(countElements);
		
		 Stream<Integer> sortedStream = data.sorted();
		 sortedStream.forEach(n->System.out.println(n));
		
		 System.out.println(sortedStream);
		//consuming
	   //data.forEach(n->System.out.println(n));
		
	  //data.forEach(n->System.out.println(n));
		 
		 
		Stream<Integer> mappedvalues=data.map(n->n*5);
		mappedvalues.forEach(n->System.out.println(n));
	}

}


//public class Stream_API_Ex {
//	 
//	public static void main(String[] args) {
//		
//		List<Integer> nums=Arrays.asList(4,5,6,1,0,7,15);
//		//creating stream
//		Stream<Integer> data=nums.stream();
//		
//		//count fucntion
//		 //Long countElements=  data.count();
//		// System.out.println(countElements);
//		
//		 Stream<Integer> sortedStream = data.sorted();
//		 sortedStream.forEach(n->System.out.println(n));
//		
//		 System.out.println(sortedStream);
//		//consuming
//	   //data.forEach(n->System.out.println(n));
//		
//	  //data.forEach(n->System.out.println(n));
//	   
//	
//	}
// 
//}