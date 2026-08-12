package com.example.Order;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrdeRepo extends JpaRepository<Orders,Long> {

    
    
}
