package com.example.sommeil_malin.utils;

import android.app.Activity;
import android.content.Context;

import java.util.Locale;

/**
 * LocalHelper : gère la LANGUE de l'application.
 * Anglais = langue par défaut. Français et arabe disponibles.
 *
 * Le choix de l'utilisateur est enregistré dans les "SharedPreferences"
 * (un petit fichier de préférences fourni par Android), puis appliqué
 * aux ressources de l'activité : Android choisit alors tout seul le bon
 * fichier strings.xml (values / values-fr / values-ar), comme expliqué
 * au Chapitre 3 (internationalisation).
 */
public class LocalHelper {

    private static final String PREFERENCES = "preferences";
    private static final String CLE_LANGUE = "langue";
    private static final String LANGUE_PAR_DEFAUT = "en"; // anglais par défaut

    /** Applique la langue enregistrée (ou l'anglais si aucune langue choisie). */
    public static void appliquerLangue(Activity activity) {
        String langue = activity.getSharedPreferences(PREFERENCES, Context.MODE_PRIVATE)
                .getString(CLE_LANGUE, LANGUE_PAR_DEFAUT);

        Locale locale = new Locale(langue);
        Locale.setDefault(locale);

        android.content.res.Configuration configuration = new android.content.res.Configuration();
        configuration.setLocale(locale);
        configuration.setLayoutDirection(locale); // pour l'arabe : sens droite -> gauche (RTL)
        activity.getResources().updateConfiguration(configuration,
                activity.getResources().getDisplayMetrics());
    }

    /** Enregistre la nouvelle langue puis recharge l'activité (recreate). */
    public static void changerLangue(Activity activity, String langue) {
        activity.getSharedPreferences(PREFERENCES, Context.MODE_PRIVATE)
                .edit()
                .putString(CLE_LANGUE, langue)
                .apply();

        appliquerLangue(activity);
        activity.recreate(); // recharge l'écran avec la nouvelle langue
    }
}
