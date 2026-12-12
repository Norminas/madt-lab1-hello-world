package com.example.helloworld;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.color.MaterialColors;

public class MainActivity extends AppCompatActivity {

    //Code for revert
    private static final String KEY_ACCENT_ENABLED = "accent_enabled";
    private static final String KEY_BACKGROUND_TINTED = "background_tinted";
    private TextView greeting;
    private boolean backgroundTinted;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        View mainLayout = findViewById(R.id.main);
        ViewCompat.setOnApplyWindowInsetsListener(mainLayout, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        greeting = findViewById(R.id.greeting);
        if (savedInstanceState != null) {
            greeting.setActivated(savedInstanceState.getBoolean(KEY_ACCENT_ENABLED));
            backgroundTinted = savedInstanceState.getBoolean(KEY_BACKGROUND_TINTED);
        }
        updateBackground(mainLayout);

        Button changeTextButton = findViewById(R.id.change_text_button);
        changeTextButton.setOnClickListener(v -> {
            boolean showingWorld = getString(R.string.hello_world).contentEquals(greeting.getText());
            greeting.setText(showingWorld ? R.string.hello_android : R.string.hello_world);
        });

        Button changeColorButton = findViewById(R.id.change_color_button);
        changeColorButton.setOnClickListener(v -> greeting.setActivated(!greeting.isActivated()));

        Button changeBackgroundButton = findViewById(R.id.change_background_button);
        changeBackgroundButton.setOnClickListener(v -> {
            backgroundTinted = !backgroundTinted;
            updateBackground(mainLayout);
        });
    }

    private void updateBackground(View mainLayout) {
        int colorAttribute = backgroundTinted
                ? com.google.android.material.R.attr.colorPrimaryContainer
                : com.google.android.material.R.attr.colorSurface;
        int backgroundColor = MaterialColors.getColor(mainLayout, colorAttribute);
        mainLayout.setBackgroundColor(backgroundColor);
        WindowCompat.getInsetsController(getWindow(), mainLayout)
                .setAppearanceLightStatusBars(MaterialColors.isColorLight(backgroundColor));
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putBoolean(KEY_ACCENT_ENABLED, greeting.isActivated());
        outState.putBoolean(KEY_BACKGROUND_TINTED, backgroundTinted);
    }
}
