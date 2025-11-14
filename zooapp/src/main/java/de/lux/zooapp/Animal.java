package de.lux.zooapp;

public abstract class Animal {
    String animalName;
    int animalAge;

    public Animal(String animalName, int animalAge) {
        this.animalName = animalName;
        this.animalAge = animalAge;
    }
    public String getAnimalName() {
        return animalName;
    }
    public abstract String animalSpeak();
}
