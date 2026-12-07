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
    public String getName() {
        return name;
    }

    public void add(Song song) {
        songs.add(song);
    }

    public void printSongs() {
        for (Song song : songs) {
            System.out.println(song.getInformation());
        }
    }

    public int size() {
        return songs.size();
    }

    public String getTotalDuration() {
        int total = 0;
        for (Song song : songs) {
            total += song.getDurationSeconds();
        }
        return Song.format(total);
    }

    public List<String> songsBy(Artist artist) {
        List<String> titles = new ArrayList<>();
        for (Song song : songs) {
            if (song.getArtist() == artist) {
                titles.add(song.getTitle());
            }
        }
        return titles;
    }

    public Song longest() {
        Song longestSong = songs.getFirst();
        for (Song song : songs) {
            if (song.getDurationSeconds() > longestSong.getDurationSeconds()) {
                longestSong = song;
            }
        }
        return longestSong;
    }
}
