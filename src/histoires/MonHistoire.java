package histoires;

import personnages.Humain;
import personnages.principaux.*;
import personnages.secondaires.*;

public class MonHistoire {

    public static void main(String[] args) {

        // ================================
        // 🧍‍♂️ TEST DES MÉTHODES DE BASE D'HUMAIN
        // ================================
        System.out.println("\n=== Test de base : classe Humain ===\n");

        Humain a = new Humain("Marius", 3000, "Coca");

        a.parler("Je suis forttt\n");
        a.direBonjour();
        a.boire();

        System.out.println("\n--- Test de gain et perte d'argent ---");
        a.gagnerArgent(240);
        System.out.println("Argent de Marius après gain : " + a.getArgent());
        a.perdreArgent(2000);
        System.out.println("Argent de Marius après perte : " + a.getArgent());


        // ================================
        // 💰 TEST DES CLASSES COMMERÇANT / YAKUZA / RONIN
        // ================================
        System.out.println("\n=== Test des classes Commerçant, Yakuza et Ronin ===\n");

        Commercant c1 = new Commercant("Commercant", 10000);
        Yakusa y1 = new Yakusa("Yakuza", 5000, "Oasis", "Clash Royale");

        System.out.println("Argent Commerçant : " + c1.getArgent());
        System.out.println("Argent Yakuza : " + y1.getArgent());

        y1.extorquer(c1);

        System.out.println("Argent Commerçant après extorsion : " + c1.getArgent());
        System.out.println("Argent Yakuza après extorsion : " + y1.getArgent());

        Ronin r = new Ronin("Ronin", 4000, "Café");
        r.provoquer(y1);
        y1.direBonjour();


        // ================================
        // 👵 TEST DE LA GRAND-MÈRE
        // ================================
        System.out.println("\n=== Test de la Grand-Mère ===\n");

        Humain h1 = new Humain("Takeshi", 50, "saké");
        Commercant c2 = new Commercant("Ichiro", 80);
        Ronin r1 = new Ronin("Hiro", 120, "thé vert");
        Samourai s1 = new Samourai("Akira", 200, "saké", "Daimyo");
        Traitre t1 = new Traitre("Kenta", 150, "saké", "Daimyo");

        GrandMere gm = new GrandMere("Obasan");

        gm.direBonjour();

        gm.faireConnaissanceAvec(h1);
        gm.faireConnaissanceAvec(c2);
        gm.faireConnaissanceAvec(r1);
        gm.faireConnaissanceAvec(s1);
        gm.faireConnaissanceAvec(t1);

        System.out.println("\n--- La grand-mère commence à ragoter ---\n");
        gm.ragoter();

        System.out.println("\n--- Test de mémoire pleine ---\n");
        for (int i = 0; i < 30; i++) {
            gm.faireConnaissanceAvec(new Humain("Personne" + i, 10, "eau"));
        }
        gm.faireConnaissanceAvec(new Humain("TropTard", 5, "thé"));


        // ================================
        // 🥷 TEST DU TRAÎTRE
        // ================================
        System.out.println("\n=== Test de la classe Traitre ===\n");

        Commercant c3 = new Commercant("Marchand", 90);
        Ronin r2 = new Ronin("Roro", 110, "saké");
        Traitre t2 = new Traitre("Kenji", 200, "thé", "Daimyo");

        t2.direBonjour();

        System.out.println("\n--- Le traître extorque le commerçant ---");
        t2.extorquer(c3);

        System.out.println("\n--- Le traître fait le gentil ---");
        t2.faireLeGentil(r2, 30);

        System.out.println("\n--- Le traître redonne des nouvelles ---");
        t2.direBonjour();

        // La grand-mère le rencontre aussi
        gm.faireConnaissanceAvec(t2);

        System.out.println("\n--- La grand-mère ragote à nouveau ---\n");
        gm.ragoter();
    }
}
