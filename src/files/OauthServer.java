package files;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;



public class OauthServer {
	
	//@Test
	public static String OauthServer()
	{
		
		
		//RestAssured.baseURI = "https://rahulshettyacademy.com";
		
	String response	= given().formParam("client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
		.formParam("client_secret","erZOWM9g3UtwNRj340YYaK_W")
		.formParam("scope","trust")
		.formParam("grant_type","client_credentials")
		.when().post("https://rahulshettyacademy.com/oauthapi/oauth2/resourceOwner/token")
		.then().statusCode(200).extract().asString();
	
	JsonPath js1 = new JsonPath(response);
	
	String accessToken =js1.getString("access_token");
	
	System.out.println(accessToken);
		
	return accessToken;
		
		
	}

}
