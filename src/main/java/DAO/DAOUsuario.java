/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Modelo.Usuario;
import java.util.List;

/**
 *
 * @author danie
 */
public interface DAOUsuario {
    public List<Usuario> usuariosObtenidos();
    public Usuario usuarioObtenido(int idUsuario);
    public boolean modificarUsuario(Usuario user);
    public boolean eliminarUsuario(Usuario user);
    public boolean aniadirUsuario(Usuario user);
    
}
