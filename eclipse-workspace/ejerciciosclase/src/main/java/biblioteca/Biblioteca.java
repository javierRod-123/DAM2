package biblioteca;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Scanner;

public class Biblioteca {

	public static void main(String[] args) {

		String url = "jdbc:mysql://localhost:3306/biblioteca_db?serverTimezone=UTC";
		String usuario = "biblio_admin";
		String clave = "biblio_pass";

		Scanner sc = new Scanner(System.in);
		int option;

		do {
			System.out.println("\n=== Menú Biblioteca ===\n" + "1. Listar Préstamos (Uso de Objetos)\n"
					+ "2. Préstamos por Socio (> 1 préstamo)\n" + "3. Buscar préstamos por género y fecha mínima\n"
					+ "4. Aplicar recargo de multa a un socio\n" + "5. Intercambio atómico de libro (UPDATE + INSERT)\n"
					+ "6. Borrado atómico (Baja de Socio + sus Préstamos)\n" + "7. Salir");
			System.out.print("Seleccione una opción: ");
			option = sc.nextInt();
			sc.nextLine();

			switch (option) {
			case 1: {
				try {
					Class.forName("com.mysql.cj.jdbc.Driver");
					Connection conexion = DriverManager.getConnection(url, usuario, clave);

					ArrayList<PrestamoDetalle> listaPrestamoDetalles = new ArrayList<>();

					String sql = "SELECT s.nombre, l.titulo, p.estado, p.multa " + "FROM prestamo p "
							+ "JOIN socio s ON p.id_socio = s.id_socio " + "JOIN libro l ON p.id_libro = l.id_libro";

					Statement st = conexion.createStatement();
					ResultSet rs = st.executeQuery(sql);

					while (rs.next()) {
						PrestamoDetalle prestamoDetalle = new PrestamoDetalle(rs.getString("nombre"),
								rs.getString("titulo"), rs.getString("estado"), rs.getDouble("multa"));
						listaPrestamoDetalles.add(prestamoDetalle);
					}

					for (PrestamoDetalle pd : listaPrestamoDetalles) {
						System.out.println(pd);
					}

					rs.close();
					st.close();
					conexion.close();

				} catch (ClassNotFoundException | SQLException e) {
					e.printStackTrace();
				}
				break;
			}

			case 2: {
				try {
					Class.forName("com.mysql.cj.jdbc.Driver");
					Connection conexion = DriverManager.getConnection(url, usuario, clave);

					String sql = "SELECT s.nombre, COUNT(*) AS total_prestamos " + "FROM socio s "
							+ "JOIN prestamo p ON s.id_socio = p.id_socio " + "GROUP BY s.id_socio, s.nombre "
							+ "HAVING COUNT(*) > 1";
					Statement st = conexion.createStatement();
					ResultSet rs = st.executeQuery(sql);

					while (rs.next()) {
						String socio = rs.getString("nombre");
						int total = rs.getInt("total_prestamos");
						System.out.println("Socio: " + socio + " | Total: " + total);
					}

					rs.close();
					st.close();
					conexion.close();

				} catch (ClassNotFoundException | SQLException e) {
					e.printStackTrace();
				}
				break;
			}

			case 3: {
				System.out.print("Introduce el género del libro: ");
				String genero = sc.nextLine();

				System.out.print("Introduce la fecha mínima (AAAA-MM-DD): ");
				String fechaTexto = sc.nextLine();

				try {
					Class.forName("com.mysql.cj.jdbc.Driver");
					Connection conexion = DriverManager.getConnection(url, usuario, clave);

					String sql = "SELECT s.nombre, l.titulo, p.fecha_prestamo, p.estado " + "FROM prestamo p "
							+ "JOIN socio s ON p.id_socio = s.id_socio " + "JOIN libro l ON p.id_libro = l.id_libro "
							+ "WHERE l.genero = ? AND p.fecha_prestamo >= ?";

					PreparedStatement ps = conexion.prepareStatement(sql);
					ps.setString(1, genero);
					ps.setDate(2, Date.valueOf(fechaTexto));

					ResultSet rs = ps.executeQuery();
					boolean encontrado = false;

					while (rs.next()) {
						encontrado = true;
						String socio = rs.getString("nombre");
						String titulo = rs.getString("titulo");
						Date fecha = rs.getDate("fecha_prestamo");
						String estado = rs.getString("estado");

						System.out.println("Socio: " + socio + " | Libro: " + titulo + " | Fecha: " + fecha
								+ " | Estado: " + estado);
					}

					if (!encontrado) {
						System.out.println("No se encontraron préstamos con esos criterios.");
					}

					rs.close();
					ps.close();
					conexion.close();

				} catch (IllegalArgumentException e) {
					System.out.println("Formato de fecha incorrecto. Usa AAAA-MM-DD.");
				} catch (ClassNotFoundException | SQLException e) {
					e.printStackTrace();
				}
				break;
			}

			case 4: {
				System.out.print("Introduce el DNI del socio: ");
				String dni = sc.nextLine();
				System.out.print("Introduce el recargo a sumar (€): ");
				double recargo = sc.nextDouble();
				sc.nextLine();

				String sql = "UPDATE prestamo p " + "JOIN socio s ON p.id_socio = s.id_socio "
						+ "SET p.multa = p.multa + ? " + "WHERE s.dni = ? AND p.estado <> 'Devuelto'";

				try (Connection conexion = DriverManager.getConnection(url, usuario, clave);
						PreparedStatement ps = conexion.prepareStatement(sql)) {

					ps.setDouble(1, recargo);
					ps.setString(2, dni);

					int filas = ps.executeUpdate();
					System.out.println("Préstamos actualizados: " + filas);

				} catch (SQLException e) {
					e.printStackTrace();
				}
				break;
			}

			case 5: {
				System.out.print("ID del socio: ");
				int idSocio = sc.nextInt();
				System.out.print("ID del préstamo a devolver: ");
				int idPrestamo = sc.nextInt();
				System.out.print("ID del nuevo libro: ");
				int idLibroNuevo = sc.nextInt();
				sc.nextLine();

				String sqlUpdate = "UPDATE prestamo SET estado = 'Devuelto', multa = 0.00 "
						+ "WHERE id_prestamo = ? AND id_socio = ? AND estado <> 'Devuelto'";
				String sqlInsert = "INSERT INTO prestamo (id_socio, id_libro, fecha_prestamo, estado, multa) "
						+ "VALUES (?, ?, CURDATE(), 'Activo', 0.00)";

				Connection conexion = null;
				try {
					Class.forName("com.mysql.cj.jdbc.Driver");
					conexion = DriverManager.getConnection(url, usuario, clave);
					conexion.setAutoCommit(false);

					int filas;
					try (PreparedStatement psUpdate = conexion.prepareStatement(sqlUpdate)) {
						psUpdate.setInt(1, idPrestamo);
						psUpdate.setInt(2, idSocio);
						filas = psUpdate.executeUpdate();
					}

					if (filas == 0) {
						conexion.rollback();
						System.out
								.println("No existe ese préstamo activo para el socio indicado. Operación cancelada.");
					} else {
						try (PreparedStatement psInsert = conexion.prepareStatement(sqlInsert)) {
							psInsert.setInt(1, idSocio);
							psInsert.setInt(2, idLibroNuevo);
							psInsert.executeUpdate();
						}
						conexion.commit();
						System.out.println("Intercambio realizado con éxito.");
					}

				} catch (ClassNotFoundException e) {
					e.printStackTrace();
				} catch (SQLException e) {
					try {
						if (conexion != null) {
							conexion.rollback();
						}
					} catch (SQLException ex) {
						ex.printStackTrace();
					}
					System.out.println("Error en la transacción. Se ha hecho rollback: " + e.getMessage());
				} finally {
					try {
						if (conexion != null) {
							conexion.setAutoCommit(true);
							conexion.close();
						}
					} catch (SQLException e) {
						e.printStackTrace();
					}
				}
				break;
			}

			case 6: {
				System.out.print("Introduce el ID del socio a dar de baja: ");
				int idSocioBorrar = sc.nextInt();
				sc.nextLine();

				String sqlBorrarPrestamos = "DELETE FROM prestamo WHERE id_socio = ?";
				String sqlBorrarSocio = "DELETE FROM socio WHERE id_socio = ?";

				Connection conexion = null;
				try {
					Class.forName("com.mysql.cj.jdbc.Driver");
					conexion = DriverManager.getConnection(url, usuario, clave);
					conexion.setAutoCommit(false);

					int prestamosBorrados;
					int sociosBorrados;

					try (PreparedStatement psPrestamos = conexion.prepareStatement(sqlBorrarPrestamos)) {
						psPrestamos.setInt(1, idSocioBorrar);
						prestamosBorrados = psPrestamos.executeUpdate();
					}

					try (PreparedStatement psSocio = conexion.prepareStatement(sqlBorrarSocio)) {
						psSocio.setInt(1, idSocioBorrar);
						sociosBorrados = psSocio.executeUpdate();
					}

					if (sociosBorrados == 0) {
						conexion.rollback();
						System.out
								.println("No existe ningún socio con ID " + idSocioBorrar + ". No se ha borrado nada.");
					} else {
						conexion.commit();
						System.out.println(
								"Baja realizada. Socio eliminado junto con " + prestamosBorrados + " préstamo(s).");
					}

				} catch (ClassNotFoundException e) {
					e.printStackTrace();
				} catch (SQLException e) {
					try {
						if (conexion != null) {
							conexion.rollback();
						}
					} catch (SQLException ex) {
						ex.printStackTrace();
					}
					System.out.println("Error al borrar. Se ha hecho rollback: " + e.getMessage());
				} finally {
					try {
						if (conexion != null) {
							conexion.setAutoCommit(true);
							conexion.close();
						}
					} catch (SQLException e) {
						e.printStackTrace();
					}
				}
				break;
			}

			case 7:
				System.out.println("Saliendo del programa...");
				break;

			default:
				System.out.println("Opción no válida.");
				break;
			}
		} while (option != 7);

		sc.close();
	}
}