package EX3;

public abstract class Commercial extends Employe {
    protected double chiffreAffaire;

    public Commercial(String nom,String prenom,int age,String dateEntree,double chiffreAffaire) {
        super(nom,prenom,age,dateEntree);
        this.chiffreAffaire=chiffreAffaire;
    }
    public String getNom() {
        return "Le commercial "+prenom+ " "+nom;
    }
}