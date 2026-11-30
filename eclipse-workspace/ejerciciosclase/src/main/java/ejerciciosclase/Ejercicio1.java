package ejerciciosclase;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Ejercicio1 {

	public static void main(String[] args) {

		String url = "jdbc:mysql://localhost:3306/empresa?serverTimezone=UTC";
		String usuario = "empresa";
		String clave = "empresa";

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			Connection conexion = DriverManager.getConnection(url, usuario, clave);

			Statement sentencia = conexion.createStatement();

			String sql = "SELECT apellido, oficio, salario FROM empleados WHERE dept_no = 10";

			ResultSet rs = sentencia.executeQuery(sql);

			while (rs.next()) {
				String apellido = rs.getString("apellido");
				String oficio = rs.getString("oficio");
				float salario = rs.getFloat("salario");

				System.out.printf("Apellido: %-10s | Oficio: %-10s | Salario: %.2f%n", apellido, oficio, salario);
			}

			rs.close();
			sentencia.close();
			conexion.close();

		} catch (ClassNotFoundException e) {
			System.out.println("Error: no se ha encontrado el driver JDBC.");
			e.printStackTrace();
		} catch (SQLException e) {
			System.out.println("Error de SQL o de conexión.");
			e.printStackTrace();
		}

	}
}
