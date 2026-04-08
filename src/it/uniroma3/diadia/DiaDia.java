package it.uniroma3.diadia;

import it.uniroma3.diadia.ambienti.Stanza;
import it.uniroma3.diadia.attrezzi.Attrezzo;
import it.uniroma3.diadia.giocatore.Borsa;
import it.uniroma3.diadia.giocatore.Giocatore;

/**
 * Classe principale di diadia, un semplice gioco di ruolo ambientato al dia.
 * Per giocare crea un'istanza di questa classe e invoca il letodo gioca
 *
 * Questa e' la classe principale crea e istanzia tutte le altre
 *
 * @author  docente di POO 
 *         (da un'idea di Michael Kolling and David J. Barnes) 
 *          
 * @version 1.0
 */

public class DiaDia {
	static final private String MESSAGGIO_BENVENUTO = ""+
			"Ti trovi nell'Universita', ma oggi e' diversa dal solito...\n" +
			"Meglio andare al piu' presto in biblioteca a studiare. Ma dov'e'?\n"+
			"I locali sono popolati da strani personaggi, " +
			"alcuni amici, altri... chissa!\n"+
			"Ci sono attrezzi che potrebbero servirti nell'impresa:\n"+
			"puoi raccoglierli, usarli, posarli quando ti sembrano inutili\n" +
			"o regalarli se pensi che possano ingraziarti qualcuno.\n\n"+
			"Per conoscere le istruzioni usa il comando 'aiuto'.";
	
	static final private String[] elencoComandi = {"vai", "aiuto", "fine","prendi", "posa"};

	private Partita partita;
	private Attrezzo attrezzo;
	private IOConsole ioconsole;
	
	/**
	 * Crea una DiaDia
	 * @param ioc
	 * 
	 */
	
	public DiaDia(IOConsole ioc) {
		this.partita = new Partita();
		this.ioconsole = ioc;
	}
	/**
	 * Inizia il gioco con messaggio e legge le istruzioni
	 * 
	 */
	public void gioca() {
		String istruzione; 

		ioconsole.mostraMessaggio(MESSAGGIO_BENVENUTO);	
		do		
			istruzione = ioconsole.leggiRiga();
		while (!processaIstruzione(istruzione));
	}   


	/**
	 * Processa una istruzione 
	 *
	 * @param istruzione
	 * @return true se l'istruzione e' eseguita e il gioco continua, false altrimenti
	 */
	private boolean processaIstruzione(String istruzione) {
		Comando comandoDaEseguire = new Comando(istruzione);

		if (comandoDaEseguire.getNome().equals("fine")) {
			this.fine(); 
			return true;
		} else if (comandoDaEseguire.getNome().equals("vai"))
			this.vai(comandoDaEseguire.getParametro());
		else if (comandoDaEseguire.getNome().equals("aiuto"))
			this.aiuto();
		else if(comandoDaEseguire.getNome().equals("prendi")) {
			this.prendi(comandoDaEseguire.getParametro());
		}
		else if (comandoDaEseguire.getNome().equals("posa")) {
			this.posa(comandoDaEseguire.getParametro());
		}
		else ioconsole.mostraMessaggio("Comando sconosciuto");
		if (this.partita.vinta()) {
			ioconsole.mostraMessaggio("Hai vinto!");
			return true;
		} else
			return false;
	}   

	// implementazioni dei comandi dell'utente:

	/**
	 * Stampa informazioni di aiuto.
	 */
	private void aiuto() {
		for(int i=0; i< elencoComandi.length; i++) 
			ioconsole.mostraMessaggio(elencoComandi[i]+" ");
	}

	/**
	 * Cerca di andare in una direzione. Se c'e' una stanza ci entra 
	 * e ne stampa il nome, altrimenti stampa un messaggio di errore
	 */
	private void vai(String direzione) {
		if(direzione==null)
			ioconsole.mostraMessaggio("Dove vuoi andare ?");
		Stanza prossimaStanza = null;
		prossimaStanza = this.partita.getStanzaCorrente().getStanzaAdiacente(direzione);
		if (prossimaStanza == null)
			ioconsole.mostraMessaggio("Direzione inesistente");
		else {
			this.partita.setStanzaCorrente(prossimaStanza);
			int cfu = this.partita.getGiocatore().getCfu();
			cfu--;
			this.partita.getGiocatore().setCfu(cfu);
		}
		ioconsole.mostraMessaggio(partita.getStanzaCorrente().getDescrizione());
	}
	
	/**
	 * Prende un oggetto dalla stanza e lo inserisce nella bors restituendo un messaggio 
	 * in caso non sia presente stampa un messaggio di errore
	 * 
	 * @param nomeAttrezzo
	 * @return True se inserito, false altrimenti
	 */
	
	private boolean prendi (String nomeAttrezzo) {
	    Stanza stanza = this.partita.getStanzaCorrente();
	    Giocatore giocatore = this.partita.getGiocatore();
		if(stanza.hasAttrezzo(nomeAttrezzo)) {
			this.attrezzo = stanza.getAttrezzo(nomeAttrezzo);
			if(giocatore.addAttrezzoBorsa(attrezzo)) {
				stanza.removeAttrezzo(attrezzo);
				ioconsole.mostraMessaggio("Hai preso " + nomeAttrezzo);
				return true;
			}
		}
		ioconsole.mostraMessaggio("Non puoi prendere " + nomeAttrezzo);
		return false;
	}
	
	/**
	 * Prende un oggetto dalla borsa e lo inserisce nella stanza restituendo un messaggio 
	 * in caso non sia presente stampa un messaggio di errore
	 * 
	 * @param nomeAttrezzo
	 * @return True se posato, false altrimenti
	 */
	
	private boolean posa (String nomeAttrezzo) {
		Stanza stanza = this.partita.getStanzaCorrente();
	    Giocatore giocatore = this.partita.getGiocatore();
	    if(giocatore.hasAttrezzo(nomeAttrezzo)) {
	    	this.attrezzo = giocatore.getAttrezzo(nomeAttrezzo);
	    	if(stanza.addAttrezzo(attrezzo)) {
	    		Borsa borsa=giocatore.getBorsa();
	    		borsa.removeAttrezzo(nomeAttrezzo);
	    		ioconsole.mostraMessaggio("Hai posato " + nomeAttrezzo);
	    		return true;
	    	}
	    }
		ioconsole.mostraMessaggio("Non puoi posare " + nomeAttrezzo);
	    return false;
	}

	/**
	 * Comando "Fine".
	 */
	private void fine() {
		ioconsole.mostraMessaggio("Grazie di aver giocato!");  // si desidera smettere
	}

	public static void main(String[] argc) {
		IOConsole ioconsole= new IOConsole();
		DiaDia gioco = new DiaDia(ioconsole);
		gioco.gioca();
		
	}
}