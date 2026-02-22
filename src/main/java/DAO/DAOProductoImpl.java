/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Modelo.Producto;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author danie
 */
public class DAOProductoImpl implements DAOProducto{

    @Override
    public List<Producto> productosObtenidos() {
        Connection con = null;
        List<Producto> productosVuelta = new ArrayList<Producto>();
        try{
            con = Pool.PoolConexiones.getConexion();
            PreparedStatement sentencia = con.prepareStatement("SELECT id, nombre, precio, stock FROM productos");
            ResultSet rs = sentencia.executeQuery();
            while(rs.next()){
               Producto productoAdd = new Producto(rs.getInt(1), rs.getString(2), rs.getDouble(3), rs.getInt(4));
               productosVuelta.add(productoAdd);
            }
            return productosVuelta;
        }catch(Exception e){
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public Producto productoObtenido(int idProducto) {
        Connection con = null;
        Producto productoVuelta = null;
        try {
            con = Pool.PoolConexiones.getConexion();
            PreparedStatement sentencia = con.prepareStatement("SELECT id, nombre, precio, stock FROM productos WHERE id = ?");
            sentencia.setInt(1, idProducto);
            ResultSet rs = sentencia.executeQuery();
            if (rs.next()){
                productoVuelta = new Producto(rs.getInt(1), rs.getString(2), rs.getDouble(3), rs.getInt(4));
            }
            return productoVuelta;
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public boolean modificarProducto(Producto produc) {
        Connection con = null;
        try {
            con = Pool.PoolConexiones.getConexion();
            PreparedStatement sentencia = con.prepareStatement("UPDATE productos SET nombre = ?, precio = ?, stock = ? WHERE id = ? ");
            sentencia.setString(1, produc.getNombre());
            sentencia.setDouble(2, produc.getPrecio());
            sentencia.setInt(3, produc.getStock());
            sentencia.setInt(4, produc.getId());
            
            return sentencia.executeUpdate()>0;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public boolean eliminarProducto(Producto produc) {
        Connection con = null;
        try {
            con = Pool.PoolConexiones.getConexion();
            PreparedStatement sentencia = con.prepareStatement("DELETE FROM productos WHERE id = ?");
            sentencia.setInt(1,produc.getId());
            
            return sentencia.executeUpdate()>0;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public boolean aniadirProducto(Producto produc) {
        Connection con = null;
        try {
            con = Pool.PoolConexiones.getConexion();
            PreparedStatement sentencia = con.prepareStatement("INSERT INTO productos (nombre, precio, stock) VALUES (?,?,?)");
            sentencia.setString(1, produc.getNombre());
            sentencia.setDouble(2, produc.getPrecio());
            sentencia.setInt(3, produc.getStock());
            return sentencia.executeUpdate()>0;
        } catch (Exception e) {
            return false;
        }
    }
    
}
