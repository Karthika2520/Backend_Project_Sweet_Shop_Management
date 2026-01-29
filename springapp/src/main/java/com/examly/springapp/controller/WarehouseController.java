package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import com.examly.springapp.model.Warehouse;
import com.examly.springapp.service.WarehouseService;

@RestController
@RequestMapping("/api")
public class WarehouseController 
{
    @Autowired
    WarehouseService serwar;
    @PostMapping("/warehouses")
    public ResponseEntity<Warehouse> creation(@RequestBody Warehouse c)
    {
        Warehouse res=serwar.create(c);
        if(res==null)
        {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
        else{
            return new ResponseEntity<>(res,HttpStatus.CREATED);
        }

    }
     @GetMapping("/warehouses")
    public ResponseEntity<List<Warehouse>> retrieve()
    {
        List<Warehouse> res=serwar.retrieveAll();
        if(res==null)
        {
            // return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            return ResponseEntity.noContent().build();
        }
        else{
            return ResponseEntity.ok(res);
        }  
    }
     @GetMapping("/warehouses/{warhouseId}")
    public ResponseEntity<Warehouse> getbyId(@PathVariable long warhouseId)
    {
        Warehouse res=serwar.getbyid(warhouseId);
        if(res==null)
        {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        else
        {
            return new ResponseEntity<>(res,HttpStatus.OK);
        } 
    }

    @PutMapping("/warehouses/{warehouseId}")
    public ResponseEntity<Warehouse> updatebyid(@PathVariable long warehouseId,@RequestBody Warehouse war)
    {
        Warehouse res=serwar.updating(warehouseId,war);
        if(res==null)
        {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        else
        {
            return new ResponseEntity<>(res,HttpStatus.OK);
        } 


    }
    @GetMapping("/warehouses/location/{location}")
    public ResponseEntity<List<Warehouse>> getby(@PathVariable String location)
    {
       List<Warehouse> res=serwar.getbylocation(location);
        if(res==null)
        {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        else
        {
            return new ResponseEntity<>(res,HttpStatus.OK);
        } 

    }
    

    
}
