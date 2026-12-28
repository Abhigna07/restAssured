package TutorialFour;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.json.JSONObject;


public class parsingJsonResponseData {
	@Test
	void TestJsonResponse()
	
	{
		//Approach 1
		
	/*	given().contentType("ContentType.JSON")
		.when().get("http://localhost:3000/Students")
        .then().statusCode(200).header("Content-Type","application/json")
        .body("[8].courses[0]", equalTo("Java"));*/
		//Approach 2
		
		Response res =given().contentType(ContentType.JSON)
		.when().get("http://localhost:3000/school");
		
		Assert.assertEquals(res.getStatusCode(),200);//validation 1
		Assert.assertEquals(res.header("Content-Type"),"application/json");//validation 2
		String courseName=res.jsonPath().get("Students[8].courses[0]").toString();
		Assert.assertEquals(courseName,"Java");
		
		
	}
	
	@Test
	void TestJsonBodyresponse()
	{
		
		Response res =given().contentType(ContentType.JSON)
				.when().get("http://localhost:3000/school");
		boolean idFound=false;
		//approch one		
	/*	String jsonValues=res.jsonPath().get("id").toString();
		System.out.println("jsonValues are" + jsonValues);*/
		//approach two - JSONObject class
		JSONObject jo = new JSONObject(res.asString()); //Converting response to json object type
		
		for(int i=0 ; i<jo.getJSONArray("Students").length();i++)
			{
			String idOfStudents=jo.getJSONArray("Students").getJSONObject(i).get("id").toString();
			if(idOfStudents.equals("d8f5"))
				
			{
			idFound=true;
			 break;
			}
			
			System.out.println("id of students is "+idOfStudents);
		}
		Assert.assertEquals(idFound,true);
		
		//https://www.james-willett.com/rest-assured-extract-json-response/ refer this url and do hands on for this kind of response
	}

}
