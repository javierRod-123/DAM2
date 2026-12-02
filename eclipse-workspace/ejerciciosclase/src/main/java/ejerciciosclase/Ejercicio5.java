package ejerciciosclase;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Ejercicio5 {
	public static void main(String[] args) {
		String url = "jdbc:mysql://localhost/empresa?useUnicode=true&useJDBCCompliantTimezoneShift=true&useLegacyDatetimeCode=false&serverTimezone=UTC";
		String usuario = "empresa";
		String clave = "empresa";

		Connection conexion = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			conexion = DriverManager.getConnection(url, usuario, clave);

			conexion.setAutoCommit(false);

			String sql = "INSERT INTO departamentos (dept_no, dnombre, loc) VALUES (?, ?, ?)";
			PreparedStatement ps = conexion.prepareStatement(sql);

			try {
				ps.setInt(1, 50);
				ps.setString(2, "CALIDAD");
				ps.setString(3, "SEVILLA");
				ps.executeUpdate();
				System.out.println("Preparada inserción del departamento 50...");

				ps.setInt(1, 10);
				ps.setString(2, "LOGÍSTICA");
				ps.setString(3, "MÁLAGA");
				ps.executeUpdate();
				System.out.println("Preparada inserción del departamento 10...");

				conexion.commit();
				System.out.println("Transacción confirmada (COMMIT): todos los departamentos se han insertado.");

			} catch (SQLException ex) {
				System.out.println("Error durante la transacción. Se hace ROLLBACK: " + ex.getMessage());
				if (conexion != null) {
					conexion.rollback();
					System.out.println("Cambios revertidos: no se ha insertado ninguno.");
				}
			} finally {
				if (ps != null) {
					ps.close();
				}
				
				if (conexion != null) {
					conexion.setAutoCommit(true);
				}
			}

			conexion.close();

		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}
}
