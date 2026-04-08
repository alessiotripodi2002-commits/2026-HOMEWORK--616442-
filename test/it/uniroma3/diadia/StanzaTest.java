package it.uniroma3.diadia;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.ambienti.Stanza;
import it.uniroma3.diadia.attrezzi.Attrezzo;

class StanzaTest {

	@Test
	void addAttrezzoTrueNullTest() {
		Stanza stanza= new Stanza("N11");
		assertTrue(stanza.addAttrezzo(null));
	}
	
	@Test
	void addAttrezzoTrueTest() {
		Stanza stanza= new Stanza("N11");
		Attrezzo attrezzo= new Attrezzo("Ascia", 2);
		assertTrue(stanza.addAttrezzo(attrezzo));
	}
	
	@Test
	void addAttrezzoFalseTest() {
		Stanza stanza= new Stanza("N11");
		Attrezzo attrezzo0= new Attrezzo("Ascia", 2);
		stanza.addAttrezzo(attrezzo0);
		stanza.addAttrezzo(attrezzo0);
		stanza.addAttrezzo(attrezzo0);
		stanza.addAttrezzo(attrezzo0);
		stanza.addAttrezzo(attrezzo0);
		stanza.addAttrezzo(attrezzo0);
		stanza.addAttrezzo(attrezzo0);
		stanza.addAttrezzo(attrezzo0);
		stanza.addAttrezzo(attrezzo0);
		stanza.addAttrezzo(attrezzo0);
		assertFalse(stanza.addAttrezzo(attrezzo0));
	}
	
	@Test
	void hasAttrezzoFalseTest() {
		Stanza stanza= new Stanza("N11");
		Attrezzo attrezzo= new Attrezzo("Ascia", 2);
		stanza.addAttrezzo(attrezzo);
		assertFalse(stanza.hasAttrezzo("Palla"));
	}
	
	@Test
	void hasAttrezzoTrueTest() {
		Stanza stanza= new Stanza("N11");
		Attrezzo attrezzo= new Attrezzo("Ascia", 2);
		stanza.addAttrezzo(attrezzo);
		assertTrue(stanza.hasAttrezzo("Ascia"));
	}
	
	@Test
	void hasAttrezzoNullTest() {
		Stanza stanza= new Stanza("N11");
		assertFalse(stanza.hasAttrezzo(null));
	}
	
	@Test
	void getStanzaAdiacenteEqTest() {
		Stanza stanza= new Stanza("N11");
		Stanza stanza2= new Stanza("N12");
		stanza.impostaStanzaAdiacente("Nord",stanza2);
		assertEquals(stanza.getStanzaAdiacente("Nord"),stanza2);
	}
	
	@Test
	void getStanzaAdiacenteNotEqTest() {
		Stanza stanza= new Stanza("N11");
		Stanza stanza2= new Stanza("N12");
		stanza.impostaStanzaAdiacente("Nord",stanza2);
		assertNotEquals(stanza.getStanzaAdiacente("Sud"),stanza2);
	}
	
	@Test
	void getStanzaAdiacenteNullTest() {
		Stanza stanza= new Stanza("N11");
		Stanza stanza2= new Stanza("N12");
		stanza.impostaStanzaAdiacente("Nord",stanza2);
		assertNotEquals(stanza.getStanzaAdiacente(""),stanza2);
	}
	
	@Test
	void removeAttrezzoTrueTest() {
		Stanza stanza= new Stanza("N11");
		Attrezzo attrezzo = new Attrezzo("Martello", 2);
		stanza.addAttrezzo(attrezzo);
		assertTrue(stanza.removeAttrezzo(attrezzo));
	}
	
	@Test
	void removeAttrezzoFalseTest() {
		Stanza stanza= new Stanza("N11");
		Attrezzo attrezzo = new Attrezzo("Martello", 2);
		Attrezzo attrezzo2 = new Attrezzo("Bomba", 2);
		stanza.addAttrezzo(attrezzo);
		assertFalse(stanza.removeAttrezzo(attrezzo2));
	}
	
	@Test
	void removeAttrezzoFirstNullTest() {
		Stanza stanza= new Stanza("N11");
		assertFalse(stanza.removeAttrezzo(null));
	}
	
	@Test
	void removeAttrezzoFirstFalseTest() {
		Stanza stanza= new Stanza("N11");
		Attrezzo attrezzo = new Attrezzo("Martello", 2);
		assertFalse(stanza.removeAttrezzo(attrezzo));
	}
	
	@Test
	void removeAttrezzoListTrueTest() {
		Stanza stanza= new Stanza("N11");
		Attrezzo attrezzo1 = new Attrezzo("Martello", 2);
		Attrezzo attrezzo2 = new Attrezzo("Bomba", 2);
		stanza.addAttrezzo(attrezzo1);
		stanza.addAttrezzo(attrezzo1);
		stanza.addAttrezzo(attrezzo1);
		stanza.addAttrezzo(attrezzo2);
		stanza.addAttrezzo(attrezzo1);
		stanza.addAttrezzo(attrezzo1);
		assertTrue(stanza.removeAttrezzo(attrezzo2));
	}
	
	@Test 
	void setStanzaAdiacenteTest(){
		Stanza stanza= new Stanza("N11");
		Stanza stanza2= new Stanza("N12");
		stanza.impostaStanzaAdiacente("nord", stanza2);
		assertEquals(stanza2,stanza.getStanzaAdiacente("nord"));
	}
	
	@Test
	void setQuattroStanzaAdiacenteTest(){
		Stanza stanza= new Stanza("N11");
		Stanza stanza2= new Stanza("N12");
		Stanza stanza3= new Stanza("N12");
		Stanza stanza4= new Stanza("N12");
		Stanza stanza5= new Stanza("N12");
		Stanza stanza6= new Stanza("N12");
		stanza.impostaStanzaAdiacente("nord", stanza2);
		stanza.impostaStanzaAdiacente("ovest", stanza3);
		stanza.impostaStanzaAdiacente("est", stanza4);
		stanza.impostaStanzaAdiacente("sud", stanza5);
		stanza.impostaStanzaAdiacente("nord", stanza6);
		assertEquals(stanza6,stanza.getStanzaAdiacente("nord"));
	}
	
	@Test
	void setQuattroStanzaAdiacenteNullTest(){
		Stanza stanza= new Stanza("N11");
		Stanza stanza2= new Stanza("N12");
		Stanza stanza3= new Stanza("N12");
		Stanza stanza4= new Stanza("N12");
		Stanza stanza5= new Stanza("N12");
		Stanza stanza6= new Stanza("N12");
		stanza.impostaStanzaAdiacente("nord", stanza2);
		stanza.impostaStanzaAdiacente("ovest", stanza3);
		stanza.impostaStanzaAdiacente("est", stanza4);
		stanza.impostaStanzaAdiacente("sud", stanza5);
		stanza.impostaStanzaAdiacente("nord", stanza6);
		assertNotEquals(stanza6,stanza.getStanzaAdiacente(null));
	}
}
