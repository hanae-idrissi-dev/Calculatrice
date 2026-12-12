package ma.ensaf.myfirstapp;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.FrameLayout;

public class calculgraphique extends BaseActivity{

    EditText etFunction;
    FrameLayout graphContainer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setCalculatorLayout(R.layout.calcul_grafique);

        // Récupérer les composants XML
        etFunction = findViewById(R.id.etFunction);
        graphContainer = findViewById(R.id.graphContainer);

        // Désactiver le clavier du téléphone
        etFunction.setShowSoftInputOnFocus(false);

        // Boutons scientifiques
        setButton(R.id.btnSin, "sin(");
        setButton(R.id.btnCos, "cos(");
        setButton(R.id.btnTan, "tan(");
        setButton(R.id.btnLn, "ln(");
        setButton(R.id.btnLog, "log(");

        setButton(R.id.btnSqrt, "sqrt(");
        setButton(R.id.btnSquare, "^2");
        setButton(R.id.btnPower, "^");

        setButton(R.id.btnPi, "pi");
        setButton(R.id.btnE, "e");

        setButton(R.id.btnOpen, "(");
        setButton(R.id.btnClose, ")");

        // Boutons numériques
        setButton(R.id.btn0, "0");
        setButton(R.id.btn1, "1");
        setButton(R.id.btn2, "2");
        setButton(R.id.btn3, "3");
        setButton(R.id.btn4, "4");
        setButton(R.id.btn5, "5");
        setButton(R.id.btn6, "6");
        setButton(R.id.btn7, "7");
        setButton(R.id.btn8, "8");
        setButton(R.id.btn9, "9");

        // Variable x
        setButton(R.id.btnX, "x");

        // Opérateurs
        setButton(R.id.btnDot, ".");
        setButton(R.id.btnPlus, "+");
        setButton(R.id.btnMinus, "-");
        setButton(R.id.btnMultiply, "*");
        setButton(R.id.btnDivide, "/");

        // Bouton DEL
        findViewById(R.id.btnDel).setOnClickListener(v -> deleteLast());

        // Bouton AC
        findViewById(R.id.btnClear).setOnClickListener(v -> {
            etFunction.setText("");
            graphContainer.removeAllViews();
        });

        // Bouton TRACER
        findViewById(R.id.btnDraw).setOnClickListener(v -> drawGraph());
    }

    // Ajouter un symbole
    private void setButton(int id, String value) {
        findViewById(id).setOnClickListener(v -> insert(value));
    }

    // Insérer le texte
    private void insert(String value) {

        int position = etFunction.getSelectionStart();

        if (position < 0) {
            position = etFunction.length();
        }

        etFunction.getText().insert(position, value);

        etFunction.setSelection(position + value.length());
    }

    // Supprimer un caractère
    private void deleteLast() {

        int start = etFunction.getSelectionStart();
        int end = etFunction.getSelectionEnd();

        if (start < 0 || end < 0) return;

        if (start != end) {
            etFunction.getText().delete(start, end);
        } else if (start > 0) {
            etFunction.getText().delete(start - 1, start);
        }
    }

    // Tracer la fonction
    private void drawGraph() {

        String function = etFunction.getText().toString().trim();

        if (function.isEmpty()) {
            etFunction.setError("Entrez une fonction");
            return;
        }

        try {
            GraphView graph = new GraphView(this, function);

            graphContainer.removeAllViews();
            graphContainer.addView(graph);

        } catch (Exception e) {
            etFunction.setError("Fonction invalide");
        }
    }
}