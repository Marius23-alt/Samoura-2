package personnages;

public class Humain {
	private String nom;
	private int argent;
	private String boisson;
	
	public Humain(String nom, int argent, String boisson) {
		this.nom = nom;
		this.argent = argent;
		this.boisson = boisson;
	}
	
	public void parler(String texte) {
		System.out.println(this.nom + " - " + texte);
	}
	
	public void direBonjour() {
		String str = "Bonjour ! Je m'appelle "
				+ this.nom
				+ " et j'aime boire du "
				+ this.boisson
				+", et j'ai "
				+ this.argent
				+ " sous dans la poche.\n";
		this.parler(str);
	}
	
	public void boire() {
		String str = "Mmmm, un bon verre de "
				+ this.boisson
				+ " ! GLOUPS\n";
		this.parler(str);
	}
	
	public void gagnerArgent(int n) {
		this.argent += n;
	}
	
	public void perdreArgent(int n) {
		this.argent -= n;
	}
	
	public int getArgent() {
		return this.argent;
	}
	
	public String getBoisson() {
		return this.boisson;
	}
	
	public String getNom() {
		return this.nom;
	}
	
}
