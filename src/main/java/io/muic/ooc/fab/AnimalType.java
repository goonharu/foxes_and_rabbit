package io.muic.ooc.fab;

import java.awt.*;

public enum AnimalType {
    // The probability that a rabbit will be created in any given position.
    // The probability that a fox will be created in any given grid position.
    RABBIT(Rabbit.class, Color.ORANGE, 0.08, (field, location) -> new Rabbit(true, field, location)),
    FOX(Fox.class, Color.BLUE, 0.02, (field, location) -> new Fox(true, field, location));

    private final Class<? extends Animal> animalClass;
    private final Color color;
    private final double breedProbability;
    private final AnimalFactory factory;

    AnimalType(Class<? extends Animal> animalClass, Color color, double breedProbability, AnimalFactory factory) {
        this.animalClass = animalClass;
        this.color = color;
        this.breedProbability = breedProbability;
        this.factory = factory;

    }

    public Class<? extends Animal> getAnimalClass() {
        return animalClass;
    }

    public Color getColor() {
        return color;
    }

    public double getBreedProbability() {
        return breedProbability;
    }

    public Animal create(Field field, Location location) {
        return factory.create(field, location);
    }

    public static AnimalType fromClass(Class<?> type) {
        for (AnimalType t : values()) {
            if (t.animalClass.equals(type)) return t;
        }
        return null;
    }

    public interface AnimalFactory {
        Animal create(Field field, Location location);
    }
}
