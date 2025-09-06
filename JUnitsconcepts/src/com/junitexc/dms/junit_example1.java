package com.junitexc.dms;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class evenOrOdd
{
	public boolean isEven(int x)
	{
		return x%2==0;
	}
}
 
 

class add2Number
{
	int add2Num(int a,int b)
	{
		return a+b;
	}
}

class Sub2Number{
	int sub2Num(int a , int b) {
		return a-b;
	}
}

class junit_example1 {

	@Test
	@DisplayName("display---test()")
	@Disabled
	void test() {
		System.out.println("jii helloo");
	}
	
	@Test
	@DisplayName("assertEquals(ActualValues, ExpectedValues)")
	void test1() {
		int ActualValues = 3;
		int ExpectedValues = 3;
		long ActualValues1 = 333333;
		long ExpectedValues1 = 333333;
		
		assertEquals(ActualValues, ExpectedValues);
		
		assertEquals(ActualValues1, ExpectedValues1);
		
		
		
				
				
			
				
		
	}
	
	
		@Test
		@DisplayName("class 2 add number")
		void test2NumbersAdding()
		{
			
			add2Number add=new add2Number();
			int ActualValues =add.add2Num(2, 3);
			
			int ExpectedValues=5;
			
			
			assertEquals(ActualValues, ExpectedValues);		
			
	}
	
	
		@Test
		@DisplayName("Class subaddition")
		void test2Numbersubracting() {
			Sub2Number sub = new Sub2Number();
				
			int ActualValues = sub.sub2Num(7,3);
			int ExpectedValues = 4;
			
			assertEquals(ActualValues, ExpectedValues);
		}
		
		@Test
		@DisplayName("asserTrue for Even or odd")
		 void checkEvenOrOdd()
		{
			evenOrOdd e=new evenOrOdd();
			
			assertTrue(e.isEven(4));   //should be given only one fixed value
			assertFalse(e.isEven(7));
			
		
		}
		
		@Test
		 void testObjectceation() {
			
			String s = new String();
			assertNotNull(s);
		}
		
		@BeforeAll
		@Test
		public static void newMethod() {
			System.out.println("Testing started");
		}
		
		@AfterAll
		@Test
		public static void afterall() {
			System.out.println("Completed all the task");
		}
		
		@BeforeEach
	
		void beforeach() {
			System.out.println("beforee-----------each");
		}
	
		@AfterEach
		void aftereach() {
			System.out.println("after-----------each");
		}

		
		
	
}
