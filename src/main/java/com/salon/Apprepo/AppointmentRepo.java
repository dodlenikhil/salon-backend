package com.salon.Apprepo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.salon.entiy.Appointment;

@Repository
public interface AppointmentRepo
        extends JpaRepository<Appointment, Long> {

    Appointment findByPhone(String phone);
}