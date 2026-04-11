package com.example.intent_example;

import android.annotation.SuppressLint;
import android.net.Uri;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button web, call, sms, email, camera, map,pick,gallery;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        web = findViewById(R.id.btnWeb);
        call = findViewById(R.id.btnCall);
        sms = findViewById(R.id.btnSms);
        email = findViewById(R.id.btnEmail);
        camera = findViewById(R.id.btnCamera);
        map = findViewById(R.id.btnMap);
        pick=findViewById(R.id.pick);
        gallery=findViewById(R.id.gallery);

        web.setOnClickListener(v -> {
            Intent i = new Intent(Intent.ACTION_VIEW,
                    Uri.parse("https://www.google.com"));
            startActivity(i);
        });

        call.setOnClickListener(v -> {
            Intent i = new Intent(Intent.ACTION_DIAL,
                    Uri.parse("tel:7517518417"));
            startActivity(i);
        });

        sms.setOnClickListener(v -> {
            Intent i = new Intent(Intent.ACTION_VIEW,
                    Uri.parse("sms:7517518417"));
            i.putExtra("sms_body", "Hello!");
            startActivity(i);
        });

        email.setOnClickListener(v -> {
            Intent i = new Intent(Intent.ACTION_SENDTO);
            i.setData(Uri.parse("mailto:pratiksha8767099934@gmail.com"));
            i.putExtra(Intent.EXTRA_SUBJECT, "Test");
            startActivity(i);
        });

        camera.setOnClickListener(v -> {
            Intent i = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            startActivity(i);
        });

        map.setOnClickListener(v -> {
            Intent i = new Intent(Intent.ACTION_VIEW,
                    Uri.parse("geo:0,0?q=Kolhapur"));
            startActivity(i);
        });


        pick.setOnClickListener(view -> {
            Intent i = new Intent(Intent.ACTION_PICK, ContactsContract.Contacts.CONTENT_URI);
            startActivity(i);

        });
        gallery.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(Intent.ACTION_PICK,
                        android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                startActivity(i);
            }
        });


    }
}