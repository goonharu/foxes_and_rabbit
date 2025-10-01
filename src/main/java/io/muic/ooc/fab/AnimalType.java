package io.muic.ooc.fab;

import java.awt.Color;
import java.util.Set;

public enum AnimalType {
    // I can now add as many animals as I want here with different initiation - color, spawnProbability, the species, preyType, foodvalueperkill
    RABBIT(Rabbit.class, Color.ORANGE, 0.08, (field, location) -> new Rabbit(true, field, location), Set.of(), 0),
    FOX(Fox.class, Color.BLUE, 0.02, (field, location) -> new Fox(true, field, location), Set.of(RABBIT), 9),
    TIGER(Tiger.class, Color.RED, 0.005, (field, location) -> new Tiger(true,field, location), Set.of(RABBIT, FOX), 10);

    private final Class<? extends Animal> animalClass;
    private final Color color;
    private final double spawnProbability;
    private final AnimalFactory factory;
    private final Set<AnimalType> preyTypes;
    private final int foodValuePerKill;

    AnimalType(Class<? extends Animal> animalClass, Color color, double spawnProbability, AnimalFactory factory, Set<AnimalType> preyTypes, int foodValuePerKill) {
        this.animalClass = animalClass;
        this.color = color;
        this.spawnProbability = spawnProbability;
        this.factory = factory;
        this.preyTypes = preyTypes;
        this.foodValuePerKill = foodValuePerKill;
    }

    public Set<AnimalType> getPreyTypes() {
        return preyTypes;
    }

    public int getFoodValuePerKill() {
        return foodValuePerKill;
    }

    public Class<? extends Animal> getAnimalClass() {
        return animalClass;
    }

    public Color getColor() {
        return color;
    }

    public double getSpawnProbability() {
        return spawnProbability;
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
