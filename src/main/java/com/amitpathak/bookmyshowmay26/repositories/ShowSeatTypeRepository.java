package com.amitpathak.bookmyshowmay26.repositories;

import com.amitpathak.bookmyshowmay26.models.Show;
import com.amitpathak.bookmyshowmay26.models.ShowSeatType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.ArrayList;
import java.util.List;

public interface ShowSeatTypeRepository extends JpaRepository<ShowSeatType, Long>
{
    List<ShowSeatType> findAllByShow(Show show);

//    save(){
//
//    }
//    }
}
