package com.example.imageview;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.widget.Button;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;

import java.util.ArrayList;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private ImageView img1;
    private Button img2;
    private ConstraintLayout bg;
    private final ArrayList<Integer> list = new ArrayList<>();
    private final Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        img1 = findViewById(R.id.imageView1);
        img2 = findViewById(R.id.imageButton1);
        bg = findViewById(R.id.bg_layout);
        list.add(R.drawable.bg1);
        list.add(R.drawable.bg2);
        list.add(R.drawable.bg3);
        list.add(R.drawable.bg4);

        int index = random.nextInt(list.size());

        bg.setBackgroundResource(list.get(index));
        img2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                int index = random.nextInt(list.size());
                img1.setImageResource(list.get(index));

                ViewGroup.LayoutParams params = img1.getLayoutParams();
                params.width = 550;
                params.height = 550;
                img1.setLayoutParams(params);

                ConstraintSet constraintSet = new ConstraintSet();
                constraintSet.clone(bg);
                constraintSet.centerHorizontally(R.id.imageView1, ConstraintSet.PARENT_ID);
                constraintSet.centerVertically(R.id.imageView1, ConstraintSet.PARENT_ID);
                constraintSet.applyTo(bg);
            }
        });
    }
}
