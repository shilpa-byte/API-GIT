package com.testautomation.apitesting.tests;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import files.allpayload;


public class Complexjosnpath {

	public static void main(String[] args) {
		
		JsonPath js2 = new JsonPath(allpayload.complexjonpayload());
	    int coursecount	=js2.getInt("courses.size()");
		//System.out.println(coursecount);
		
		int purchaseamt=js2.getInt("dashboard.purchaseAmount");
		
		//System.out.println(purchaseamt);
		
		String title =js2.getString("courses[0].title");
		//System.out.println(title);
		
		for(int i=0; i<coursecount; i++)
		{
			String eachtitle = js2.getString("courses["+ i +"].title");
			int eachprice = js2.getInt("courses["+ i +"].price");
			int eachpeachcopies = js2.getInt("courses["+ i +"].copies");
		//	System.out.println(eachtitle+" "+ eachprice); 
			
			//purchase amount of each course
			
			int eachpurchaseamount = eachprice*eachpeachcopies;
			
			System.out.println(eachpurchaseamount); 
			
			
			
			
			
			if(eachtitle.equalsIgnoreCase("RPA"))
			{
			String copies = js2.getString("courses["+ i +"].copies");
		//	System.out.println("No copies of RPA title:"+copies); 
			break;
			}
		} 
	}

}
