package Exercice2;

public class Video extends Media {
	private int duree;
	private String resolution;

	public Video(String titre, int duree, String resolution) {
		super(titre);
		this.duree = duree;
		this.resolution = resolution;
	}

	public void lire() {
		System.out.println("Lecture de la video : " + titre + "[" + resolution + "]");
	}

	public int getDuree() {
		return duree;
	}
}
