package modelo;

import java.io.Serializable;
import java.util.Objects;

public class Empleado implements Serializable {

	private static final long serialVersionUID = 1L;
	private long id;
	private String nombres;
	private double salario;
	private int dias;

	public Empleado() {
		super();
	}

	public Empleado(long id, String nombres, double salario, int dias) {
		super();
		this.id = id;
		this.nombres = nombres;
		this.salario = salario;
		this.dias = dias;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getNombres() {
		return nombres;
	}

	public void setNombres(String nombres) {
		this.nombres = nombres;
	}

	public double getSalario() {
		return salario;
	}

	public void setSalario(double salario) {
		this.salario = salario;
	}

	public int getDias() {
		return dias;
	}

	public void setDias(int dias) {
		this.dias = dias;
	}

	public double getTotalPagar() {
		return salario / 30 * dias;
	}

	@Override
	public int hashCode() {
		return Objects.hash(dias, id, nombres, salario);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Empleado other = (Empleado) obj;
		return dias == other.dias && id == other.id && Objects.equals(nombres, other.nombres)
				&& Double.doubleToLongBits(salario) == Double.doubleToLongBits(other.salario);
	}

	@Override
	public String toString() {
		return "Empleado [id=" + id + ", nombres=" + nombres + ", salario=" + salario + ", dias=" + dias + "]";
	}

}
