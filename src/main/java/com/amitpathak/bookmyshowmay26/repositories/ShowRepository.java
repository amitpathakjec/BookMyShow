package com.amitpathak.bookmyshowmay26.repositories;

import com.amitpathak.bookmyshowmay26.models.Show;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ShowRepository extends JpaRepository<Show, Long>
{
    @Override
    Optional<Show> findById(Long id);
}
