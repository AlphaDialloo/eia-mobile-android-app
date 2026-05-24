
package com.example.projet_mobile;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class SubmitRequestActivity extends AppCompatActivity {

    private Spinner spType;
    private EditText etName;
    private EditText etDesc;
    private EditText etPrice;
    private Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_submit_request);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Nouvelle Demande");
        }

        spType = findViewById(R.id.sp_choco_type);
        etName = findViewById(R.id.et_choco_name);
        etDesc = findViewById(R.id.et_choco_desc);
        etPrice = findViewById(R.id.et_choco_price);
        btnSubmit = findViewById(R.id.btn_choco_submit);

        String[] types = {"Noir", "Lait", "Blanc", "Personnel"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                types
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spType.setAdapter(adapter);

        spType.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String typeChoisi = types[position];

                if (typeChoisi.equals("Noir")) {
                    etName.setText("Chocolat Noir 70%");
                    etDesc.setText("Tablette de chocolat noir intense");
                    etPrice.setText("3.50");
                }

                if (typeChoisi.equals("Lait")) {
                    etName.setText("Chocolat au Lait");
                    etDesc.setText("Tablette de chocolat au lait crémeux");
                    etPrice.setText("3.00");
                }

                if (typeChoisi.equals("Blanc")) {
                    etName.setText("Chocolat Blanc");
                    etDesc.setText("Tablette de chocolat blanc à la vanille");
                    etPrice.setText("3.25");
                }

                if (typeChoisi.equals("Personnel")) {
                    etName.setText("");
                    etDesc.setText("");
                    etPrice.setText("5.00");
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        btnSubmit.setOnClickListener(v -> {
            String type = spType.getSelectedItem().toString();
            String nom = etName.getText().toString();
            String description = etDesc.getText().toString();
            String prixTexte = etPrice.getText().toString();

            if (nom.isEmpty() || prixTexte.isEmpty()) {
                Toast.makeText(this, "Veuillez remplir les informations", Toast.LENGTH_SHORT).show();
            } else {
                try {
                    double prix = Double.parseDouble(prixTexte);

                    ChocolateRequest demande = new ChocolateRequest(type, nom, description, prix);
                    DataManager.getInstance().getCurrentUser().addChocolateRequest(demande);

                    Toast.makeText(this, "Demande ajoutée avec succès !", Toast.LENGTH_SHORT).show();
                    finish();

                } catch (NumberFormatException e) {
                    Toast.makeText(this, "Prix invalide", Toast.LENGTH_SHORT).show();
                }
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