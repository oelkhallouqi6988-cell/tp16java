package com.example.annotations;


import java.lang.reflect.Method;

public class LoggerProxy {

    public static Object invoke(Object obj, String methodName,
                                Class<?>[] parameterTypes,
                                Object... args) throws Exception {

        Method method = obj.getClass().getMethod(
            methodName, parameterTypes
        );

        if (method.isAnnotationPresent(Loggable.class)) {

            Loggable log = method.getAnnotation(Loggable.class);

            long start = System.currentTimeMillis();

            System.out.println(
                log.prefix() + " - Heure d'appel : "
                + new java.util.Date(start)
            );

            Object result = method.invoke(obj, args);

            long end = System.currentTimeMillis();

            System.out.println(
                log.prefix() + " - Durée d'exécution : "
                + (end - start) + " ms"
            );

            return result;
        }

        return method.invoke(obj, args);
    }
}
