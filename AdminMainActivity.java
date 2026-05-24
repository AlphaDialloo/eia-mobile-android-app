package com.example.projet_mobile;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

public class AdminMainActivity extends AppCompatActivity {

    private ListView lvChildren;
    private List<User> children;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_main);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Espace Administrateur");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        this.lvChildren = (ListView) findViewById(R.id.lv_admin_children);
        loadChildren();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadChildren();
    }

    private void loadChildren() {
        this.children = new ArrayList<>();

        for (User user : DataManager.getInstance().getUsers()) {
            if (!user.isAdmin()) {
                this.children.add(user);
            }
        }

        List<String> displayList = new ArrayList<>();

        for (User child : this.children) {
            displayList.add(child.getNom() + " " + child.getPrenom());
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                displayList
        );

        this.lvChildren.setAdapter(adapter);

        this.lvChildren.setOnItemClickListener((parent, view, position, id) -> {
            Intent i = new Intent(this, AdminChildDetailsActivity.class);
            i.putExtra("username", this.children.get(position).getUsername());
            startActivity(i);
        });
    }

    private void clearSharedPreferences() {
        SharedPreferences preferences = getSharedPreferences("monCoffre", MODE_PRIVATE);
        SharedPreferences.Editor editor = preferences.edit();
        editor.clear();
        editor.apply();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.admin_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == android.R.id.home) {
            finish();
            return true;
        } else if (id == R.id.menu_logout) {
            DataManager.getInstance().setCurrentUser(null);
            clearSharedPreferences();

            Toast.makeText(this, "Déconnexion réussie", Toast.LENGTH_SHORT).show();

            Intent i = new Intent(this, MainActivity.class);
            i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(i);
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}