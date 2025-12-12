package com.pluralsight.NorthwindTradersAPI.controllers;

import com.pluralsight.NorthwindTradersAPI.daos.ICategoryDao;
import com.pluralsight.NorthwindTradersAPI.models.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CategoryController {

    @Autowired
    private ICategoryDao catDao;

    @GetMapping("/categories")
    public List<Category> allCategories(){return catDao.getAllCategories();}

    @GetMapping("/categories/{id}")
    public Category getCategoryByID(@PathVariable int id){
        return catDao.getCategoryByID(id);
    }

    @PostMapping("/categories")
    @ResponseStatus(value = HttpStatus.CREATED)
    public void addCategory(@RequestBody Category category){
        catDao.addCategory(category);
    }

    @DeleteMapping("/categories/{id}")
    public void deleteCategory(@PathVariable int id){
        catDao.deleteByID(id);
    }

    @PutMapping("/categories/{id}")
    public void updateCategory(@PathVariable int id, @RequestBody Category category){
        catDao.updateCategory(id, category);
    }



}
