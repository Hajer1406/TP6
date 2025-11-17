package EX3;

import java.util.ArrayList;

public class Personnel {
    private ArrayList<Employe> employes=new ArrayList<>();
    
    public void ajouterEmploye(Employe e) {
        employes.add(e);
    }
    public void afficherSalaires() {
        for(int i=0;i<employes.size();i++) {
            Employe e=employes.get(i);
            System.out.println(e.getNom()+" gagne "+e.calculerSalaire()+" dinars.");
        }
    }
    public double salaireMoyen() {
        double somme=0;
        for(int i=0;i<employes.size();i++) {
            somme +=employes.get(i).calculerSalaire();
        }
        return somme/employes.size();
    }
}