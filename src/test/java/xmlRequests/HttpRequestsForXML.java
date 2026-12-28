package xmlRequests;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;


import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;
import javax.xml.namespace.QName;

/*import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;*/

public class HttpRequestsForXML {
	
	
	@Test
	public void GetBookingIds_VerifyStatusCode() {
		
		// Given
	/*	given()
			//.baseUri("https://restful-booker.herokuapp.com")
		.baseUri("https://jsonplaceholder.typicode.com")
		.queryParam("format", "xml")
		//.contentType("application/xml")
			.accept(ContentType.XML)
		// When
		.when()
			//.get("/booking/9")
		.get("/posts")
		// Then
		.then()
		//.statusCode(200)
		//.header("Content-Type", equalTo("text/html; charset=utf-8"))
		//.body("booking.firstname", equalTo("John"))
		.log().all();*/
		
		  String xmlData = "<user><name>John Doe</name><job>leader</job></user>";

	        given()
	            .contentType(ContentType.XML).accept(ContentType.XML)//.cookie("token=fb326f833460400")
	            .body(xmlData)
	        .when()
	            .get("https://restful-booker.herokuapp.com/auth")
	        .then().log().all();
	           // .statusCode(201)
	           // .body("name", equalTo("John Doe"));
	

	}	
	
	
	@Test
	public void getToken() throws JAXBException, ParseException  {
		
		
	/*	String jsonLoad = "{\r\n"
				+ "    \"username\" : \"admin\",\r\n"
				+ "    \"password\" : \"password123\"\r\n"
				+ "}";
		
		given()
		//.contentType("application/xml")
		.accept("application/xml")
		.body(jsonLoad)
		.when()
		.post("https://restful-booker.herokuapp.com/auth")
		.then()
		.log().all();*/
		
		given()
		//.contentType("application/xml")
		//.accept("application/xml")
		
		
		.get("https://restful-booker.herokuapp.com/ping")
		.then()
		.log().all();
		
		
		
	}
	
			
		
		@Test
		public void PostBookingIds_VerifyStatusCode() /*throws JAXBException, ParseException */ {
			 try {		
		Booking data = new Booking();
		
		data.setFirstname("Jim");
		data.setLastname("Brown");
		data.setTotalprice(111);	
		data.setDepositpaid(true);
		
		
		Bookingdates dates = new Bookingdates();
		dates.setCheckin(new SimpleDateFormat("yy-MM-dd").parse("2018-01-01"));
		dates.setCheckout(new SimpleDateFormat("yyyy-MM-dd").parse("2019-01-01"));
		data.setBookingdates(dates);
		data.setAdditionalneeds("Breakfast");
		
		
	JAXBContext jaxbContext = JAXBContext.newInstance(Booking.class);
	Marshaller marshaller = jaxbContext.createMarshaller();
	marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);
	//marshaller.setProperty(Marshaller.JAXB_FRAGMENT, Boolean.TRUE); // Suppress XML declaration
	 StringWriter sw = new StringWriter(); 
	//sw.write("<?xml version='1.0'?>\n");
	marshaller.marshal(data, sw);
	String orderxml= sw.toString();
	
System.out.println(orderxml);
		

	/*	 JAXBContext jaxbContext = JAXBContext.newInstance(Booking.class);
         Marshaller jaxbMarshaller = jaxbContext.createMarshaller();

         // To format XML
         jaxbMarshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE); 

         //If we DO NOT have JAXB annotated class
         JAXBElement<Booking> jaxbElement = 
           new JAXBElement<Booking>( new QName("", "data"), 
           		Booking.class, 
                     data);
         StringWriter sw = new StringWriter();  
         jaxbMarshaller.marshal(jaxbElement, sw);
         String orderxml= sw.toString();
     	
         System.out.println(orderxml);*/
	

/*String body= "<booking>\n" +
        "    <firstname>Jim</firstname>\n" +
        "    <lastname>Brown</lastname>\n" +
        "    <totalprice>111</totalprice>\n" +
        "    <depositpaid>true</depositpaid>\n" +
        "    <bookingdates>\n" +
        "        <checkin>2018-01-01</checkin>\n" +
        "        <checkout>2019-01-01</checkout>\n" +
        "    </bookingdates>\n" +
        "    <additionalneeds>Breakfast</additionalneeds>\n" +
        "</booking>";*/

Response response = 
given().log().all()
.contentType("text/xml; charset=ISO-8859-1")
.accept("application/xml")
.body(orderxml)
.post("https://restful-booker.herokuapp.com/booking");

// Print the response
System.out.println(response.getStatusCode());
System.out.println(response.getBody().asString());
		
			 } catch (Exception e) {
				 e.printStackTrace();
			}
			 
			 
			 /*String checkIn = "2018-01-01";
				String checkOut = "2019-01-01";
				 SimpleDateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd");
				Date date1 = dateFormatter.parse(checkIn);
				Date date2 = dateFormatter.parse(checkOut);*/
			 /*	given()
				.contentType("text/xml")
				.accept("application/xml").body(orderxml)
				.when()
				.post("https://restful-booker.herokuapp.com/booking")
				.then()
				.log().all();*/

