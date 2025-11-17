package EX3;

public class TechnARisque extends Technicien implements EmployeARisque {

    public TechnARisque(String nom,String prenom,int age,String dateEntree,int unites) {
        super(nom,prenom,age,dateEntree,unites);
    }
    public double calculerSalaire() {
        return super.calculerSalaire()+PRIME_MENSUELLE;
    }
    public String getNom() {
        return "Le technicien à risque "+prenom +" "+nom;
    }
}