package dao;

import java.sql.Connection;
import java.sql.*;
import java.util.List;

import database.DBConnection;
import model.Product;

public class ProductDAO {
	
	public void addProduct(Product product) {
		
		String query ="INSERT INTO Product (name,price,description)VALUES(?,?,?)";
		
		try {
			Connection connection=DBConnection.getConnection();
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}
	
	
	
	public List<Product>getAllProducts() throw SQLExeption{
		List<Product>product=new ArrayList();
		
		return products;
	}


