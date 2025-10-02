package io.muic.ooc.fab;

import java.util.List;

public abstract class Actor {
    private boolean alive = true;

    public Actor() {
        //
    }

    abstract protected void act(List<Actor> newActors);

    protected boolean isAlive() { return alive; }

    protected void setDead() { alive = false; }
}
