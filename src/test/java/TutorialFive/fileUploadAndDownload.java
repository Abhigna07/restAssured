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

import java.io.File;
import java.util.List;

import org.json.JSONObject;


public class fileUploadAndDownload {
	
	@Test
	void singleFileUpload()
	{
		
		File myFile=new File("D:\\Wallpapers\\35-358500_flower-hd-wallpaper-for-laptop.jpg");
		given()
		.multiPart("file",myFile)
		.contentType("multipart/form-data")
		.when().post("http://localhost:8080/uploadFile")
		.then()
		.statusCode(200)
		.body("fileName", equalTo("35-358500_flower-hd-wallpaper-for-laptop.jpg"))
		.log().all();
		
		
		
	}
	
	@Test
	void multipleFilesUpload()
	{
		
		File myFile1=new File("D:\\Wallpapers\\35-358500_flower-hd-wallpaper-for-laptop.jpg");
		File myFile2=new File("D:\\Wallpapers\\205615.jpg");
		
		given()
		.multiPart("files",myFile1)
		.multiPart("files",myFile2)
		.contentType("multipart/form-data")
		.when().post("http://localhost:8080/uploadFile")
		.then()
		.statusCode(200)
		.body("[0].fileName", equalTo("35-358500_flower-hd-wallpaper-for-laptop.jpg"))
		.body("[1].fileName", equalTo("205615.jpg"))
		.log().all();
		
		//Other way for some api's

		File myFile3=new File("D:\\Wallpapers\\35-358500_flower-hd-wallpaper-for-laptop.jpg");
		File myFile4=new File("D:\\Wallpapers\\205615.jpg");
		
		File fileArr[]= {myFile3,myFile4};
		given()
		.multiPart("files",fileArr);
		
		
		
	}

   @Test
	void FileDownload()
	
	{
		given()
	   .when().get("http://localhost:8080/downloadFile/205615.jpg")//url from response to check download
	 .then().statusCode(200);
		
	}
	
}
