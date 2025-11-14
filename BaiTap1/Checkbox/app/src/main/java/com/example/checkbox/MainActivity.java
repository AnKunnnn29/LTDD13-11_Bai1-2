package com.example.checkbox;

import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.RadioGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;

public class MainActivity extends AppCompatActivity {

    private ConstraintLayout mainLayout;
    private CheckBox checkBox;
    private CardView cardView;
    private RadioGroup radioGroup;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mainLayout = findViewById(R.id.main);
        checkBox = findViewById(R.id.checkBox);
        cardView = findViewById(R.id.cardView);
        radioGroup = findViewById(R.id.radioGroup1);

        cardView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                checkBox.toggle();
            }
        });

        checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    updateBackground();
                } else {
                    mainLayout.setBackgroundResource(R.drawable.ic_launcher_foreground);
                }
            }
        });

        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                if (checkBox.isChecked()) {
                    updateBackground();
                }
            }
        });

        // Set initial background
        updateBackground();
    }

    private void updateBackground() {
        int checkedId = radioGroup.getCheckedRadioButtonId();
        if (checkedId == R.id.radioButton) {
            mainLayout.setBackgroundResource(R.drawable.bg3);
        } else if (checkedId == R.id.radioButton2) {
            mainLayout.setBackgroundResource(R.drawable.bg4);
        }
    }
}
