package com.testautomation.apitesting.tests;

import static org.testng.Assert.assertEquals;


import org.testng.Assert;
import org.testng.annotations.Test;

import files.Libpayload;
import files.reusablemethods;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;

public class DynamicJson {
	
	static String ExpectedID;
	String delresponse;
	
	
	@Test
	public static void dynamicjson()
	{
		RestAssured.baseURI = "http://216.10.245.166";
		
		
	//Add book API	
	String	response = given().headers("Content-Type","application/json").body(Libpayload.libpayload("bcd","297")).
		when().post("/Library/Addbook.php").
		then().assertThat().statusCode(200).extract().asString();
	
	JsonPath js1 = reusablemethods.RawToJson(response);
	String Msg =	js1.getString("Msg");
	String ActualID =	js1.getString("ID");
	
	//System.out.println(response);
	//System.out.println(Msg);
	System.out.println("ActualID :"+ActualID);
	//System.out.println(Libpayload.libpayload());
	
	
	JsonPath js2 = reusablemethods.RawToJson(Libpayload.libpayload("bcd","297"));
	String isbn =js2.get("isbn");
	String aisle =js2.get("aisle");
	
	ExpectedID = isbn+aisle;
	System.out.println("ExpectedID :"+ExpectedID);
	
	Assert.assertEquals(ActualID, ExpectedID);
	
	}
	
	//Deleteboook API
	@Test(dependsOnMethods = {"dynamicjson"})
	public static void delBook()
	
	{
	
	RestAssured.baseURI = "http://216.10.245.166";
	String delresponse = given().header("Content-Type", "application/json").body(Libpayload.delBook(ExpectedID)).
	when().post("/Library/DeleteBook.php").
	then().statusCode(200).extract().asString();
	
	
	String expectedMsg = "book is successfully deleted";
	
	JsonPath js3 = new JsonPath(delresponse );
	
	String ActualMsg = js3.getString("msg");
	
	Assert.assertEquals(ActualMsg,expectedMsg);
	
	System.out.println(ActualMsg);
	
	
	
	}
	
}
