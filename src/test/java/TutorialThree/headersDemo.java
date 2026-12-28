package TutorialThree;

import org.testng.annotations.Test;

import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class headersDemo {

	
	@Test
	
	void testHeaders()
	
	{
		
		given()
		.when().get("https://www.google.com/")
		.then().header("Content-Type", "text/html; charset=ISO-8859-1").and()
		.header("Content-Encoding", "gzip").and()
		.header("Server", "gws");
		
	}
	
	@Test
	
	void getHeaders()
	
	{
		
		Response res=
		given()
		.when().get("https://www.google.com/");
		
		//get single header info
		
		String contentTypeValue=res.header("Content-Type");
				
				System.out.println("Value of contentType header is :"+contentTypeValue);	
		
				//get All headers
		Headers headerValue = res.getHeaders();
		
		for(Header singleHeader : headerValue)
			
		{
			
		String headerName=	singleHeader.getName();
		String headerValue1 =singleHeader.getValue();
		
		System.out.println("header name and value is :"+headerName + headerValue1);	
		
			
		}
		
	}
}
