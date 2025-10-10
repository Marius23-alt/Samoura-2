package personnages.principaux;
import personnages.Humain;

public class Commercant extends Humain{
	
	public Commercant(String nom, int argent) {
		super(nom, argent, "the");
	}
	
	public int seFaireExtorquer() {
		int argent = this.getArgent();
		this.perdreArgent(argent);
		this.parler("Le monde est vraiment trop injuste !");
		return argent;
	}
	
	public void recevoir (int n) {
		this.gagnerArgent(n);
		this.parler("Merci pour ton argent !!");
	}
}
