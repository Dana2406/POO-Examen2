import java.sql.*;

public class AlumnoCRUD {
    private static final String URL = "jdbc:postgresql://localhost:5432/prueba";
    private static final String USER = "postgres";
    private static final String PASSWORD = "";

    // Conexión a la base de datos
    private Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // CREATE
    public boolean agregarAlumno(String noCuenta, String nombre, String paterno, String materno) {
        String sql = "INSERT INTO alumno(numero_cuenta, nombre, paterno, materno) VALUES (?, ?, ?, ?)";
        try (Connection conn = conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, noCuenta);
            stmt.setString(2, nombre);
            stmt.setString(3, paterno);
            stmt.setString(4, materno);

            int filasAfectadas = stmt.executeUpdate();
            if (filasAfectadas > 0) {
                System.out.println("Alumno agregado correctamente.");
                return true;
            }
        } catch (SQLException e) {
            System.err.println("Error al agregar alumno: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    // READ
    public void listarAlumnos() {
        String sql = "SELECT * FROM alumno";
        try (Connection conn = conectar(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                System.out.println("Numero de cuenta: " + rs.getString("numero_cuenta") +
                                   ", Nombre: " + rs.getString("nombre") +
                                   ", Paterno: " + rs.getString("paterno") +
                                   ", Materno: " + rs.getString("materno") );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // UPDATE
    public boolean actualizarAlumno(String nuevoNombre, String nuevoPaterno, String nuevoMaterno, String noCuenta) {
        String sql = "UPDATE alumno SET nombre = ?, paterno = ?, materno = ? WHERE numero_cuenta = ?";
        try (Connection conn = conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nuevoNombre);
            stmt.setString(2, nuevoPaterno);
            stmt.setString(3, nuevoMaterno);
            stmt.setString(4, noCuenta);

            int filas = stmt.executeUpdate();
            if (filas > 0) {
                System.out.println("Alumno actualizado.");
                return true;
            } else {
                System.out.println("No se encontró el alumno con el número de cuenta proporcionado.");
                return false;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // DELETE
    public boolean eliminarAlumno(String noCuenta) {
        String sql = "DELETE FROM alumno WHERE numero_cuenta = ?";
        try (Connection conn = conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, noCuenta);

            int filas = stmt.executeUpdate();
            if (filas > 0) {
                System.out.println("Alumno eliminado.");
                return true;
            } else {
                System.out.println("No se encontró el alumno con el número de cuenta proporcionado.");
                return false;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Método de prueba principal
    public static void main(String[] args) {
        AlumnoCRUD crud = new AlumnoCRUD();
        // Probando el CRUD
        System.out.println("Antes de los cambios");
        crud.listarAlumnos();
        boolean agregarAlumno = crud.agregarAlumno("322322419", "JOSE ABRAHAM", "MAGDALENO", "AYALA");
        boolean actualizarAlumno = crud.actualizarAlumno("NELLY LIZETH", "LEIJA", "VARGAS", "322311251");
        boolean eliminarAlumno = crud.eliminarAlumno("322197538");  // EDUARDO NICOLAS
        System.out.println("Después de los cambios");
        crud.listarAlumnos();
    }
}