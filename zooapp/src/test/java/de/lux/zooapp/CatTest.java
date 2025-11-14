package de.lux.zooapp;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CatTest {
    @Test
    public void speakTest() {
        Cat mia = new Cat("mia", 5, "braun");
        assertEquals("Meow", mia.animalSpeak());
    }


}
