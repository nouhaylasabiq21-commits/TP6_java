package Exercice2;

public class Maintest {

	public static void main(String[] args) {
		MediaLibrary lib = new MediaLibrary();
		lib.add(new Audio("podcast ia", 2025));
		lib.add(new Video("tuto python", 800, "1099p"));
		lib.add(new LiveStream("concert ", "http://live.example.com"));
		lib.add(new Audio("Musique jaz", 2222));
		lib.playAll();
		System.out.println();
		System.out.println("Durée totale (sec) :" + lib.totalDuration());
	}

}
