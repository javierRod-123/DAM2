package biblioteca;

public class PrestamoDetalle {

	private String nombreSocio;
	private String tituloLibro;
	private String estado;
	private double multa;

	public PrestamoDetalle(String nombreSocio, String tituloLibro, String estado, double multa) {
		super();
		this.nombreSocio = nombreSocio;
		this.tituloLibro = tituloLibro;
		this.estado = estado;
		this.multa = multa;
	}

	public String getNombreSocio() {
		return nombreSocio;
	}

	public void setNombreSocio(String nombreSocio) {
		this.nombreSocio = nombreSocio;
	}

	public String getTituloLibro() {
		return tituloLibro;
	}

	public void setTituloLibro(String tituloLibro) {
		this.tituloLibro = tituloLibro;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public double getMulta() {
		return multa;
	}

	public void setMulta(double multa) {
		this.multa = multa;
	}

	@Override
	public String toString() {
		return "PrestamoDetalle [nombreSocio=" + nombreSocio + ", tituloLibro=" + tituloLibro + ", estado=" + estado
				+ ", multa=" + multa + "]";
	}

}
