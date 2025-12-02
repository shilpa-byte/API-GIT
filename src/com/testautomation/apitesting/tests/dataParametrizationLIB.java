package com.testautomation.apitesting.tests;

import static io.restassured.RestAssured.given;

import java.util.ArrayList;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import files.Libpayload;
import files.reusablemethods;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

public class dataParametrizationLIB {
	
	
	static List<String> expectedIDs = new ArrayList<>(); 
	
	String delresponse;
	
	
	@Test(dataProvider = "addbook Data")
	public static void addBook(String isbn,String aisle)
	{
		RestAssured.baseURI = "http://216.10.245.166";
		
		
	//Add book API	
	String	response = given().headers("Content-Type","application/json").body(Libpayload.libpayload(isbn,aisle)).
		when().post("/Library/Addbook.php").
		then().assertThat().statusCode(200).extract().asString();
	
	JsonPath js1 = reusablemethods.RawToJson(response);
	String Msg =	js1.getString("Msg");
	String ActualID =	js1.getString("ID");
	
	//System.out.println(response);
	//System.out.println(Msg);
	System.out.println("ActualID :"+ActualID);
	//System.out.println(Libpayload.libpayload());
	
	
	JsonPath js2 = reusablemethods.RawToJson(Libpayload.libpayload(isbn,aisle));
	
	String ExpectedID = isbn + aisle;
	
	System.out.println("ExpectedID :"+ExpectedID);
	
	Assert.assertEquals(ActualID, ExpectedID);
	
	}
	
//Deleteboook API
		@Test(dependsOnMethods = {"addBook"})
		
		public static void delBook()
		
		{
			for (String ID : expectedIDs) 
			{
		RestAssured.baseURI = "http://216.10.245.166";
		String delresponse = given().header("Content-Type", "application/json").body(Libpayload.delBook(ID)).
		when().post("/Library/DeleteBook.php").
		then().statusCode(200).extract().asString();
		
		
		String expectedMsg = "book is successfully deleted";
		
		JsonPath js3 = new JsonPath(delresponse );
		
		String ActualMsg = js3.getString("msg");
		
		Assert.assertEquals(ActualMsg,expectedMsg);
		
		System.out.println(ActualMsg);
			}
		}
		
@DataProvider(name ="addbook Data")

public Object[][] addbookdataprovider()
{
	return new Object [][] {{"97801345604","Power"},{"604","Power2"},{"04","Power3"}};
						
}



}
