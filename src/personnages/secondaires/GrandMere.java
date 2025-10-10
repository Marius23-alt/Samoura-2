package personnages.secondaires;
import personnages.Humain;
import java.util.Random;

public class GrandMere extends Humain{
	private Humain [] memoire = new Humain [30];
	Random r = new Random();
	
	
	//TODO Combien d'argent à une Grand-mère ? (1000 pour l'instant)
	public GrandMere(String nom) {
		super(nom, 1000, "Tisane");
	}
	
	private String humainHasard() {
        int valeur = r.nextInt(3);
        String type;
        switch (valeur) {
            case 0:
                type = "Commerçant";
                break;
            case 1:
                type = "Ronin";
                break;
            case 2:
                type = "Samouraï";
                break;
            default:
                type = "Humain";
        }
        return type;
    }
	
	public void ragoter() {
		for(Humain element : memoire) {
			if(element != null) {
				if(element instanceof Traitre) {
					this.parler("Je sais que "
							+ element.getNom()
							+ " est un traître !!\n");
				} else {
					String str = humainHasard();
					this.parler("Je crois que "
							+ element.getNom()
							+ " est un "
							+ str +"\n");
				}
			}
		}
	}
	
	public void faireConnaissanceAvec(Humain h) {
        for (int i = 0; i < memoire.length; i++) {
            if (memoire[i] == null) {
                memoire[i] = h;
                return;
            }
        }
        this.parler("Oh là là, ma mémoire est pleine, je ne peux plus retenir de nouveaux visages !");
    }
}
