package Exercice2;

public class Media {
	protected String titre;

	public Media(String titre) {
		super();
		this.titre = titre;
	}

	public void lire()

	{
		System.out.println("Lecture de titre :" + titre);
	}

	public int getDuree() {
		return 0;
	}

}
