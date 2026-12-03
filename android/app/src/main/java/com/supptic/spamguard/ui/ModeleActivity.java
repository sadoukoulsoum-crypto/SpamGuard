package com.supptic.spamguard.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.google.android.material.snackbar.Snackbar;
import com.supptic.spamguard.R;
import com.supptic.spamguard.model.InfosModele;
import com.supptic.spamguard.viewmodel.AnalyseViewModel;

/** Écran « À propos du modèle » : métriques de GET /api/modele. */
public class ModeleActivity extends AppCompatActivity {

    private AnalyseViewModel viewModel;
    private LinearProgressIndicator progress;
    private View contenu;
    private LinearLayout listeMetriques;
    private LinearLayout listeDonnees;
    private TextView tvAlgorithme;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_modele);

        MaterialToolbar toolbar = findViewById(R.id.toolbarModele);
        toolbar.setNavigationOnClickListener(v -> finish());

        progress = findViewById(R.id.progressModele);
        contenu = findViewById(R.id.contenu);
        listeMetriques = findViewById(R.id.listeMetriques);
        listeDonnees = findViewById(R.id.listeDonnees);
        tvAlgorithme = findViewById(R.id.tvAlgorithme);

        viewModel = new ViewModelProvider(this).get(AnalyseViewModel.class);
        viewModel.getInfos().observe(this, resultat -> {
            switch (resultat.etat) {
                case CHARGEMENT:
                    progress.setVisibility(View.VISIBLE);
                    contenu.setVisibility(View.GONE);
                    break;
                case SUCCES:
                    progress.setVisibility(View.GONE);
                    afficher(resultat.donnees);
                    contenu.setVisibility(View.VISIBLE);
                    break;
                case ERREUR:
                    progress.setVisibility(View.GONE);
                    Snackbar.make(findViewById(R.id.racineModele), resultat.message,
                                    Snackbar.LENGTH_INDEFINITE)
                            .setAction(R.string.reessayer, v -> viewModel.chargerInfos())
                            .show();
                    break;
            }
        });

        // Chargement au premier affichage seulement (pas à chaque rotation)
        if (viewModel.getInfos().getValue() == null) {
            viewModel.chargerInfos();
        }
    }

    private void afficher(InfosModele m) {
        tvAlgorithme.setText(m.getAlgorithme());

        listeMetriques.removeAllViews();
        ajouterMetrique(R.string.metrique_exactitude, R.string.aide_exactitude, m.getExactitude());
        ajouterMetrique(R.string.metrique_precision, R.string.aide_precision, m.getPrecisionSpam());
        ajouterMetrique(R.string.metrique_rappel, R.string.aide_rappel, m.getRappelSpam());
        ajouterMetrique(R.string.metrique_f1, R.string.aide_f1, m.getF1Spam());

        listeDonnees.removeAllViews();
        ajouterDonnee(R.drawable.ic_dataset,
                getString(R.string.nb_entrainement_format, m.getNbEntrainement()));
        ajouterDonnee(R.drawable.ic_insights,
                getString(R.string.nb_test_format, m.getNbTest()));
        ajouterDonnee(R.drawable.ic_calendar,
                getString(R.string.date_format, m.getDateEntrainement()));
    }

    private void ajouterMetrique(@StringRes int libelle, @StringRes int aide, double valeur) {
        int pourcent = (int) Math.round(valeur * 100);
        View ligne = LayoutInflater.from(this).inflate(R.layout.item_metrique, listeMetriques, false);
        ((TextView) ligne.findViewById(R.id.tvLibelle)).setText(libelle);
        ((TextView) ligne.findViewById(R.id.tvAide)).setText(aide);
        ((TextView) ligne.findViewById(R.id.tvValeur))
                .setText(getString(R.string.pourcentage_format, pourcent));
        LinearProgressIndicator barre = ligne.findViewById(R.id.barre);
        barre.setProgressCompat(0, false);
        barre.setProgressCompat(pourcent, true);
        listeMetriques.addView(ligne);
    }

    private void ajouterDonnee(@DrawableRes int icone, String texte) {
        View ligne = LayoutInflater.from(this).inflate(R.layout.item_donnee, listeDonnees, false);
        ((ImageView) ligne.findViewById(R.id.ivIcone)).setImageResource(icone);
        ((TextView) ligne.findViewById(R.id.tvTexte)).setText(texte);
        listeDonnees.addView(ligne);
    }
}
