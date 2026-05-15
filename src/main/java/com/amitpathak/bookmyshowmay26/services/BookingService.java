package com.amitpathak.bookmyshowmay26.services;

import com.amitpathak.bookmyshowmay26.dtos.BookingResponseDto;
import com.amitpathak.bookmyshowmay26.models.Booking;

import java.util.List;

public interface BookingService {
    Booking bookMovie(List<Long> showSeatIds, Long userId, Long showId);

}
