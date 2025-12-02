package com.testautomation.apitesting.tests;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;

import java.io.File;

import org.testng.annotations.Test;

public class CreateJIRAIssue {
	
	static String ActualIssueID;
	
	//creating issue in JIRA
	@Test
	public  void CreateJIRAIssue() 
	{
		RestAssured.baseURI = "https://shilpaainapur.atlassian.net";
		
		String response = given().header("Content-Type","application/json").header("Authorization","Basic U2hpbHBhLmFpbmFwdXJAZ21haWwuY29tOkFUQVRUM3hGZkdGMGlMeTdadVl5MmEwWl81bE5QUl96bGg2TjgtWEJFTHNCVE40RWhfQ1NVS1VLMGNOODg3b2FpLU1wSUpJcFlDdUNXMkc1SEpxa0RhdnpnSmF2VW1TS0hHVDJqeTBuWk5KQkdCcG1iWFBqU2dKbmV2SHNQV0pPMXg1T1dJVWJid3RBNmFQaVNGbWdURVJDYTdNNkgxaF8ta1lDTDBkdER6LUVmakRHeHB1QkdlST05QUZFRDVCRQ==")
		.body("{\r\n"
				+ "  \"fields\": {\r\n"
				+ "    \"project\": {\r\n"
				+ "      \"key\": \"SCRUM\"\r\n"
				+ "    },\r\n"
				+ "    \"summary\": \"Test issue summary\",\r\n"
				+ "    \"description\": {\r\n"
				+ "      \"type\": \"doc\",\r\n"
				+ "      \"version\": 1,\r\n"
				+ "      \"content\": [\r\n"
				+ "        {\r\n"
				+ "          \"type\": \"paragraph\",\r\n"
				+ "          \"content\": [\r\n"
				+ "            {\r\n"
				+ "              \"type\": \"text\",\r\n"
				+ "              \"text\": \"This is a test issue with ADF format.\"\r\n"
				+ "            }\r\n"
				+ "          ]\r\n"
				+ "        }\r\n"
				+ "      ]\r\n"
				+ "    },\r\n"
				+ "    \"issuetype\": {\r\n"
				+ "      \"name\": \"Task\"\r\n"
				+ "    }\r\n"
				+ "  }\r\n"
				+ "}\r\n"
				+ "").post("/rest/api/3/issue").then().assertThat().statusCode(201).extract().asString();
		
		JsonPath js1 = new JsonPath(response);
		
	 ActualIssueID = js1.getString("id");
	
	System.out.println(ActualIssueID);
	
		
	}
	
  //Attaching file for the issue
	
	@Test(dependsOnMethods= {"CreateJIRAIssue"})
	public static void attachingFile()
	{
		RestAssured.baseURI ="https://shilpaainapur.atlassian.net";
		
		String myFile = "src/files/Screenshot 2025-03-07 13.12.52.png";
		
	String attachmentresponse	= given().log().all()
		.header("X-Atlassian-Token","no-check")
		.header("Authorization","Basic U2hpbHBhLmFpbmFwdXJAZ21haWwuY29tOkFUQVRUM3hGZkdGMGlMeTdadVl5MmEwWl81bE5QUl96bGg2TjgtWEJFTHNCVE40RWhfQ1NVS1VLMGNOODg3b2FpLU1wSUpJcFlDdUNXMkc1SEpxa0RhdnpnSmF2VW1TS0hHVDJqeTBuWk5KQkdCcG1iWFBqU2dKbmV2SHNQV0pPMXg1T1dJVWJid3RBNmFQaVNGbWdURVJDYTdNNkgxaF8ta1lDTDBkdER6LUVmakRHeHB1QkdlST05QUZFRDVCRQ==")
		.multiPart("file",new File(myFile))
		.post("/rest/api/3/issue/"+ActualIssueID+"/attachments")
		.then().log().all().assertThat().statusCode(200).extract().asString();
	
	System.out.println(myFile);
	
	JsonPath js2 = new JsonPath(attachmentresponse);
	
	String ActualFilename = js2.getString("filename");
	
	System.out.println(ActualFilename);
	
	}
	
	
}
