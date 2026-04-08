package it.uniroma3.diadia;
import java.util.Scanner;
public class IOConsole {

/**
 * Classe IOConsole  Gestisce input/output gioco
 * 
 */
	
public void mostraMessaggio(String msg) {
	System.out.println(msg);
	}

	public String leggiRiga() {
		Scanner scannerDiLinee = new Scanner(System.in);
		String riga = scannerDiLinee.nextLine();
		//scannerDiLinee.close();
		return riga;
	}
}
