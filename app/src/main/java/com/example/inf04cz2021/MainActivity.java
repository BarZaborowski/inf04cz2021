package com.example.inf04cz2021;

import android.opengl.Visibility;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText email;
    TextView haslo1;
    TextView haslo2;
    TextView wynik;
    Button zaloguj;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);

            email = findViewById(R.id.Email);
            haslo1 = findViewById(R.id.Password1);
            haslo2 = findViewById(R.id.Password2);
            wynik = findViewById(R.id.wynik);
            zaloguj = findViewById(R.id.button);


            zaloguj.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    String has1 = haslo1.getText().toString();
                    String has2 = haslo2.getText().toString();
                    String eml = email.getText().toString();

                    if(eml.contains("@")) {
                        if (has1.equals(has2)) {
                            wynik.setText("Witaj " + eml);
                        }
                        else {
                            wynik.setText("Hasła się różnią");
                        }
                    }
                    else{
                        wynik.setText("Nieprawidłowy adres e-mail");
                    }
                    wynik.setVisibility(TextView.VISIBLE);
                }
            });

            return insets;
        });


    }
}
