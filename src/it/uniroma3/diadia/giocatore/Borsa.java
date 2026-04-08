package it.uniroma3.diadia.giocatore;

import it.uniroma3.diadia.attrezzi.Attrezzo;

/**
 * Classe Borsa Memorizza gli oggetti raccolti
 * dal giocatore
 * 
 * @author Alessio T.
 * @see Attrezzo
 * @version 1.0
 */

public class Borsa {
	public final static int DEFAULT_PESO_MAX_BORSA = 10;
	private Attrezzo[] attrezzi;
	private int numeroAttrezzi;
	private int pesoMax;
	
	/**
	 * Crea una borsa generica
	 * 
	 */
	
	public Borsa() {
		this(DEFAULT_PESO_MAX_BORSA);
		this.attrezzi = new Attrezzo[10];
		this.numeroAttrezzi = 0;
	}
	
	/**
	 * Crea una borsa generica
	 * 
	 * @param pesoMax
	 */
	
	public Borsa(int pesoMax) {
		this.pesoMax = pesoMax;
		this.attrezzi = new Attrezzo[10]; // speriamo bastino...
		this.numeroAttrezzi = 0;
	}
	
	/**
	 * Aggiunge un attrezzo alla borsa
	 * 
	 * @param attrezzo
	 * @return true se aggiunto, false altrimenti
	 */
	
	public boolean addAttrezzo(Attrezzo attrezzo) {
		if (attrezzo == null || this.getPeso() + attrezzo.getPeso() > this.getPesoMax())
			return false;
		if (this.numeroAttrezzi==10)
			return false;
		this.attrezzi[this.numeroAttrezzi] = attrezzo;
		this.numeroAttrezzi++;
		return true;
	}
	
	public int getPesoMax() {
		return pesoMax;
	}
	
	/**
	 * Ritorna un riferimento attrezzo della borsa
	 * 
	 * @param nomeAttrezzo
	 * @return riferimento ad Attrezzo, null altrimenti
	 */
	
	public Attrezzo getAttrezzo(String nomeAttrezzo) {
		Attrezzo a = null;
		for (int i= 0; i<this.numeroAttrezzi; i++)
			if (this.attrezzi!=null && this.attrezzi[i].getNome().equals(nomeAttrezzo))		//modificato
				a = attrezzi[i];
		return a;
	}
	
	/**
	 * Ritorna il peso della borsa
	 * 
	 * @return peso
	 */
	
	public int getPeso() {
			int peso = 0;
			for (int i= 0; i<this.numeroAttrezzi; i++)
				peso += this.attrezzi[i].getPeso();
			return peso;
		}
	
	public boolean isEmpty() {
		return this.numeroAttrezzi == 0;
	}
	
	/**
	 * Controlla se attrezzo e' contenuto
	 * in borsa
	 * 
	 * @param nomeAttrezzo
	 * @return True attrezzo contenuto, false altrimenti
	 */
	
	public boolean hasAttrezzo(String nomeAttrezzo) {
			return this.getAttrezzo(nomeAttrezzo)!=null;
		}
	
	/**
	 * Ritorna un riferimento attrezzo della borsa
	 * 
	 * @param nomeAttrezzo
	 * @return riferimento ad Attrezzo, null altrimenti
	 */
	public Attrezzo removeAttrezzo(String nomeAttrezzo) {
			Attrezzo a = null;
			if(this.hasAttrezzo(nomeAttrezzo)) {
				a= this.getAttrezzo(nomeAttrezzo);
				this.numeroAttrezzi --;
			}
			return a;
		}
	
	/**
	 * Ritorna una stringa di della borsa, con peso e oggetti contenuti
	 * 
	 * @return stringa
	 */
	
	public String toString() {
		StringBuilder s = new StringBuilder();
		if (!this.isEmpty()) {
			s.append("Contenuto borsa ("+this.getPeso()+"kg/"+this.getPesoMax()+"kg): ");
			for (int i= 0; i<this.numeroAttrezzi; i++)
				s.append(attrezzi[i].toString()+" ");
			}
		else
			s.append("Borsa vuota");
		return s.toString();
	}
}