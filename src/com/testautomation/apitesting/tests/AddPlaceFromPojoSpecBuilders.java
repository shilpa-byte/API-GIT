
package com.testautomation.apitesting.tests;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.equalTo;

import java.util.ArrayList;
import java.util.List;

import org.testng.annotations.Test;

import Pojo.PojoAddPlace;
import Pojo.locationpojo;
import files.allpayload;


public class AddPlaceFromPojoSpecBuilders {
	
@Test		
public static void AddPlaceFromPojo1(){
	
	//RestAssured.baseURI ="https://rahulshettyacademy.com/";
	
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
	
	
RequestSpecification req = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
		.addQueryParam("key", "qaclick123").setContentType(ContentType.JSON).build();
	
	
RequestSpecification response1 =  given().log().all().spec(req).body(p);

ResponseSpecification resspec = new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();
	

String strresponse = response1.when().post("/maps/api/place/add/json")
.then().spec(resspec).extract().response().asString();
	
System.out.println(strresponse);

		
	}

}
