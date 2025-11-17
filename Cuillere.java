package EX1;
import java.time.LocalDate;


public class Cuillere extends Ustensile {
    private double longueur;

    public Cuillere(int anneeFabrication,double longueur) {
        super(anneeFabrication);
        this.longueur=longueur;
    }
    public double calculerValeur() {
    	int y =LocalDate.now().getYear();
        int age=y- anneeFabrication;
        if (age<50)
            return 0;
        else
            return age-50;
    }
}