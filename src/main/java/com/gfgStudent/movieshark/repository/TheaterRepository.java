package com.gfgStudent.movieshark.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.gfgStudent.movieshark.domain.Theater;


@Repository
public interface TheaterRepository extends JpaRepository<Theater, Long> {

}