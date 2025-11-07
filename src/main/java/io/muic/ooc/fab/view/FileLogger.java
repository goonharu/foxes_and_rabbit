package io.muic.ooc.fab.view;

import io.muic.ooc.fab.animals.Animal;
import io.muic.ooc.fab.animals.AnimalType;
import io.muic.ooc.fab.status.EcosystemCounts;
import io.muic.ooc.fab.status.Field;
import io.muic.ooc.fab.observer.SimulationObserver;

import java.io.*;
import java.util.*;
import java.util.logging.Logger;
import java.util.logging.Level;
import java.util.stream.Collectors;

public class FileLogger implements SimulationObserver, Closeable {

    private final PrintWriter out;
    private boolean headerWritten = false;
    private static final Logger LOGGER = Logger.getLogger(FileLogger.class.getName());
    private final List<AnimalType> animalColumns;

    public FileLogger(String filePath) {
        this(createWriter(filePath),
                Arrays.stream(AnimalType.values())
                        .filter(t -> Animal.class.isAssignableFrom(t.getActorClass()))
                        .collect(Collectors.toList()));
    }

    public FileLogger(Writer writer, List<AnimalType> animalColumns) {
        this.out = new PrintWriter(new BufferedWriter(Objects.requireNonNull(writer, "writer")));
        this.animalColumns = Collections.unmodifiableList(new ArrayList<>(animalColumns));
    }

    private static Writer createWriter(String filePath) {
        try {
            File f = new File(filePath);
            // ensure parent dir exists
            File parent = f.getParentFile();
            if (parent != null) parent.mkdirs();

            // overwrite each run; pass 'true' to append
            return new FileWriter(f, false);
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Failed to open log file: " + filePath, e);
            throw new IllegalStateException("Logger cannot continue without a file", e);
        }
    }

    @Override
    public void update(int step, Field field) {
        if (!headerWritten) {
            writeHeader();
            headerWritten = true;
        }

        // Shared Counter from EcosystemCount
        EcosystemCounts c = EcosystemCounts.fromField(field);

        StringBuilder row = new StringBuilder().append(step);
        for (AnimalType t : animalColumns) {
            int value;
            switch (t) {
                case RABBIT: value = c.getRabbit(); break;
                case FOX: value = c.getFox(); break;
                case TIGER: value = c.getTiger(); break;
                default: value = 0; break;
            }
            row.append(',').append(value);
        }
        out.println(row.toString());
        out.flush();
    }

    private void writeHeader() {
        StringBuilder header = new StringBuilder("step");
        for (AnimalType t : animalColumns) {
            header.append(',').append(t.getActorClass().getSimpleName());
        }
        out.println(header.toString());
        out.flush();
    }


    @Override
    public void close() {
        try { out.flush(); } catch (Exception ignored) {}
        out.close();
    }
}
