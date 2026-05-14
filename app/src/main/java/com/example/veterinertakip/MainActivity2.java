package com.example.veterinertakip;

import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity2 extends AppCompatActivity {

    private Button btnGeri;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        btnGeri = findViewById(R.id.btnGeri);

        // GERİ DÖN (Mevcut sayfayı kapatarak bir önceki sayfaya döner)
        btnGeri.setOnClickListener(v -> finish());
    }
}