package serializeAndDeSerialize;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import io.restassured.response.Response;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import TutorialTwo.pojo_Post_Request;

public class JsonSerializeAndDeserialize {
	
	
	
	@Test
	void serialize_PojoToJson() throws JsonProcessingException
	
	{
		//Created java object using Pojo Object
	
		pojo_Post_Request data = new pojo_Post_Request();
		data.setName("Husby");
		data.setGender("Male");
		String courseArr[] = {"Java","Pega"};
		data.setCourses(courseArr);
		
		
		//Converting java object ---> Json Object (Serialization)
		ObjectMapper objMapper = new ObjectMapper();
		String jsonString = objMapper.writerWithDefaultPrettyPrinter().writeValueAsString(data);// Returns data in type of format of string
		System.out.println(jsonString);
		
		given().contentType("application/json").body(jsonString)
		.when().post("http://localhost:3000/Students").then().statusCode(201).log().all();
		
	}
	
	
	@Test
	void deserialize_JsonToPojo() throws JsonMappingException, JsonProcessingException
	
	{
		
		Response res= given().contentType("application/json").accept("application/json").
				when().get("http://localhost:3000/Students/2");
		
		String jsonStringResponse = res.asString();
		
		ObjectMapper objMapper = new ObjectMapper();
		
		Student pojo=	objMapper.readValue(jsonStringResponse, Student.class);
		
	System.out.println(pojo.getName());
	System.out.println(pojo.getGender());
	System.out.println(pojo.getId());
	System.out.println(pojo.getCourses()[0]);
	System.out.println(pojo.getCourses()[1]);
		
	}

}
