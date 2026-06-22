package com.uisrael.fifa2026.dominio.entidades;

public class Grupo {

	private int idGrupo;
	private String nombre;
	private String descripcion;
	private boolean estadoRegistro;
	
	public Grupo(int idGrupo, String nombre, String descripcion, boolean estadoRegistro) {
		super();
		this.idGrupo = idGrupo;
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.estadoRegistro = estadoRegistro;
	}
	
}