				/*CreatedBooking createdBooking = new CreatedBooking();
				createdBooking.setBooking(data);*/


	}
		
		@Test
		public void unmarshall() throws  JAXBException, ParseException  {
			
		Response res= given()
			.baseUri("https://restful-booker.herokuapp.com")

	
		.contentType("application/xml")
			.accept("application/xml")
	
		.when()
			.get("/booking/8");//.then().log().all();
		
		System.out.println("Response from site is :"+res.getBody().asString());
		System.out.println(res.contentType());
	
		JAXBContext jaxbContext = JAXBContext.newInstance(Booking.class);
		Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
		CreatedBooking createdBooking = new CreatedBooking();
		
		Booking pojo = (Booking)unmarshaller.unmarshal(new StringReader(res.getBody().asString()));
		
		System.out.println(pojo.getFirstname());
		System.out.println(new SimpleDateFormat("yyyy-MM-dd").format(pojo.getBookingdates().getCheckin()));
		System.out.println(pojo.getDepositpaid());	
		System.out.println(pojo.getTotalprice());
		
		/*Booking pojo = res.as(Booking.class);
		System.out.println(pojo);*/
		
		System.out.println("\nData Types:");
        System.out.println("Booking ID (bookingid): " + createdBooking.getBookingid() + " - " + getType(createdBooking.getBookingid()));
        System.out.println("First Name (firstname): " + pojo.getFirstname() + " - " + getType(pojo.getFirstname()));
        System.out.println("Last Name (lastname): " + pojo.getLastname() + " - " + getType(pojo.getLastname()));
        System.out.println("Total Price (totalprice): " + pojo.getTotalprice() + " - " + getType(pojo.getTotalprice()));
        System.out.println("Deposit Paid (depositpaid): " + pojo.getDepositpaid() + " - " + getType(pojo.getDepositpaid()));
        System.out.println("Check-in Date (checkin): " + pojo.getBookingdates().getCheckin() + " - " + getType(pojo.getBookingdates().getCheckin()));
        System.out.println("Check-out Date (checkout): " + pojo.getBookingdates().getCheckout() + " - " + getType(pojo.getBookingdates().getCheckout()));
        System.out.println("Additional Needs (additionalneeds): " + pojo.getAdditionalneeds() + " - " + getType(pojo.getAdditionalneeds()));
			

			
		
		}
		
		private static String getType(Object obj) {
	        if (obj == null) {
	            return "null";
	        }
	        return obj.getClass().getSimpleName();
	    }
		
		
	/*	private static void jaxbObjectToXML(Booking employeeObj) 
		  {
		      try {
		          JAXBContext jaxbContext = JAXBContext.newInstance(Booking.class);
		          Marshaller jaxbMarshaller = jaxbContext.createMarshaller();
		 
		          // To format XML
		          jaxbMarshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE); 
		 
		          //If we DO NOT have JAXB annotated class
		          JAXBElement<Booking> jaxbElement = 
		            new JAXBElement<Booking>( new QName("", "data"), 
		            		Booking.class, 
		                      employeeObj);
		             
		          jaxbMarshaller.marshal(jaxbElement, System.out);
		           
		          //If we had JAXB annotated class
		          //jaxbMarshaller.marshal(employeeObj, System.out);  
		           
		      } catch (JAXBException e) {
		          e.printStackTrace();
		      }*/
		
		@Test
		
		public void postUsingFile() throws IOException
		{
			
			
			String xmlPayload = new String(Files.readAllBytes(Paths.get("D:\\Rest assured workspace\\restAssured\\src\\main\\resources\\booking.xml")), "ISO-8859-1");

			
			System.out.println("String value" + xmlPayload);
			Response response = 
					given().log().all()
					.contentType("application/xml")
					.accept("application/xml")
					.body(xmlPayload)
					.post("https://restful-booker.herokuapp.com/booking");

					// Print the response
					System.out.println(response.getStatusCode());
					System.out.println(response.getBody().asString());
			
		}

}
