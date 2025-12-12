package com.pluralsight.NorthwindTradersAPI.daos;

import com.pluralsight.NorthwindTradersAPI.models.Category;

import java.util.List;

public interface ICategoryDao {

    void addCategory(Category category);

    void deleteByID(int id);

    List<Category> getAllCategories();

    Category getCategoryByID(int id);

    void updateCategory(int id, Category category);

}
