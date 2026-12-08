package com.ada.spedev.lucille.poo.playlist;

import java.util.ArrayList;
import java.util.List;

public class Playlist {
    // Attributs :
    private final String name;
    private final List<Song> songs = new ArrayList<>();

    // Constructeur :
    public Playlist(String name) {
        this.name = name;
    }

    // Méthodes :
    // => Retourne le nom de la playlist :
    public String getName() {
        return name;
    }

    // => Ajoute un song à la playlist :
    public void add(Song song) {
        songs.add(song);
    }

    // => Affiche les informations de chaque song :
    public void printSongs() {
        for (Song song : songs) {
            System.out.println(song.getInformation());
        }
    }

    // => Retourne le nombre de song :
    public int size() {
        return songs.size();
    }

    // => Retourne la durée totale de la playlist :
    public String getTotalDuration() {
        int total = 0;
        for (Song song : songs) {
            total += song.getDurationSeconds();
        }
        return Song.format(total);
    }

    // => Retourne tous les song d'un artiste :
    public List<String> songsBy(Artist artist) {
        List<String> titles = new ArrayList<>();
        for (Song song : songs) {
            if (song.getArtist() == artist) {
                titles.add(song.getTitle());
            }
        }
        return titles;
    }

    // => Retourne le song le plus long :
    public Song longest() {
        Song longestSong = songs.getFirst();
        for (Song song : songs) {
            if (song.getDurationSeconds() > longestSong.getDurationSeconds()) {
                longestSong = song;
            }
        }
        return longestSong;
    }

    // => Retourne une copie non modifiable de la liste des chansons :
    public List<Song> getSongs() {
        return List.copyOf(songs);
    }
}
