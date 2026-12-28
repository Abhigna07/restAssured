package TutorialTwo;


import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.HashMap;

import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.annotations.Test;



import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class postRequests {
	
	/*Post requests can be done in below ways
	 * 1. Using HashMap
	 * 2.using org.json
	 * using pojo file
	 * using external json file
	 * */
	
	
	//post request using hashmap
	@Test
	void testPostUsingHasmap()
	{
		HashMap hmData= new HashMap();
		hmData.put("name","abhi");
		hmData.put("gender","Female");
		String courseArr[] = {"Java","Rest Assured"};
		hmData.put("courses", courseArr);
		
		given().contentType("application/json").body(hmData)
		.when().post("http://localhost:3000/Students").then().statusCode(201).
		body("name", equalTo("abhi"))
		.body("gender", equalTo("Female"))
		.body("courses[0]",equalTo("Java"))
		.body("courses[1]",equalTo("Rest Assured"))
		.header("Content-Type", "application/json").log().all();
		
	}
	
	@Test
	void testPostUsingOrgJson()
	
	{
		JSONObject data = new JSONObject();
		data.put("name","tarun");
		data.put("gender","male");
		String courseArr[] = {"PEGA","JAVA"};
		data.put("courses", courseArr);
		given().contentType("application/json").body(data.toString())	
		.when().post("http://localhost:3000/Students").then().statusCode(201)
		.body("name", equalTo("tarun"))
		.body("gender", equalTo("male"))
		.body("courses[0]",equalTo("PEGA"))
		.body("courses[1]",equalTo("JAVA"))
		.header("Content-Type", "application/json").log().all();
	}
	
	@Test
	void testPostUsingPojo()
	
	{
		
		pojo_Post_Request data = new pojo_Post_Request();
		data.setName("mamatha");
		data.setGender("Female");
		String courseArr[] = {"C","C++"};
		data.setCourses(courseArr);
		given().contentType("application/json").body(data)
		.when().post("http://localhost:3000/Students").then().statusCode(201).
		body("name", equalTo("mamatha"))
		.body("gender", equalTo("Female"))
		.body("courses[0]",equalTo("C"))
		.body("courses[1]",equalTo("C++"))
		.header("Content-Type", "application/json").log().all();
		
	}
	
	@Test
   void testPostUsingExternalJson()throws FileNotFoundException
	
	{
		
	File f = new File(".\\body.json");
	FileReader reader = new  FileReader(f);
	JSONTokener jt= new JSONTokener(reader);
	JSONObject data = new JSONObject(jt);
		
		
	   given().contentType("application/json").body(data.toString())
		.when().post("http://localhost:3000/Students").then().log().all(); /*.statusCode(201).
		body("name", equalTo("srinivas"))
		.body("gender", equalTo("male"))
		.body("courses[0]",equalTo("Java"))
		.body("courses[1]",equalTo("Appium"))
		.header("Content-Type", "application/json").log().all()*/;
		
	}

}
