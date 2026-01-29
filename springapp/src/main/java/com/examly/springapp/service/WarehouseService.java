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


    public Warehouse updating(long warehouseId,Warehouse war)
    {
        Warehouse w=repowar.findById(warehouseId).orElse(null);
        if(w==null)
        {
            return null;
        }
        w.setName(war.getName());
        w.setLocation(war.getLocation());
        return repowar.save(w);

    }

    public List<Warehouse> getbylocation(String location)
    {
        return repowar.findByLocationIgnoreCase(location);
        

    }
    
}

