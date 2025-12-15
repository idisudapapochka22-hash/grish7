package com.example.grishin7;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void Skeleton(View view) {
        Toast sceletonToast = Toast.makeText(getApplicationContext(), "Был выбран скелет", Toast.LENGTH_LONG);
        sceletonToast.show();
    }

    public void Enderman(View view) {
        Toast endermanToast = Toast.makeText(getApplicationContext(), "Был выбран эндермен", Toast.LENGTH_LONG);
        endermanToast.show();
    }

    public void Zombie(View view) {
        Toast zombieToast = Toast.makeText(getApplicationContext(), "Был выбран зомби", Toast.LENGTH_LONG);
        zombieToast.show();
    }
}