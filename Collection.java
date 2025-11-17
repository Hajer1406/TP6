package EX1;

class Collection {
	static void afficherCuilleres(Ustensile[] us) {
		int nbCuilleres = 0;
		for (int i = 0; i < us.length; i++) {
			if (us[i] instanceof Cuillere)
	                nbCuilleres++;
	        }
		System.out.println("Il y a "+nbCuilleres+" cuillères.");
	}

	static void afficherSurfaceAssiettes(Ustensile[] us) {
		double surface_totale=0.0;
		for (int i = 0; i < us.length; i++) {
			if (us[i] instanceof Assiette) {
				Assiette a=(Assiette) us[i];
			    surface_totale +=a.calculerSurface();
	    }
		}
		System.out.println("Surface totale des assiettes :"+surface_totale);
	}

	static void afficherValeurTotale(Ustensile[] us) {
		double valeur_totale=0.0;
	    for (int i = 0; i < us.length; i++) {
	        valeur_totale += us[i].calculerValeur();
	    }
	    System.out.println("Valeur totale de la collection : "+valeur_totale+" dinars.");
	}
public static void main(String[] args) {
Ustensile[] us = new Ustensile[5];
us[0] = new AssietteRonde(1926, 8.4);
us[1] = new Cuillere(1881, 7.3);
us[2] = new AssietteCarree(1935, 5.6);
us[3] = new Cuillere(1917, 8.8);
us[4] = new AssietteRonde(1837, 5.4);
afficherCuilleres(us);
afficherSurfaceAssiettes(us);
afficherValeurTotale(us);
}

}