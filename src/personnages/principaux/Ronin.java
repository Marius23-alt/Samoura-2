package personnages.principaux;
import personnages.Humain;

public class Ronin extends Humain{
	private int honneur;
	
	public Ronin(String nom, int argent, String boisson) {
		super(nom, argent, boisson);
		this.honneur = 1;
	}
	
	//TODO Combien d'argent à donner au commerçant ? (pour l'instant tout)
	public void donner(int n, Commercant c) {
		c.gagnerArgent(n);
		this.perdreArgent(n);
	}
	
	public void provoquer(Yakusa y) {
		if(this.honneur*2 > y.getReputation()) {
			int argent = y.perdreDuel();
			this.gagnerArgent(argent);
			this.parler("J'ai vaincu le yakusa : " + y.getNom());
			this.honneur ++;
		} else {
			y.gagnerDuel();
			this.honneur --;
			this.parler("Le yakusa : " + y.getNom() + " m'a battu !");
		}
	}
}
