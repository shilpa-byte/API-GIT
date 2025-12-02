
package com.testautomation.apitesting.tests;
import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.equalTo;

import java.util.ArrayList;
import java.util.List;

import org.testng.annotations.Test;

import Pojo.PojoAddPlace;
import Pojo.locationpojo;
import files.allpayload;


public class AddPlaceFromPojo {
	
@Test		
public static void AddPlaceFromPojo1(){
	
	RestAssured.baseURI ="https://rahulshettyacademy.com/";
	PojoAddPlace p = new PojoAddPlace();
	
	p.setAccuracy(50);
	p.setName("Frontline house");
	p.setAddress("29, side layout, cohen 09");
	p.setLanguage("French-IN");
	p.setWebsite("https://rahulshettyacademy.com/");
	p.setPhone_number("(+91) 983 893 3937");
	
	//for setting mylist string
	List<String> Mylist = new ArrayList<String>();
	Mylist.add("shoe park");
	Mylist.add("shop");
	
	p.setTypes(Mylist);
	

	//for setting values for location json
	locationpojo l = new locationpojo();
	
	l.setLat(-38.383494);
	l.setLng(33.427362);
	
	p.setLocation(l);
	
String response =  given().log().all().queryParam("key", "qaclick123").header("Content-Type","application/json")
			.body(p)
			.when().post("/maps/api/place/add/json")
			.then().statusCode(200).body("scope", equalTo("APP"))
			.header("Server", equalTo("Apache/2.4.52 (Ubuntu)")).contentType("application/json;charset=UTF-8")
			.extract().response().asString();

System.out.println(response);

		
	}

}
