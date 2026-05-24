
package com.example.projet_mobile;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class AdminChildDetailsActivity extends AppCompatActivity {

    private TextView tvInfo;
    private ListView lvRequests;
    private Button btnRetour;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_child_details);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        this.tvInfo = (TextView) findViewById(R.id.tv_det_info);
        this.lvRequests = (ListView) findViewById(R.id.lv_det_requests);
        this.btnRetour = (Button) findViewById(R.id.btn_retour);

        this.btnRetour.setOnClickListener(v -> finish());

        User child = (User) getIntent().getSerializableExtra("selected_user");

        if (child != null) {
            String info = "Nom: " + child.getNom() + "\n" +
                    "Prénom: " + child.getPrenom() + "\n" +
                    "Âge: " + child.getAge() + "\n" +
                    "Pays: " + child.getPays() + "\n" +
                    "Ville: " + child.getVille() + "\n" +
                    "Username: " + child.getUsername();

            this.tvInfo.setText(info);

            ArrayAdapter<ChocolateRequest> adapter = new ArrayAdapter<>(
                    this,
                    android.R.layout.simple_list_item_1,
                    child.getChocolateRequests()
            );

            this.lvRequests.setAdapter(adapter);
        }
    }
}