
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
import java.util.List;

public class ChildMainActivity extends AppCompatActivity {

    private ListView lvRequests;
    private List<ChocolateRequest> requests;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_child_main);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Espace Enfant");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        this.lvRequests = (ListView) findViewById(R.id.lv_requests);

        loadRequests();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadRequests();
    }

    private void loadRequests() {

        this.requests = DataManager.getInstance().getCurrentUser().getChocolateRequests();

        ArrayAdapter<ChocolateRequest> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                this.requests
        );

        this.lvRequests.setAdapter(adapter);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.child_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        int id = item.getItemId();

        if (id == android.R.id.home) {
            finish();
            return true;
        }

        if (id == R.id.menu_submit_request) {
            Intent i = new Intent(this, SubmitRequestActivity.class);
            startActivity(i);
            return true;
        }

        if (id == R.id.menu_logout) {
            DataManager.getInstance().setCurrentUser(null);

            Toast.makeText(this, "Déconnexion réussie", Toast.LENGTH_SHORT).show();

            Intent i = new Intent(this, MainActivity.class);
            i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(i);
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}