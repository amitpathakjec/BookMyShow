package com.amitpathak.bookmyshowmay26.services;

import com.amitpathak.bookmyshowmay26.models.Show;
import com.amitpathak.bookmyshowmay26.models.ShowSeat;
import com.amitpathak.bookmyshowmay26.models.ShowSeatType;
import com.amitpathak.bookmyshowmay26.repositories.ShowSeatTypeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PriceCalculatorImpl implements PriceCalculator {

    private final ShowSeatTypeRepository showSeatTypeRepository;

    public PriceCalculatorImpl(ShowSeatTypeRepository showSeatTypeRepository) {
        this.showSeatTypeRepository = showSeatTypeRepository;
    }

    @Override
    public double calculateAmount(List<ShowSeat> showSeats, Show show) {
        List<ShowSeatType> showSeatTypes = showSeatTypeRepository.findAllByShow(show);
        double amount = 0;

        for(ShowSeat showSeat : showSeats) {
            for(ShowSeatType showSeatType : showSeatTypes) {
                if(showSeat.getSeat().getSeatType().equals(showSeatType.getSeatType())) {
                    amount += showSeatType.getPrice();
                    break;
                }
            }
        }

        return amount;
    }

}
