package it.uniroma3.diadia;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.attrezzi.Attrezzo;
import it.uniroma3.diadia.giocatore.Giocatore;

class GiocatoreTest {

	@Test
	void addAttrezzoBorsaTrueTest() {
		Giocatore giocatore = new Giocatore();
		Attrezzo attrezzo = new Attrezzo("Martello",1);
		assertTrue(giocatore.addAttrezzoBorsa(attrezzo));
	}
	
	@Test
	void addAttrezzoBorsaNullTest() {
		Giocatore giocatore = new Giocatore();
		assertFalse(giocatore.addAttrezzoBorsa(null));
	}
	
	@Test
	void getAttrezzoBorsaEqTest() {
		Giocatore giocatore = new Giocatore();
		Attrezzo attrezzo = new Attrezzo("Martello",1);
		giocatore.addAttrezzoBorsa(attrezzo);
		assertEquals(attrezzo,giocatore.getAttrezzo("Martello"));
	}

	@Test
	void getAttrezzoBorsaNotEqNullTest() {
		Giocatore giocatore = new Giocatore();
		Attrezzo attrezzo = new Attrezzo("Martello",1);
		giocatore.addAttrezzoBorsa(attrezzo);
		assertNotEquals(null,giocatore.getAttrezzo("Martello"));
	}
	
	@Test
	void getAttrezzoBorsaNotEqFirstTest() {
		Giocatore giocatore = new Giocatore();
		Attrezzo attrezzo = new Attrezzo("Martello",1);
		Attrezzo attrezzo1 = new Attrezzo("Martello",1);
		giocatore.addAttrezzoBorsa(attrezzo);
		assertNotEquals(attrezzo1,giocatore.getAttrezzo("Martello"));
	}
}
