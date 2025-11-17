package EX3;

public class Salaires {
    public static void main(String[] args) {
        Personnel p=new Personnel();
        p.ajouterEmploye(new Vendeur("Mohamed","Salah",45,"1995",30000));
        p.ajouterEmploye(new Representant("Ali","Ben Ali",25,"2001",20000));
        p.ajouterEmploye(new Technicien("Yosri","Mansour",28,"1998",1000));
        p.ajouterEmploye(new Manutentionnaire("Jalel","Tounsi",32,"1998",45));
        p.ajouterEmploye(new TechnARisque("Jamel","Fehri", 28,"2000",1000));
        p.ajouterEmploye(new ManutARisque("Ali","Abloulou",30,"2001",45));
        p.afficherSalaires();
        System.out.println("Le salaire moyen dans l'entreprise est de "+p.salaireMoyen()+" dinars.");
    }
}