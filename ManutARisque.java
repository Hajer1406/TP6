package EX3;

public class ManutARisque extends Manutentionnaire implements EmployeARisque {
    public ManutARisque(String nom,String prenom,int age,String dateEntree,int heures) {
        super(nom,prenom,age,dateEntree,heures);
    }
    public double calculerSalaire() {
        return super.calculerSalaire()+PRIME_MENSUELLE;
    }
    public String getNom() {
        return "Le manutentionnaire à risque "+prenom+" "+nom;
    }
}