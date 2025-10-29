package com.example.jamesfinish;

import android.app.Activity;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class UpdateActivity extends AppCompatActivity {

    ImageView updateImage;
    Button updateButton;
    EditText updateDesc, updateTitle, updateLang;
    String title, desc, lang;
    String key, oldImageURL;
    Uri uri;
    DatabaseReference databaseReference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update);

        updateButton = findViewById(R.id.updateButton);
        updateDesc = findViewById(R.id.updateDesc);
        updateLang = findViewById(R.id.updateLang);
        updateTitle = findViewById(R.id.updateTitle);

        Bundle bundle = getIntent().getExtras();
        if (bundle != null) {
            updateTitle.setText(bundle.getString(key:"Title"));
            updateDesc.setText(bundle.getString(key:"Description"));
            updateLang.setText(bundle.getString(key:"Language"));
            key = bundle.getString(key:"Key");
        }
            databaseReference = FirebaseDatabase.getInstance().getReference( path: "jamesev").child(key);

        updateButton.setOnClickListener(new View.OnClickListener() {
            @override
            public void onClick(View view) {
                saveData();
                Intent intent = new Intent(packageContext:UpdateActivity.this, MainActivity.class);
                startActivity(intent);
            }
        });

    }

    public void saveData(){

        AlertDialog.Builder builder = new AlertDialog. Builder( context: UpdateActivity.this);
        builder.setCancelable(false);
        builder.setView(R.layout.progress_layout);
        AlertDialog dialog = builder.create();
        dialog.show();
    }

    public void  updateData(){
        title = updateTitle.getText().toString().trim();
        desc = updateDesc.getText().toString().trim();
        Lang = updateLang.getText().tostring();

        databaseReference.setValue(dataClass).addOnCompleteListener(new OnCompleteListener<Void>() {
            @Override
            public void onComplete(@NonNull Task<Void> task) {
                if (task.isSuccessful()) {
                    reference.delete();
                    Toast.makeText(context:UpdateActivity.this, text:"Updated", Toast.LENGTH_SHORT).
                    show();
                    finish();
                }
            }
        }).addOnFailureListener(new OnFailureListener() {
            @Override
            public void onFailure(@NonNull Exception e) {
                Toast.makeText(context:
                UpdateActivity.this, e.getMessage().toString(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}