package com.testautomation.apitesting.tests;

import io.restassured.RestAssured;
import io.restassured.config.HttpClientConfig;
//import pojo.GetCourse;

import static io.restassured.RestAssured.*;

import java.util.ArrayList;
import java.util.List;

import org.testng.annotations.Test;

import Pojo.Api;
import Pojo.Courses;
import Pojo.Mobile;
import Pojo.PojoGetDetails;
import Pojo.WebAutomation;
import files.OauthServer;


public class GetcourseDeatils {
	
@Test
	public  void GetcourseDeatils1()
	{
	
	//	RestAssured.baseURI = "https://rahulshettyacademy.com";
		
	    String	 accessToken = OauthServer.OauthServer();
		
	    PojoGetDetails response =	given().log().all().queryParams("access_token", accessToken)
        .when().get("https://rahulshettyacademy.com/oauthapi/getCourseDetails")
		.then().extract().response().as(PojoGetDetails.class);
	
	   //  System.out.println(response.getUrl());
	     
	    // System.out.println(response.getCourses().getMobile().get(0).getCourseTitle());

	    String ApiTitles = response.getCourses().getApi().get(0).getCourseTitle();
        String MobileTitles = response.getCourses().getMobile().get(0).getCourseTitle();
        String WebTitles = response.getCourses().getWebAutomation().get(0).getCourseTitle();
	 
	 
        List<String> allCourseTitles = new ArrayList<>();
        allCourseTitles.add(WebTitles);
        allCourseTitles.add(ApiTitles);
        allCourseTitles.add(MobileTitles);

	// for (String titles : allCourseTitles)
	// {
	//	 System.out.println(titles);
	// }
	 
	 //prints the tiles of all arrays
	for(int i=0; i<allCourseTitles.size(); i++)
	{
		String title = allCourseTitles.get(i);
		System.out.println(title);
	}

		//Add the prices of  webAutomation
	
		int webautomationSize = response.getCourses().getWebAutomation().size();
		
		int webTotalprice= 0;
		int totalprice =0;
		
		for (int i=0; i<webautomationSize; i++)
		{
			String Totalpricestr = response.getCourses().getWebAutomation().get(i).getPrice();
			totalprice = Integer.parseInt(Totalpricestr);
			
			webTotalprice = totalprice+webTotalprice;
		}
	System.out.println("total Price web:"+webTotalprice);
	
	int apiTotalprice= 0;
	int apiautomationSize = response.getCourses().getApi().size();
	
	for (int i=0; i<apiautomationSize; i++)
	{
		String Totalpricestr = response.getCourses().getApi().get(i).getPrice();
		totalprice = Integer.parseInt(Totalpricestr);
		
		apiTotalprice = totalprice+apiTotalprice;
		
		
	}
System.out.println("total Price api :"+apiTotalprice);

String TotalMobilestr = response.getCourses().getMobile().get(0).getPrice();
totalprice = Integer.parseInt(TotalMobilestr);

int TotalValue =    webTotalprice + totalprice + apiTotalprice;
System.out.println("All total Price :"+TotalValue);

	}

}


