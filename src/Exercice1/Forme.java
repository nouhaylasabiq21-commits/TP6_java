package Exercice1;

public class Forme {
	protected String couleur;

	public Forme(String couleur) {
		this.couleur = couleur;
	}

	public void dessiner() {
		System.out.println("dessier  forme de couleur :" + couleur);
	}
}
