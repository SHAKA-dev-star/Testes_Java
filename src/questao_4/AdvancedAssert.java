package questao_4;

import java.lang.reflect.Field;
import java.util.*;

public class AdvancedAssert {
    public static void assertDoubleEquals(double expected, double actual, double delta, String message) {
        if (Math.abs(expected - actual) > delta) {
            throw new AssertionError(message + " | Esperado: " + expected + ", Atual: " + actual + ", Tolerância: " + delta);
        }
    }

    public static void assertCollectionEquals(Collection<?> expected, Collection<?> actual, String message) {
        if (expected == null || actual == null) {
            if (expected != actual) {
                throw new AssertionError(message + " | Esperado: " + expected + ", Atual: " + actual);
            }
            return;
        }

        List<?> expectedList = new ArrayList<>(expected);
        List<?> actualList = new ArrayList<>(actual);

        Collections.sort((List) expectedList, Comparator.comparing(Object::toString));
        Collections.sort((List) actualList, Comparator.comparing(Object::toString));

        if (!expectedList.equals(actualList)) {
            throw new AssertionError(message + " | Esperado (ordenado): " + expectedList + ", Atual (ordenado): " + actualList);
        }
    }

    public static void assertObjectEquals(Object expected, Object actual, String message) {
        if (expected == null || actual == null) {
            if (expected != actual) {
                throw new AssertionError(message + " | Esperado: " + expected + ", Atual: " + actual);
            }
            return;
        }

        if (!expected.getClass().equals(actual.getClass())) {
            throw new AssertionError(message + " | Tipos diferentes: " + expected.getClass() + " vs " + actual.getClass());
        }

        Field[] fields = expected.getClass().getDeclaredFields();
        for (Field field : fields) {
            field.setAccessible(true);
            try {
                Object expectedValue = field.get(expected);
                Object actualValue = field.get(actual);
                if (!Objects.equals(expectedValue, actualValue)) {
                    throw new AssertionError(message + " | Campo diferente: " + field.getName() +
                            " | Esperado: " + expectedValue + ", Atual: " + actualValue);
                }
            } catch (IllegalAccessException e) {
                throw new AssertionError(message + " | Erro ao acessar campo: " + field.getName());
            }
        }
    }

    public static void assertTimeout(long timeoutMs, Runnable runnable, String message) {
        long start = System.currentTimeMillis();
        runnable.run();
        long end = System.currentTimeMillis();
        long duration = end - start;

        if (duration > timeoutMs) {
            throw new AssertionError(message + " | Tempo excedido: " + duration + "ms (limite: " + timeoutMs + "ms)");
        }
    }
}

