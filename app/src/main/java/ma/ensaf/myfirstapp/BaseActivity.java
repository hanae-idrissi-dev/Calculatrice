package ma.ensaf.myfirstapp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;

import android.content.Intent;
import android.os.Bundle;

import com.google.android.material.navigation.NavigationView;

public class BaseActivity extends AppCompatActivity {

    DrawerLayout drawerLayout;
    NavigationView navigationView;
    Toolbar toolbar;

    ActionBarDrawerToggle toogle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_base);

        // Récupérer les éléments du XML
        drawerLayout = findViewById(R.id.drawlayout);
        navigationView = findViewById(R.id.navigationView);
        toolbar = findViewById(R.id.toolbar);

        // Configurer la Toolbar
        setSupportActionBar(toolbar);

        // Relier la Toolbar au DrawerLayout
        toogle = new ActionBarDrawerToggle(
                this,
                drawerLayout,
                toolbar,
                R.string.open,
                R.string.close
        );

        drawerLayout.addDrawerListener(toogle);
        toogle.syncState();

        // Gérer les clics sur les éléments du menu
        navigationView.setNavigationItemSelectedListener(item -> {

            int id = item.getItemId();

            if (id == R.id.cal_standard) {

                if (!(this instanceof calculstandard)) {
                    startActivity(new Intent(this, calculstandard.class));
                }

            } else if (id == R.id.calc_scient) {

                if (!(this instanceof calculscientifique)) {
                    startActivity(new Intent(this, calculscientifique.class));
                }

            } else if (id == R.id.clc_graphique) {

                if (!(this instanceof calculgraphique)) {
                    startActivity(new Intent(this, calculgraphique.class));
                }
            }

            drawerLayout.closeDrawers();

            return true;
        });
    }

    // Ajouter le layout de chaque calculatrice
    protected void setCalculatorLayout(int layout) {

        getLayoutInflater().inflate(
                layout,
                findViewById(R.id.content),
                true
        );
    }
}