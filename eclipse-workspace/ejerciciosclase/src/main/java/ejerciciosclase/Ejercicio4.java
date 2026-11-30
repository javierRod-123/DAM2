package ejerciciosclase;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Ejercicio4 {

	public static void main(String[] args) {
		String url = "jdbc:mysql://localhost:3306/empresa?serverTimezone=UTC";
		String usuario = "empresa";
		String clave = "empresa";

		System.out.print("Introduce un número de departamento: ");
		Scanner teclado = new Scanner(System.in);
		int deptNo = teclado.nextInt();

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection conexion = DriverManager.getConnection(url, usuario, clave);

			String sqlDept = "SELECT dnombre FROM departamentos WHERE dept_no = ?";
			PreparedStatement psDept = conexion.prepareStatement(sqlDept);
			psDept.setInt(1, deptNo);

			ResultSet rsDept = psDept.executeQuery();

			if (!rsDept.next()) {
				System.out.println("El departamento " + deptNo + " no existe en la tabla DEPARTAMENTOS.");
			} else {
				String nombreDept = rsDept.getString("dnombre");
				System.out.println("Departamento: " + nombreDept + " (" + deptNo + ")");
			}

			String sqlEmp = "SELECT apellido, salario, oficio FROM empleados WHERE dept_no = ?";
			PreparedStatement psEmp = conexion.prepareStatement(sqlEmp);
			psEmp.setInt(1, deptNo);

			ResultSet rsEmp = psEmp.executeQuery();

			int numEmpleados = 0;
			double sumaSalarios = 0;

			System.out.println("--- Empleados ---");
			while (rsEmp.next()) {
				String apellido = rsEmp.getString("apellido");
				float salario = rsEmp.getFloat("salario");
				String oficio = rsEmp.getString("oficio");

				System.out.printf("Apellido: %-10s | Salario: %7.2f | Oficio: %-10s%n", apellido, salario, oficio);

				numEmpleados++;
				sumaSalarios += salario;
			}

			System.out.println("-------------------");
			if (numEmpleados > 0) {
				double salarioMedio = sumaSalarios / numEmpleados;
				System.out.println("Número de empleados: " + numEmpleados);
				System.out.printf("Salario medio: %.2f%n", salarioMedio);
			} else {
				System.out.println("Este departamento no tiene empleados actualmente.");
			}

			rsDept.close();
            psDept.close();
            conexion.close();
            teclado.close();
			rsEmp.close();
			psEmp.close();

		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
