package com.example.sommeil_malin.utils;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.appcompat.app.AppCompatActivity;

import com.example.sommeil_malin.R;

/**
 * BaseActivity : classe mère des 3 activités de l'application.
 *
 * Elle évite de recopier le code des paramètres dans chaque activité :
 *  1. elle applique la langue et le thème choisis (dans onCreate),
 *  2. elle affiche le menu des paramètres (les 3 points en haut à droite),
 *  3. elle traite le choix de l'utilisateur (changement de langue ou de thème).
 *
 * HomeActivity, MainActivity et ConsultActivity "extends BaseActivity" :
 * elles héritent donc automatiquement du menu des paramètres.
 */
public abstract class BaseActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // On applique la langue et le thème AVANT d'afficher l'interface
        LocalHelper.appliquerLangue(this);
        ThemeHelper.appliquerTheme(this);
    }

    /** Affiche le menu des paramètres. */
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_settings, menu);
        return true;
    }

    /** Traite le choix fait dans le menu des paramètres. */
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.menu_lang_en) {
            LocalHelper.changerLangue(this, "en");
            return true;
        } else if (id == R.id.menu_lang_fr) {
            LocalHelper.changerLangue(this, "fr");
            return true;
        } else if (id == R.id.menu_lang_ar) {
            LocalHelper.changerLangue(this, "ar");
            return true;
        } else if (id == R.id.menu_theme_dark) {
            ThemeHelper.changerTheme(this, true);
            return true;
        } else if (id == R.id.menu_theme_light) {
            ThemeHelper.changerTheme(this, false);
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}
