package io.muic.ooc.fab;

abstract class Animal {

    private int age;

    public Animal() {
        age = 0;
    }

    protected void setAge(int age) {
        this.age = age;
    }

    protected int getAge() {
        return age;
    }

    abstract public int getMaxAge();

    abstract public int getBreedingAge();
}
