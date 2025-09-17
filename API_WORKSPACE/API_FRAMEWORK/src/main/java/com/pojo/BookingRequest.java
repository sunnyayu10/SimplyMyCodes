package com.pojo;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class BookingRequest {

	private String firstname;
    private String lastname;
    private int totalprice;
    private boolean depositpaid;
    private BookingDates bookingdates;
    private String additionalneeds;
    
    @Data
    @Builder
    public static class BookingDates {
        private String checkin;
        private String checkout;
    }
}
