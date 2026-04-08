package it.uniroma3.diadia;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.ambienti.Labirinto;

class LabirintoTest {

	@Test
	void getStanzaInizialeTest() {
		Labirinto labirinto = new Labirinto();
		assertNotEquals(null,labirinto.getStanzaIniziale());
	}

}
