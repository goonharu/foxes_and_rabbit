package io.muic.ooc.fab.animals;

import io.muic.ooc.fab.status.EcosystemCounts;
import io.muic.ooc.fab.status.Field;
import io.muic.ooc.fab.status.Location;

import java.util.List;
import java.util.Objects;


public class Hunter extends Actor {

    private Field field;
    private final HunterConfig cfg;
    private Location location;
    private HunterMode mode = HunterMode.IDLE;

    // Default constructor
    public Hunter(Field field, Location location) {
        this(field, location, HunterConfig.baseline());
    }

    // For custom hunterconfig
    public Hunter(Field field, Location location, HunterConfig config) {
        this.field = Objects.requireNonNull(field, "field must not be null");
        this.cfg = Objects.requireNonNull(config, "config must not be null");
        setLocation(location);
    }

    public HunterMode getMode() {
        return mode;
    }

    @Override
    public void act(List<Actor> newActors) {

        // Compute the populations and switch modes accordingly.
        EcosystemCounts counts = EcosystemCounts.fromField(field);
        updateMode(counts);

        switch (mode) {
            // balance the tiger population
            case CULL_TIGERS: {
                Location target = findAdjacentOfType(AnimalType.TIGER);
                if (target != null) {
                    killAt(target);
                    return;
                }
                break;
            }
            // balance the fox population
            case CULL_FOXES: {
                Location target = findAdjacentOfType(AnimalType.FOX);
                if (target != null) {
                    killAt(target);
                    return;
                }
                break;
            }
            case IDLE:
                break;
        }

        // wander if the hunter is in IDLE
        Location wander = field.freeAdjacentLocation(location);
        if (wander != null) setLocation(wander);
    }

    // --- Mode / balance logic ---

    private void updateMode(EcosystemCounts c) {
        switch(mode) {
            case IDLE:
                // cull Animals based on the ecosystem
                if (c.getFox() <= cfg.getFoxMinEnterCull() && c.getTiger() >= cfg.getTigerMaxEnterCull()) {
                    mode = HunterMode.CULL_TIGERS;
                } else if (c.getRabbit() <= cfg.getRabbitMinEnterCull() && c.getFox() >= cfg.getFoxMaxEnterCull()) {
                    mode = HunterMode.CULL_FOXES;
                }
                break;

            case CULL_TIGERS:
                if (c.getFox() >= cfg.getFoxMinExitCull() || c.getTiger() <= cfg.getTigerMaxExitCull()) {
                    mode = HunterMode.IDLE;
                }
                break;

            case CULL_FOXES:
                if (c.getRabbit() >= cfg.getRabbitMinExitCull() || c.getFox() <= cfg.getFoxMaxExitCull()) {
                    mode = HunterMode.IDLE;
                }
                break;
        }
    }

    private Location findAdjacentOfType(AnimalType targetType) {
        for (Location where : field.adjacentLocations(location)) {
            Object obj = field.getObjectAt(where);
            if (obj instanceof Animal) {
                AnimalType t = AnimalType.fromClass(obj.getClass());
                if (t == targetType) return where;
            }
        }
        return null;
    }

    private void killAt(Location target) {
        Object obj = field.getObjectAt(target);
        if (obj instanceof Animal) {
            Animal prey = (Animal) obj;
            prey.setDead();
            setLocation(target); // move into cleared cell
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
