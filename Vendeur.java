package EX3;

public class Vendeur extends Commercial {
    public Vendeur(String nom,String prenom,int age,String dateEntree,double chiffreAffaire) {
        super(nom,prenom,age,dateEntree,chiffreAffaire);
    }
    public double calculerSalaire() {
        return 0.20*chiffreAffaire+400;
    }
    public String getNom() {
        return "Le vendeur "+prenom+" "+nom;
    }
}
