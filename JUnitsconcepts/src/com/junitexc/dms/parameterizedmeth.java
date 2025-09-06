package com.junitexc.dms;

import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

class parameterizedmeth {
	@ParameterizedTest
		@ValueSource(ints = {2,4,6,8,10,12,14,16,18,20})
		void testEvenNumber(int number)
		{
			assertTrue(number%2==0);
		}
	
	
	
	@ParameterizedTest
	@CsvSource({"2,3,5", "2,5,7", "1,2,3"})
	void testAddition(int a , int b, int result) {
		assertEquals(result, a+b);
	}
	
	
	
	//testsuite will test all the testcases in one classes
	class testSuiteHolder
	{
		@Test
		void testAdd()
		{
			assertEquals(3, 3);
		}
	 
	 
		@Test
		void testAdd2()
		{
			assertEquals(3, 3);
		}
	}
	 
	@Suite
	@SelectClasses({
		testSuiteHolder.class
	})
	public class TestSuiteExample {
	 
	 
	}
}


