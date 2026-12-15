package software.ulpgc.katas;

import java.time.LocalDate;
import java.time.Period;

public record Person(String name, LocalDate birthday) {
    public Person {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }
        if (birthday == null || birthday.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Fecha de nacimiento inválida");
        }
    }

    public int ageAt(LocalDate date) {
        return Period.between(birthday, date).getYears();
    }

    public int age() {
        return ageAt(LocalDate.now());
    }
}