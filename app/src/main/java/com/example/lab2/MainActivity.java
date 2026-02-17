package com.example.lab2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private EditText editTextInput;
    private Spinner spinnerCountOptions;
    private Button buttonCalculate;
    private TextView textViewResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextInput = findViewById(R.id.etInput);
        spinnerCountOptions = findViewById(R.id.spOptions);
        buttonCalculate = findViewById(R.id.btnCount);
        textViewResult = findViewById(R.id.tvResult);

        buttonCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateMetrics();
            }
        });
    }

    private void calculateMetrics() {
        String userText = editTextInput.getText().toString();

        if (userText.trim().isEmpty()) {
            Toast.makeText(this, R.string.warning_empty_text, Toast.LENGTH_SHORT).show();
            return;
        }

        String selectedOption = spinnerCountOptions.getSelectedItem().toString();
        int result = 0;

        if (selectedOption.equals(getString(R.string.option_words))) {
            result = TextCounter.getWordCount(userText);
        } else if (selectedOption.equals(getString(R.string.option_sentences))) {
            result = TextCounter.getSentenceCount(userText);
        } else if (selectedOption.equals(getString(R.string.option_chars))) {
            result = TextCounter.getCharsCount(userText);
        } else if (selectedOption.equals(getString(R.string.option_numbers))) {
            result = TextCounter.getNumberCount(userText);
        }

        textViewResult.setText(getString(R.string.result_prefix) + " " + result);
    }
}