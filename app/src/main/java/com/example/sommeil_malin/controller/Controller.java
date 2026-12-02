package com.example.sommeil_malin.controller;

import android.util.Log;

import com.example.sommeil_malin.model.Sommeil;

/**
 * CONTROLLER du pattern MVC  (package "controller")
 * -------------------------------------------------
 * Il joue le rôle d'intermédiaire entre la VUE et le MODÈLE :
 *   - la vue lui donne les valeurs saisies -> createSommeil(...)
 *   - il crée l'objet du modèle, qui fait le calcul
 *   - la vue récupère le résultat -> getHeureCoucher(), getMinuteCoucher()...
 */
public class Controller {

    // Attribut : le modèle (comme dans l'activité 4-2 du TP4)
    private Sommeil sommeil;

    /** Constructeur par défaut (demandé dans l'activité 4-2). */
    public Controller() {
    }

    /**
     * Initialise le modèle avec les propriétés saisies par l'utilisateur.
     * C'est la flèche "Update" : Vue --> Controller --> Model.
     */
    public void createSommeil(int heureReveil, int minuteReveil, int age, boolean isMorning) {
        Log.i("Information", "createSommeil : " + heureReveil + "h" + minuteReveil
                + " age=" + age + " matin=" + isMorning);
        sommeil = new Sommeil(heureReveil, minuteReveil, age, isMorning);
    }

    /** Flèche "Notify" : le Contrôleur renvoie le résultat du Modèle à la Vue. */
    public String getHeureCoucher() {
        return formater(sommeil.getHeureCoucher(), sommeil.getMinuteCoucher());
    }

    public String getHeureReveil() {
        return formater(sommeil.getHeureReveil(), sommeil.getMinuteReveil());
    }

    public int getNbCycles() {
        return sommeil.getNbCycles();
    }

    public Sommeil getSommeil() {
        return sommeil;
    }

    /** Formate deux entiers en "HH:mm" (exemple : 6 et 0 -> "06:00"). */
    private String formater(int heure, int minute) {
        return String.format("%02d:%02d", heure, minute);
    }
}
