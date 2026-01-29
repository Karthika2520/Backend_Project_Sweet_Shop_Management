package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.*;
import com.examly.springapp.model.Category;
import com.examly.springapp.service.CategoryService;

@RestController
@RequestMapping("/api")
public class CategoryController 
{
    @Autowired
    CategoryService sercat;
    @PostMapping("/categories")
    public ResponseEntity<Category> creation(@RequestBody Category c)
    {
        Category res=sercat.create(c);
        if(res==null)
        {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
        else{
            return new ResponseEntity<>(res,HttpStatus.CREATED);
        }

    }
    @GetMapping("/categories")
    public ResponseEntity<List<Category>> retrieve()
    {
        List<Category> res=sercat.retrieveAll();
        if(res==null||res.isEmpty())
        {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            // return ResponseEntity.noContent().build();
        }
        else{
            return ResponseEntity.ok(res);
        }  
    }
    @GetMapping("/categories/{categoryId}")
    public ResponseEntity<Category> getbyId(@PathVariable long categoryId)
    {
        Category res=sercat.getbyid(categoryId);
        if(res==null)
        {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        else
        {
            return new ResponseEntity<>(res,HttpStatus.OK);
        } 
    }
    @PutMapping("/categories/{categoryId}")
    public ResponseEntity<Category> updation(@PathVariable long categoryId,@RequestBody Category cat)
    {
        Category res=sercat.updatebyid(categoryId,cat);
        if(res==null)
        {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        else
        {
            return new ResponseEntity<>(res,HttpStatus.OK);
        } 
        
    }
    @GetMapping("/categories/page/{page}/{size}")
    public ResponseEntity<Page<Category>> pagination(@PathVariable int page,@PathVariable int size)
    {
        Page<Category> res=sercat.pagging(page,size);
        
        if(res==null)
        {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        else
        {
            return new ResponseEntity<>(res,HttpStatus.OK);
        } 

    }
    @DeleteMapping("/categories/{categoryId}")
    public ResponseEntity<Category> deletion(@PathVariable long categoryId)
    {
        Category res=sercat.delete(categoryId);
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

   
    

