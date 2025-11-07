package io.muic.ooc.fab.status;

import io.muic.ooc.fab.animals.Animal;
import io.muic.ooc.fab.animals.AnimalType;

public class EcosystemCounts {

    private int rabbit;
    private int fox;
    private int tiger;


    public EcosystemCounts(int rabbit, int fox, int tiger) {
        this.rabbit = rabbit;
        this.fox = fox;
        this.tiger = tiger;
    }

    public int getRabbit() { return rabbit; }
    public int getFox() { return fox; }
    public int getTiger() { return tiger; }

    // count the population in the given field
    public static EcosystemCounts fromField(Field field) {
        int r = 0, f = 0, tig = 0;
        for (int row = 0; row < field.getDepth(); row++) {
            for (int col = 0; col < field.getWidth(); col++) {
                Object obj = field.getObjectAt(row, col);
                if (obj instanceof Animal) {
                    AnimalType t = AnimalType.fromClass(obj.getClass());
                    if (t == AnimalType.RABBIT) r++;
                    else if (t == AnimalType.FOX) f++;
                    else if (t == AnimalType.TIGER) tig++;
                }
            }
        }
        return new EcosystemCounts(r, f, tig);
    }

    @Override
    public String toString() {
        return "Rabbits = " + rabbit + ", Foxes = " + fox + ", Tigers = " + tiger;
    }
}
