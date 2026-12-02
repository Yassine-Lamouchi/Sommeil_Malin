package com.example.sommeil_malin.utils;

import android.app.Activity;
import android.content.Context;

import androidx.appcompat.app.AppCompatDelegate;

/**
 * ThemeHelper : gère le THÈME (mode sombre / mode clair).
 * Le mode SOMBRE est le mode par défaut de l'application.
 *
 * Le changement se fait avec une seule méthode d'Android :
 * AppCompatDelegate.setDefaultNightMode(...). Android applique ensuite
 * automatiquement la variante de couleurs correspondante :
 * values-night/colors.xml pour le SOMBRE (mode par défaut),
 * values/colors.xml pour le CLAIR.
 */
public class ThemeHelper {

    private static final String PREFERENCES = "preferences";
    private static final String CLE_MODE_SOMBRE = "modeSombre";
    private static final boolean MODE_SOMBRE_PAR_DEFAUT = true;

    /** Applique le thème enregistré (mode sombre si aucun choix). */
    public static void appliquerTheme(Activity activity) {
        boolean modeSombre = activity.getSharedPreferences(PREFERENCES, Context.MODE_PRIVATE)
                .getBoolean(CLE_MODE_SOMBRE, MODE_SOMBRE_PAR_DEFAUT);

        AppCompatDelegate.setDefaultNightMode(modeSombre
                ? AppCompatDelegate.MODE_NIGHT_YES   // mode sombre
                : AppCompatDelegate.MODE_NIGHT_NO);  // mode clair
    }

    /** Enregistre le thème choisi dans le menu puis l'applique. */
    public static void changerTheme(Activity activity, boolean modeSombre) {
        activity.getSharedPreferences(PREFERENCES, Context.MODE_PRIVATE)
                .edit()
                .putBoolean(CLE_MODE_SOMBRE, modeSombre)
                .apply();

        AppCompatDelegate.setDefaultNightMode(modeSombre
                ? AppCompatDelegate.MODE_NIGHT_YES
                : AppCompatDelegate.MODE_NIGHT_NO);
        // Android recrée tout seul les activités : pas besoin d'appeler recreate().
    }
}
