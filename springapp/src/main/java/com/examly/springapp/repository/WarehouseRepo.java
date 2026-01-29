package com.examly.springapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.*;
import com.examly.springapp.model.Warehouse;

@Repository
public interface WarehouseRepo extends JpaRepository<Warehouse,Long>
 {
    public List<Warehouse> findByLocationIgnoreCase(String location);

    
} 
