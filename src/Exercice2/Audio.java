package Exercice2;

public class Audio extends Media {
	private int duree;

	public Audio(String titre, int duree) {
		super(titre);
		this.duree = duree;
	}

	public void lire() {
		System.out.println("Lecture de l'audio :" + titre);
	}

	public int getDuree() {
		return duree;
	}
}