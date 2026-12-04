package com.ada.spedev.lucille.poo.playlist;

public class Song {
    // Attributs :
    private final String title;
    private final int durationSeconds;
    private final Artist artist; // Un attribut qui est un objet

    // Constructeur :
    public Song(String title, int durationSeconds, Artist artist) {
        this.title = title;
        this.durationSeconds = durationSeconds;
        this.artist = artist;
    }

    // Méthodes :
    public String getTitle() { return title; }

    public int getDurationSeconds() {
        return durationSeconds;
    }

    public Artist getArtist() {
        return artist;
    }

    public static String format(int seconds) { // 'static' car elle n'utilise aucun attribut, elle travaille seulement avec le nb qu'on lui donne
        return seconds / 60 + ":" + String.format("%02d", seconds % 60);
    }

    public String getInformation() {
        return title + " - " + artist.getName() + " (" + format(durationSeconds) + ")";
    }
}
