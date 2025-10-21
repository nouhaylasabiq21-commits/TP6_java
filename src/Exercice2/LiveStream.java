package Exercice2;

public class LiveStream extends Media {
	private String url;

	public LiveStream(String titre, String url) {
		super(titre);
		this.url = url;
	}

	public void lire() {
		System.out.println("Demarrage de flux en direct " + titre + "-" + url);
	}

	public int getDuree() {
		return -1;
	}
}
