package io.muic.ooc.fab;

import java.util.List;

public class Hunter extends Actor {

    private Field field;
    private Location location;


    public Hunter(Field field, Location location) {
        this.field = field;
        setLocation(location);
    }

    @Override
    public void act(List<Actor> newActors) {
        for (Location where : field.adjacentLocations(location)) {
            Object obj = field.getObjectAt(where);
            if (obj instanceof Animal) {
                Animal prey = (Animal) obj;
                if (prey.isAlive()) {
                    prey.setDead();
                }
            }
        }
    }

    private void setLocation(Location newLocation) {
        if(location != null) {
            field.clear(location);
        }
        location = newLocation;
        field.place(this, newLocation);
    }
}
