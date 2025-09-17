package com.pojo;

import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.Data;

@Data
public class BookingResponse {

	private int bookingid;
    private Booking booking;

    @Data
    public static class Booking {
        private String firstname;
        private String lastname;
        private int totalprice;
        private boolean depositpaid;
        private BookingDates bookingdates;
        private String additionalneeds;
    }

    @Data
    public static class BookingDates {
        private String checkin;
        private String checkout;
    }
	
}

  
