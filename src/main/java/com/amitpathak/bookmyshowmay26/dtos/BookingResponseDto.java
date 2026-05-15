package com.amitpathak.bookmyshowmay26.dtos;

import com.amitpathak.bookmyshowmay26.models.Booking;
import com.amitpathak.bookmyshowmay26.models.BookingStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookingResponseDto {
    @Getter
    @Setter
    BookingStatus status;
    private Long bookingId;
    private double amount;
    private String failureMessage;



}
