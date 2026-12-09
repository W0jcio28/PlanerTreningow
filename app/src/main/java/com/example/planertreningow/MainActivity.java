package com.example.planertreningow;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private static final int[] GRAFIKI_CWICZEN = {
            R.drawable.cwiczenie0,
            R.drawable.cwiczenie1,
            R.drawable.cwiczenie2,
            R.drawable.cwiczenie3,
            R.drawable.cwiczenie4,
            R.drawable.cwiczenie5,
            R.drawable.cwiczenie6
    };

    private static final String[] NAZWY_CWICZEN = {
            "Losuj ćwiczenie",
            "Przysiad",
            "Pompki",
            "Plank",
            "Wykroki",
            "Burpees",
            "Podciąganie"
    };

    private final Random random = new Random();

    private Button losujCwiczenieButton;
    private Button minusButton;
    private Button plusButton;
    private Button nastepneCwiczenieButton;
    private Button resetButton;

    private ImageView cwiczenieImage;
    private TextView aktualneCwiczenieText;
    private TextView licznikSeriiText;
    private TextView sumaSeriiText;

    private int licznikSeriiAktualnegoCwiczenia = 0;
    private int lacznaLiczbaSerii = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        losujCwiczenieButton = findViewById(R.id.losujCwiczenieButton);
        minusButton = findViewById(R.id.minus);
        plusButton = findViewById(R.id.plus);
        nastepneCwiczenieButton = findViewById(R.id.nextEx);
        resetButton = findViewById(R.id.reset);

        cwiczenieImage = findViewById(R.id.cwiczenieImage);
        aktualneCwiczenieText = findViewById(R.id.aktualneCwiczenieText);
        licznikSeriiText = findViewById(R.id.iloscSerii);
        sumaSeriiText = findViewById(R.id.sumaSerii);

        ustawStanPoczatkowy();

        losujCwiczenieButton.setOnClickListener(this::wylosujCwiczenie);
        minusButton.setOnClickListener(this::zmniejszLiczbeSerii);
        plusButton.setOnClickListener(this::zwiekszLiczbeSerii);
        nastepneCwiczenieButton.setOnClickListener(this::przejdzDoNastepnegoCwiczenia);
        resetButton.setOnClickListener(this::zresetujTrening);
    }

    private void ustawStanPoczatkowy() {
        licznikSeriiAktualnegoCwiczenia = 0;
        lacznaLiczbaSerii = 0;
        ustawWidokCwiczenia(0);
        odswiezLiczniki();
    }

    private void ustawWidokCwiczenia(int indeksCwiczenia) {
        cwiczenieImage.setImageResource(GRAFIKI_CWICZEN[indeksCwiczenia]);
        aktualneCwiczenieText.setText(NAZWY_CWICZEN[indeksCwiczenia]);
    }

    private void odswiezLiczniki() {
        licznikSeriiText.setText(String.valueOf(licznikSeriiAktualnegoCwiczenia));
        sumaSeriiText.setText(String.valueOf(lacznaLiczbaSerii));
    }

    private void wylosujCwiczenie(View v) {
        int wylosowanyNumer = random.nextInt(6) + 1;
        ustawWidokCwiczenia(wylosowanyNumer);

        licznikSeriiAktualnegoCwiczenia = 0;
        licznikSeriiText.setText(String.valueOf(licznikSeriiAktualnegoCwiczenia));
    }

    private void przejdzDoNastepnegoCwiczenia(View v) {
        lacznaLiczbaSerii += licznikSeriiAktualnegoCwiczenia;
        sumaSeriiText.setText(String.valueOf(lacznaLiczbaSerii));
        wylosujCwiczenie(v);
    }

    private void zmniejszLiczbeSerii(View v) {
        if (licznikSeriiAktualnegoCwiczenia > 0) {
            licznikSeriiAktualnegoCwiczenia--;
            licznikSeriiText.setText(String.valueOf(licznikSeriiAktualnegoCwiczenia));
        }
    }

    private void zwiekszLiczbeSerii(View v) {
        licznikSeriiAktualnegoCwiczenia++;
        licznikSeriiText.setText(String.valueOf(licznikSeriiAktualnegoCwiczenia));
    }

    private void zresetujTrening(View v) {
        ustawStanPoczatkowy();
    }
}