package com.testautomation.apitesting.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import files.allpayload;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;


public class Sumvalidation 
{
	@Test
	public static void Sumvalidation1()
	{
		
	JsonPath js3 = new JsonPath(allpayload.complexjonpayload());
	int maxsiz=js3.getInt("courses.size()");
	int total=0;
	
	for(int i=0;i<maxsiz;i++)
	{
		int price = js3.getInt("courses[" + i + "].price");
		int copies = js3.getInt("courses[" + i + "].copies");
		int purchaseamt = price*copies;
		System.out.println("Purchase amount for course " + i + ": " + purchaseamt);
		
	
		total= total+purchaseamt;
		
	}
	System.out.println(total);
	int expectedpurchaseamt = js3.getInt("dashboard.purchaseAmount");
    Assert.assertEquals(total,expectedpurchaseamt);

	}
			
	
}



