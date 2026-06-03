import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
//import java.sql.Statement;
import java.sql.PreparedStatement;

public class PostgreSQL {
    public static void main(String[] args) {
        try (Connection conexion = DriverManager.getConnection(
            "jdbc:postgresql://localhost:5432/prueba", "postgres", "")) {
            Class.forName("org.postgresql.Driver");
            System.out.println("Java JDBC PostgreSQL");
            /*
            Cuando esta clase intenta establecer una conexión por primera vez, carga automáticamente
            los controladores JDBC 4.0 que se encuentran dentro de la ruta de clases.
            Si tu aplicación usa el controlador JDBC anterior a la versión 4.0. se debe cargar manualmente.
            */
            System.out.println("Conectando a la base de datos de PostgreSQL");
            //Statement statement = conexion.createStatement();
            System.out.println("Consultado los registros...");
            String query = "SELECT * FROM alumno WHERE numero_cuenta ilike ?"; 

            //ResultSet rs = statement.executeQuery(query);
            PreparedStatement pstmt = conexion.prepareStatement(query);
            //pstmt.setString(1, "%" + "Daniel" + "%");
            pstmt.setString(1,  "32" + "%");
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                System.out.println(rs.getString("numero_cuenta")+" "+
                                    rs.getString("nombre")+" "+
                                    rs.getString("paterno")+" "+
                                    rs.getString("materno"));
            }
        } catch (ClassNotFoundException e) {
            System.out.println("PostgreSQL JDBC driver no encontrado. "+e.getMessage());
        } catch (SQLException e) {
            System.out.println("La conexion fallo. "+e.getMessage());
        }
    }
}