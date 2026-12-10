package com.example.annotations;

import java.lang.reflect.Method;

public class AnnotationProcessor {

    public static void process(Class<?> clazz) {

        // Récupérer toutes les méthodes
        Method[] methods = clazz.getDeclaredMethods();

        for (Method method : methods) {

            // Vérifier l'annotation
            if (method.isAnnotationPresent(Loggable.class)) {

                Loggable loggable =
                    method.getAnnotation(Loggable.class);

                System.out.println(
                    "Méthode annotée : " + method.getName()
                );

                System.out.println(
                    "Préfixe : " + loggable.prefix()
                );
            }
        }
    }
}
