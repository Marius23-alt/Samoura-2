package personnages.secondaires;

import personnages.Humain;
import personnages.principaux.*;

public class Traitre extends Samourai{
	private int traitrise;
	
	public Traitre(String nom, int argent, String boisson, String seigneur) {
		super(nom, argent, boisson, seigneur);
		this.traitrise = 0;
	}
	
	public void extorquer(Commercant c) {
		if(this.traitrise <= 3) {
			this.traitrise ++;
			this.parler("J'ai extorqué le commerçant" 
					+ c.getNom());
		} else {
			this.parler("Le niveau de traitrise est trop élevé, impossible d'extorquer le commerçant "
					+ c.getNom());
		}
	}
	
	@Override
	public void direBonjour() {
		super.direBonjour();
		this.parler("Mon niveau actuel de traitrise est de "
				+ this.traitrise);
	}
	
	public void faireLeGentil(Humain h, int argent) {
		h.gagnerArgent(argent);
		this.perdreArgent(argent);
		this.parler("Je fais ami-ami avec "
				+ h.getNom());
		this.traitrise -= argent/10;
	}
}
