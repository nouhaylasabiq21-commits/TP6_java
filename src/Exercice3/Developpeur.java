package Exercice3;

public class Developpeur extends Personne {
	public Developpeur(String nom, double salaireBase) {
		super(nom, salaireBase);
	}

	public double calculerSalaire() {
		return salaireBase * 1.10;
	}
}
