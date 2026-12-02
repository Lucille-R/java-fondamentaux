package com.ada.spedev.lucille.poo.heroes;

import java.util.ArrayList;
import java.util.List;

public class Team {
    // Attribut :
    private final List<Hero> heroes = new ArrayList<>();

    // Méthodes :
    public void add(Hero hero) {
        heroes.add(hero);
    }

    public int totalDamage() {
        int total = 0;
        for (Hero hero : heroes) {
            total += hero.attack();
        }
        return total;
    }

    public Hero strongest() {
        Hero strongestFound = heroes.get(0);
        for (Hero hero : heroes) {
            if (hero.attack() > strongestFound.attack()) {
                strongestFound = hero;
            }
        }
        return strongestFound;
    }

    public void printAttacks() {
        for (Hero hero : heroes) {
            System.out.println(hero.getName() + " inflige " + hero.attack() + " dégâts");
        }
    }
}
