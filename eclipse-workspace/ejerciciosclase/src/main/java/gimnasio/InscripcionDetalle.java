package gimnasio;

public class InscripcionDetalle {

	private String nombreSocio;
	private String nombreActividad;
	private double cuota;
	private String monitor;

	public InscripcionDetalle(String nombreSocio, String nombreActividad, double cuota, String monitor) {
		this.nombreSocio = nombreSocio;
		this.nombreActividad = nombreActividad;
		this.cuota = cuota;
		this.monitor = monitor;
	}

	@Override
	public String toString() {
		return "InscripcionDetalle [nombreSocio=" + nombreSocio + ", nombreActividad=" + nombreActividad + ", cuota="
				+ cuota + ", monitor=" + monitor + "]";
	}

}
