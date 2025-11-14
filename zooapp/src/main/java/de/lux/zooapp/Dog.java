package de.lux.zooapp;

public class Dog extends Animal {
    String dogBreed;
    public Dog(String animalName, int animalAge, String dogBreed) {
        super(animalName, animalAge);
        this.dogBreed = dogBreed;
    }

    public String animalSpeak() {
        return "Wuff";
    }
}
