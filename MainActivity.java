package com.example.projet_mobile;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Button btnChild;
    private Button btnAdmin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        SharedPreferences prefs = getSharedPreferences("AdminPrefs", MODE_PRIVATE);
        boolean isAdminLoggedIn = prefs.getBoolean("isAdminLoggedIn", false);

        if (isAdminLoggedIn) {
            String adminUsername = prefs.getString("adminUsername", "");

            for (User user : DataManager.getInstance().getUsers()) {
                if (user.getUsername().equals(adminUsername) && user.isAdmin()) {
                    DataManager.getInstance().setCurrentUser(user);

                    Intent i = new Intent(this, AdminMainActivity.class);
                    startActivity(i);
                    finish();
                    return;
                }
            }
        }

        setContentView(R.layout.activity_main);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        this.btnChild = (Button) findViewById(R.id.btn_child);
        this.btnAdmin = (Button) findViewById(R.id.btn_admin);

        this.btnChild.setOnClickListener(v -> {
            Intent i = new Intent(this, LoginActivity.class);
            i.putExtra("isAdminLogin", false);
            startActivity(i);
        });

        this.btnAdmin.setOnClickListener(v -> {
            Intent i = new Intent(this, LoginActivity.class);
            i.putExtra("isAdminLogin", true);
            startActivity(i);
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