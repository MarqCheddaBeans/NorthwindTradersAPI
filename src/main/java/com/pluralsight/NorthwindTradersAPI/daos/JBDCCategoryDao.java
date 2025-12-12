package com.pluralsight.NorthwindTradersAPI.daos;

import com.pluralsight.NorthwindTradersAPI.models.Category;
import com.pluralsight.NorthwindTradersAPI.models.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Component
public class JBDCCategoryDao implements ICategoryDao{

    @Autowired
    private DataSource ds;

    public void addCategory(Category category){

        try(Connection c = ds.getConnection();
            PreparedStatement q = c.prepareStatement("""
                    INSERT INTO categories (categoryName) VALUES(?)
                    """)
        ){
            q.setString(1, category.getCategoryName());

            q.executeUpdate();
        }catch(SQLException e){
            System.out.println("Error adding category");
        }
    }

    public void deleteByID(int id){

        try(Connection c = ds.getConnection();
        PreparedStatement q = c.prepareStatement("""
                DELETE FROM Categories WHERE categoryID = ?
                """)){
            q.setInt(1, id);

            q.executeUpdate();
        }catch(SQLException e){
            System.out.println("Error deleting category");
        }
    }

    public List<Category> getAllCategories(){

        List<Category> categories = new ArrayList<>();

        try(Connection c = ds.getConnection();
            PreparedStatement q = c.prepareStatement("""
                    SELECT CategoryID, CategoryName
                    FROM Categories
                    ORDER BY CategoryID
                    """);
        ResultSet r = q.executeQuery()){

            while(r.next()){
                Category cat = new Category();

                cat.setCategoryID(r.getInt("CategoryID"));
                cat.setCategoryName(r.getString("CategoryName"));

                categories.add(cat);
            }
        }catch(SQLException e){
            System.out.println("Error getting all categories");
        }
        return categories;
    }

    public Category getCategoryByID(int id){
        Category category = new Category();

        try(Connection c = ds.getConnection();
        PreparedStatement q = c.prepareStatement("""
                SELECT
                    CategoryID, CategoryName
                FROM 
                    categories
                WHERE
                    categoryID = ?
                """)){
            q.setInt(1, id);

            ResultSet r = q.executeQuery();

            if(r.next()){
                category.setCategoryID(r.getInt("CategoryID"));
                category.setCategoryName(r.getString("CategoryName"));
            }else{
                throw new ResponseStatusException(HttpStatus.NOT_FOUND);
            }
        }catch(SQLException e){
            System.out.println("Error getting Category with ID " + id + e);
        }
        return category;
    }

    public void updateCategory(int id, Category category){

        try(Connection c = ds.getConnection();
        PreparedStatement q = c.prepareStatement("""
                UPDATE
                    categories
                SET
                    CategoryName = COALESCE(?, CategoryName)
                WHERE
                    CategoryID = ?
                """)){

            q.setString(1, category.getCategoryName());
            q.setInt(2,id);

            q.executeUpdate();

        }catch(SQLException e){
            System.out.println("Error updating categories" + e);
        }
    }
}
