
package com.example.projet_mobile;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private EditText etUsername;
    private EditText etPassword;
    private Button btnLogin;
    private Button btnRegister;
    private boolean isAdminLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Connexion");
        }

        this.isAdminLogin = getIntent().getBooleanExtra("isAdminLogin", false);

        this.etUsername = (EditText) findViewById(R.id.et_username);
        this.etPassword = (EditText) findViewById(R.id.et_password);
        this.btnLogin = (Button) findViewById(R.id.btn_login);
        this.btnRegister = (Button) findViewById(R.id.btn_register);

        if (!this.isAdminLogin) {
            this.btnRegister.setVisibility(View.VISIBLE);
        }

        if (this.isAdminLogin) {
            this.etUsername.setText(readFromSharedPreference("adminUser"));
            this.etPassword.setText(readFromSharedPreference("adminPass"));
        }

        this.btnLogin.setOnClickListener(v -> {

            String user = this.etUsername.getText().toString().trim();
            String pass = this.etPassword.getText().toString().trim();

            User loggedUser = DataManager.getInstance().login(user, pass);

            if (loggedUser != null) {

                if (this.isAdminLogin && !loggedUser.isAdmin()) {
                    Toast.makeText(this, "Accès réservé aux administrateurs", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (loggedUser.isAdmin()) {
                    writeToSharedPreference("adminUser", user);
                    writeToSharedPreference("adminPass", pass);
                    Toast.makeText(this, "Infos sauvegardées", Toast.LENGTH_SHORT).show();
                }

                Intent i;

                if (loggedUser.isAdmin()) {
                    i = new Intent(this, AdminMainActivity.class);
                } else {
                    i = new Intent(this, ChildMainActivity.class);
                }

                startActivity(i);
                finish();

            } else {
                Toast.makeText(this, "Identifiants invalides", Toast.LENGTH_SHORT).show();
            }
        });

        this.btnRegister.setOnClickListener(v -> {
            Intent i = new Intent(this, RegisterActivity.class);
            startActivity(i);
        });
    }

    private void writeToSharedPreference(String key, String msg) {
        SharedPreferences preferences = getSharedPreferences("monCoffre", MODE_PRIVATE);
        SharedPreferences.Editor editor = preferences.edit();
        editor.putString(key, msg);
        editor.apply();
    }

    private String readFromSharedPreference(String key) {
        SharedPreferences preferences = getSharedPreferences("monCoffre", MODE_PRIVATE);
        return preferences.getString(key, "");
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}