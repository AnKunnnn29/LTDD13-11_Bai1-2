package com.example.imageview;

import android.os.Bundle;
import android.widget.CompoundButton;
import android.widget.Switch;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private Switch backgroundSwitch;
    private ConstraintLayout bgLayout;
    private final Random random = new Random();
    private final int[] backgrounds = {R.drawable.bg1, R.drawable.bg2, R.drawable.bg3, R.drawable.bg4};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        backgroundSwitch = findViewById(R.id.background_switch);
        bgLayout = findViewById(R.id.bg_layout);

        backgroundSwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    int randomIndex = random.nextInt(backgrounds.length);
                    bgLayout.setBackgroundResource(backgrounds[randomIndex]);
                } else {
                    bgLayout.setBackgroundResource(0);
                }
            }
        });
    }
}
