package com.codegym.service;

import com.codegym.model.Apod;
import com.codegym.repository.ApodRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class ApodService implements IApodService {

    @Autowired
    private ApodRepository apodRepository;

    @Override
    public Apod findByDate(LocalDate date) {
        return apodRepository.findByDate(date);
    }

    @Override
    public Apod save(Apod apod) {
        return apodRepository.save(apod);
    }

    @Override
    public Object getTodayApod() {
        return null;
    }
}
