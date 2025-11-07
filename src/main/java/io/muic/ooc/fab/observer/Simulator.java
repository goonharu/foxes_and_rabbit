package io.muic.ooc.fab.observer;


import io.muic.ooc.fab.status.Field;
import io.muic.ooc.fab.status.Location;
import io.muic.ooc.fab.animals.Actor;
import io.muic.ooc.fab.animals.AnimalType;
import io.muic.ooc.fab.view.FileLogger;
import io.muic.ooc.fab.view.SimulatorView;

import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.util.Random;
import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.logging.Logger;
import java.util.logging.Level;

public class Simulator {

    // Constants representing configuration information for the simulation.
    // The default width for the grid.
    private static final int DEFAULT_WIDTH = 120;
    // The default depth of the grid.
    private static final int DEFAULT_DEPTH = 80;

    // Lists of animals in the field.
    private List<Actor> actors;
    // The current state of the field.
    private Field field;
    // The current step of the simulation.
    private int step;
    // A graphical view of the simulation.
    private SimulatorView view;
    // List of Observers
    private final List<SimulationObserver> observers = new ArrayList<>();
    // Random generator
    private static final Random RANDOM = new Random();

    // to log error
    private static final Logger logger = Logger.getLogger(Simulator.class.getName());

    /**
     * Construct a simulation field with default size.
     */
    public Simulator() {
        this(DEFAULT_DEPTH, DEFAULT_WIDTH);
    }

    /**
     * Create a simulation field with the given size.
     *
     * @param depth Depth of the field. Must be greater than zero.
     * @param width Width of the field. Must be greater than zero.
     */
    public Simulator(int depth, int width) {
        if (width <= 0 || depth <= 0) {
            System.out.println("The dimensions must be >= zero.");
            System.out.println("Using default values.");
            depth = DEFAULT_DEPTH;
            width = DEFAULT_WIDTH;
        }

        actors = new ArrayList<>();
        field = new Field(depth, width);

        // Create a view of the state of each location in the field.
        view = new SimulatorView(depth, width);
        // no longer depends on rabbit and foxes individually
        for (AnimalType type : AnimalType.values()) {
            view.setColor(type.getActorClass(), type.getColor());
        }
        // You can have as many observers as you want
        addObserver(view);
        addObserver(new FileLogger("logs/population.csv"));
        view.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {
            }

            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }

            @Override
            public void windowClosed(WindowEvent e) {
            }

            @Override
            public void windowIconified(WindowEvent e) {
            }

            @Override
            public void windowDeiconified(WindowEvent e) {
            }

            @Override
            public void windowActivated(WindowEvent e) {
            }

            @Override
            public void windowDeactivated(WindowEvent e) {
            }
        });

        // Setup a valid starting point.
        reset();
    }

    // Observer methods
    public void addObserver(SimulationObserver obs) {
        if (obs != null) observers.add(obs);
    }

    // For fail-safe when you wanna remove observers
    public void removeObserver(SimulationObserver obs) {
        observers.remove(obs);
    }

    // Simulator no longer have direct connection to SimulatorView
    public void notifyObservers(int step, Field field) {
        for (SimulationObserver obs : observers) {
            try {
                obs.update(step, field);
            } catch (Exception e) {
                logger.log(Level.WARNING, "Observer Failed: " + obs.getClass().getSimpleName());
            }
        }
    }

    /**
     * Run the simulation from its current state for a reasonably long period
     * (4000 steps).
     */
    public void runLongSimulation() {
        simulate(4000);
    }

    /**
     * Run the simulation for the given number of steps. Stop before the given
     * number of steps if it ceases to be viable.
     *
     * @param numSteps The number of steps to run for.
     */
    public void simulate(int numSteps) {
        for (int step = 1; step <= numSteps && view.isViable(field); step++) {
            simulateOneStep();
            // delay(60);   // uncomment this to run more slowly
        }
    }

    /**
     * Run the simulation from its current state for a single step. Iterate over
     * the whole field updating the state of each fox and rabbit.
     */
    public void simulateOneStep() {
        step++;

        // Provide space for newborn animals.
        List<Actor> newActors = new ArrayList<>();
        // Let all animals act.
        for (Iterator<Actor> it = actors.iterator(); it.hasNext();) {
            Actor actor = it.next();
            actor.act(newActors);
            if (!actor.isAlive()) {
                it.remove();
            }
        }

        // Add the newly born animals to the main lists.
        actors.addAll(newActors);

        notifyObservers(step, field);
    }

    /**
     * Reset the simulation to a starting position.
     */
    public void reset() {
        step = 0;
        actors.clear();
        populate();

        // Show the starting state in the view.
        notifyObservers(step, field);
    }

    /**
     * Randomly populate the field with foxes and rabbits.
     */
    private void populate() {
        
        field.clear();
        for (int row = 0; row < field.getDepth(); row++) {
            for (int col = 0; col < field.getWidth(); col++) {
                Location location = new Location(row, col);

                for (AnimalType type : AnimalType.values()) {
                    if (RANDOM.nextDouble() <= type.getSpawnProbability()) {
                        Actor actor = type.create(field, location);
                        actors.add(actor);
                        break;
                    }
                }
            }
        }
    }

    /**
     * Pause for a given time.
     *
     * @param millisec The time to pause for, in milliseconds
     */
    private void delay(int millisec) {
        try {
            Thread.sleep(millisec);
        } catch (InterruptedException ie) {
            // wake up
        }
    }
}
