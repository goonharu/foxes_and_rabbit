package io.muic.ooc.fab;


abstract class Animal {

    // the field of the animal
    private Field field;
    // the position of the animal
    private Location location;
    // the age of the animal
    private int age;
    // whether the animal is alive or not
    private boolean alive;

    public Animal(Field field, Location location) {
        alive = true;
        this.field = field;
        this.location = location;
        age = 0;
    }

    protected void setAge(int age) {
        this.age = age;
    }

    protected int getAge() {
        return age;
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

    protected boolean isAlive() {
        return alive;
    }

    protected void setDead() {
        alive = false;
        if (location != null) {
            field.clear(getLocation());
            location = null;
            field = null;
        }
    }

    abstract public int getMaxAge();

    abstract public int getBreedingAge();

    abstract public double getBreedingProbability();

    abstract public int getMaxLitterSize();
}
