package ejerciciosclase;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Ejercicio2 {

	public static void main(String[] args) {
		
		String url = "jdbc:mysql://localhost:3306/empresa?serverTimezone=UTC";
		String usuario = "empresa";
		String clave = "empresa";

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			Connection conexion = DriverManager.getConnection(url, usuario, clave);

			Statement sentencia = conexion.createStatement();

			String sql = "SELECT apellido, salario FROM empleados WHERE salario = (SELECT MAX(salario) FROM empleados)";

			ResultSet rs = sentencia.executeQuery(sql);

			while (rs.next()) {
				String apellido = rs.getString("apellido");
				float salario = rs.getFloat("salario");

				System.out.printf("Apellido: %-10s | Salario: %.2f%n", apellido, salario);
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
