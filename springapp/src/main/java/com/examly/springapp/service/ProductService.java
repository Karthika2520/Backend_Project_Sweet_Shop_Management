package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;
import com.examly.springapp.model.Product;
import com.examly.springapp.model.Category;
import com.examly.springapp.repository.CategoryRepo;
import com.examly.springapp.repository.ProductRepo;

@Service
public class ProductService 
{
    @Autowired
    ProductRepo repopro;
    @Autowired
    CategoryRepo repocat;
   public Product create(Product p)
   {
    return repopro.save(p);
   }
   public List<Product> retrieveAll()
   {
    return repopro.findAll();

   }
   public Product getbyid(long id)
   {
    return repopro.findById(id).orElse(null);
   }
   public Product updatebyid(long id,Product pro,long catid)
   {
    Product p=repopro.findById(id).orElse(null);
   p.setProductName(pro.getProductName());
    p.setDescription(pro.getDescription());
    Category cat=repocat.findById(catid).orElse(null);
    p.setCategory(cat);
    return repopro.save(p);
    

   }
   public List<Product> getbynames(String productName)
   {
     return repopro.findByProductName(productName);
   }
    
}
