package com.amitpathak.bookmyshowmay26.controllers;

import com.amitpathak.bookmyshowmay26.dtos.BookingRequestDto;
import com.amitpathak.bookmyshowmay26.dtos.BookingResponseDto;
import com.amitpathak.bookmyshowmay26.models.Booking;
import com.amitpathak.bookmyshowmay26.models.BookingStatus;
import com.amitpathak.bookmyshowmay26.services.BookingService;
import org.springframework.stereotype.Controller;

@Controller
public class BookingController {
    private BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;

    }

    public BookingResponseDto bookMovie(BookingRequestDto bookingRequestDto) {
        BookingResponseDto bookingResponseDto = new BookingResponseDto();

        try{
            Booking booking = bookingService.bookMovie( bookingRequestDto.getShowSeatIds(),
                                                        bookingRequestDto.getUserId(),
                                                        bookingRequestDto.getShowId()
            );
            bookingResponseDto.setStatus(BookingStatus.CONFIRMED);
            bookingResponseDto.setBookingId(booking.getId());
        } catch (Exception e) {
            bookingResponseDto.setStatus(BookingStatus.FAILED);
            bookingResponseDto.setFailureMessage(e.getMessage());

        }
        return bookingResponseDto;
    }

}
