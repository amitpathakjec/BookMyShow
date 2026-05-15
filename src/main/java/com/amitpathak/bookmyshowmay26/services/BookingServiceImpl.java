package com.amitpathak.bookmyshowmay26.services;
import com.amitpathak.bookmyshowmay26.models.*;
import com.amitpathak.bookmyshowmay26.repositories.BookingRepository;
import com.amitpathak.bookmyshowmay26.repositories.ShowRepository;
import com.amitpathak.bookmyshowmay26.repositories.ShowSeatRepository;
import com.amitpathak.bookmyshowmay26.repositories.UserRepository;
import org.springframework.stereotype.Service;

import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;


import java.time.Duration;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;


@Service
public class BookingServiceImpl implements BookingService{
    private final PriceCalculatorImpl priceCalculatorImpl;
    private final BookingRepository bookingRepository;
    ShowRepository showRepository;
    UserRepository userRepository;
    ShowSeatRepository showSeatRepository;


    public BookingServiceImpl(ShowRepository showRepository,
                              UserRepository userRepository,
                              ShowSeatRepository showSeatRepository, PriceCalculatorImpl priceCalculatorImpl, BookingRepository bookingRepository) {
        this.showRepository = showRepository;
        this.userRepository = userRepository;
        this.showSeatRepository = showSeatRepository;
        this.priceCalculatorImpl = priceCalculatorImpl;
        this.bookingRepository = bookingRepository;
    }
    @Override
    @Transactional(isolation = Isolation.SERIALIZABLE)
    public Booking bookMovie(List<Long> showSeatIds, Long userId, Long showId) {

//        Steps
//      1. Get the Show details by using showId
        Optional<Show> optionalShow =  showRepository.findById(showId);
        if(optionalShow.isEmpty()) {
            throw new RuntimeException("Show not found");
        }
        Show bookedShow = optionalShow.get();


//      2. Get the User details by using userId
        Optional<User> optionalUser = userRepository.findById(userId);
        if(optionalUser.isEmpty()) {
            throw new RuntimeException("User not found");
        }
        User bookedUser = optionalUser.get();

//        ------------Acquire lock here-------------------

//      3. Get the Show seats details by using showSeatIds
        List<ShowSeat> showSeats = showSeatRepository.findAllById(showSeatIds);
        List<ShowSeat> savedShowSeats = new ArrayList<>();

//      4. Check if Show seats are AVAILABLE
        for(ShowSeat showSeat : showSeats) {
            if(!(showSeat.getShowSeatStatus().equals(ShowSeatStatus.AVAILABLE))){
                //        5. If not -> Throw exception
                if(showSeat.getShowSeatStatus().equals(ShowSeatStatus.BLOCKED)
                && Duration.between(showSeat.getBookedAt().toInstant(),
                        new Date().toInstant()).toMinutes() > 15){
                    throw new RuntimeException("Blocked showSeat needs to be released!");
                }
                throw new RuntimeException("ShowSeat not available for booking!");
            }
        }

//      6. If yes -> we change the status to BLOCKED
        for(ShowSeat showSeat : showSeats) {
            showSeat.setShowSeatStatus(ShowSeatStatus.BLOCKED);
//            showSeat.setBookedAt(new Date());
            // 7. Save the details to DB

            showSeatRepository.save(showSeat);
//            savedShowSeats.add();
        }



//        ------------Release lock here-------------------
//      8. Create the booking object
        Booking booking = new Booking();
        booking.setUser(bookedUser);
        booking.setSeats(savedShowSeats);
        booking.setStatus(BookingStatus.PENDING);
        booking.setBookedAt(new Date());
        booking.setPayments(new ArrayList<>());
        booking.setAmount(priceCalculatorImpl.calculateAmount(showSeats, bookedShow));


//      9. Save and return the Booking object created
        return bookingRepository.save(booking);

    }
}
