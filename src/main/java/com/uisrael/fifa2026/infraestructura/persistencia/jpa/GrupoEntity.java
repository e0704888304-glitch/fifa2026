package com.uisrael.fifa2026.infraestructura.persistencia.jpa;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data //para codigo limpio 
@Entity //para crear entidad, transformar la clase POJO en una tabla a la DB
@Table(name = "grupo")
public class GrupoEntity {
	
	@Id //para definir PK
	private int idGrupo;
	@Column(name = "grupo_nombre", length = 80)
	private String nombre;
	@Column(name = "grupo_desc", length = 150)
	private String descripcion;
	private boolean estadoRegistro;

}
