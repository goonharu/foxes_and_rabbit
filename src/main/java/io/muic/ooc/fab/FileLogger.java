package io.muic.ooc.fab;

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;


public class FileLogger  implements SimulationObserver {

    private final File file;
    private final PrintWriter out;
    private boolean headerWritten = false;

    private final List<AnimalType> animalColumns;

    public FileLogger(String filePath) {
        try {
            this.file = new File(filePath);
            // ensure parent dir exists
            File parent = file.getParentFile();
            if (parent != null) parent.mkdirs();

            this.out = new PrintWriter(new BufferedWriter(new FileWriter(file, false)));

            // Filter only types whose class is an Animal (skip Hunter)
            this.animalColumns = Arrays.stream(AnimalType.values()).filter(t -> Animal.class.isAssignableFrom(t.getActorClass())).collect(Collectors.toUnmodifiableList());

            Runtime.getRuntime().addShutdownHook(new Thread(this::closeQuietly));
        } catch (IOException e) {
            throw new RuntimeException("Failed to open log file: " + filePath);
        }
    }
    @Override
    public void update(int step, Field field) {
        if (!headerWritten) {
            writeHeader();
            headerWritten = true;
        }

        // Count current populations by class
        Map<Class<?>, Integer> counts = new HashMap<>();
        for (int row = 0; row < field.getDepth(); row++) {
            for (int col = 0; col < field.getWidth(); col++) {
                Object obj = field.getObjectAt(row, col);
                if (obj instanceof Animal) {
                    counts.merge(obj.getClass(), 1, Integer::sum);
                }
            }
        }

        StringBuilder sb = new StringBuilder();
        sb.append(step);
        for (AnimalType t : animalColumns) {
            int c = counts.getOrDefault(t.getActorClass(), 0);
            sb.append(',').append(c);
        }
        out.println(sb.toString());
        out.flush();
    }

    private void writeHeader() {
        StringBuilder sb = new StringBuilder();
        sb.append("step");
        for (AnimalType t : animalColumns) {
            String name = t.getActorClass().getSimpleName();
            sb.append(',').append(name);
        }
        out.println(sb.toString());
        out.flush();
    }

    private void closeQuietly() {
        try {
            out.flush();
        } catch (Exception ignored) {}
        try {
            out.close();
        } catch (Exception ignored) {}
    }
}
