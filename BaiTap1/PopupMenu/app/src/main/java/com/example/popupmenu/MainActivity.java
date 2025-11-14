package com.example.popupmenu;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.PopupMenu;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button btnButton;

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

        btnButton = findViewById(R.id.btnShowPopup);
        btnButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ShowPopupMenu();
            }
        });
    }

    private void ShowPopupMenu(){
        PopupMenu popupMenu = new PopupMenu(this,btnButton);
        popupMenu.getMenuInflater().inflate(R.menu.menu_setting,popupMenu.getMenu());
        popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
            @Override
            public boolean onMenuItemClick(MenuItem item) {
                int itemId = item.getItemId();
                if (itemId == R.id.menuSetting) {
                    btnButton.setText("Cài đặt");
                    Toast.makeText(MainActivity.this, "Bạn đang chọn Cài đặt", Toast.LENGTH_LONG).show();
                } else if (itemId == R.id.menuShare) {
                    btnButton.setText("Chia sẻ");
                    Toast.makeText(MainActivity.this, "Bạn đang chọn Chia sẻ", Toast.LENGTH_LONG).show();
                } else if (itemId == R.id.menuLogout) {
                    btnButton.setText("Đăng xuất");
                    Toast.makeText(MainActivity.this, "Bạn đang chọn Đăng xuất", Toast.LENGTH_LONG).show();
                }
                return false;
            }
        });
        popupMenu.show();
    }
}