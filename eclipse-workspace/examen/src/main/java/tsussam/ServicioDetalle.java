package tsussam;

public class ServicioDetalle {
	private String matricula;
	private String modelo;
	private String codigoLinea;
	private String nombreLinea;
	private String turno;

	public ServicioDetalle(String matricula, String modelo, String codigoLinea, String nombreLinea, String turno) {
		super();
		this.matricula = matricula;
		this.modelo = modelo;
		this.codigoLinea = codigoLinea;
		this.nombreLinea = nombreLinea;
		this.turno = turno;
	}

	@Override
	public String toString() {
		return "ServicioDetalle [matricula=" + matricula + ", modelo=" + modelo + ", codigoLinea=" + codigoLinea
				+ ", nombreLinea=" + nombreLinea + ", turno=" + turno + "]";
	}

}
