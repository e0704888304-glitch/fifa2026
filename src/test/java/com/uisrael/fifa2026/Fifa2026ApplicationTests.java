package com.uisrael.fifa2026;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import com.uisrael.fifa2026.infraestructura.persistencia.jpa.JugadorEntity;

@SpringBootTest
class Fifa2026ApplicationTests {

	@Test
	void contextLoads() {
		
		JugadorEntity nuevo= new JugadorEntity();
		nuevo.setNombre("Juan");
		nuevo.setApellido("Cajamarca");
		
	}

}
