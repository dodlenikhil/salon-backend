package com.salon.AppController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import com.salon.Apprepo.AppointmentRepo;
import com.salon.Sevice.AppointmentService;
import com.salon.entiy.Appointment;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
@CrossOrigin("*")

public class AppointmentController {

    @Autowired
    private AppointmentRepo repo;

    @Autowired
    private AppointmentService service;

    // CREATE APPOINTMENT

    @PostMapping
    public Appointment createAppointment(
            @Valid @RequestBody Appointment appointment) {

        return repo.save(appointment);
    }

    // GET ALL APPOINTMENTS

    @GetMapping
    public List<Appointment> getAllAppointments() {

        return repo.findAll();
    }

    // GET APPOINTMENT BY PHONE

    @GetMapping("/phone/{phone}")
    public Appointment getAppointmentByPhone(
            @PathVariable("phone") String phone) {

        return service.getAppointmentByPhone(phone);
    }

    // UPDATE APPOINTMENT

    @PutMapping("/{id}")
    public Appointment updateAppointment(
            @PathVariable("id") Long id,
            @Valid @RequestBody Appointment updatedAppointment) {

        Appointment appointment =
                repo.findById(id).orElseThrow();

        appointment.setCustomerName(
                updatedAppointment.getCustomerName());

        appointment.setPhone(
                updatedAppointment.getPhone());

        appointment.setServiceName(
                updatedAppointment.getServiceName());

        appointment.setBookingDate(
                updatedAppointment.getBookingDate());

        appointment.setBookingTime(
                updatedAppointment.getBookingTime());

        return repo.save(appointment);
    }

    // DELETE APPOINTMENT

    @DeleteMapping("/{id}")
    public String deleteAppointment(
            @PathVariable("id") Long id) {

        repo.deleteById(id);

        return "Appointment Deleted Successfully";
    }
}