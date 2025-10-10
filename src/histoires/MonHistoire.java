package histoires;
import personnages.Humain;
import personnages.principaux.*;

public class MonHistoire {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/*
		Humain a = new Humain("Marius", 3000, "Coca");
		
		//Méthodes parler, direBonjour et boire
		a.parler("Je suis forttt");
		a.direBonjour();
		a.boire();
		
		
		//Gagner et perdre argent
		System.out.println("\n");
		a.gagnerArgent(240);
		System.out.println(a.getArgent());
		a.perdreArgent(2000);
		System.out.println(a.getArgent());
		
		//Commerçants, Ronins et Yakuzas
		Commercant c1 = new Commercant("Commercant", 10000);
		
		System.out.println("\n");
		Yakusa y1 = new Yakusa("Yakuza", 5000, "Oasis", "Clash Royale");
		System.out.println("Argent Commercant : " + c1.getArgent());
		System.out.println("Argent yakuza : " + y1.getArgent());

		y1.extorquer(c1);
		System.out.println("Argent Commercant : " + c1.getArgent());
		System.out.println("Argent yakuza : " + y1.getArgent());
		
		System.out.println("\n");
		Ronin r = new Ronin("Ronin", 4000, "Café");
		r.provoquer(y1);
		y1.direBonjour();*/
		
		Humain humain = new Humain("Prof", 10, "Porto");
		humain.direBonjour();
		humain.boire();
		Commercant commercant = new Commercant("Marchand", 35);
		commercant.direBonjour();
		Yakusa yakusa = new Yakusa("Yaku␣le␣noir", 42,
		                             "biere", "WarSong");
		yakusa.direBonjour();
		yakusa.extorquer(commercant);
		Ronin ronin = new Ronin("Roro", 61, "sake");
		ronin.donner(10, commercant);
		ronin.provoquer(yakusa);
		ronin.direBonjour();
		  
		

	}

}








