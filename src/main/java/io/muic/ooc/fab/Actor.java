package io.muic.ooc.fab;

import java.util.List;

public abstract class Actor {

    public Actor() {
        //
    }

    abstract protected void act(List<Actor> newActors);

    abstract protected boolean isAlive();
}
