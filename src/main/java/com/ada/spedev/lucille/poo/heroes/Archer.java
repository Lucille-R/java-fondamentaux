package com.ada.spedev.lucille.poo.heroes;

public class Archer implements Hero {
    private final String name;
    private final int arrowCount; // nb de flèches

    public Archer(String name, int arrowCount) {
        this.name = name;
        this.arrowCount = arrowCount;
    }

    @Override
    public String getName() {
        return name;
    }

    // L'archer inflige 4 dégâts par flèche
    @Override
    public int attack() {
        return arrowCount * 4;
    }
}
