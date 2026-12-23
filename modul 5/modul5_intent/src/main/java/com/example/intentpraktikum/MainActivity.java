package com.example.intentpraktikum;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.net.Uri;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        findViewById(R.id.btnOpenSecond).setOnClickListener(v ->
                startActivity(new Intent(this, SecondActivity.class)));
        findViewById(R.id.btnOpenBrowser).setOnClickListener(v ->
                startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.unipma.ac.id"))));
    }
}
