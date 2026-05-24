package com.example.projet_mobile;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Inscription Enfant");
        }

        EditText etNom = findViewById(R.id.et_reg_nom);
        EditText etPrenom = findViewById(R.id.et_reg_prenom);
        EditText etAge = findViewById(R.id.et_reg_age);
        EditText etPays = findViewById(R.id.et_reg_pays);
        EditText etVille = findViewById(R.id.et_reg_ville);
        EditText etUser = findViewById(R.id.et_reg_user);
        EditText etPass = findViewById(R.id.et_reg_pass);
        Button btnSubmit = findViewById(R.id.btn_reg_submit);

        btnSubmit.setOnClickListener(v -> {
            String nom = etNom.getText().toString();
            String prenom = etPrenom.getText().toString();
            String ageStr = etAge.getText().toString();
            String pays = etPays.getText().toString();
            String ville = etVille.getText().toString();
            String user = etUser.getText().toString();
            String pass = etPass.getText().toString();

            if (nom.isEmpty() || prenom.isEmpty() || ageStr.isEmpty() || pays.isEmpty() || ville.isEmpty() || user.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
            } else {
                int age = Integer.parseInt(ageStr);
                User newUser = new User(nom, prenom, age, pays, ville, user, pass, false);
                DataManager.getInstance().addUser(newUser);
                Toast.makeText(this, "Inscription réussie !", Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }
}