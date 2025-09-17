package com.payload;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.pojo.BookingResponse;
//import com.pojo.BookingResponse.Booking;
import com.pojo.GetResponse;
import com.utils.RequestMethodsUtility;
import com.utils.ObjectMapperUtils;

import io.restassured.response.Response;

public class GetMethodValidation {
	
	
    private static Response getResponse;
	
	@Test(dependsOnGroups = "createBooking")
	public void getRequest() {
		
	 getResponse = RequestMethodsUtility.getRequestMethod("/booking/"+PostMethodValidation.getBookinId());
		System.out.println(getResponse.asPrettyString());
	}
	
	
	@Test(dependsOnMethods = "getRequest")
	public void otherValidations() {
		
		BookingResponse bookresp = ObjectMapperUtils.convertJsonToObject(PostMethodValidation.getPostResponse(), BookingResponse.class);
		GetResponse getResp = ObjectMapperUtils.convertJsonToObject(getResponse.asPrettyString(),GetResponse.class);
		
		
		Assert.assertEquals(bookresp.getBooking().getFirstname(),getResp.getFirstname());
		
	}
	
	
}
