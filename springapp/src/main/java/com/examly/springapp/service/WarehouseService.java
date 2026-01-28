package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import com.examly.springapp.model.Warehouse;
import com.examly.springapp.repository.WarehouseRepo;

@Service
public class WarehouseService 
{
    @Autowired
    private WarehouseRepo repowar;
    public Warehouse create(Warehouse war)
    {
       return repowar.save(war);
    }
     public List<Warehouse> retrieveAll()
    {
        return repowar.findAll();
    }
    public Warehouse getbyid(long id)
    {
        return repowar.findById(id).orElse(null);
    }
    
}
