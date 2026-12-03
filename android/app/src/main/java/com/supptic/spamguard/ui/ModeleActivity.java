package com.supptic.spamguard.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.supptic.spamguard.R;
import com.supptic.spamguard.model.ModeleInfo;
import com.supptic.spamguard.model.Resultat;
import com.supptic.spamguard.viewmodel.ModeleViewModel;

import java.util.Locale;

/** Écran « À propos du modèle » : affiche les métriques de GET /api/modele. */
public class ModeleActivity extends AppCompatActivity {

    private ModeleViewModel viewModel;

    private CircularProgressIndicator progress;
    private MaterialCardView carteErreur;
    private MaterialCardView carteMetriques;
    private TextView txtErreur;
    private TextView txtAide;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_modele);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        progress = findViewById(R.id.progress);
        carteErreur = findViewById(R.id.carteErreur);
        carteMetriques = findViewById(R.id.carteMetriques);
        txtErreur = findViewById(R.id.txtErreur);
        txtAide = findViewById(R.id.txtAide);

        viewModel = new ViewModelProvider(this).get(ModeleViewModel.class);

        findViewById(R.id.btnReessayer).setOnClickListener(v -> viewModel.charger(true));
        viewModel.getModele().observe(this, this::afficher);
        viewModel.charger(false);
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }

    private void afficher(Resultat<ModeleInfo> r) {
        progress.setVisibility(View.GONE);
        carteErreur.setVisibility(View.GONE);
        carteMetriques.setVisibility(View.GONE);
        txtAide.setVisibility(View.GONE);

        if (r == null) {
            return;
        }
        switch (r.getEtat()) {
            case CHARGEMENT:
                progress.setVisibility(View.VISIBLE);
                break;
            case SUCCES:
                remplir(r.getDonnees());
                carteMetriques.setVisibility(View.VISIBLE);
                txtAide.setVisibility(View.VISIBLE);
                break;
            case ERREUR:
                txtErreur.setText(r.getMessage());
                carteErreur.setVisibility(View.VISIBLE);
                break;
        }
    }

    private void remplir(ModeleInfo m) {
        ((TextView) findViewById(R.id.valAlgo)).setText(m.getAlgorithme());
        ((TextView) findViewById(R.id.valExactitude)).setText(pourcent(m.getExactitude()));
        ((TextView) findViewById(R.id.valPrecision)).setText(pourcent(m.getPrecisionSpam()));
        ((TextView) findViewById(R.id.valRappel)).setText(pourcent(m.getRappelSpam()));
        ((TextView) findViewById(R.id.valF1)).setText(pourcent(m.getF1Spam()));
        ((TextView) findViewById(R.id.valNbTrain)).setText(String.valueOf(m.getNbEntrainement()));
        ((TextView) findViewById(R.id.valNbTest)).setText(String.valueOf(m.getNbTest()));
        ((TextView) findViewById(R.id.valDate)).setText(m.getDateEntrainement());
    }

    private String pourcent(double valeur) {
        return String.format(Locale.FRANCE, "%.1f %%", valeur * 100);
    }
}
