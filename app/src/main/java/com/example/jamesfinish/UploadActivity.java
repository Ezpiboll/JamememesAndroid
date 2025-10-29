package com.example.jamesfinish;

import android.app.AlertDialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class UploadActivity extends AppCompatActivity {

    private Button saveButton;
    private EditText uploadTopic, uploadDesc, uploadLang;

    private AlertDialog progressDialog;
    private DatabaseReference ref;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_upload);

        uploadDesc = findViewById(R.id.uploadDesc);
        uploadTopic = findViewById(R.id.uploadTopic);
        uploadLang  = findViewById(R.id.uploadLang);
        saveButton  = findViewById(R.id.saveButton);

        ref = FirebaseDatabase.getInstance().getReference("jamesev");

        saveButton.setOnClickListener(v -> uploadData());
    }

    private void uploadData() {
        String title = uploadTopic.getText().toString().trim();
        String desc  = uploadDesc.getText().toString().trim();
        String lang  = uploadLang.getText().toString().trim();

        // Validaciones
        if (TextUtils.isEmpty(title)) {
            uploadTopic.setError("Requerido");
            uploadTopic.requestFocus();
            return;
        }
        if (TextUtils.isEmpty(desc)) {
            uploadDesc.setError("Requerido");
            uploadDesc.requestFocus();
            return;
        }
        if (TextUtils.isEmpty(lang)) {
            uploadLang.setError("Requerido");
            uploadLang.requestFocus();
            return;
        }

        showLoading(true);

        // Crea objeto (ajusta nombres si tu DataClass difiere)
        DataClass data = new DataClass(title, desc, lang);

        // Genera key automática segura
        String key = ref.push().getKey();
        if (key == null) {
            showLoading(false);
            Toast.makeText(this, "No se pudo generar la clave", Toast.LENGTH_SHORT).show();
            return;
        }

        // (opcional) guardar la key dentro del objeto
        data.setKey(key);

        ref.child(key).setValue(data)
                .addOnCompleteListener(this::onUploadComplete)
                .addOnFailureListener(e -> {
                    showLoading(false);
                    Toast.makeText(this, "Error al guardar: " + e.getMessage(), Toast.LENGTH_LONG).show();
                });
    }

    private void onUploadComplete(@NonNull Task<Void> task) {
        showLoading(false);
        if (task.isSuccessful()) {
            Toast.makeText(this, "Guardado", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Error al guardar", Toast.LENGTH_SHORT).show();
        }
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
}
