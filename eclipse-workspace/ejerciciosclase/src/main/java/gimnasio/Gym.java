package gimnasio;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Scanner;

public class Gym {

	public static void main(String[] args) {

		String url = "jdbc:mysql://localhost:3306/centro_deportivo?serverTimezone=UTC";
		String usuario = "gym_admin";
		String clave = "gym_pass";

		Scanner sc = new Scanner(System.in);

		System.out.println("=== Menú Centro Deportivo ===\r\n" + "1. Listar Inscripciones (Uso de Objetos)\r\n"
				+ "2. Actividades por Monitor (>1 actividad)\r\n" + "3. Buscar socios por cuota mínima\r\n"
				+ "4. Actualizar Monitor por Sala\r\n" + "5. Inserción atómica (Socio + Inscripción)\r\n"
				+ "6. Salir\r\n");
		int option = sc.nextInt();

		while (option != 6) {
			switch (option) {
			case 1:
				try {
					Class.forName("com.mysql.cj.jdbc.Driver");
					Connection conexion = DriverManager.getConnection(url, usuario, clave);

					ArrayList<InscripcionDetalle> listaInscripciones = new ArrayList<>();

					String sql = "SELECT s.nombre, a.nombre_actividad, i.cuota_mensual, a.monitor "
							+ "FROM inscripcion i " + "JOIN socio s ON i.id_socio = s.id_socio "
							+ "JOIN actividad a ON i.id_actividad = a.id_actividad";

					Statement st = conexion.createStatement();
					ResultSet rs = st.executeQuery(sql);

					while (rs.next()) {
						String nombreSocio = rs.getString("nombre");
						String nombreActividad = rs.getString("nombre_actividad");
						double cuota = rs.getDouble("cuota_mensual");
						String monitor = rs.getString("monitor");

						InscripcionDetalle detalle = new InscripcionDetalle(nombreSocio, nombreActividad, cuota,
								monitor);
						listaInscripciones.add(detalle);
					}

					System.out.println("Listado de Inscripciones");
					for (InscripcionDetalle detalle : listaInscripciones) {
						System.out.println(detalle);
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

				try {

					Class.forName("com.mysql.cj.jdbc.Driver");
					Connection conexion = DriverManager.getConnection(url, usuario, clave);
					Statement sentencia = conexion.createStatement();

					String sql = "SELECT monitor, COUNT(*) AS total_actividades\r\n" + "FROM actividad\r\n"
							+ "GROUP BY monitor\r\n" + "HAVING COUNT(*) > 1";

					Statement st = conexion.createStatement();
					ResultSet rs = st.executeQuery(sql);

					while (rs.next()) {
						String monitor = rs.getString("monitor");
						int total = rs.getInt("total_actividades");

						System.out.println("Monitor: " + monitor + " | Total: " + total);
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

				System.out.print("Introduce la cuota mínima: ");
				double cuotaMinima = sc.nextDouble();

				try {

					Class.forName("com.mysql.cj.jdbc.Driver");
					Connection conexion = DriverManager.getConnection(url, usuario, clave);

					String sql = "SELECT s.nombre, i.cuota_mensual FROM socio s JOIN inscripcion i ON s.id_socio = i.id_socio WHERE i.cuota_mensual > ?";

					PreparedStatement ps = conexion.prepareStatement(sql);
					ps.setDouble(1, cuotaMinima);
					ResultSet rs = ps.executeQuery();

					while (rs.next()) {
						System.out.println(
								"Socio: " + rs.getString("s.nombre") + " | Cuota: " + rs.getDouble("i.cuota_mensual"));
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
				System.out.print("Introduce el nombre de la sala: ");
				String nombreSala = sc.next();

				System.out.print("Introduce el nuevo monitor: ");
				String nombreNuevoMonitor = sc.next();

				try {

					Class.forName("com.mysql.cj.jdbc.Driver");
					Connection conexion = DriverManager.getConnection(url, usuario, clave);

					String sql = "UPDATE actividad SET monitor = ? WHERE sala = ?";

					PreparedStatement ps = conexion.prepareStatement(sql);

					ps.setString(1, nombreNuevoMonitor);
					ps.setString(2, nombreSala);

					int filasActualizadas = ps.executeUpdate();

					System.out.println("Registros actualizadas: " + filasActualizadas + "\n");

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

					String sqlSocio = "INSERT INTO socio (nombre, email) VALUES (?, ?)";
					PreparedStatement psSocio = conexion.prepareStatement(sqlSocio,
							PreparedStatement.RETURN_GENERATED_KEYS);

					String sqlInscripcion = "INSERT INTO inscripcion (id_socio, id_actividad, fecha_inscripcion, cuota_mensual) VALUES (?, ?, CURDATE(), ? )";
					PreparedStatement psInscripcion = conexion.prepareStatement(sqlInscripcion);

					try {

						System.out.print("Nombre del nuevo socio: ");
						String nombreSocio = sc.next();
						psSocio.setString(1, nombreSocio);

						System.out.print("Email: ");
						String email = sc.next();
						psSocio.setString(2, email);

						int idSocio = 0;

						try (ResultSet claves = psSocio.getGeneratedKeys()) {
							if (claves.next()) {
								idSocio = claves.getInt(1);
							}
						}

						psInscripcion.setInt(1, idSocio);

						System.out.print("ID de actividad a inscribir: ");
						int idActividad = sc.nextInt();
						psInscripcion.setInt(2, idActividad);

						System.out.println("Cuota: ");
						double cuota = sc.nextDouble();
						psInscripcion.setDouble(3, cuota);

					} catch (SQLException ex) {
						System.out.println("Error durante la transacción. Se hace ROLLBACK: " + ex.getMessage());
						if (conexion != null) {
							conexion.rollback();
							System.out.println("Cambios revertidos: no se ha insertado ninguno.\n");
						}
					} finally {
						if (psSocio != null) {
							psSocio.close();
						}

						if (psInscripcion != null) {
							psInscripcion.close();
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
			}

			System.out.println("=== Menú Centro Deportivo ===\r\n" + "1. Listar Inscripciones (Uso de Objetos)\r\n"
					+ "2. Actividades por Monitor (>1 actividad)\r\n" + "3. Buscar socios por cuota mínima\r\n"
					+ "4. Actualizar Monitor por Sala\r\n" + "5. Inserción atómica (Socio + Inscripción)\r\n"
					+ "6. Salir\r\n");
			option = sc.nextInt();
		}

		sc.close();
	}

}
