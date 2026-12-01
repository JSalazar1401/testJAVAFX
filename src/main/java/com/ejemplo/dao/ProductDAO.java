package com.ejemplo.dao;
//Data Access Object

//Representa la conexion a mi DB
import java.sql.Connection;
//Representa los errores de mi DB
import java.sql.SQLException;
//Prepara mis querys antes de pasarlas la DB
import  java.sql.PreparedStatement;
//La clase que administra los resultados de la DB
import java.sql.ResultSet;

import java.util.ArrayList;
import java.util.List;

import com.ejemplo.models.Product;
import com.ejemplo.DataBase.DBConnection;


public class ProductDAO {
    //CREATE
    public boolean insertProduct(Product prd){
        String query = "INSERT INTO productos " +
        "(nombre, precio, cantidad) " + 
        "VALUES (?, ?, ?)";
        try {
            Connection conn = DBConnection.connection();
            //Preparo mi query
            PreparedStatement ps = conn.prepareStatement(query);
            //Sustituimos los simbolos de ?
            ps.setString(1, prd.getNombre());
            ps.setDouble(2, prd.getPrecio());
            ps.setInt(3, prd.getCantidad());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Ocurrio un error al insertar un producto");
            return false;
        }
    }

    //READ
    public  List<Product> getAllProducts(){
        List<Product> products = new ArrayList<>();
        String query = "SELECT * FROM productos";

        try {
            Connection conn = DBConnection.connection();
            PreparedStatement ps = conn.prepareStatement(query);

            ResultSet rs = ps.executeQuery();
            //Tomar cada producto de la DB y almacenarlo en una lista
            while (rs.next()) {
                Product prd = new Product(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getDouble("precio"),
                    rs.getInt("cantidad")
                );
                products.add(prd);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return products;
    }

    public  boolean updateProduct(Product prd){
        String query = "UPDATE productos "+
        "SET nombre = ?, precio = ?, cantidad = ? "+
        "WHERE id = ?";

        try {
            Connection conn = DBConnection.connection();
            //Preparo mi query
            PreparedStatement ps = conn.prepareStatement(query);
            //Sustituimos los simbolos de ?
            ps.setString(1, prd.getNombre());
            ps.setDouble(2, prd.getPrecio());
            ps.setInt(3, prd.getCantidad());
            ps.setInt(4, prd.getId());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Ocurrio un error al actulizar un producto");
            return false;
        }
    }

    public boolean deleteProduct(int id){
        String query = "DELETE FROM productos WHERE id = ?";
        try {
            Connection conn = DBConnection.connection();
            //Preparo mi query
            PreparedStatement ps = conn.prepareStatement(query);
            //Sustituimos los simbolos de ?
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Ocurrio un error al eliminar un producto");
            return false;
        }
    }
    

    
}
