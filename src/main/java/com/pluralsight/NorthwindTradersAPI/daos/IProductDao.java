package com.pluralsight.NorthwindTradersAPI.daos;

import com.pluralsight.NorthwindTradersAPI.models.Product;

import java.util.List;

public interface IProductDao {

    void addProduct(Product product);

    List<Product> getAllProducts();

    Product findByID(int id);

    void updateProductByID(int id, Product product);

    void deleteByProdID(int id);
}
