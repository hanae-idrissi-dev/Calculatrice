package ma.ensaf.myfirstapp;


import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class calculscientifique extends BaseActivity {

    TextView tvResult;

    Button Clear, delete, par1, par2, division;
    Button sin, cos, tan, log, ln;
    Button racin, puiss2, puiss, invers, pi;
    Button val0, val1, val2, val3, val4;
    Button val5, val6, val7, val8, val9;
    Button produit, soustraction, addition;
    Button signe, virgul, resultat;

    boolean resultDisplayed = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setCalculatorLayout(R.layout.calcul_scientifique);

        // 1. Récupérer les éléments XML

        tvResult = findViewById(R.id.tvResult);

        Clear = findViewById(R.id.Clear);
        delete = findViewById(R.id.delete);

        par1 = findViewById(R.id.par1);
        par2 = findViewById(R.id.par2);
        division = findViewById(R.id.division);

        sin = findViewById(R.id.sin);
        cos = findViewById(R.id.cos);
        tan = findViewById(R.id.tan);
        log = findViewById(R.id.log);
        ln = findViewById(R.id.ln);

        racin = findViewById(R.id.racin);
        puiss2 = findViewById(R.id.puiss2);
        puiss = findViewById(R.id.puiss);
        invers = findViewById(R.id.invers);
        pi = findViewById(R.id.pi);

        val0 = findViewById(R.id.val0);
        val1 = findViewById(R.id.val1);
        val2 = findViewById(R.id.val2);
        val3 = findViewById(R.id.val3);
        val4 = findViewById(R.id.val4);
        val5 = findViewById(R.id.val5);
        val6 = findViewById(R.id.val6);
        val7 = findViewById(R.id.val7);
        val8 = findViewById(R.id.val8);
        val9 = findViewById(R.id.val9);

        produit = findViewById(R.id.produit);
        soustraction = findViewById(R.id.soustraction);
        addition = findViewById(R.id.addition);

        signe = findViewById(R.id.signe);
        virgul = findViewById(R.id.virgul);
        resultat = findViewById(R.id.resultat);


        // 2. Les boutons numériques

        val0.setOnClickListener(v -> ajouter("0"));
        val1.setOnClickListener(v -> ajouter("1"));
        val2.setOnClickListener(v -> ajouter("2"));
        val3.setOnClickListener(v -> ajouter("3"));
        val4.setOnClickListener(v -> ajouter("4"));
        val5.setOnClickListener(v -> ajouter("5"));
        val6.setOnClickListener(v -> ajouter("6"));
        val7.setOnClickListener(v -> ajouter("7"));
        val8.setOnClickListener(v -> ajouter("8"));
        val9.setOnClickListener(v -> ajouter("9"));


        // 3. Les opérations

        addition.setOnClickListener(v -> ajouter("+"));

        soustraction.setOnClickListener(v -> ajouter("-"));

        produit.setOnClickListener(v -> ajouter("*"));

        division.setOnClickListener(v -> ajouter("/"));

        par1.setOnClickListener(v -> ajouter("("));

        par2.setOnClickListener(v -> ajouter(")"));


        // 4. Le bouton virgule

        virgul.setOnClickListener(v -> ajouter("."));


        // 5. Les fonctions scientifiques

        sin.setOnClickListener(v -> ajouter("sin("));

        cos.setOnClickListener(v -> ajouter("cos("));

        tan.setOnClickListener(v -> ajouter("tan("));

        log.setOnClickListener(v -> ajouter("log("));

        ln.setOnClickListener(v -> ajouter("ln("));

        racin.setOnClickListener(v -> ajouter("sqrt("));

        pi.setOnClickListener(v -> ajouter("pi"));


        // 6. Puissances

        puiss2.setOnClickListener(v -> ajouter("^2"));

        puiss.setOnClickListener(v -> ajouter("^"));


        // 7. Inverse 1/x

        invers.setOnClickListener(v -> {

            String expression = tvResult.getText().toString();

            if (!expression.equals("0") && !expression.isEmpty()) {

                if (resultDisplayed) {
                    resultDisplayed = false;
                }

                tvResult.setText("1/(" + expression + ")");
            }
        });


        // 8. Bouton +/-

        signe.setOnClickListener(v -> {

            String expression = tvResult.getText().toString();

            if (expression.equals("0")) {
                return;
            }

            if (expression.startsWith("-(")
                    && expression.endsWith(")")) {

                expression = expression.substring(
                        2, expression.length() - 1);

            } else {

                expression = "-(" + expression + ")";
            }

            tvResult.setText(expression);
            resultDisplayed = false;
        });


        // 9. Bouton AC : effacer tout

        Clear.setOnClickListener(v -> {

            tvResult.setText("0");
            resultDisplayed = false;
        });


        // 10. Bouton DEL : supprimer le dernier élément

        delete.setOnClickListener(v -> {

            String expression = tvResult.getText().toString();

            if (expression.length() > 1) {

                if (expression.endsWith("sin(")
                        || expression.endsWith("cos(")
                        || expression.endsWith("tan(")
                        || expression.endsWith("log(")
                        || expression.endsWith("sqrt(")) {

                    expression = expression.substring(
                            0, expression.length() - 4);

                } else if (expression.endsWith("pi")) {

                    expression = expression.substring(
                            0, expression.length() - 2);

                } else if (expression.endsWith("ln(")) {

                    expression = expression.substring(
                            0, expression.length() - 3);

                } else {

                    expression = expression.substring(
                            0, expression.length() - 1);
                }

                tvResult.setText(expression);

            } else {

                tvResult.setText("0");
            }

            resultDisplayed = false;
        });


        // 11. Bouton égal : calculer

        resultat.setOnClickListener(v -> calculer());

    }


    // Ajouter un caractère dans TextView

    private void ajouter(String valeur) {

        String expression = tvResult.getText().toString();

        if (resultDisplayed) {

            if (valeur.matches("[0-9.]")
                    || valeur.endsWith("(")
                    || valeur.equals("pi")) {

                expression = "0";

            }

            resultDisplayed = false;
        }

        if (expression.equals("0")){
        if(valeur.matches("[0-9.]")||valeur.endsWith("(")||valeur.equals("pi")){

            expression = valeur;

        } else {

            expression += valeur;
        }}else {

            expression += valeur;


        }


        tvResult.setText(expression);
    }


    // Effectuer le calcul

    private void calculer() {

        String expression = tvResult.getText().toString();

        try {

            double resultat = new Calculatrice(expression).calculer();

            if (Double.isNaN(resultat)
                    || Double.isInfinite(resultat)) {

                throw new ArithmeticException();
            }

            String resultatFinal;

            if (resultat == Math.floor(resultat)
                    && Math.abs(resultat) < 1.0E15) {

                resultatFinal = String.format(
                        java.util.Locale.US, "%.0f", resultat);

            } else {

                resultatFinal = String.format(
                        java.util.Locale.US, "%.10f", resultat);

                resultatFinal = resultatFinal.replaceAll(
                        "0+$", "").replaceAll("\\.$", "");
            }

            tvResult.setText(resultatFinal);
            resultDisplayed = true;

        } catch (Exception e) {

            Toast.makeText(
                    this,
                    "Expression invalide ou calcul impossible",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }


    // 12. Analyseur mathématique

    public static class Calculatrice {

        private String texte;
        private int position;

        public Calculatrice(String expression) {

            texte = expression.replace(",", ".");
            position = 0;
        }

        public double calculer() {

            double resultat = expression();

            if (position != texte.length()) {
                throw new IllegalArgumentException();
            }

            return resultat;
        }


        // Addition et soustraction

        private double expression() {

            double valeur = terme();

            while (position < texte.length()) {

                char c = texte.charAt(position);

                if (c == '+') {

                    position++;
                    valeur += terme();

                } else if (c == '-') {

                    position++;
                    valeur -= terme();

                } else {

                    break;
                }
            }

            return valeur;
        }


        // Multiplication et division

        private double terme() {

            double valeur = unaire();

            while (position < texte.length()) {

                char c = texte.charAt(position);

                if (c == '*') {

                    position++;
                    valeur *= unaire();

                } else if (c == '/') {

                    position++;

                    double diviseur = unaire();

                    if (diviseur == 0) {
                        throw new ArithmeticException();
                    }

                    valeur /= diviseur;

                } else {

                    break;
                }
            }

            return valeur;
        }


        // Gestion des signes + et -

        private double unaire() {

            if (position < texte.length()) {

                if (texte.charAt(position) == '-') {

                    position++;
                    return -unaire();
                }

                if (texte.charAt(position) == '+') {

                    position++;
                    return unaire();
                }
            }

            return puissance();
        }


        // Puissance x^y

        private double puissance() {

            double base = primaire();

            if (position < texte.length()
                    && texte.charAt(position) == '^') {

                position++;

                double exposant = unaire();

                base = Math.pow(base, exposant);
            }

            return base;
        }


        // Nombres, parenthèses et fonctions

        private double primaire() {

            espaces();

            if (position >= texte.length()) {
                throw new IllegalArgumentException();
            }

            // Parenthèses

            if (texte.charAt(position) == '(') {

                position++;

                double valeur = expression();

                espaces();

                if (position >= texte.length()
                        || texte.charAt(position) != ')') {

                    throw new IllegalArgumentException();
                }

                position++;

                return valeur;
            }


            // Fonctions scientifiques

            if (Character.isLetter(texte.charAt(position))) {

                int debut = position;

                while (position < texte.length()
                        && Character.isLetter(texte.charAt(position))) {

                    position++;
                }

                String fonction = texte.substring(debut, position);

                if (fonction.equals("pi")) {
                    return Math.PI;
                }

                espaces();

                if (position >= texte.length()
                        || texte.charAt(position) != '(') {

                    throw new IllegalArgumentException();
                }

                position++;

                double valeur = expression();

                espaces();

                if (position >= texte.length()
                        || texte.charAt(position) != ')') {

                    throw new IllegalArgumentException();
                }

                position++;


                switch (fonction) {

                    case "sin":
                        return Math.sin(Math.toRadians(valeur));

                    case "cos":
                        return Math.cos(Math.toRadians(valeur));

                    case "tan":
                        if (Math.abs(Math.cos(
                                Math.toRadians(valeur))) < 1E-12) {
                            throw new ArithmeticException();
                        }
                        return Math.tan(Math.toRadians(valeur));

                    case "log":
                        if (valeur <= 0) {
                            throw new ArithmeticException();
                        }
                        return Math.log10(valeur);

                    case "ln":
                        if (valeur <= 0) {
                            throw new ArithmeticException();
                        }
                        return Math.log(valeur);

                    case "sqrt":
                        if (valeur < 0) {
                            throw new ArithmeticException();
                        }
                        return Math.sqrt(valeur);

                    default:
                        throw new IllegalArgumentException();
                }
            }


            // Lire un nombre décimal

            int debut = position;

            while (position < texte.length()
                    && (Character.isDigit(texte.charAt(position))
                    || texte.charAt(position) == '.')) {

                position++;
            }

            if (debut == position) {
                throw new IllegalArgumentException();
            }

            return Double.parseDouble(
                    texte.substring(debut, position));
        }


        // Ignorer les espaces

        private void espaces() {

            while (position < texte.length()
                    && Character.isWhitespace(texte.charAt(position))) {

                position++;
            }
        }
    }
}


