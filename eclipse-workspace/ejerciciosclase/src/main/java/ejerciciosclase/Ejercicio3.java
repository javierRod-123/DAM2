package ejerciciosclase;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Ejercicio3 {

	public static void main(String[] args) {
		String url = "jdbc:mysql://localhost:3306/empresa?serverTimezone=UTC";
		String usuario = "empresa";
		String clave = "empresa";

		// Datos del nuevo empleado
		int empNo = 8000;
		String apellido = "LÓPEZ";
		String oficio = "EMPLEADO";
		int dir = 7839;
		float salario = 1800.0f;
		float comision = 0.0f;
		int deptNo = 10;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection conexion = DriverManager.getConnection(url, usuario, clave);
			Statement sentencia = conexion.createStatement();

			boolean sePuedeInsertar = true;

			if (salario <= 0) {
				System.out.println("No se inserta por que el salario debe ser mayor que 0");
				sePuedeInsertar = false;
			}

			String sqlDept = "SELECT dept_no FROM departamentos WHERE dept_no = " + deptNo;
			ResultSet rsDept = sentencia.executeQuery(sqlDept);

			if (!rsDept.next()) {
				System.out.println("No se inserta por que el departamento no existe (" + deptNo + ").");
				sePuedeInsertar = false;
			}
			rsDept.close();

			String sqlEmp = "SELECT emp_no FROM empleados WHERE emp_no = " + empNo;
			ResultSet rsEmp = sentencia.executeQuery(sqlEmp);

			if (rsEmp.next()) {
				System.out.println("No se inserta por que el número de empleado duplicado (" + empNo + ").");
				sePuedeInsertar = false;
			}
			rsEmp.close();

			String sqlDir = "SELECT emp_no FROM empleados WHERE emp_no = " + dir;
			ResultSet rsDir = sentencia.executeQuery(sqlDir);

			if (!rsDir.next()) {
				System.out.println("No se inserta: director inexistente (" + dir + ").");
				sePuedeInsertar = false;
			}
			rsDir.close();

			if (sePuedeInsertar) {
				String sqlInsert = String.format(java.util.Locale.US,
						"INSERT INTO empleados VALUES (%d, '%s','%s', %d, CURDATE(), %.2f, %.2f, %d)", empNo, apellido,
						oficio, dir, salario, comision, deptNo);

				int filas = sentencia.executeUpdate(sqlInsert);

				if (filas > 0) {
					System.out.println("Empleado insertado correctamente");
				}
			}

			sentencia.close();
			conexion.close();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}
}
