package Exercice1;

public class Rectangle extends Forme {
	private double largeur, hauteur;

	public Rectangle(String couleur, double largeur, double hauteur) {
		super(couleur);
		this.largeur = largeur;
		this.hauteur = hauteur;
	}

	public void dessiner() {
		System.out.println("dessiner un rectangle de couleur :" + couleur + " et de largaur :" + largeur
				+ " et de hauteur :" + hauteur);
	}
}
