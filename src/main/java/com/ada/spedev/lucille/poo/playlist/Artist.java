package com.ada.spedev.lucille.poo.playlist;

public class Artist {
    // Attribut :
    private String name; // pas de 'final' : le nom de l'artiste pourra donc changer après la création de l'objet

    // Constructeur : il reçoit un nom et le range dans l'attribut
    // 'this.name' désigne l'attribut de l'objet, et 'name' tout seul le paramètre reçu ('this' sert à les distinguer)
    public Artist(String name) {
        this.name = name;
    }

    // Méthode :
    // ici : un getter (méthode dont le seul rôle est de renvoyer la valeur d'un attribut)
    public String getName() {
        return name;
    }

    public void rename(String newName) {
        this.name = newName;
    }
}
