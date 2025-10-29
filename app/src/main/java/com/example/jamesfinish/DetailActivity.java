package com.example.jamesfinish;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class DetailActivity extends AppCompatActivity {

    private String key = "";
    private String title = "", desc = "", lang = "";

    private DatabaseReference databaseReference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        TextView tvTitle = findViewById(R.id.detailTitle);
        TextView tvLang  = findViewById(R.id.detailLang);
        TextView tvDesc  = findViewById(R.id.detailDesc);

        // Recuperar datos del intent
        Bundle b = getIntent().getExtras();
        if (b == null) {
            Toast.makeText(this, "Sin datos", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        title = firstNonEmpty(b.getString("dataTitle", ""), b.getString("Title", ""));
        desc  = firstNonEmpty(b.getString("dataDesc", ""), b.getString("Descripcion", ""));
        lang  = firstNonEmpty(b.getString("dataLang", ""), b.getString("language", ""));
        key   = firstNonEmpty(b.getString("key", ""), b.getString("Key", ""));

        if (TextUtils.isEmpty(key)) {
            Toast.makeText(this, "Falta la clave del registro", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        // Mostrar los datos
        tvTitle.setText(title);
        tvLang.setText(lang);
        tvDesc.setText(desc);

        // Inicializar referencia a Firebase
        databaseReference = FirebaseDatabase.getInstance().getReference("jamesev").child(key);

        // --- BOTÓN EDITAR ---
        findViewById(R.id.editButton).setOnClickListener(v -> {
            Intent i = new Intent(DetailActivity.this, UpdateActivity.class);
            i.putExtra("dataTitle", title);
            i.putExtra("dataDesc", desc);
            i.putExtra("dataLang", lang);
            i.putExtra("key", key);
            startActivity(i);
        });

        // --- BOTÓN ELIMINAR ---
        findViewById(R.id.deleteButton).setOnClickListener(v -> {
            AlertDialog.Builder builder = new AlertDialog.Builder(DetailActivity.this);
            builder.setTitle("Eliminar registro");
            builder.setMessage("¿Seguro que deseas eliminar este registro?");
            builder.setPositiveButton("Sí", (dialog, which) -> {
                databaseReference.removeValue()
                        .addOnSuccessListener(unused -> {
                            Toast.makeText(DetailActivity.this, "Eliminado correctamente", Toast.LENGTH_SHORT).show();
                            startActivity(new Intent(DetailActivity.this, MainActivity.class));
                            finish();
                        })
                        .addOnFailureListener(e ->
                                Toast.makeText(DetailActivity.this, "Error al eliminar: " + e.getMessage(), Toast.LENGTH_LONG).show()
                        );
            });
            builder.setNegativeButton("Cancelar", (dialog, which) -> dialog.dismiss());
            builder.show();
        });
    }

    private static String firstNonEmpty(String a, String b) {
        return !TextUtils.isEmpty(a) ? a : (b == null ? "" : b);
    }
}
