package de.lux.zooapp;

public class Cat extends Animal {
    String catColor;
    public Cat(String animalName, int animalAge, String catColor) {
        super(animalName, animalAge);
        this.catColor = catColor;
    }

    public String animalSpeak() {
        return "Meow";
    }
}
