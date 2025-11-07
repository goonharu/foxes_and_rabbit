package io.muic.ooc.fab.animals;

import io.muic.ooc.fab.status.Field;
import io.muic.ooc.fab.status.Location;

import java.util.List;


// I can create another abstract for predator?
public class Fox extends Animal {
    // Characteristics shared by all foxes (class variables).

    // The age at which a fox can start to breed.
    private static final int BREEDING_AGE = 15;
    // The age to which a fox can live.
    private static final int MAX_AGE = 150;
    // The likelihood of a fox breeding.
    private static final double BREEDING_PROBABILITY = 0.08;
    // The maximum number of births.
    private static final int MAX_LITTER_SIZE = 2;
    // Individual characteristics (instance fields).
    // The fox's food level, which is increased by eating rabbits.
    private int foodLevel;

    /**
     * Create a fox. A fox can be created as a new born (age zero and not
     * hungry) or with a random age and food level.
     *
     * @param randomAge If true, the fox will have random age and hunger level.
     * @param field The field currently occupied.
     * @param location The location within the field.
     */
    public Fox(boolean randomAge, Field field, Location location) {
        // constructor from the parent class - Animal
        super(field, location);
        setLocation(location);
        // no longer needs the foodvalueperkill constant in this fox class anymore
        int maxFood = AnimalType.FOX.getFoodValuePerKill();
        if (randomAge) {
            setAge(getRandom().nextInt(getMaxAge()));
            foodLevel = getRandom().nextInt(Math.max(1, maxFood));
        } else {
            // leave age at 0
            foodLevel = getRandom().nextInt(Math.max(1, maxFood));
        }
    }

    /**
     * This is what the fox does most of the time: it hunts for rabbits. In the
     * process, it might breed, die of hunger, or die of old age.
     *
     * @param newFoxes A list to return newly born foxes.
     */
    @Override
    public void act(List<Actor> newFoxes) {
        incrementAge();
        incrementHunger();
        if (isAlive()) {
            giveBirth(newFoxes);
            // Move towards a source of food if found.
            Location newLocation = findFood();
            if (newLocation == null) {
                // No food found - try to move to a free location.
                newLocation = getField().freeAdjacentLocation(getLocation());
            }
            // See if it was possible to move.
            if (newLocation != null) {
                setLocation(newLocation);
            } else {
                // Overcrowding.
                setDead();
            }
        }
    }

    /**
     * Make this fox more hungry. This could result in the fox's death.
     */
    private void incrementHunger() {
        foodLevel--;
        if (foodLevel <= 0) {
            setDead();
        }
    }

    /**
     * Look for rabbits adjacent to the current location. Only the first live
     * rabbit is eaten.
     *
     * @return Where food was found, or null if it wasn't.
     */
    // No longer specific to rabbit. As long as the animal is inside the preyType, the fox can eat it
    private Location findFood() {
        for (Location where: getField().adjacentLocations(getLocation())) {
            Object obj = getField().getObjectAt(where);
            if (obj instanceof Animal) {
                Animal prey = (Animal) obj;
                if (prey.isAlive()) {
                    // Determine the prey's AnimalType
                    AnimalType preyType = AnimalType.fromClass(prey.getClass());
                    // Determine whether the fox can eat this animal type
                    if (preyType != null && AnimalType.FOX.getPreyTypes().contains(preyType)) {
                        prey.setDead();
                        foodLevel = AnimalType.FOX.getFoodValuePerKill();
                        return where;
                    }
                }
            }
        }
        return null;
    }

    /**
     * Check whether or not this fox is to give birth at this step. New births
     * will be made into free adjacent locations.
     *
     * @param newFoxes A list to return newly born foxes.
     */
    private void giveBirth(List<Actor> newFoxes) {
        // New foxes are born into adjacent locations.
        // Get a list of adjacent free locations.
        List<Location> free = getField().getFreeAdjacentLocations(getLocation());
        int births = breed();
        for (int b = 0; b < births && free.size() > 0; b++) {
            Location loc = free.remove(0);
            Fox young = new Fox(false, getField(), loc);
            newFoxes.add(young);
        }
    }


    @Override
    public int getMaxAge() {
        return MAX_AGE;
    }

    @Override
    public int getBreedingAge() {
        return BREEDING_AGE;
    }

    @Override
    public double getBreedingProbability() {
        return BREEDING_PROBABILITY;
    }

    @Override
    public int getMaxLitterSize() {
        return MAX_LITTER_SIZE;
    }
}
