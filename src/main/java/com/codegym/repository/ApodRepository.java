package com.codegym.repository;

import com.codegym.model.Apod;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public interface ApodRepository extends JpaRepository<Apod, Long> {
    Apod findByDate(LocalDate date);
}
