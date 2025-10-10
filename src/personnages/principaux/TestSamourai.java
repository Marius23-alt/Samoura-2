package personnages.principaux;

import personnages.Humain;

public class TestSamourai {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("=== Test Humain ===");
        Humain a = new Humain("Marius", 3000, "Coca");
        a.direBonjour();  // Humain dit bonjour
        a.boire();        // Boit sa boisson favorite

        System.out.println("\n=== Test Ronin ===");
        Ronin r = new Ronin("Ronin", 4000, "Café");
        r.direBonjour();  // Ronin ajoute son texte après Humain
        r.boire();        // Boit sa boisson favorite

        System.out.println("\n=== Test Samourai ===");
        Samourai s = new Samourai("Akimoto", 5000, "Thé", "Miyamoto");
        s.direBonjour();          // Redéfinition : Ronin + annonce du seigneur
        s.boire();                // Méthode héritée : boit sa boisson favorite
        s.boire("Saké");          // Surcharge : peut boire n'importe quoi

        System.out.println("\n=== Test polymorphisme ===");
        Ronin r2 = new Samourai("Musaichi", 6000, "Thé", "Tokugawa");
        r2.direBonjour();         // Appelle bien la version Samourai grâce au polymorphisme
        r2.boire();               // Méthode Ronin (boit sa boisson favorite)
        // r2.boire("Bière");     // ERREUR : r2 est vu comme Ronin, cette surcharge n'est pas visible
	}

}
