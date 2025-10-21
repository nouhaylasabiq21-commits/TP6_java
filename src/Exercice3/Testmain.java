package Exercice3;

import java.util.ArrayList;

import java.util.*;

public class Testmain {
	public static void main(String[] args) {
		List<Personne> equipe = new ArrayList<>();
		equipe.add(new Developpeur("houda", 3500));
		equipe.add(new Manager("Asmae", 10000));
		equipe.add(new Developpeur("Hanane", 4000));

		Utils.listerPersonnes(equipe);
	}
}