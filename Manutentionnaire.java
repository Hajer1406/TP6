package EX3;

public class Manutentionnaire extends Employe {
    protected int heures;

    public Manutentionnaire(String nom,String prenom,int age,String dateEntree,int heures) {
        super(nom,prenom,age,dateEntree);
        this.heures=heures;
    }
    public double calculerSalaire() {
        return heures*65;
    }
    public String getNom() {
        return "Le manutentionnaire "+prenom+" "+nom;
    }
}