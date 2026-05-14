package com.salon.Sevice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.salon.Apprepo.AppointmentRepo;
import com.salon.entiy.Appointment;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepo repo;

    public Appointment getAppointmentByPhone(
            String phone) {

        return repo.findByPhone(phone);
    }
}