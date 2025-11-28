package Model;

import java.time.LocalDate;

public class Computadoras {
	
private String marca;
private LocalDate fechaRegistro;
private float precio;
private boolean estatus;


public Computadoras(String marca, LocalDate fechaRegistro, float precio, boolean estatus) {
	this.marca = marca;
	this.fechaRegistro = fechaRegistro;
	this.precio = precio;
	this.estatus = estatus;
}


@Override
public String toString() {
	return "Computadoras [marca=" + marca + ", fechaRegistro=" + fechaRegistro + ", precio=" + precio + ", estatus="
			+ estatus + "]";
}


public String getMarca() {
	return marca;
}


public void setMarca(String marca) {
	this.marca = marca;
}


public LocalDate getFechaRegistro() {
	return fechaRegistro;
}


public void setFechaRegistro(LocalDate fechaRegistro) {
	this.fechaRegistro = fechaRegistro;
}


public float getPrecio() {
	return precio;
}


public void setPrecio(float precio) {
	this.precio = precio;
}


public boolean isEstatus() {
	return estatus;
}


public void setEstatus(boolean estatus) {
	this.estatus = estatus;
}


}
