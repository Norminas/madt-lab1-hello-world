package com.example.helloworld;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private static final String KEY_ACCENT_ENABLED = "accent_enabled";
    private TextView greeting;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        greeting = findViewById(R.id.greeting);
        if (savedInstanceState != null) {
            greeting.setActivated(savedInstanceState.getBoolean(KEY_ACCENT_ENABLED));
        }

        Button changeTextButton = findViewById(R.id.change_text_button);
        changeTextButton.setOnClickListener(v -> {
            boolean showingWorld = getString(R.string.hello_world).contentEquals(greeting.getText());
            greeting.setText(showingWorld ? R.string.hello_android : R.string.hello_world);
        });

        Button changeColorButton = findViewById(R.id.change_color_button);
        changeColorButton.setOnClickListener(v -> greeting.setActivated(!greeting.isActivated()));
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putBoolean(KEY_ACCENT_ENABLED, greeting.isActivated());
    }
}
