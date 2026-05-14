package com.salon.ServiceController;


import com.salon.Servicerepo.Servicerepo;
import com.salon.serviceentiy.Serviceentiy;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/services")
@CrossOrigin("*")
public class ServiceController {

    @Autowired
    private Servicerepo repo;

    @PostMapping
    public Serviceentiy addService(
            @RequestBody Serviceentiy service) {

        return repo.save(service);
    }

    @GetMapping
    public List<Serviceentiy> getAllServices() {

        return repo.findAll();
    }

    @DeleteMapping("/{id}")
    public String deleteService(
            @PathVariable("id") Long id) {

        repo.deleteById(id);

        return "Service Deleted Successfully";
    }

    @PutMapping("/{id}")
    public Serviceentiy updateService(
            @PathVariable("id") Long id,
            @RequestBody Serviceentiy updatedService) {

    	Serviceentiy service =
                repo.findById(id).orElseThrow();

        service.setServiceName(
                updatedService.getServiceName());

        service.setPrice(
                updatedService.getPrice());

        service.setDescription(
                updatedService.getDescription());

        return repo.save(service);
    }
}