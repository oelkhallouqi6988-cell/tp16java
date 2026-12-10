package com.example.annotations;


@Bug(id = 1001, description = "Erreur d'affichage", status = "FIXED")
@Bug(id = 1002, description = "Lenteur au démarrage", status = "OPEN")
public class BuggyClass {
	// Classe vide pour le test
	public static void processBugs(Class<?> clazz) {
		System.out.println("\n--- Bugs détectés ---");
		Bug[] bugs = clazz.getAnnotationsByType(Bug.class);

		if (bugs.length == 0) {
			System.out.println("Aucun bug trouvé.");
			return;
		}

		for (Bug bug : bugs) {
			System.out.println("ID: " + bug.id() + " | Statut: " + bug.status() + " | " + bug.description());
		}
	}
}
