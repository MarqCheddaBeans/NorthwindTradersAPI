package com.pluralsight.NorthwindTradersAPI.daos;

import com.mysql.cj.jdbc.exceptions.MySQLQueryInterruptedException;
import com.mysql.cj.x.protobuf.MysqlxPrepare;
import com.pluralsight.NorthwindTradersAPI.models.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Component
public class JBDCProductDao implements IProductDao{

    @Autowired
    private DataSource ds;



    @Override
    public void addProduct(Product product) {

        try(
                Connection c = ds.getConnection();
                PreparedStatement q = c.prepareStatement("""
                        INSERT INTO products(ProductName, CategoryID, UnitPrice) VALUES(?,?,?)                        
                        """)
                ){
            q.setString(1, product.getProductName());
            q.setInt(2, product.getCategoryID());
            q.setDouble(3, product.getUnitPrice());

            q.executeUpdate();
        }catch(SQLException e){
            System.out.println("Error adding product" + e);
        }
    }

    @Override
    public List<Product> getAllProducts() {
        List<Product>products = new ArrayList<>();

        try(
                Connection c = ds.getConnection();
                PreparedStatement q = c.prepareStatement("""
                        SELECT ProductID, ProductName, CategoryID, UnitPrice
                        FROM products
                        """);
                ResultSet r = q.executeQuery()
                ){

            while(r.next()){
                Product product = new Product();

                product.setProductID(r.getInt("ProductID"));
                product.setProductName(r.getString("ProductName"));
                product.setCategoryID(r.getInt("CategoryID"));
                product.setUnitPrice(r.getDouble("UnitPrice"));

                products.add(product);
            }
        }catch(SQLException e){
            System.out.println("Cannot print all products " + e);
        }

        return products;
    }

    @Override
    public Product findByID(int id) {
        Product product = new Product();

        try(
                Connection c = ds.getConnection();
                PreparedStatement q = c.prepareStatement("""
                        SELECT ProductID, ProductName, CategoryID, UnitPrice
                        FROM products
                        WHERE ProductID = ?
                        """);

        ){
            q.setInt(1,id);

            ResultSet r = q.executeQuery();
            if(r.next()){

                product.setProductID(r.getInt("ProductID"));
                product.setProductName(r.getString("ProductName"));
                product.setCategoryID(r.getInt("CategoryID"));
                product.setUnitPrice(r.getDouble("UnitPrice"));
            }else{
                throw new ResponseStatusException(HttpStatus.NOT_FOUND);
            }
        }catch(SQLException e){
            System.out.println("Cannot print all products " + e);
        }

        return product;
    }

    @Override
    public void updateProductByID(int id, Product product) {

        try(Connection c = ds.getConnection();
        PreparedStatement q = c.prepareStatement("""
                UPDATE 
                    products
                SET 
                    productName = COALESCE(?, ProductName),
                    CategoryID = COALESCE(?, CategoryID),
                    UnitPrice = COALESCE(?, UnitPrice)
                WHERE
                    ProductID = ?
                """)){

            q.setString(1, product.getProductName());

            if(product.getCategoryID() == null || product.getCategoryID() == 0){
                q.setNull(2, Types.INTEGER);
            } else{
                q.setInt(2, product.getCategoryID());
            }

            if(product.getUnitPrice() == null){
                q.setNull(3, Types.DOUBLE);
            } else{
                q.setDouble(3,product.getUnitPrice());
            }

            q.setInt(4,id);

            q.executeUpdate();
        }catch(SQLException e){
            System.out.println("Error updating product" + e);
        }
    }

    @Override
    public void deleteByProdID(int id) {
        try(
                Connection c = ds.getConnection();
                PreparedStatement q = c.prepareStatement("""
                        DELETE FROM products
                        WHERE productID = ?
                        """)
        ){
            q.setInt(1,id);

            q.executeUpdate();
        }catch(SQLException e){
            System.out.println("Error deleting product" + e);
        }
    }

}

