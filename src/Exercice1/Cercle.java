package Exercice1;

public class Cercle extends Forme {
	private double rayon;

	public Cercle(String couleur, double rayon) {
		super(couleur);
		this.rayon = rayon;
	}

	public void dessiner() {
		System.out.println("dessiner  une Cercle de couleur  :" + couleur + "   de rayon  :" + rayon);
	}
}
