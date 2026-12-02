package com.example.sommeil_malin.vue;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import com.example.sommeil_malin.R;
import com.example.sommeil_malin.controller.Controller;
import com.example.sommeil_malin.utils.BaseActivity;

/**
 * VUE : écran de saisie (hérite de BaseActivity pour la langue + le thème).
 *
 * L'utilisateur choisit :
 *   - l'heure de réveil : 2 SeekBar (heures 0-23, minutes 0-50 par pas de 10)
 *   - son âge            : 1 SeekBar (5 à 80 ans)
 *   - son profil         : RadioGroup (du matin / du soir)
 * Puis il appuie sur CALCULER -> calcul dans le MODÈLE via le CONTRÔLEUR
 * -> ouverture de ConsultActivity avec un INTENT AVEC RETOUR (TP5.2).
 */
public class MainActivity extends BaseActivity {

    // ------------------- Les vues de l'interface (TP3 étape 1) -------------------
    private SeekBar sbHeure, sbMinute, sbAge;
    private TextView tvReveil, tvAge;
    private RadioButton rbtMatin, rbtSoir;
    private Button btnCalculer;

    // Le contrôleur du pattern MVC (activité 4-3)
    private Controller controller;

    // Code de la demande (requestCode) utilisé par startActivityForResult
    private static final int CODE_CONSULTATION = 1;

    // L'âge réel = progress du SeekBar + 5 (car le SeekBar commence à 0)
    private static final int OFFSET_AGE = 5;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        init();

        // Création du contrôleur
        controller = new Controller();

        // Mise à jour de l'affichage dès l'ouverture de l'écran
        afficherHeureReveil();
        afficherAge();

        // Listener explicite sur le 1er SeekBar (heures)
        sbHeure.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                Log.i("Information", "onProgressChanged heure = " + progress);
                afficherHeureReveil();
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        });

        // Listener explicite sur le 2e SeekBar (minutes)
        sbMinute.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                Log.i("Information", "onProgressChanged minute = " + progress);
                afficherHeureReveil();
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        });

        // Listener explicite sur le SeekBar de l'âge
        sbAge.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                Log.i("Information", "onProgressChanged age = " + progress);
                afficherAge();
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        });

        // Listener explicite sur le bouton CALCULER (TP3 étape 5)
        btnCalculer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculer();
            }
        });
    }

    /** Récupération des références (TP3 étape 2). */
    private void init() {
        sbHeure = findViewById(R.id.sbHeure);
        sbMinute = findViewById(R.id.sbMinute);
        sbAge = findViewById(R.id.sbAge);
        tvReveil = findViewById(R.id.tvReveil);
        tvAge = findViewById(R.id.tvAge);
        rbtMatin = findViewById(R.id.rbtMatin);
        rbtSoir = findViewById(R.id.rbtSoir);
        btnCalculer = findViewById(R.id.btnCalculer);
    }

    /** Affiche "Wake up at 06:00" sous les deux SeekBar des heures. */
    private void afficherHeureReveil() {
        int heure = sbHeure.getProgress();
        int minute = sbMinute.getProgress() * 10; // 0,1,2,3,4,5 -> 0,10,...,50
        String texteHeure = String.format("%02d:%02d", heure, minute);
        tvReveil.setText(getString(R.string.wake_up_value, texteHeure));
    }

    /** Affiche "Your age: 25 years". */
    private void afficherAge() {
        int age = sbAge.getProgress() + OFFSET_AGE;
        tvAge.setText(getString(R.string.age_value, age));
    }

    /**
     * Action du bouton CALCULER :
     *  1. on lit les vues,
     *  2. on appelle le contrôleur qui crée le modèle,
     *  3. on lance ConsultActivity avec le résultat (Intent avec retour).
     */
    private void calculer() {
        Log.i("Information", "button CALCULATE clicked");

        int heureReveil = sbHeure.getProgress();
        int minuteReveil = sbMinute.getProgress() * 10;
        int age = sbAge.getProgress() + OFFSET_AGE;
        boolean isMorning = rbtMatin.isChecked();

        // Sécurité : il faut obligatoirement choisir un profil
        if (!rbtMatin.isChecked() && !rbtSoir.isChecked()) {
            Toast.makeText(this, R.string.toast_error, Toast.LENGTH_SHORT).show();
            return;
        }

        // Vue --> Controller --> Model
        controller.createSommeil(heureReveil, minuteReveil, age, isMorning);

        // Intent AVEC retour vers ConsultActivity (TP5.2)
        Intent intent = new Intent(MainActivity.this, ConsultActivity.class);
        intent.putExtra("heureCoucher", controller.getHeureCoucher());
        intent.putExtra("nbCycles", controller.getNbCycles());
        intent.putExtra("conseil", controller.getSommeil().getTexteConseil(this));
        startActivityForResult(intent, CODE_CONSULTATION);
    }

    /**
     * Appelée automatiquement quand ConsultActivity se termine (TP5.2).
     * Si l'utilisateur est revenu avec le code RESULT_CANCELED, on affiche un Toast.
     */
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == CODE_CONSULTATION && resultCode == Activity.RESULT_CANCELED) {
            Log.i("Information", "retour avec RESULT_CANCELED");
            Toast.makeText(this, R.string.toast_error, Toast.LENGTH_SHORT).show();
        }
    }
}
