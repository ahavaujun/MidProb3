package com.example.myapplication;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.appbar.MaterialToolbar;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void showImageInBottom(int drawableRes) {
        BottomFragment bottom = (BottomFragment) getSupportFragmentManager()
                .findFragmentById(R.id.bottom_container);
        if (bottom != null) {
            bottom.setImage(drawableRes);
        }
    }

    public void clearImageInBottom() {
        BottomFragment bottom = (BottomFragment) getSupportFragmentManager()
                .findFragmentById(R.id.bottom_container);
        if (bottom != null) {
            bottom.clearImage();
        }
    }
}
