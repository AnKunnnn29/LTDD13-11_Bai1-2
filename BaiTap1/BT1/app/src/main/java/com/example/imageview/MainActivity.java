package com.example.imageview;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private ConstraintLayout bg_layout;
    private final ArrayList<Integer> hinhnen = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bg_layout = findViewById(R.id.bg_layout);
        hinhnen.add(R.drawable.bg1);
        hinhnen.add(R.drawable.bg2);
        hinhnen.add(R.drawable.bg3);
        hinhnen.add(R.drawable.bg4);

        Random random = new Random();
        int vitri = random.nextInt(hinhnen.size());
        bg_layout.setBackgroundResource(hinhnen.get(vitri));
    }
}
