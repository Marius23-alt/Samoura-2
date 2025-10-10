package personnages.principaux;
import personnages.Humain;

public class Yakusa extends Humain{
	private String clan;
	private int reputation;
	
	public Yakusa(String nom, int argent, String boisson, String clan) {
		super(nom, argent, boisson);
		this.clan = clan;
		this.reputation = 0;
	}
	
	public String getClan() {
		return this.clan;
	}
	
	public int getReputation() {
		return this.reputation;
	}
	
	public void extorquer(Commercant c) {
		int argent = c.seFaireExtorquer();
		this.gagnerArgent(argent);
		this.reputation ++;
		this.parler("Je viens d'extorquer " + c.getNom() + " de " + argent + " euros !!\n");
		
	}
	
	
	//TODO Demander si en cas de victoire le Yakuza recupère tous l'argent du Ronin ?
	public void gagnerDuel() {
		this.reputation ++;
		this.parler("Victoiree");
	}
	
	public int perdreDuel() {
		int argent = this.getArgent();
		this.perdreArgent(argent);
		this.reputation --;
		this.parler("On m'a battu !!");
		return argent;
	}
	
	@Override
	public void direBonjour() {
		super.direBonjour();
		this.parler("Je suis dans le clan "
				+ this.clan
				+ " !!\n");
	}
}
