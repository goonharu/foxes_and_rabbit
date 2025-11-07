package io.muic.ooc.fab.animals;


import io.muic.ooc.fab.status.Field;
import io.muic.ooc.fab.status.Location;

import java.util.Random;
import java.util.List;

public abstract class Animal extends Actor {

    // the field of the animal
    private Field field;
    // the position of the animal
    private Location location;
    // the age of the animal
    private int age;
    // whether the animal is alive or not
    private boolean alive;
    // random number generator for control breeding
    private static final Random rand = new Random();

    public Animal(Field field, Location location) {
        alive = true;
        this.field = field;
        this.location = location;
        age = 0;
    }

    protected Random getRandom() {
        return rand;
    }

    protected Field getField() {
        return field;
    }

    protected Location getLocation() {
        return location;
    }

    protected void setLocation(Location newLocation) {
        if (location != null) {
            field.clear(location);
        }
        location = newLocation;
        field.place(this, newLocation);
    }

    @Override
    public boolean isAlive() {
        return alive;
    }

    @Override
    public void setDead() {
        alive = false;
        if (location != null) {
            field.clear(getLocation());
            location = null;
            field = null;
        }
    }

    protected void setAge(int age) {
        this.age = age;
    }

    protected int getAge() {
        return age;
    }


    protected boolean canBreed() {
        return getAge() >= getBreedingAge();
    }

    protected void incrementAge() {
        setAge(getAge() + 1);
        if (getAge() > getMaxAge()) {
            setDead();
        }
    }

    protected int breed() {
        int births = 0;
        if (canBreed() && rand.nextDouble() <= getBreedingProbability()) {
            births = rand.nextInt(getMaxLitterSize()) + 1;
        }
        return births;
    }

    abstract public int getMaxAge();

    abstract public int getBreedingAge();

    abstract public double getBreedingProbability();

    abstract public int getMaxLitterSize();

    abstract public void act(List<Actor> newAnimals);
}
