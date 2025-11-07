package io.muic.ooc.fab.animals;

import java.util.List;

public abstract class Actor {
    private boolean alive = true;

    public Actor() {
        //
    }

    abstract public void act(List<Actor> newActors);

    public boolean isAlive() { return alive; }

    public void setDead() { alive = false; }
}
