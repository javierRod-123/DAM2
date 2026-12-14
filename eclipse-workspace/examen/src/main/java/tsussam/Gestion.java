package tsussam;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Scanner;

public class Gestion {

	public static void main(String[] args) {

		String url = "jdbc:mysql://localhost:3306/tussam_db?serverTimezone=UTC";
		String usuario = "tussam_user";
		String clave = "tussam_pass";

		Scanner sc = new Scanner(System.in);

		int option;

		do {

			System.out.println("=== Menú Gestión TUSSAM ===\r\n" + "1. Listar servicios asignados (Uso de Objetos)\r\n"
					+ "2. Buscar autobuses activos por capacidad mínima\r\n"
					+ "3. Actualizar estado de autobuses por modelo\r\n"
					+ "4. Inserción atómica (Autobús + Asignación)\r\n" + "5. Salir");
			System.out.print("Seleccione una opción: ");
			option = sc.nextInt();

			switch (option) {
			case 1:
				ArrayList<ServicioDetalle> listadoServicioDetalles = new ArrayList<ServicioDetalle>();

				try {
					Class.forName("com.mysql.cj.jdbc.Driver");
					Connection conexion = DriverManager.getConnection(url, usuario, clave);

					String sql = "SELECT a.matricula, a.modelo, l.codigo, l.nombre, as.turno FROM asignacion as"
							+ "JOIN autobus a ON as.id_autobus = a.id_autobus"
							+ "JOIN linea l ON as.id_linea = l.id_linea";

					Statement st = conexion.createStatement();
					ResultSet rs = st.executeQuery(sql);

					System.out.println("--- Listado de Servicios Asignados ---");
					while (rs.next()) {
						String matricula = rs.getString("matricula");
						String modelo = rs.getString("modelo");
						String codigo = rs.getString("codigo");
						String nombreLinea = rs.getString("nombre");
						String turno = rs.getString("turno");

						ServicioDetalle sd = new ServicioDetalle(matricula, modelo, codigo, nombreLinea, turno);
						listadoServicioDetalles.add(sd);
					}

					for (ServicioDetalle sd : listadoServicioDetalles) {
						System.out.println(sd);
					}

					rs.close();
					st.close();
					conexion.close();
				} catch (ClassNotFoundException e) {
					e.printStackTrace();
				} catch (SQLException e) {
					e.printStackTrace();
				}

				break;

			case 2:

				System.out.print("Introduce la capacidad mínima de plazas (X): ");
				int capacidadMinima = sc.nextInt();

				try {
					Class.forName("com.mysql.cj.jdbc.Driver");
					Connection conexion = DriverManager.getConnection(url, usuario, clave);

					String sql = "SELECT matricula, modelo, capacidad "
							+ "FROM autobus WHERE capacidad > ? AND estado = Activo";

					PreparedStatement ps = conexion.prepareStatement(sql);
					ps.setInt(1, capacidadMinima);

					ResultSet rs = ps.executeQuery();

					System.out.println("Autobuses activos con más de" + capacidadMinima + "plazas:");
					while (rs.next()) {
						System.out.println("Matrícula: " + rs.getString("matricula") + " | Modelo: "
								+ rs.getString("modelo") + " | Capacidad: " + rs.getInt("capacidad") + " plazas");
					}

					rs.close();
					ps.close();
					conexion.close();
				} catch (ClassNotFoundException e) {
					e.printStackTrace();
				} catch (SQLException e) {
					e.printStackTrace();
				}

				break;

			case 3:

				System.out.print("Introduce el modelo de autobús");
				String modeloAutobus = sc.next();

				System.out.print("Introduce el nuevo estado (Activo/Taller/Reserva):");
				String estadoAutobus = sc.next();

				try {
					Class.forName("com.mysql.cj.jdbc.Driver");
					Connection conexion = DriverManager.getConnection(url, usuario, clave);

					String sql = "UPDATE autobus SET estado = ? WHERE modelo = ?";

					PreparedStatement ps = conexion.prepareStatement(sql);

					ps.setString(1, estadoAutobus);
					ps.setString(2, modeloAutobus);

					int filasActualizadas = ps.executeUpdate();

					System.out.println("Registros actualizados: " + filasActualizadas + "\n");

					ps.close();
					conexion.close();
				} catch (ClassNotFoundException e) {
					e.printStackTrace();
				} catch (SQLException e) {
					e.printStackTrace();
				}

				break;

			case 4:
				System.out.println("--- Alta de Autobús y Asignación ---");
				try {
					Class.forName("com.mysql.cj.jdbc.Driver");
					Connection conexion = DriverManager.getConnection(url, usuario, clave);
					conexion.setAutoCommit(false);

					String sqlAutobuses = "INSERT INTO autobus (matricula, modelo, capacidad, estado) "
							+ "VALUES (?, ?, ?, ?)";

					PreparedStatement psAutobuses = conexion.prepareStatement(sqlAutobuses,
							PreparedStatement.RETURN_GENERATED_KEYS);

					String sqlAsignacion = "INSERT INTO asignacion (id_autobus, id_linea, fecha_servicio, turno)"
							+ "VALUES (?, ?, CURDATE(), ?)";

					PreparedStatement psAsignacion = conexion.prepareStatement(sqlAsignacion);

					try {
						System.out.print("Matrícula del nuevo autobús: ");
						String matricula = sc.next();

						System.out.print("Modelo: ");
						String modelo = sc.next();

						System.out.print("Capacidad: ");
						int capacidad = sc.nextInt();

						System.out.print("Estado (Activo/Taller/Reserva): ");
						String estado = sc.next();

						System.out.println("ID de la línea a asignar: ");
						int idLinea = sc.nextInt();

						System.out.print("Turno (Manana/Tarde/Noche): ");
						String turno = sc.next();

						psAutobuses.setString(1, matricula);
						psAutobuses.setString(2, modelo);
						psAutobuses.setInt(3, capacidad);
						psAutobuses.setString(4, estado);

						int idAutobus = 0;

						try (ResultSet claves = psAutobuses.getGeneratedKeys()) {
							if (claves.next()) {
								idAutobus = claves.getInt(1);
							}
						}

						psAsignacion.setInt(1, idAutobus);
						psAsignacion.setInt(2, idLinea);
						psAsignacion.setString(3, turno);

					} catch (SQLException ex) {
						System.out.println("Error durante la transacciÃ³n. Se hace ROLLBACK: " + ex.getMessage());
						if (conexion != null) {
							conexion.rollback();
							System.out.println("Cambios revertidos: no se ha insertado ninguno.\n");
						}
					} finally {
						if (psAutobuses != null) {
							psAutobuses.close();
						}

						if (psAsignacion != null) {
							psAsignacion.close();
						}

						if (conexion != null) {
							conexion.close();
						}
					}

				} catch (ClassNotFoundException e) {
					e.printStackTrace();
				} catch (SQLException e) {
					e.printStackTrace();
				}

				break;
			case 5:

				System.out.println("Saliendo del sistema de gestión de TUSSAM...");

				break;
			}

		} while (option != 5);

		sc.close();
	}

}
