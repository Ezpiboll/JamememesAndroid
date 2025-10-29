package com.example.jamesfinish;

import android.app.AlertDialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.FirebaseDatabase;

import java.text.DateFormat;
import java.util.Calendar;

public class UploadActivity extends AppCompatActivity {

    Button saveButton;
    EditText uploadTopic, uploadDesc, uploadLang;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_upload);

        // Referencias a vistas (asegúrate que existan en tu XML)
        uploadDesc = findViewById(R.id.uploadDesc);
        uploadTopic = findViewById(R.id.uploadTopic);
        uploadLang  = findViewById(R.id.uploadLang);
        saveButton  = findViewById(R.id.saveButton);

        saveButton.setOnClickListener(v -> uploadData());
    }

    private void uploadData() {
        String title = uploadTopic.getText().toString().trim();
        String desc  = uploadDesc.getText().toString().trim();
        String lang  = uploadLang.getText().toString().trim();

        // Validaciones simples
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

        // Dialog de progreso (opcional)
        AlertDialog dialog = new AlertDialog.Builder(UploadActivity.this)
                .setView(R.layout.progress_layout)
                .setCancelable(false)
                .create();
        dialog.show();

        // Construye el objeto sin imagen
        DataClass dataClass = new DataClass(title, desc, lang);

        String currentDate = DateFormat.getDateTimeInstance().format(Calendar.getInstance().getTime());

        // Guarda en Realtime Database (usa el título como key, como en tu código original)
        FirebaseDatabase.getInstance()
                .getReference("jamesev")
                .child(currentDate)
                .setValue(dataClass)
                .addOnCompleteListener(new OnCompleteListener<Void>() {
                    @Override public void onComplete(@NonNull Task<Void> task) {
                        dialog.dismiss();
                        if (task.isSuccessful()) {
                            Toast.makeText(UploadActivity.this, "Guardado", Toast.LENGTH_SHORT).show();
                            finish();
                        } else {
                            Toast.makeText(UploadActivity.this, "Error al guardar", Toast.LENGTH_SHORT).show();
                        }
                    }
                });
    }

}
