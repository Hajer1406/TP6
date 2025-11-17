package EX1;

import java.time.LocalDate;


public class AssietteCarree extends Assiette{
	private double cote;
	public AssietteCarree(int anneeFabrication,double cote) {
		super(anneeFabrication);
		this.cote=cote;
    }
	public double calculerSurface() {
		return cote*cote;
	}
	public double calculerValeur() {
		int y =LocalDate.now().getYear();
        int age=y-anneeFabrication;
        if (age<50)
            return 0;
        else
            return 5*(age-50);
    }

}
