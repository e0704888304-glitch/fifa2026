package com.uisrael.fifa2026.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.fifa2026.infraestructura.persistencia.jpa.JugadorEntity;

public interface IJugadorRepositorio extends JpaRepository<JugadorEntity, Integer> {

}
