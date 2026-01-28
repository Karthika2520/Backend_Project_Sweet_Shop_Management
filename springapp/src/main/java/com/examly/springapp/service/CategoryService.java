package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.*;
import com.examly.springapp.model.Category;
import com.examly.springapp.repository.CategoryRepo;

@Service
public class CategoryService 
{
    @Autowired
    private CategoryRepo repocat;
    public Category create(Category c)
    {
       
            return repocat.save(c);
        
    }
    public List<Category> retrieveAll()
    {
        return repocat.findAll();
    }
    public Category getbyid(long id)
    {
        return repocat.findById(id).orElse(null);
    }
    public Category updatebyid(long id,Category cat)
    {
        Category res=repocat.findById(id).orElse(cat);
        
        res.setCategoryName(cat.getCategoryName());
        return repocat.save(res);

    }
    public Page<Category> pagging(int page,int size)
    {
        Pageable p=PageRequest.of(page, size);
        return repocat.findAll(p);
    }
    public Category delete(long categoryId)
    {
        Category cat=repocat.findById(categoryId).orElse(null);
        repocat.delete(cat);
        return cat;

        
    }
    
}
