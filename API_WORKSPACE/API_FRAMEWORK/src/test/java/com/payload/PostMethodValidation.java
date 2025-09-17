package com.payload;

import org.testng.annotations.Test;

import com.pojo.BookingRequest;
import com.utils.RequestMethodsUtility;
import com.utils.LoggerUtility;
import com.utils.ObjectMapperUtils;
import com.utils.RandomDataGenerator;

import org.apache.logging.log4j.Logger;

import io.restassured.response.Response;

public class PostMethodValidation {

	private static final Logger log = LoggerUtility.getLogger(PostMethodValidation.class);
	private static int id;
	private static Response postResponse;
	
	@Test(groups = "createBooking")
	public void checkPayload() {
	BookingRequest bookingReq = BookingRequest.builder()
		    .firstname(RandomDataGenerator.getFirstname())
		    .lastname(RandomDataGenerator.getLastname())
		    .totalprice(RandomDataGenerator.getTotalprice())
		    .depositpaid(true)
		    .additionalneeds("Breakfeast")
		    .bookingdates(
		        BookingRequest.BookingDates.builder()
		            .checkin("2018-01-29")
		            .checkout("2019-01-31")
		            .build()
		    )
		    .build();
	
	log.info("payload is generated");
	
	String requestJson = ObjectMapperUtils.convertObjectToJson(bookingReq);
	log.info("pojo is converted to json");
	
	 postResponse = RequestMethodsUtility.postRequestMethod("/booking", requestJson);
System.out.println(postResponse);
    // Validate POST response
    
  id = postResponse.jsonPath().getInt("bookingid");
    System.out.println(id);
    
}
	
	public static int getBookinId() {
		return id;
	}
	
	public static String getPostResponse() {
		return postResponse.asPrettyString();
		
	}
}
