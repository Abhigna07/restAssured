package TutorialThree;

import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.Map;


public class cookiesDemo {
	
	@Test
	
	void testCookies()
	{
		
		given()
		.when()
		.get("https://www.google.com/").then().cookie("AEC","Ae3NU9OlHF8tMWDg35tn1Er3yE-e1FDgFbaBmpEaJyqs0-DBCXsgGWnFYe8")
		.log().all();
		
	}
	
	@Test
	void getCookiesInfo()
	{
		
		Response res=given()
		.when()
		.get("https://www.google.com/");
		
		//single cookies Info
		String Cookies_Value=res.getCookie("AEC");
		System.out.println("Value of cookies is :"+Cookies_Value);
		
		//get all cookies info
		
		Map<String, String> Cookies_AllValues= res.getCookies();
		
		System.out.println("Value of cookies is :"+Cookies_AllValues.keySet());
		
		for(String k : Cookies_AllValues.keySet())
		{
			
			String resBody= res.getCookie(k);
			System.out.println(k+"Value of cookies data is :"+resBody);
			
			}
			
		
	}

}
