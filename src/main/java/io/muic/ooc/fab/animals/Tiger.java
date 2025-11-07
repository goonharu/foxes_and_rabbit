package io.muic.ooc.fab.animals;

import io.muic.ooc.fab.status.Field;
import io.muic.ooc.fab.status.Location;

import java.util.List;

public class Tiger extends Animal {
    // Reflect most characteristics of the fox class

    // The age at which a tiger can start to breed
    // Since tigers can eat both fox and rabbits, I will set the age of breed a bit higher
    private static final int BREEDING_AGE = 17;

    // The age to which a tiger can live.
    private static final int MAX_AGE = 130;

    // The likelihood of a tiger breeding.
    private static final double BREEDING_PROBABILITY = 0.03;

    // The maximum number of births
    private static final int MAX_LITTER_SIZE = 1;

    // The fox's food level, which is increase by eating rabbits and foxes.
    private int foodlevel;


    public Tiger(boolean randomAge, Field field, Location location) {
        super(field, location);
        setLocation(location);

        int maxFood = AnimalType.TIGER.getFoodValuePerKill();
        if (randomAge) {
            setAge(getRandom().nextInt(getMaxAge()));
            foodlevel = getRandom().nextInt(Math.max(1, maxFood));
        } else {
            foodlevel = getRandom().nextInt(Math.max(1, maxFood));
        }
    }

    @Override
    public void act(List<Actor> newTigers) {
        incrementAge();
        incrementHunger();
        if (isAlive()) {
            giveBirth(newTigers);
            // Move towards a source of food if found.
            Location newLocation = findFood();
            if (newLocation == null) {
                // No food - try to move to a free location.
                newLocation = getField().freeAdjacentLocation(getLocation());
            }
            // See if it was possible to move
            if (newLocation != null) {
                setLocation(newLocation);
            } else {
                setDead(); // overcrowding
            }
        }
    }

    private void incrementHunger() {
        foodlevel--;
        if(foodlevel <= 0) {
            setDead();
        }
    }

    private Location findFood() {
        for (Location where: getField().adjacentLocations(getLocation())) {
            Object obj = getField().getObjectAt(where);
            if (obj instanceof Animal) {
                Animal prey = (Animal) obj;
                if (prey.isAlive()) {
                    AnimalType preyType = AnimalType.fromClass(prey.getClass());
                    if (preyType != null && AnimalType.TIGER.getPreyTypes().contains(preyType)) {
                        prey.setDead();
                        foodlevel = AnimalType.TIGER.getFoodValuePerKill();
                        return where;
                    }
                }
            }
        }
        return null;
    }

    private void giveBirth(List<Actor> newTiger) {
        // New tigers are born into adjacent locations.
        // Get a list of adjacent free locations.
        List<Location> free = getField().getFreeAdjacentLocations(getLocation());
        int births = breed();
        for (int b = 0; b < births && free.size() > 0; b++) {
            Location loc = free.remove(0);
            Tiger young = new Tiger(false, getField(), loc);
            newTiger.add(young);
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
