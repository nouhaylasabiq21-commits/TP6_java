package Exercice1;

public class Triangle extends Forme {
	private double base, hauteur;

	public Triangle(String couleur, double base, double hauteur) {
		super(couleur);
		this.base = base;
		this.hauteur = hauteur;
	}

	public void dessiner() {
		System.out.println(
				"dessiner un Triangle de couleur : " + couleur + " ,et de base " + base + ",et de hauteur" + hauteur);
	}

}
