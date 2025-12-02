package com.testautomation.apitesting.tests;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import files.allpayload;

//This scenario is for addplace and update the place and get the updated place to check end to end scenario"



public class addapi {
	
	String place_id ="";

	public static void main(String[] args) {
		
		//automatate addplaceid
		
		RestAssured.baseURI ="https://rahulshettyacademy.com/";
		
		//Given :enter what all input has been given to me
		//When:which API to be entered 
		//then: test validation
		
		//post method
        
		String response = given().log().all().queryParam("key", "qaclick123").header("Content-Type","application/json")
		.body(allpayload.AddPlace())
		.when().post("/maps/api/place/add/json")
		.then().statusCode(200).body("scope", equalTo("APP"))
		.header("Server", equalTo("Apache/2.4.52 (Ubuntu)")).contentType("application/json;charset=UTF-8")
		.extract().response().asString();
		
		System.out.println("RESPONSE BODY");
		System.out.println(response);
		
		//now i have the response body in response variable,but sincei want to extract the value from response body i 
		//i can not do directly because the response is in json format ,i cannot directly extract and use
	// so i have tocreate a object of method called jsonpath
		
		JsonPath js =new JsonPath(response);
		String place_id = js.getString("place_id");

		String newaddress ="New1";
		
		// put/update method
		String response1 = given().log().all().queryParam("key", "qaclick123").header("Content-Type","application/json")
		.body(allpayload.updatePlace(place_id,newaddress))
		.when().put("/maps/api/place/update/json")
		.then().statusCode(200).body("msg", equalTo("Address successfully updated"))
		.header("Server", equalTo("Apache/2.4.52 (Ubuntu)")).contentType("application/json;charset=UTF-8")
		.extract().response().asString();
		
			
		System.out.println("update RESPONSE BODY");
		System.out.println(response1);
	
		//String address = js.getString("address");
		
		
				
		given().queryParams("key","qaclick123").queryParam("place_id", place_id)
		.when().get("maps/api/place/get/json")
		.then().statusCode(200).body("address",equalTo(newaddress));
		
		System.out.println("end to end test ispass");
		
		
		

	}	
}
