package it.uniroma3.diadia;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.attrezzi.Attrezzo;
import it.uniroma3.diadia.giocatore.Borsa;

class BorsaTest {

	@Test
	void getAttrezzoNullTest() {
		Borsa borsa= new Borsa();
		assertNull(borsa.getAttrezzo(null));
	}
	
	@Test
	void getAttrezzoEqTest() {
		Borsa borsa= new Borsa();
		Attrezzo attrezzo= new Attrezzo("Martello",2);
		borsa.addAttrezzo(attrezzo);
		assertEquals(attrezzo,borsa.getAttrezzo("Martello"));
	}
	
	@Test
	void getAttrezzoNotEqTest() {
		Borsa borsa= new Borsa();
		Attrezzo attrezzo= new Attrezzo("Martello",2);
		borsa.addAttrezzo(attrezzo);
		assertNotEquals(null,borsa.getAttrezzo("Martello"));
	}
	
	@Test
	void hasAttrezzoTrueTest() {
		Borsa borsa= new Borsa();
		Attrezzo attrezzo= new Attrezzo("Martello",2);
		borsa.addAttrezzo(attrezzo);
		assertTrue(borsa.hasAttrezzo("Martello"));
	}
	
	@Test
	void hasAttrezzoNullTest() {
		Borsa borsa= new Borsa();
		assertFalse(borsa.hasAttrezzo(null));
	}
	
	@Test
	void hasAttrezzoFalseTest() {
		Borsa borsa= new Borsa();
		Attrezzo attrezzo= new Attrezzo("Martello",2);
		borsa.addAttrezzo(attrezzo);
		assertFalse(borsa.hasAttrezzo("Bomba"));
	}
	
	@Test
	void addAttrezzoTrueTest() {
		Borsa borsa= new Borsa();
		Attrezzo attrezzo= new Attrezzo("Martello",2);
		assertTrue(borsa.addAttrezzo(attrezzo));
	}
	
	@Test
	void addAttrezzoFalseTest() {
		Borsa borsa= new Borsa();
		assertFalse(borsa.addAttrezzo(null));
	}
	
	@Test
	void addAttrezzoMaxCapTest() {
		Borsa borsa= new Borsa();
		Attrezzo attrezzo= new Attrezzo("Martello",0);
		borsa.addAttrezzo(attrezzo);
		borsa.addAttrezzo(attrezzo);
		borsa.addAttrezzo(attrezzo);
		borsa.addAttrezzo(attrezzo);
		borsa.addAttrezzo(attrezzo);
		borsa.addAttrezzo(attrezzo);
		borsa.addAttrezzo(attrezzo);
		borsa.addAttrezzo(attrezzo);
		borsa.addAttrezzo(attrezzo);
		borsa.addAttrezzo(attrezzo);
		assertFalse(borsa.addAttrezzo(attrezzo));
	}
	
	@Test
	void addAttrezzoMaxWeightTest() {
		Borsa borsa= new Borsa();
		Attrezzo attrezzo= new Attrezzo("Martello",11);
		assertFalse(borsa.addAttrezzo(attrezzo));
	}
}

