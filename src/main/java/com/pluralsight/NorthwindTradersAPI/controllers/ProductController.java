package com.pluralsight.NorthwindTradersAPI.controllers;

import com.pluralsight.NorthwindTradersAPI.daos.IProductDao;
import com.pluralsight.NorthwindTradersAPI.models.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {

    @Autowired
    private IProductDao prodDao;

    @GetMapping("/products")
    public List<Product> allProducts(){return prodDao.getAllProducts();}

    @GetMapping("/products/{id}")
    public Product getProductByID(@PathVariable int id){
        return prodDao.findByID(id);
    }

    @PostMapping("/products")
    @ResponseStatus(value = HttpStatus.CREATED)
    public void addProduct(@RequestBody Product product){
        prodDao.addProduct(product);
    }

    @DeleteMapping("/products/{id}")
    public void deleteProduct(@PathVariable int id){
        prodDao.deleteByProdID(id);
    }

    @PutMapping("/products/{id}")
    public void updateProduct(@PathVariable int id, @RequestBody Product product){
        prodDao.updateProductByID(id, product);
    }


}
