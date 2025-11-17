package EX3;

public class Representant extends Commercial {
    public Representant(String nom,String prenom,int age,String dateEntree,double chiffreAffaire) {
        super(nom,prenom,age,dateEntree,chiffreAffaire);
    }
    public double calculerSalaire() {
        return 0.20*chiffreAffaire+800;
    }
    public String getNom() {
        return "Le représentant "+prenom+" "+nom;
    }
}
