package com.testautomation.apitesting.tests;

import static io.restassured.RestAssured.given;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.testng.Assert;
import org.testng.annotations.Test;

import files.Libpayload;
import files.reusablemethods;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;



//Currently i have the body of addbook in JSON file--->now convert in bytes---->now convert in string 

public class AddBookFromFile {
	
	@Test
	public static void AddfromFile() throws IOException
	{
		RestAssured.baseURI = "http://216.10.245.166";
		
		
	//Add book API	
	String	response = given().log().all().headers("Content-Type","application/json").body(new String(Files.readAllBytes(Paths.get("C:\\Users\\Admin\\Desktop\\addbook.json")))).
		when().post("/Library/Addbook.php").
		then().assertThat().statusCode(200).extract().asString();
	
	
	System.out.println(response);
	

	}
}
