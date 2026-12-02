package com.example.sommeil_malin.vue;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;

import com.example.sommeil_malin.R;
import com.example.sommeil_malin.utils.BaseActivity;

/**
 * VUE : écran d'accueil (comme HomeActivity du TP5.1).
 * Un seul bouton qui lance MainActivity avec un Intent SANS retour.
 */
public class HomeActivity extends BaseActivity {

    private Button btnCommencer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
        init();

        // Listener explicite sur le bouton (TP3 étape 5)
        btnCommencer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Log.i("Information", "button START clicked");
                Intent intent = new Intent(HomeActivity.this, MainActivity.class);
                startActivity(intent);
            }
        });
    }

    /** Récupération des références des vues (méthode du TP3). */
    private void init() {
        btnCommencer = findViewById(R.id.btnCommencer);
    }
}
