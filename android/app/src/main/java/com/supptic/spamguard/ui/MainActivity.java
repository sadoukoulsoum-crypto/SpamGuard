package com.supptic.spamguard.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.google.android.material.textfield.TextInputEditText;
import com.supptic.spamguard.R;
import com.supptic.spamguard.model.AnalyseResponse;
import com.supptic.spamguard.model.Resultat;
import com.supptic.spamguard.viewmodel.AnalyseViewModel;

import java.util.Locale;

/** Écran d'analyse : saisie d'un SMS, verdict dans une carte colorée. */
public class MainActivity extends AppCompatActivity {

    private AnalyseViewModel viewModel;

    private TextInputEditText champTexte;
    private MaterialButton btnAnalyser;
    private CircularProgressIndicator progress;
    private MaterialCardView carteResultat;
    private MaterialCardView carteErreur;
    private TextView txtVerdict;
    private TextView txtProba;
    private TextView txtErreur;
    private LinearProgressIndicator barreProba;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        if (toolbar != null) {
            setSupportActionBar(toolbar);
        }

        champTexte = findViewById(R.id.champTexte);
        btnAnalyser = findViewById(R.id.btnAnalyser);
        progress = findViewById(R.id.progress);
        carteResultat = findViewById(R.id.carteResultat);
        carteErreur = findViewById(R.id.carteErreur);
        txtVerdict = findViewById(R.id.txtVerdict);
        txtProba = findViewById(R.id.txtProba);
        txtErreur = findViewById(R.id.txtErreur);
        barreProba = findViewById(R.id.barreProba);
        MaterialButton btnReessayer = findViewById(R.id.btnReessayer);

        viewModel = new ViewModelProvider(this).get(AnalyseViewModel.class);

        View.OnClickListener lancer = v ->
                viewModel.analyser(champTexte.getText() == null ? "" : champTexte.getText().toString());
        btnAnalyser.setOnClickListener(lancer);
        btnReessayer.setOnClickListener(lancer);

        viewModel.getResultat().observe(this, this::afficher);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_modele) {
            startActivity(new Intent(this, ModeleActivity.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    /** Une seule méthode pour les trois états : chargement / succès / erreur. */
    private void afficher(Resultat<AnalyseResponse> r) {
        progress.setVisibility(View.GONE);
        carteResultat.setVisibility(View.GONE);
        carteErreur.setVisibility(View.GONE);
        btnAnalyser.setEnabled(true);

        if (r == null) {
            return;
        }
        switch (r.getEtat()) {
            case CHARGEMENT:
                progress.setVisibility(View.VISIBLE);
                btnAnalyser.setEnabled(false);
                break;
            case SUCCES:
                afficherVerdict(r.getDonnees());
                break;
            case ERREUR:
                txtErreur.setText(r.getMessage());
                carteErreur.setVisibility(View.VISIBLE);
                break;
        }
    }

    private void afficherVerdict(AnalyseResponse reponse) {
        boolean spam = reponse.isSpam();
        int fond = ContextCompat.getColor(this, spam ? R.color.spam_fond : R.color.ham_fond);
        int texte = ContextCompat.getColor(this, spam ? R.color.spam_texte : R.color.ham_texte);
        int pourcent = (int) Math.round(reponse.getProbabiliteSpam() * 100);

        carteResultat.setCardBackgroundColor(fond);
        txtVerdict.setText(spam ? R.string.verdict_spam : R.string.verdict_ham);
        txtVerdict.setTextColor(texte);
        txtProba.setText(getString(R.string.detail_proba,
                String.format(Locale.FRANCE, "%.1f %%", reponse.getProbabiliteSpam() * 100)));
        txtProba.setTextColor(texte);
        barreProba.setProgressCompat(pourcent, true);
        barreProba.setIndicatorColor(texte);
        barreProba.setTrackColor(ContextCompat.getColor(this, android.R.color.white));
        carteResultat.setVisibility(View.VISIBLE);
    }
}
