package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
EditText editTextEmail,editTextHaslo,editTextPowtorzone;
Button buttonWyslij;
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
        editTextEmail=findViewById(R.id.editTextText);
        editTextHaslo=findViewById(R.id.editTextTextPassword);
        editTextPowtorzone=findViewById(R.id.editTextTextPassword2);
        buttonWyslij=findViewById(R.id.button);

        buttonWyslij.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        String email=editTextEmail.getText().toString();
                        String haslo=editTextHaslo.getText().toString();
                        String powtorzeone=editTextPowtorzone.getText().toString();
                        if(email.contains("@")&&email.contains(".")){
                            if(haslo.equals(powtorzeone)){
                                    Toast.makeText(MainActivity.this, "Wysłano"+" "+sprawdzHaslo(haslo), Toast.LENGTH_SHORT).show();
                            }else{
                                Toast.makeText(MainActivity.this, "hasła muszą być takie same", Toast.LENGTH_SHORT).show();
                            }
                        }else{
                            Toast.makeText(MainActivity.this, "Emial ma zły format", Toast.LENGTH_SHORT).show();
                        }
                    }
                }
        );
    }

    public String sprawdzHaslo(String haslo) {

        boolean mala = haslo.matches(".*[a-z].*");
        boolean duza = haslo.matches(".*[A-Z].*");
        boolean cyfra = haslo.matches(".*[0-9].*");
        boolean specjalny = haslo.matches(".*[!@#$%^&*()].*");

        if (haslo.length() >= 12 && mala && duza && cyfra && specjalny){
            return "silne hasło";
        }
        else if (haslo.length() >= 8 && mala && duza && cyfra && specjalny){
            return "średnie hasło";
        } else {
            return "słabe hasło";
        }
    }


    public boolean czyDobre(String email, String haslo,String drugieHaslo){
        boolean czyEmial=false;
        boolean czyHaslo=false;
        if(email){
            if(haslo.equals(drugieHaslo)){
                czyHaslo=true;
            }else{
                czyHaslo=false;
            }
        }else{
            czyEmial=false;
        }
        if(!czyEmial){
            return false;
        }
        if(!czyHaslo){
            return false;
        }
        return true;
    }
}