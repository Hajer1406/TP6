package EX3;

public class Technicien extends Employe {
    protected int unitesProduites;

    public Technicien(String nom,String prenom,int age,String dateEntree,int unites) {
        super(nom,prenom,age,dateEntree);
        this.unitesProduites=unites;
    }
    public double calculerSalaire() {
        return unitesProduites*5;
    }
    public String getNom() {
        return "Le technicien "+prenom+" "+nom;
    }
}