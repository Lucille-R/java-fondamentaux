package com.ada.spedev.lucille.poo.playlist;

public class Main {
    static void main() {
        Artist queen = new Artist("Queen");
        Artist stromae = new Artist("Stromae");

        Song bohemianRhapsody = new Song("Bohemian Rhapsody", 355, queen);
        Song dontStopMeNow = new Song("Don't Stop Me Now", 209, queen);
        Song papaoutai = new Song("Papaoutai", 232, stromae);

        Playlist playlist = new Playlist("My Playlist");
        playlist.add(bohemianRhapsody);
        playlist.add(dontStopMeNow);
        playlist.add(papaoutai);

        System.out.println(playlist.getName());
        System.out.println("Nombre de chansons : " + playlist.size());
        System.out.println("Durée totale : " + playlist.getTotalDuration());
        System.out.println("Titre(s) de Queen : " + playlist.songsBy(queen));
        System.out.println("La plus longue : " + playlist.longest().getTitle());
    }
}
