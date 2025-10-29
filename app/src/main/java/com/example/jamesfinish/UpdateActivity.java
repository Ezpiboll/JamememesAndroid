package com.example.jamesfinish;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.HashMap;
import java.util.Map;

public class UpdateActivity extends AppCompatActivity {

    private Button updateButton;
    private EditText updateDesc, updateTitle, updateLang;

    private DatabaseReference itemRef;
    private String key = "";   // id del registro en "jamesev"

    private AlertDialog progressDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update);

        updateButton = findViewById(R.id.updateButton);
        updateDesc   = findViewById(R.id.updateDesc);
        updateLang   = findViewById(R.id.updateLang);
        updateTitle  = findViewById(R.id.updateTitle);

        // === Recibir datos del Intent ===
        Bundle b = getIntent().getExtras();
        if (b == null) {
            Toast.makeText(this, "Sin datos para editar", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        // Soporta dos juegos de nombres de extras por compatibilidad:
        // Preferidos: dataTitle/dataDesc/dataLang
        String inTitle = getFirstNonEmpty(
                b.getString("dataTitle", ""),
                b.getString("Titulo", "")
        );
        String inDesc  = getFirstNonEmpty(
                b.getString("dataDesc", ""),
                b.getString("Descripcion", "")
        );
        String inLang  = getFirstNonEmpty(
                b.getString("dataLang", ""),
                b.getString("lenguaje", "")
        );
        key = b.getString("key", "");

        if (TextUtils.isEmpty(key)) {
            Toast.makeText(this, "Falta la clave del registro", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        // Pinta los campos
        updateTitle.setText(inTitle);
        updateDesc.setText(inDesc);
        updateLang.setText(inLang);

        // Referencia al nodo a actualizar
        itemRef = FirebaseDatabase.getInstance()
                .getReference("jamesev")
                .child(key);

        updateButton.setOnClickListener(v -> doUpdate());
    }

    private void doUpdate() {
        String title = updateTitle.getText().toString().trim();
        String desc  = updateDesc.getText().toString().trim();
        String lang  = updateLang.getText().toString().trim();

        if (title.isEmpty() || desc.isEmpty() || lang.isEmpty()) {
            Toast.makeText(this, "Completa todos los campos.", Toast.LENGTH_SHORT).show();
            return;
        }

        showLoading(true);

        // IMPORTANTE: las keys del mapa deben coincidir con los nombres de propiedades
        // que guardas en Firebase (ajústalas si tu DataClass usa otros nombres).
        Map<String, Object> updates = new HashMap<>();
        updates.put("dataTitle", title);
        updates.put("dataDesc",  desc);
        updates.put("dataLang",  lang);

        itemRef.updateChildren(updates)
                .addOnSuccessListener(unused -> {
                    showLoading(false);
                    Toast.makeText(this, "Actualizado correctamente", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(this, MainActivity.class));
                    finish();
                })
                .addOnFailureListener(e -> {
                    showLoading(false);
                    Toast.makeText(this, "Error al actualizar: " + e.getMessage(), Toast.LENGTH_LONG).show();
                });
    }

    private void showLoading(boolean show) {
        if (show) {
            if (progressDialog == null) {
                progressDialog = new AlertDialog.Builder(this)
                        .setView(R.layout.progress_layout)
                        .setCancelable(false)
                        .create();
            }
            progressDialog.show();
        } else if (progressDialog != null && progressDialog.isShowing()) {
            progressDialog.dismiss();
        }
    }

    private static String getFirstNonEmpty(String a, String b) {
        return !TextUtils.isEmpty(a) ? a : (b == null ? "" : b);
    }
}
