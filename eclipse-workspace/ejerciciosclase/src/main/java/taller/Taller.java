package taller;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Taller {

	public static void main(String[] args) {

		String url = "jdbc:mysql://localhost:3306/taller?serverTimezone=UTC";
		String usuario = "taller_user";
		String clave = "taller_pass";

		Scanner sc = new Scanner(System.in);

		System.out.println("=== Menú Taller Automotriz ===\r\n" + "1. Listar vehículos y sus clientes\r\n"
				+ "2. Mostrar número de reparaciones de cada tipo\r\n"
				+ "3. Mostrar clientes con más de X vehículos registrados\r\n"
				+ "4. Actualizar estado de reparaciones pendientes\r\n"
				+ "5. Inserción atómica de cliente, vehículo y reparación\r\n" + "6. Salir\r\n" + "");
		int option = sc.nextInt();

		while (option != 6) {
			switch (option) {
			case 1:
				try {
					Class.forName("com.mysql.cj.jdbc.Driver");
					Connection conexion = DriverManager.getConnection(url, usuario, clave);
					Statement sentencia = conexion.createStatement();

					String sql = "SELECT v.placa, v.marca, v.modelo, c.nombre FROM vehiculo v JOIN cliente c ON v.id_cliente = c.id_cliente";

					ResultSet rs = sentencia.executeQuery(sql);

					while (rs.next()) {
						String placa = rs.getString("placa");
						String marca = rs.getString("marca");
						String modelo = rs.getString("modelo");
						String cliente = rs.getString("nombre");

						System.out.println("Placa: " + placa + ", Marca: " + marca + ", Modelo: " + modelo
								+ ", Cliente: " + cliente + "\n");
					}

					rs.close();
					sentencia.close();
					conexion.close();

				} catch (ClassNotFoundException e) {
					e.printStackTrace();
				} catch (SQLException e) {
					e.printStackTrace();
				}
				break;
			case 2:
				try {
					Class.forName("com.mysql.cj.jdbc.Driver");
					Connection conexion = DriverManager.getConnection(url, usuario, clave);
					Statement sentencia = conexion.createStatement();

					String sql = "SELECT tipo, COUNT(*) AS total_reparaciones\r\n" + "FROM reparacion\r\n"
							+ "GROUP BY tipo\r\n" + "HAVING COUNT(*) > 1";

					ResultSet rs = sentencia.executeQuery(sql);

					while (rs.next()) {
						String tipo = rs.getString("tipo");
						int numReparaciones = rs.getInt("total_reparaciones");

						System.out.println("Tipo: " + tipo + ", Número de Reparaciones: " + numReparaciones + "\n");
					}

					rs.close();
					sentencia.close();
					conexion.close();

				} catch (ClassNotFoundException e) {
					e.printStackTrace();
				} catch (SQLException e) {
					e.printStackTrace();
				}

				break;
			case 3:

				System.out.print("Ingrese el número mínimo de vehículos (X): ");
				int minVehiculos = sc.nextInt();

				try {
					Class.forName("com.mysql.cj.jdbc.Driver");
					Connection conexion = DriverManager.getConnection(url, usuario, clave);

					String sql = "SELECT c.nombre, COUNT(*) AS total_vehiculos_registrados " + "FROM cliente c "
							+ "JOIN vehiculo v ON c.id_cliente = v.id_cliente " + "GROUP BY c.id_cliente, c.nombre "
							+ "HAVING COUNT(*) > ?";

					PreparedStatement ps = conexion.prepareStatement(sql);
					ps.setInt(1, minVehiculos);
					ResultSet rs = ps.executeQuery();

					System.out.println("Clientes con más de " + minVehiculos + " vehículos registrados:");
					if (rs.next()) {
						System.out.println("Cliente: " + rs.getString("c.nombre") + ", Vehículos registrados: "
								+ rs.getInt("total_vehiculos_registrados") + "\n");
					} else {
						System.out.println(
								"No se encontraron clientes con más de " + minVehiculos + " vehículos registrados.\n");
					}

					ps.close();
					conexion.close();

				} catch (ClassNotFoundException e) {
					e.printStackTrace();
				} catch (SQLException e) {
					e.printStackTrace();
				}

				break;
			case 4:

				sc.nextLine();
				System.out.print("Ingrese el tipo de reparación para actualizar: ");
				String tipoReparacion = sc.nextLine();

				try {
					Class.forName("com.mysql.cj.jdbc.Driver");
					Connection conexion = DriverManager.getConnection(url, usuario, clave);

					String sql = "UPDATE reparacion SET estado = ? WHERE tipo = ?";
					PreparedStatement ps = conexion.prepareStatement(sql);

					ps.setString(1, "Finalizado");

					ps.setString(2, tipoReparacion);

					int filasActualizadas = ps.executeUpdate();

					System.out.println("Reparaciones actualizadas: " + filasActualizadas + "\n");

					ps.close();
					conexion.close();

				} catch (ClassNotFoundException e) {
					e.printStackTrace();
				} catch (SQLException e) {
					e.printStackTrace();
				}

				break;
			case 5:
				sc.nextLine();

				try {
					Class.forName("com.mysql.cj.jdbc.Driver");
					Connection conexion = DriverManager.getConnection(url, usuario, clave);
					conexion.setAutoCommit(false);

					String sqlCliente = "INSERT INTO cliente (nombre, telefono, correo) VALUES (?, ?, ?)";
					PreparedStatement psCliente = conexion.prepareStatement(sqlCliente,
							PreparedStatement.RETURN_GENERATED_KEYS);

					String sqlVehiculo = "INSERT INTO vehiculo (placa, marca, modelo, id_cliente) VALUES (?, ?, ?, ?)";
					PreparedStatement psVehiculo = conexion.prepareStatement(sqlVehiculo,
							PreparedStatement.RETURN_GENERATED_KEYS);

					String sqlReparacion = "INSERT INTO reparacion (tipo, descripcion, estado, fecha, id_vehiculo) VALUES (?, ?, 'Pendiente', CURDATE(), ?)";
					PreparedStatement psReparacion = conexion.prepareStatement(sqlReparacion);

					try {
						System.out.println("Inserción atómica de cliente, vehículo y reparación");
						System.out.print("Ingrese el nombre del cliente: ");
						String nombre = sc.nextLine();
						psCliente.setString(1, nombre);

						System.out.print("Ingrese el teléfono del cliente: ");
						String telefono = sc.nextLine();
						psCliente.setString(2, telefono);

						System.out.print("Ingrese el correo del cliente: ");
						String correo = sc.nextLine();
						psCliente.setString(3, correo);

						psCliente.executeUpdate();

						int idCliente = 0;
						try (ResultSet claves = psCliente.getGeneratedKeys()) {
							if (claves.next()) {
								idCliente = claves.getInt(1);
							}
						}

						System.out.print("Ingrese la placa del vehículo: ");
						String placa = sc.nextLine();
						psVehiculo.setString(1, placa);

						System.out.print("Ingrese la marca del vehículo: ");
						String marca = sc.nextLine();
						psVehiculo.setString(2, marca);

						System.out.print("Ingrese el modelo del vehículo: ");
						String modelo = sc.nextLine();
						psVehiculo.setString(3, modelo);

						psVehiculo.setInt(4, idCliente);
						psVehiculo.executeUpdate();

						int idVehiculo = 0;
						try (ResultSet claves = psVehiculo.getGeneratedKeys()) {
							if (claves.next()) {
								idVehiculo = claves.getInt(1);
							}
						}

						System.out.print("Ingrese el tipo de reparación: ");
						String tipo = sc.nextLine();
						psReparacion.setString(1, tipo);

						System.out.print("Ingrese la descripción de la reparación: ");
						String descripcion = sc.nextLine();
						psReparacion.setString(2, descripcion);

						psReparacion.setInt(3, idVehiculo);
						psReparacion.executeUpdate();

						conexion.commit();
						System.out.println("Inserción realizada con éxito.\n");

					} catch (SQLException ex) {
						System.out.println("Error durante la transacción. Se hace ROLLBACK: " + ex.getMessage());
						if (conexion != null) {
							conexion.rollback();
							System.out.println("Cambios revertidos: no se ha insertado ninguno.\n");
						}
					} finally {
						if (psCliente != null)
							psCliente.close();
						if (psVehiculo != null)
							psVehiculo.close();
						if (psReparacion != null)
							psReparacion.close();
						if (conexion != null) {
							conexion.setAutoCommit(true);
							conexion.close();
						}
					}

				} catch (ClassNotFoundException e) {
					e.printStackTrace();
				} catch (SQLException e) {
					e.printStackTrace();
				}
				break;
			}

			System.out.println("=== Menú Taller Automotriz ===\r\n" + "1. Listar vehículos y sus clientes\r\n"
					+ "2. Mostrar número de reparaciones de cada tipo\r\n"
					+ "3. Mostrar clientes con más de X vehículos registrados\r\n"
					+ "4. Actualizar estado de reparaciones pendientes\r\n"
					+ "5. Inserción atómica de cliente, vehículo y reparación\r\n" + "6. Salir\r\n" + "");
			option = sc.nextInt();
		}

		System.out.println("Saliendo del programa...");

		sc.close();
	}

}
