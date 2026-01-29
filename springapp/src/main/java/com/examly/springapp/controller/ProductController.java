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
import java.util.*;
import com.examly.springapp.model.Category;
import com.examly.springapp.model.Product;
import com.examly.springapp.service.ProductService;

@RestController
@RequestMapping("/api")
public class ProductController 
{
     @Autowired
     ProductService serpro;
    @PostMapping("/products")
    public ResponseEntity<Product> creation(@RequestBody Product pro)
    {
        Product res=serpro.create(pro);
        if(res==null)
        {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
        else{
            return new ResponseEntity<>(res,HttpStatus.CREATED);
        }
        
    }
    @GetMapping("/products")
    public ResponseEntity<List<Product>> retrieve()
    {
        List<Product> res=serpro.retrieveAll();
        if(res==null)
        {
            // return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            return ResponseEntity.noContent().build();
        }
        else{
            return ResponseEntity.ok(res);
        }  
    }
     @GetMapping("/products/{productId}")
    public ResponseEntity<Product> getbyId(@PathVariable long productId)
    {
        Product res=serpro.getbyid(productId);
        if(res==null)
        {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        else
        {
            return new ResponseEntity<>(res,HttpStatus.OK);
        } 
    }
    @PutMapping("/products/{productId}")
    public ResponseEntity<Product> updation(@PathVariable long productId,@RequestBody Product cat)
    {
        Product res=serpro.updatebyid(productId,cat);
        if(res==null)
        {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        else
        {
            return new ResponseEntity<>(res,HttpStatus.OK);
        } 
        
    }
    @GetMapping("/products/name/{productName}")
    public ResponseEntity<List<Product>> getbyname(@PathVariable String productName)
    {
        List<Product> res=serpro.getbynames(productName);
        if(res==null)
        {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        else
        {
            return new ResponseEntity<>(res,HttpStatus.OK);
        } 

    }
    @GetMapping("/products/category/{categoryName}")
    public ResponseEntity<List<Product>> getzz(@PathVariable String categoryName)
    {
        List<Product> res=serpro.getbycategoryName(categoryName);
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
    

