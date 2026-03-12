package mx.edu.utch.snake_game;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ConexionBD {

    private static final String URL = "jdbc:sqlite:data/ranking.db";

    public static void guardarPuntaje(String nombre, int puntaje) {
        try (Connection conn = DriverManager.getConnection(URL)) {
            String sql = "CREATE TABLE IF NOT EXISTS ranking (nombre TEXT, puntaje INTEGER)";
            conn.createStatement().execute(sql);

            sql = "INSERT INTO ranking (nombre, puntaje) VALUES (?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, nombre);
            stmt.setInt(2, puntaje);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static List<String> obtenerTop10() {
        List<String> ranking = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(URL)) {
            String sql = "SELECT nombre, puntaje FROM ranking ORDER BY puntaje DESC LIMIT 10";
            ResultSet rs = conn.createStatement().executeQuery(sql);
            System.out.println("Cargando ranking...");
            while (rs.next()) {
                String entrada = rs.getString("nombre") + " - " + rs.getInt("puntaje");
                System.out.println("Entrada: " + entrada);
                ranking.add(entrada);
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener el ranking: " + e.getMessage());
        }
        return ranking;
    }
    public static void inicializarBD() {
        try {

            File carpeta = new File("data");
            if (!carpeta.exists()) {
                carpeta.mkdirs();
                System.out.println("Carpeta 'data' creada automáticamente.");
            }


            Connection conn = DriverManager.getConnection(URL);
            String sql = "CREATE TABLE IF NOT EXISTS ranking (nombre TEXT, puntaje INTEGER)";
            conn.createStatement().execute(sql);
            conn.close();

            System.out.println("Tabla 'ranking' verificada o creada.");
        } catch (SQLException e) {
            System.out.println("Error al inicializar la base de datos: " + e.getMessage());
        }
    }
}