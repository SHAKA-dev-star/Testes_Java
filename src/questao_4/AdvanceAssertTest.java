package questao_4;

import java.util.Arrays;
import java.util.List;

public class AdvanceAssertTest {
    static class Person {
        String name;
        int age;

        Person(String name, int age) {
            this.name = name;
            this.age = age;
        }
    }

    public static void main(String[] args) {
        AdvancedAssert.assertDoubleEquals(10.0, 10.001, 0.01, "Erro no cálculo de valor com tolerância");

        List<String> expectedList = Arrays.asList("A", "B", "C");
        List<String> actualList = Arrays.asList("C", "A", "B");
        AdvancedAssert.assertCollectionEquals(expectedList, actualList, "Coleções diferentes");

        Person p1 = new Person("João", 30);
        Person p2 = new Person("João", 30);
        AdvancedAssert.assertObjectEquals(p1, p2, "Objetos Pessoa diferentes");

        AdvancedAssert.assertTimeout(1000, () -> {
            try {
                Thread.sleep(500); // dentro do tempo
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }, "Execução demorou demais");

        System.out.println("Todos os testes passaram!");
    }
}
