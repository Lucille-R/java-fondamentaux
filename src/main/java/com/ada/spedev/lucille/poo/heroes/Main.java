package com.ada.spedev.lucille.poo.heroes;

public class Main {
    static void main() {
        Hero conan = new Warrior("Conan", 12);
        Hero merlin = new Mage("Merlin", 9);
        Hero robin = new Archer("Robin", 5);

        Team team = new Team();
        team.add(conan);
        team.add(merlin);
        team.add(robin);

        team.printAttacks();
        int total = team.totalDamage();
        System.out.println("Dégâts de l'équipe : " + total);
        String strongest = team.strongest().getName();
        System.out.println("Le plus fort : " + strongest);
    }
}
