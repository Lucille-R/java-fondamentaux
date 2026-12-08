package com.ada.spedev.lucille.poo.playlist;

import java.util.ArrayList;
import java.util.List;

public class Album {
    // Attributs :
    private final String title;
    private final Artist artist;
    private final List<Song> songs = new ArrayList<>();

    // Constructeur :
    public Album(String title, Artist artist) {
        this.title = title;
        this.artist = artist;
    }

    // Méthodes :
    // => Retourne le titre de l'album :
    public String getTitle() {
        return title;
    }

    // => Ajoute des chansons à l'album, seulement si l'artiste correspond :
    public void addSong(Song song) {
        if (song.getArtist() != this.artist) {
            throw new IllegalArgumentException("Ajout refusé : " + song.getTitle() + " n'est pas de " + this.artist.getName());
        }
        songs.add(song);
    }

    // => Retourne le nombre de chansons :
    public int size() {
        return songs.size();
    }

    // => Affiche les informations de l'album :
    public void printAlbum() {
        System.out.println("Album : " + getTitle());
        System.out.println("Artiste : " + artist.getName());
        System.out.println("Nombre de chanson(s) : " + size());
        System.out.println("Liste des chansons :");
        for (Song song : songs) {
            System.out.println(song.getInformation());
        }
    }

}
