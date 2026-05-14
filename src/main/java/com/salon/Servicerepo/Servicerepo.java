package com.salon.Servicerepo;


import org.springframework.data.jpa.repository.JpaRepository;

import com.salon.serviceentiy.Serviceentiy;

public interface Servicerepo
        extends JpaRepository<Serviceentiy, Long> {
}