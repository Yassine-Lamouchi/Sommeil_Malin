package com.example.sommeil_malin.vue;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.example.sommeil_malin.R;
import com.example.sommeil_malin.utils.BaseActivity;

/**
 * VUE : écran de résultat (comme ConsultActivity du TP5.2).
 * Elle reçoit les données de MainActivity par l'Intent et les affiche.
 */
public class ConsultActivity extends BaseActivity {

    private TextView tvHeureCoucher, tvCycles, tvConseil;
    private Button btnRetour;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_consult);
        init();

        // 1. Lecture des données envoyées par l'Intent (TP5.2 étape 3)
        Intent intent = getIntent();
        String heureCoucher = intent.getStringExtra("heureCoucher");
        int nbCycles = intent.getIntExtra("nbCycles", 0);
        String conseil = intent.getStringExtra("conseil");

        // 2. Mise à jour des TextView
        tvHeureCoucher.setText(getString(R.string.result_sleep_at, heureCoucher));
        tvCycles.setText(getString(R.string.result_cycles, nbCycles));
        tvConseil.setText(conseil);

        // 3. Listener explicite sur le bouton RETOUR (TP5.2 étape 4)
        btnRetour.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Log.i("Information", "button BACK clicked");
                Intent retour = new Intent();
                setResult(RESULT_OK, retour); // retour normal
                finish();                     // ferme l'activité et revient à MainActivity
            }
        });
    }

    /** Récupération des références (TP3 étape 2). */
    private void init() {
        tvHeureCoucher = findViewById(R.id.tvHeureCoucher);
        tvCycles = findViewById(R.id.tvCycles);
        tvConseil = findViewById(R.id.tvConseil);
        btnRetour = findViewById(R.id.btnRetour);
    }

    /**
     * Si l'utilisateur quitte l'écran avec la touche retour du téléphone
     * SANS appuyer sur le bouton RETOUR, on renvoie RESULT_CANCELED :
     * MainActivity affichera alors un Toast (TP5.2 étape 5).
     */
    @Override
    public void onBackPressed() {
        setResult(RESULT_CANCELED);
        super.onBackPressed();
    }
}
