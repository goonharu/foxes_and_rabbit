package io.muic.ooc.fab.observer;

import io.muic.ooc.fab.status.Field;

public interface SimulationObserver {
    void update(int step, Field field);
}
