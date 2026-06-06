package com.example.kareem_j_abulaban_1320224828;

import android.os.Bundle;
import android.view.MenuItem;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.widget.PopupMenu;


import com.example.kareem_j_abulaban_1320224828.databinding.ActivityModeBinding;
import com.google.android.material.tabs.TabLayoutMediator;

public class ModeActivity extends AppCompatActivity {
    private ActivityModeBinding modeBinding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_mode);
        modeBinding = ActivityModeBinding.inflate(getLayoutInflater());
        setContentView(modeBinding.getRoot());

        setSupportActionBar(modeBinding.toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
            getSupportActionBar().setTitle("Mode Activity");
        }

        ViewPagerAdapter adapter = new ViewPagerAdapter(this);
        modeBinding.viewPager.setAdapter(adapter);

        new TabLayoutMediator(modeBinding.tabLayout, modeBinding.viewPager, (tab, position) -> {
            switch (position) {
                case 0: tab.setText("First"); break;
                case 1: tab.setText("Second"); break;
                case 2: tab.setText("Third"); break;
            }
        }).attach();


        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                int currentItem = modeBinding.viewPager.getCurrentItem();
                if (currentItem > 0) {
                    modeBinding.viewPager.setCurrentItem(currentItem - 1, true);
                } else {
                    finish();
                }
            }
        });

        // 2. منطق القائمة المنبثقة (Popup Menu) لتغيير الأوضاع
        modeBinding.btnSetMode.setOnClickListener(v -> {
            PopupMenu popup = new PopupMenu(ModeActivity.this, modeBinding.btnSetMode);
            popup.getMenuInflater().inflate(R.menu.popup_menu, popup.getMenu());

            popup.setOnMenuItemClickListener(item -> {
                int id = item.getItemId();
                if (id == R.id.mode_light) {
                    AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
                    return true;
                } else if (id == R.id.mode_night) {
                    AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
                    return true;
                } else if (id == R.id.mode_system) {
                    AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM);
                    return true;
                }
                return false;
            });
            popup.show();
        });
    }

    // 3. تفعيل زر الرجوع العلوي (Up Navigation / Ancestral Navigation)
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}