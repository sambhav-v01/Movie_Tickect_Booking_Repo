package com.gfgStudent.movieshark.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.gfgStudent.movieshark.domain.TheaterSeats;

@Repository
public interface TheaterSeatsRepository extends JpaRepository<TheaterSeats, Long> {

}