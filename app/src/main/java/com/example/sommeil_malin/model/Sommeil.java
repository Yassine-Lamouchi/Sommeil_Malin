package com.example.sommeil_malin.model;

import android.content.Context;

import com.example.sommeil_malin.R;

/**
 * MODEL du pattern MVC  (package "model")
 * ---------------------------------------
 * La classe Sommeil contient les DONNÉES de l'application et la logique de calcul.
 * Règle du sommeil utilisée : un cycle de sommeil dure 90 minutes et
 * il faut environ 15 minutes pour s'endormir.
 *
 *      heureCoucher = heureReveil - (nbCycles x 90 min) - 15 min
 *
 * Nombre de cycles conseillé selon l'âge (structure if / else if du TP3) :
 *      moins de 6 ans  -> 6 cycles  (9 heures)
 *      6 à 12 ans      -> 6 cycles  (9 heures)
 *      13 à 17 ans     -> 6 cycles  (9 heures)
 *      18 à 64 ans     -> 5 cycles  (7 h 30)
 *      65 ans et plus  -> 5 cycles  (7 h 30)
 *
 * Relation MVC :  Controller --createSommeil()--> Sommeil
 *                 Sommeil --getHeureCoucher()----> Controller --notify--> Vue
 */
public class Sommeil {

    // Attributs = les données saisies par l'utilisateur
    private int heureReveil;      // 0 -> 23
    private int minuteReveil;     // 0, 10, 20, 30, 40, 50
    private int age;              // 5 -> 80
    private boolean isMorning;    // true = du matin, false = du soir

    // Attributs = les résultats calculés
    private int heureCoucher;
    private int minuteCoucher;
    private int nbCycles;
    private String conseil;

    public Sommeil(int heureReveil, int minuteReveil, int age, boolean isMorning) {
        this.heureReveil = heureReveil;
        this.minuteReveil = minuteReveil;
        this.age = age;
        this.isMorning = isMorning;
        calculer();
    }

    /** Calcule l'heure de coucher, le nombre de cycles et le conseil. */
    private void calculer() {
        // 1. Nombre de cycles conseillé selon l'âge
        if (age < 18) {
            nbCycles = 6;
        } else {
            nbCycles = 5;
        }

        // 2. Durée totale à retirer, en minutes
        int dureeTotale = nbCycles * 90 + 15;

        // 3. Conversion de l'heure de réveil en minutes depuis minuit, puis soustraction
        int minutesReveil = heureReveil * 60 + minuteReveil;
        int minutesCoucher = minutesReveil - dureeTotale;

        // 4. Si on passe avant minuit, on ajoute 24 h (1440 minutes)
        if (minutesCoucher < 0) {
            minutesCoucher = minutesCoucher + 1440;
        }

        // 5. Une personne "du soir" se couche 30 minutes plus tard
        if (!isMorning) {
            minutesCoucher = minutesCoucher + 30;
            if (minutesCoucher >= 1440) {
                minutesCoucher = minutesCoucher - 1440;
            }
        }

        // 6. Retour en heures : minutes
        heureCoucher = minutesCoucher / 60;
        minuteCoucher = minutesCoucher % 60;

        // 7. Conseil selon l'âge
        if (age < 13) {
            conseil = "child";
        } else if (age <= 17) {
            conseil = "teen";
        } else if (age <= 64) {
            conseil = "adult";
        } else {
            conseil = "senior";
        }
    }

    // ------------------------- Les getters -------------------------
    // (Flèche "Notify" : le Modèle donne ses résultats au Contrôleur)

    public int getHeureReveil() {
        return heureReveil;
    }

    public int getMinuteReveil() {
        return minuteReveil;
    }

    public int getAge() {
        return age;
    }

    public boolean isMorning() {
        return isMorning;
    }

    public int getHeureCoucher() {
        return heureCoucher;
    }

    public int getMinuteCoucher() {
        return minuteCoucher;
    }

    public int getNbCycles() {
        return nbCycles;
    }

    public String getConseil() {
        return conseil;
    }

    /** Petite méthode utile pour construire le texte du conseil dans la vue. */
    public String getTexteConseil(Context context) {
        if ("child".equals(conseil)) {
            return context.getString(R.string.advice_child);
        } else if ("teen".equals(conseil)) {
            return context.getString(R.string.advice_teen);
        } else if ("adult".equals(conseil)) {
            return context.getString(R.string.advice_adult);
        } else {
            return context.getString(R.string.advice_senior);
        }
    }
}
