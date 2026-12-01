package com.example.test_abc;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private ArrayList<Pytanie> pytaniaArrayList;
    private RadioGroup radioGroup;
    private RadioButton radioButtonA, radioButtonB, radioButtonC, radioButtonD;
    private TextView textView;
    private RadioButton[] radioButtons;
    int aktualnePytanie;
    private Button button;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        radioGroup = findViewById(R.id.radioGroup);
        radioButtonA = findViewById(R.id.radioButton);
        radioButtonB = findViewById(R.id.radioButton2);
        radioButtonC = findViewById(R.id.radioButton3);
        radioButtonD = findViewById(R.id.radioButton4);
        textView = findViewById(R.id.textViev);
        button = findViewById(R.id.button);

        radioButtons = new RadioButton[]{
                radioButtonA,radioButtonB,radioButtonC,radioButtonD
        };
        utworzPytania();
        wypelnijWidokPytania(0);

        button.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        if (aktualnePytanie++<pytaniaArrayList.size()-1){
                            sprawdzOdp(aktualnePytanie);
                            aktualnePytanie++;
                            wypelnijWidokPytania(aktualnePytanie);
                        }
                    }
                }
        );
    }
    private boolean sprawdzOdp(int ktorePytania) {

    }
    private void wypelnijWidokPytania(int ktorePytanie) {
        Pytanie aktualnePytanie = pytaniaArrayList.get(ktorePytanie);
        textView.setText(aktualnePytanie.getTrescPytania());
        for (int i = 0; i < radioButtons.length;i++) {
            radioButtons[i].setText(aktualnePytanie.getOdpowiedzi()[i]);
        }

    }
    private void utworzPytania() {
        pytaniaArrayList = new ArrayList<>();
        pytaniaArrayList.add(
                new Pytanie("Czy trela to goat",
                        0,
                        "kawal cwla",
                        "Jasne mordzia",
                        "nie byczq",
                        "niepojem")

        );
        pytaniaArrayList.add(
                new Pytanie("kto jest prawiczkiem",
                        2,
                        "nie ja",
                        "szczurek",
                        "trela",
                        "psikuta")

        );
        pytaniaArrayList.add(
                new Pytanie("kto ma bbl",
                        3,
                        "zygzak",
                        "seba",
                        "tomasz perla",
                        "blazej wolny")

        );
        pytaniaArrayList.add(
                new Pytanie("kto ma najdluzszego-",
                        0,
                        "ja",
                        "trela (slodziak taki)",
                        "tusk",
                        "kozacki")

        );
    }
}