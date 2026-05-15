package com.amitpathak.bookmyshowmay26.repositories;

import com.amitpathak.bookmyshowmay26.models.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long>
{
    @Override
    Booking save(Booking entity);
}
