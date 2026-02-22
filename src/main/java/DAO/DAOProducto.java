/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Modelo.Producto;
import java.util.List;

/**
 *
 * @author danie
 */
public interface DAOProducto {
    public List<Producto> productosObtenidos();
    public Producto productoObtenido(int idProducto);
    public boolean modificarProducto(Producto produc);
    public boolean eliminarProducto(Producto produc);
    public boolean aniadirProducto(Producto produc);
}
