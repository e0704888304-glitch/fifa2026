package com.uisrael.fifa2026.infraestructura.persistencia.jpa;

import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "jugador")
public class JugadorEntity {
	@Id
	private int idJugador;
	private String nombre;
	private String apellido;
	private int numero;
	private String ci;
	private Date fechaNacimiento;
	private boolean estadoRegistro; 
		
}
