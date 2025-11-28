package com.codegym.service;

import com.codegym.model.Apod;
import java.time.LocalDate;

public interface IApodService {
    Apod findByDate(LocalDate date);
    Apod save(Apod apod);

    Object getTodayApod();
}
