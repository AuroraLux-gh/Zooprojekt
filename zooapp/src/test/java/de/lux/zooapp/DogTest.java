package de.lux.zooapp;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DogTest {
    @Test
    public void dogTest() {
        Dog dog = new Dog("Beißer", 85, "Schwarz");
        assertEquals("Beißer", dog.animalName);
    }
}
