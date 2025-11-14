package de.lux.zooapp;

import java.util.Scanner;
import com.google.gson.Gson;

public class Main {
    public static void main(String[] args) {
        Zoo zoo = new Zoo();

        zoo.addAnimal(new Dog("Beißer", 12, "Groß"));
        zoo.addAnimal(new Cat("Mina", 2, "black"));

        while (true) {
            while (true) {
                System.out.println("Tierart (Dog/Cat/Ausgabe)");
                Scanner eingabe = new Scanner(System.in);
                String art = eingabe.nextLine();
                if (art.equals("Dog")) {
                    System.out.println("Name?");
                    String name = eingabe.nextLine();
                    System.out.println("Alter?");
                    int age = eingabe.nextInt();
                    eingabe.nextLine();
                    System.out.println("Rasse?");
                    String rasse = eingabe.nextLine();
                    zoo.addAnimal(new Dog(name, age, rasse));
                } else if (art.equals("Cat")) {
                    System.out.println("Name?");
                    String name = eingabe.nextLine();
                    System.out.println("Alter?");
                    int age = eingabe.nextInt();
                    eingabe.nextLine();
                    System.out.println("Farbe?");
                    String farbe = eingabe.nextLine();
                    zoo.addAnimal(new Cat(name, age, farbe));
                } else if (art.equals("Ausgabe")) {
                    System.out.println(zoo.makeAllSpeak());
                    System.out.println(zoo.getAnimals());
                    break;
                } else {
                    System.out.println("Tierart nicht gefunden.");
                }
            }
        }
    }
}