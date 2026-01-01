package software.ulpgc.kata1;

import java.time.LocalDate;

public class Main {
    static void main() {
        Person person = new Person("Pepe", LocalDate.of(2022, 2, 2));
        System.out.println(person);
    }
}
