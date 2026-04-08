package it.uniroma3.diadia;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.Partita;

class PartitaTest {

	@Test
	void isFinitaFalseTest() {
		Partita partita= new Partita();
		assertFalse(partita.isFinita());
	}
	
	@Test
	void isFinitaTrueTest() {
		Partita partita= new Partita();
		partita.setFinita();
		assertTrue(partita.isFinita());
	}
	
	@Test
	void isFinitaTrueCFUTest() {
		Partita partita= new Partita();
		partita.getGiocatore().setCfu(0);
		assertTrue(partita.isFinita());
	}
	
	@Test
	void isFinitaFalsePathStanzaTest() {
		Partita partita= new Partita();
		partita.setStanzaCorrente(partita.getStanzaCorrente().getStanzaAdiacente("sud"));
		assertFalse(partita.isFinita());
	}
	
	@Test
	void isFinitaTruePathStanzaTest() {
		Partita partita= new Partita();
		partita.setStanzaCorrente(partita.getStanzaCorrente().getStanzaAdiacente("nord"));
		assertTrue(partita.isFinita());
	}

}
