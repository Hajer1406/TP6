package EX1;

import java.time.LocalDate;

public class AssietteRonde extends Assiette {
	private double rayon;
	public AssietteRonde(int anneeFabrication,double rayon) {
		super(anneeFabrication);
		this.rayon=rayon;
		
    }
	public double calculerSurface() {
		return 3.14*rayon*rayon;
	}
	public double calculerValeur() {
		int y =LocalDate.now().getYear();
		 
        int age=y-anneeFabrication;
        if (age<50)
            return 0;
        else
            return age-50;
    }

}
