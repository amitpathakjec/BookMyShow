package com.amitpathak.bookmyshowmay26.repositories;

import com.amitpathak.bookmyshowmay26.models.ShowSeat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ShowSeatRepository extends JpaRepository<ShowSeat, Long>
{
    @Override
    List<ShowSeat> findAllById(Iterable<Long> longs);


    @Override
    ShowSeat save(ShowSeat entity);
}
