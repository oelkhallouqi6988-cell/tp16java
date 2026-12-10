package com.example.annotations;

public class Service {

    @Loggable(prefix = "SERVICE")
    public void traiter() throws InterruptedException {

        System.out.println("Traitement en cours...");

        Thread.sleep(2000);

        System.out.println("Traitement terminé !");
    }

    public void afficher() {
        System.out.println("Méthode sans annotation.");
    }
}

