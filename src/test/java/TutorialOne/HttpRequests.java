package TutorialOne;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;

public class HttpRequests {
	int id;

	@Test(priority=1)
	void getUsers()
	{
		
		given()
		.when()
		.get("https://reqres.in/api/users?page=2")
		.then()
		//.statusCode(200)
		//.body("id",contains(2))
		.log().all();
		
		}
	
	@Test(priority=2)
	void createUser()
	{
		
		HashMap<String, String> hmData= new HashMap<String, String>();
		hmData.put("name", "Abhi");
		hmData.put("job", "Learner");
		
	id=	given()
		.contentType("application/json").body(hmData)
		.when()
		.post("https://reqres.in/api/users").jsonPath().getInt("id");
		//.then()
		//.statusCode(201)
		//.log().all();
		
	}
	
	@Test(priority=3, dependsOnMethods= {"createUser"})
	
	void updateUser()
	
	{
		HashMap<String, String> hmData= new HashMap<String, String>();
		hmData.put("name", "Abhi");
		hmData.put("job", "Trainer");
		
	given()
		.contentType("application/json").body(hmData)
		.when()
		.put("https://reqres.in/api/users/"+id)
		.then()
		.statusCode(200)
		.log().all();
		
		
	}
	
	@Test(priority=4, dependsOnMethods= {"createUser"})
	
	void deleteUser()
	
	{
		given()
		.when()
		.delete("https://reqres.in/api/users/"+id)
		.then()
		.statusCode(204).log().all();
	}
	
	
}

