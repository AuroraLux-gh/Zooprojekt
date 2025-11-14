package de.lux.zooapp;
import java.util.ArrayList;
import de.lux.zoo.TextFormatter;
import org.w3c.dom.Text;

public class Zoo {
    String speakOutput = "";
    int MIN = 0;
    ArrayList<Animal> animals = new ArrayList<Animal>();


    public ArrayList addAnimal(Animal animalEntity) {
        animals.add(animalEntity);
        return animals;
    }

    public ArrayList<Animal> getAnimals() {
        return new ArrayList<>(animals);
    }

    public String makeAllSpeak() {
        for (int counter = MIN; counter < animals.size(); counter++) {
            speakOutput += animals.get(counter).getAnimalName();
            speakOutput += "\nmacht ";
            speakOutput += TextFormatter.shout(animals.get(counter).animalSpeak());
            speakOutput += "\n";
        }

        return speakOutput;
    }
}
