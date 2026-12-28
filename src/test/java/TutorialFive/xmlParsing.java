package TutorialFive;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.path.xml.XmlPath;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.List;

import org.json.JSONObject;

public class xmlParsing {
	
	@Test
	void testXMLResponse()
	
	{
		
		//approach 1
		
/*		given()
		.when().get("https://mocktarget.apigee.net/xml")
		.then()
		.statusCode(200)
		.header("Content-Type", "application/xml; charset=utf-8")
	.body("root.city", equalTo("San Jose"));
	//.body("root.travelers.Travelerinformation.name", equalTo("Vijay Bharath Reddy"));*/
		
		//approach 2
		
	Response res=	given()
		.when().get("https://mocktarget.apigee.net/xml");
	
	Assert.assertEquals(res.getStatusCode(),200);
	Assert.assertEquals(res.header("Content-Type"),"application/xml; charset=utf-8");
	String city= res.xmlPath().get("root.city").toString();
	
	Assert.assertEquals(city, "San Jose");
	
	}
	
	@Test
	void dynamicXMLValidation()
	{
		
		
		Response res=	given()
				.when().get("https://mocktarget.apigee.net/xml");
			
			XmlPath xmlObj =new XmlPath(res.asString());
			
		List<String> cityCount=	xmlObj.getList("root.city");
		
		Assert.assertEquals(cityCount.size(),1);
		
		List<String> cityNames=	xmlObj.getList("root.city");
	boolean isFound=false;
		for(String cityName:cityNames)
			
		{
			
			System.out.println("all city names:" +cityName);
			if(cityName.equals("San Jose"))
				
				isFound=true;
				
			}
		
		Assert.assertEquals(isFound,true);
		
	}
	

}
