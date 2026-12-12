package ma.ensaf.myfirstapp;

import android.os.Bundle;
import android.widget.TextView;

public class calculstandard extends BaseActivity{

    TextView tvResultat;

    double premierNombre;
    String operateur = "";
    boolean nouvelleSaisie = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setCalculatorLayout(R.layout.calcul_standard);

        // Affichage
        tvResultat = findViewById(R.id.tv_resultat);

        // Boutons des chiffres
        findViewById(R.id.val0).setOnClickListener(v -> ajouterChiffre("0"));
        findViewById(R.id.val1).setOnClickListener(v -> ajouterChiffre("1"));
        findViewById(R.id.val2).setOnClickListener(v -> ajouterChiffre("2"));
        findViewById(R.id.val3).setOnClickListener(v -> ajouterChiffre("3"));
        findViewById(R.id.val4).setOnClickListener(v -> ajouterChiffre("4"));
        findViewById(R.id.val5).setOnClickListener(v -> ajouterChiffre("5"));
        findViewById(R.id.val6).setOnClickListener(v -> ajouterChiffre("6"));
        findViewById(R.id.val7).setOnClickListener(v -> ajouterChiffre("7"));
        findViewById(R.id.val8).setOnClickListener(v -> ajouterChiffre("8"));
        findViewById(R.id.val9).setOnClickListener(v -> ajouterChiffre("9"));

        // Virgule / point décimal
        findViewById(R.id.virgul).setOnClickListener(v -> ajouterPoint());

        // Opérations
        findViewById(R.id.addition).setOnClickListener(v -> choisirOperateur("+"));
        findViewById(R.id.soutraction).setOnClickListener(v -> choisirOperateur("-"));
        findViewById(R.id.produit).setOnClickListener(v -> choisirOperateur("*"));
        findViewById(R.id.division).setOnClickListener(v -> choisirOperateur("/"));

        // Pourcentage
        findViewById(R.id.pourcentage).setOnClickListener(v -> pourcentage());

        // Calcul du résultat
        findViewById(R.id.resultat).setOnClickListener(v -> calculer());

        // Effacer tout
        findViewById(R.id.c).setOnClickListener(v -> effacerTout());

        // Effacer le dernier caractère
        findViewById(R.id.effacer).setOnClickListener(v -> effacerDernier());
    }

    // Ajouter un chiffre à l'affichage
    private void ajouterChiffre(String chiffre) {
        String texte = tvResultat.getText().toString();

        if (nouvelleSaisie || texte.equals("Erreur")) {
            tvResultat.setText(chiffre);
            nouvelleSaisie = false;
        } else {
            if (texte.equals("0")) {
                tvResultat.setText(chiffre);
            } else {
                tvResultat.append(chiffre);
            }
        }
    }

    // Ajouter le point décimal
    private void ajouterPoint() {
        String texte = tvResultat.getText().toString();

        if (nouvelleSaisie || texte.isEmpty() || texte.equals("Erreur")) {
            tvResultat.setText("0.");
            nouvelleSaisie = false;
        } else if (!texte.contains(".")) {
            tvResultat.append(".");
        }
    }

    // Choisir une opération
    private void choisirOperateur(String op) {
        String texte = tvResultat.getText().toString();

        if (texte.isEmpty() || texte.equals("Erreur")) {
            return;
        }

        try {
            double nombre = Double.parseDouble(texte);

            if (!operateur.isEmpty() && !nouvelleSaisie) {
                calculer();
                texte = tvResultat.getText().toString();

                if (texte.equals("Erreur")) {
                    return;
                }

                nombre = Double.parseDouble(texte);
            }

            premierNombre = nombre;
            operateur = op;
            nouvelleSaisie = true;

        } catch (NumberFormatException e) {
            tvResultat.setText("Erreur");
        }
    }

    // Effectuer le calcul
    private void calculer() {
        String texte = tvResultat.getText().toString();

        if (operateur.isEmpty() || texte.isEmpty()
                || texte.equals("Erreur") || nouvelleSaisie) {
            return;
        }

        try {
            double deuxiemeNombre = Double.parseDouble(texte);
            double resultat;

            switch (operateur) {
                case "+":
                    resultat = premierNombre + deuxiemeNombre;
                    break;

                case "-":
                    resultat = premierNombre - deuxiemeNombre;
                    break;

                case "*":
                    resultat = premierNombre * deuxiemeNombre;
                    break;

                case "/":
                    if (deuxiemeNombre == 0) {
                        tvResultat.setText("Erreur");
                        operateur = "";
                        nouvelleSaisie = true;
                        return;
                    }
                    resultat = premierNombre / deuxiemeNombre;
                    break;

                default:
                    return;
            }

            // Éviter d'afficher un résultat décimal inutile
            if (Double.isFinite(resultat)) {
                if (resultat == (long) resultat) {
                    tvResultat.setText(String.valueOf((long) resultat));
                } else {
                    tvResultat.setText(
                            String.valueOf(resultat).replace(',', '.'));
                }
            } else {
                tvResultat.setText("Erreur");
            }

            premierNombre = resultat;
            operateur = "";
            nouvelleSaisie = true;

        } catch (NumberFormatException e) {
            tvResultat.setText("Erreur");
            operateur = "";
            nouvelleSaisie = true;
        }
    }

    // Calculer le pourcentage du nombre affiché
    private void pourcentage() {
        String texte = tvResultat.getText().toString();

        if (texte.isEmpty() || texte.equals("Erreur")) {
            return;
        }

        try {
            double nombre = Double.parseDouble(texte);
            double resultat = nombre / 100.0;

            tvResultat.setText(String.valueOf(resultat));
            nouvelleSaisie = true;

        } catch (NumberFormatException e) {
            tvResultat.setText("Erreur");
        }
    }

    // Tout effacer
    private void effacerTout() {
        tvResultat.setText("");
        premierNombre = 0;
        operateur = "";
        nouvelleSaisie = true;
    }


    private void effacerDernier() {
        String texte = tvResultat.getText().toString();

        if (!texte.isEmpty() && !texte.equals("Erreur")) {
            tvResultat.setText(texte.substring(0, texte.length() - 1));
            nouvelleSaisie = false;
        }
    }
}