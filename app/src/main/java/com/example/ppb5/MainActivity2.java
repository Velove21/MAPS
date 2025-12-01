package com.example.ppb5; // 1. Sesuaikan dengan package proyek Anda

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText; // 2. Tambahkan import untuk EditText

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        // Inisialisasi Views
        EditText edtWebsite = findViewById(R.id.edt_website);
        Button btnOpenWebsite = findViewById(R.id.btn_open_website);

        EditText edtLocation = findViewById(R.id.edt_location);
        Button btnOpenLocation = findViewById(R.id.btn_open_location);

        EditText edtShareText = findViewById(R.id.edt_share_text);
        Button btnShareText = findViewById(R.id.btn_share_text);

        // 1. Implicit Intent untuk membuka website
        btnOpenWebsite.setOnClickListener(v -> {
            // Pastikan URL diawali dengan http:// atau https://
            String url = edtWebsite.getText().toString().trim();
            if (!url.isEmpty()) {
                if (!url.startsWith("http://") && !url.startsWith("https://")) {
                    url = "https://" + url;
                }
                Intent openWebsiteIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
                startActivity(openWebsiteIntent);
            }
        });

        // 2. Implicit Intent untuk membuka lokasi di peta
        btnOpenLocation.setOnClickListener(v -> {
            String location = edtLocation.getText().toString().trim();
            if (!location.isEmpty()) {
                // Format geo:0,0?q=query untuk mencari lokasi
                Uri addressUri = Uri.parse("geo:0,0?q=" + Uri.encode(location));
                Intent openLocationIntent = new Intent(Intent.ACTION_VIEW, addressUri);
                startActivity(openLocationIntent);
            }
        });

        // 3. Implicit Intent untuk berbagi teks
        btnShareText.setOnClickListener(v -> {
            String textToShare = edtShareText.getText().toString().trim();
            if (!textToShare.isEmpty()) {
                Intent shareIntent = new Intent(Intent.ACTION_SEND);
                shareIntent.setType("text/plain");
                shareIntent.putExtra(Intent.EXTRA_TEXT, textToShare);

                // Membuat chooser agar pengguna bisa memilih aplikasi
                startActivity(Intent.createChooser(shareIntent, "Bagikan lewat..."));
            }
        });
    }
}
