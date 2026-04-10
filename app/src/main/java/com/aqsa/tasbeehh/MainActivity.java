package com.aqsa.tasbeehh;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnC, btn33, btn100, btnReset, btnNoLimit;
    TextView view;

    int count = 0;
    int limit = -1;   // -1 means no limit mode

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Bind views
        btn33 = findViewById(R.id.btn33);
        btn100 = findViewById(R.id.btn100);
        btnReset = findViewById(R.id.btnset);
        btnNoLimit = findViewById(R.id.btnNoLimit);
        btnC = findViewById(R.id.btnCount);
        view = findViewById(R.id.txtcount);

        // Default display
        updateUI();

        // -------- LIMIT BUTTONS --------

        btn33.setOnClickListener(v -> setLimit(33));

        btn100.setOnClickListener(v -> setLimit(100));

        btnNoLimit.setOnClickListener(v -> setNoLimit());

        // -------- COUNT BUTTON --------

        btnC.setOnClickListener(v -> increaseCount());

        // -------- RESET BUTTON --------

        btnReset.setOnClickListener(v -> resetCount());
    }

    // ---------------- LOGIC METHODS ----------------

    private void setLimit(int newLimit) {
        limit = newLimit;
        count = 0;
        updateUI();
        Toast.makeText(this, "Limit set to " + newLimit, Toast.LENGTH_SHORT).show();
    }

    private void setNoLimit() {
        limit = -1;
        count = 0;
        updateUI();
        Toast.makeText(this, "No limit mode", Toast.LENGTH_SHORT).show();
    }

    private void increaseCount() {
        if (limit == -1) {
            // No limit mode
            count++;
        } else {
            // Limited mode
            if (count < limit) {
                count++;
            } else {
                Toast.makeText(this, "Limit reached (" + limit + ")", Toast.LENGTH_SHORT).show();
            }
        }
        updateUI();
    }


    private void resetCount() {
        count = 0;
        updateUI();
        Toast.makeText(this, "Counter reset", Toast.LENGTH_SHORT).show();
    }

    private void updateUI() {
        view.setText(String.valueOf(count));
    }
}
