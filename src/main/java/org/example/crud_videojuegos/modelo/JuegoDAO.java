package org.example.crud_videojuegos.modelo;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class JuegoDAO {

    // 1. OBTENER TODOS LOS JUEGOS
    public List<Juego> obtenerTodos() {
        List<Juego> lista = new ArrayList<>();
        String sql = "SELECT * FROM videojuegos";

        try {
            Connection con = Conexion.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Juego juego = new Juego(
                        rs.getInt("id"),
                        rs.getString("titulo"),
                        rs.getString("genero"),
                        rs.getInt("anio")
                );
                lista.add(juego);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    // 2. GUARDAR UN JUEGO
    public boolean guardar(Juego juego) {
        String sql = "INSERT INTO videojuegos (titulo, genero, anio) VALUES (?, ?, ?)";
        try {
            Connection con = Conexion.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, juego.getTitulo());
            ps.setString(2, juego.getGenero());
            ps.setInt(3, juego.getAnioLanzamiento());

            return ps.executeUpdate() > 0; // Devuelve true si se insertó correctamente
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // 3. EDITAR UN JUEGO
    public boolean editar(Juego juego) {
        String sql = "UPDATE videojuegos SET titulo = ?, genero = ?, anio = ? WHERE id = ?";
        try {
            Connection con = Conexion.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, juego.getTitulo());
            ps.setString(2, juego.getGenero());
            ps.setInt(3, juego.getAnioLanzamiento());
            ps.setInt(4, juego.getId());

            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // 4. ELIMINAR UN JUEGO
    public boolean eliminar(int id) {
        String sql = "DELETE FROM videojuegos WHERE id = ?";
        try {
            Connection con = Conexion.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}