package com.example.projet_mobile;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class UpdateProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_profile);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Modifier Profil");
        }

        User currentUser = DataManager.getInstance().getCurrentUser();
        EditText etUser = findViewById(R.id.et_upd_user);
        EditText etPass = findViewById(R.id.et_upd_pass);
        Button btnSubmit = findViewById(R.id.btn_upd_submit);

        if (currentUser != null) {
            etUser.setText(currentUser.getUsername());
            etPass.setText(currentUser.getPassword());
        }

        btnSubmit.setOnClickListener(v -> {
            String newUser = etUser.getText().toString();
            String newPass = etPass.getText().toString();

            if (newUser.isEmpty() || newPass.isEmpty()) {
                Toast.makeText(this, "Champs vides", Toast.LENGTH_SHORT).show();
            } else {
                currentUser.setUsername(newUser);
                currentUser.setPassword(newPass);
                Toast.makeText(this, "Profil mis à jour", Toast.LENGTH_SHORT).show();
                finish();
            }
        });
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