package it.uniroma3.diadia.giocatore;

import it.uniroma3.diadia.attrezzi.Attrezzo;

/**
 * Classe Giocatore  Il giocatore del gioco
 * Gestisce i cfu, rimuove e aggiunge attrezzi nella borsa
 * 
 * @author Alessio T.
 * @see Borsa
 * @version 1.0
 */

public class Giocatore {
	
	static final private int CFU_INIZIALI = 20;
	
	private int cfu;
	private Borsa borsa;
	
	/**
	 * Crea un giocatore generico
	 */
	
	public Giocatore() {
		this.borsa=new Borsa();
		this.cfu = CFU_INIZIALI;
	}
	
	/**
	 * Crea un giocatore con cfu e pesoMax borsa
	 * 
	 * @param cfu
	 * @param pesoMax
	 */
	
	public Giocatore( int cfu, int pesoMax) {
		this.borsa=new Borsa(pesoMax);
		this.cfu = cfu;
	}
	
	public int getCfu() {
		return this.cfu;
	}

	public void setCfu(int cfu) {
		this.cfu = cfu;	
	}
	
	public boolean addAttrezzoBorsa(Attrezzo attrezzo) {
		return this.borsa.addAttrezzo(attrezzo);
	}
	
	public Attrezzo getAttrezzo (String nomeAttrezzo) {
		return this.borsa.getAttrezzo(nomeAttrezzo);
	}
	
	public boolean hasAttrezzo (String nomeAttrezzo) {
		return this.borsa.hasAttrezzo(nomeAttrezzo);
	}
	
	public Borsa getBorsa () {
		return this.borsa;
	}
}
