package com.amitpathak.bookmyshowmay26.services;

import com.amitpathak.bookmyshowmay26.models.Show;
import com.amitpathak.bookmyshowmay26.models.ShowSeat;

import java.util.List;

public interface PriceCalculator {
    double calculateAmount(List<ShowSeat> showSeats, Show show);
}
