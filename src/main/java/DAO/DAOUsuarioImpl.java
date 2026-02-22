package DAO;

import Modelo.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
public class DAOUsuarioImpl implements DAOUsuario{

    @Override
    public List<Usuario> usuariosObtenidos() {
        Connection con = null;
        List<Usuario> usuariosVuelta = new ArrayList<Usuario>();
        try{
            con = Pool.PoolConexiones.getConexion();
            PreparedStatement sentencia = con.prepareStatement("SELECT id, nombre, email, password, rol FROM usuarios");
            ResultSet rs = sentencia.executeQuery();
            while(rs.next()){
                Usuario usuarioAdd = new Usuario(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5));
                usuariosVuelta.add(usuarioAdd);
            }
            return usuariosVuelta;
        }catch(Exception e){
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public Usuario usuarioObtenido(int idUsuario) {
        Connection con = null;
        Usuario usuarioVuelta = null;
        try{
            con = Pool.PoolConexiones.getConexion();
            PreparedStatement sentencia = con.prepareStatement("SELECT id, nombre, email, password, rol FROM usuarios WHERE id = ?");
            sentencia.setInt(1, idUsuario);
            ResultSet rs = sentencia.executeQuery();
            if (rs.next()) {
                usuarioVuelta = new Usuario(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5));
            }
            return usuarioVuelta;
        }catch(Exception e){
            return null;
        }
    }

    @Override
    public boolean modificarUsuario(Usuario u) {
        Connection con = null;
        try{
            con = Pool.PoolConexiones.getConexion();
            PreparedStatement sentencia = con.prepareStatement("UPDATE usuarios SET nombre = ?, email = ?, password = ?, rol = ? WHERE id = ?");
            sentencia.setString(1, u.getNombre());
            sentencia.setString(2, u.getEmail());
            sentencia.setString(3, u.getPasword());
            sentencia.setString(4, u.getRol());
            sentencia.setInt(5, u.getId());
            return sentencia.executeUpdate()>0;
        }catch(Exception e){
            return false;
        }
    }

    @Override
    public boolean eliminarUsuario(Usuario user) {
        Connection con = null;
        try{
            con  = Pool.PoolConexiones.getConexion();
            PreparedStatement sentencia = con.prepareStatement("DELETE FROM usuarios WHERE id = ?");
            sentencia.setInt(1, user.getId());
            return sentencia.executeUpdate()>0;
        }catch(Exception e){
            return false;
        }
    }

    @Override
    public boolean aniadirUsuario(Usuario u) {
        Connection con = null;
        try{
            con  = Pool.PoolConexiones.getConexion();
            PreparedStatement sentencia = con.prepareStatement("INSERT INTO usuarios (nombre, email, password, rol) VALUES(?,?,?,?)");
            sentencia.setString(1, u.getNombre());
            sentencia.setString(2, u.getEmail());
            sentencia.setString(3, u.getPasword());
            sentencia.setString(4, u.getRol());
            return sentencia.executeUpdate() > 0;
        }catch(Exception e){
            return false;
        }
    }
    
}
