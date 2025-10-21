package Exercice1;

public class Maintest {

	public static void main(String[] args) {
		Forme[] formes = new Forme[] { new Cercle("noir", 3.0), new Rectangle("jaune", 5.0, 7.0),
				new Triangle("Vert", 6.0, 2.5), };
		for (Forme f : formes) {
			f.dessiner();

		}

	}
}