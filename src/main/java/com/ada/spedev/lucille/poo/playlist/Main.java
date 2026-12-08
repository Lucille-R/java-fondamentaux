package com.ada.spedev.lucille.poo.playlist;

import java.util.List;

public class Main {
    static void main() {
        Artist queen = new Artist("Queen");
        Artist stromae = new Artist("Stromae");

        Song bohemianRhapsody = new Song("Bohemian Rhapsody", 355, queen);
        Song dontStopMeNow = new Song("Don't Stop Me Now", 209, queen);
        Song papaoutai = new Song("Papaoutai", 232, stromae);
        Song formidable = new Song("Formidable", 213, stromae);

        Playlist playlist = new Playlist("My Playlist");
        playlist.add(bohemianRhapsody);
        playlist.add(dontStopMeNow);
        playlist.add(papaoutai);

        System.out.println("--- Avant le renommage ---");
        playlist.printSongs();

        queen.rename("Queen + Adam Lambert");
        System.out.println("--- Après le renommage ---");
        playlist.printSongs();

        Artist otherQueen = new Artist("Queen + Adam Lambert");

        System.out.println();
        System.out.println(playlist.getName());
        System.out.println("Nombre de chanson(s) : " + playlist.size());
        System.out.println("Durée totale : " + playlist.getTotalDuration());
        System.out.println("Titre(s) de Queen : " + playlist.songsBy(queen).size());
        System.out.println("La plus longue : " + playlist.longest().getTitle());
        System.out.println("Titre(s) de otherQueen : " + playlist.songsBy(otherQueen).size());
        System.out.println();

        try {
            playlist.getSongs().clear();
        } catch (UnsupportedOperationException exception) {
            System.out.println("clear() refusé : la liste renvoyée par getSongs() est non modifiable");
        }
        System.out.println("--- Après List.copyOf ---");
        System.out.println("Nombre de chanson(s) : " + playlist.size());
        System.out.println();

        Album racineCarree = new Album("Racine carrée", stromae);
        List<Song> songsToAdd = List.of(papaoutai, formidable, bohemianRhapsody);
        for (Song song : songsToAdd) {
            try {
                racineCarree.addSong(song);
            } catch (IllegalArgumentException exception) {
                System.out.println(exception.getMessage());
            }
        }
        racineCarree.printAlbum();
    }
}
