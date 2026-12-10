package com.example.annotations;

public class Main {

    public static void main(String[] args) throws Exception {

        Service service = new Service();

        // Détecter les méthodes annotées
        AnnotationProcessor.process(Service.class);

        System.out.println("\n--- Exécution avec LoggerProxy ---");

        // Appeler la méthode annotée
        LoggerProxy.invoke(
            service,
            "traiterDonnees",
            new Class<?>[]{},
            new Object[]{}
        );

        System.out.println("\n--- Méthode non annotée ---");

        // Appeler une méthode non annotée
        LoggerProxy.invoke(
            service,
            "afficherMessage",
            new Class<?>[]{},
            new Object[]{}
        );
    }
}

