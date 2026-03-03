package com.example.unitconverter;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.view.ViewGroup;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {


    private EditText enterUnit;
    private TextView resultText;

    private static final double KG_TO_POUNDS = 2.20462;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        enterUnit  = findViewById(R.id.enterUnit);
        resultText = findViewById(R.id.resultText);

        enterUnit.setShowSoftInputOnFocus(false);
        enterUnit.setFocusable(false);

        TableLayout keypad = findViewById(R.id.keypad);
        setupKeypadButtons(keypad);
    }

    private void setupKeypadButtons(TableLayout keypad) {
        for (int i = 0; i < keypad.getChildCount(); i++) {
            View rowView = keypad.getChildAt(i);

            if (rowView instanceof TableRow) {
                TableRow row = (TableRow) rowView;

                for (int j = 0; j < row.getChildCount(); j++) {
                    View child = row.getChildAt(j);

                    if (child instanceof Button) {
                        Button btn = (Button) child;
                        String label = btn.getText().toString();

                        btn.setOnClickListener(v -> handleButtonClick(label));
                    }
                }
            }
        }
    }

    private void handleButtonClick(String label) {
        switch (label) {

            case "Enter":
                convertKgToPounds();
                break;

            case ".":
                appendDecimalPoint();
                break;

            default:
                // It's a digit (0–9)
                appendDigit(label);
                break;
        }
    }

    private void appendDigit(String digit) {
        String current = enterUnit.getText().toString();


        if (current.equals("0") && !digit.equals("0")) {
            enterUnit.setText(digit);
        } else if (current.equals("0") && digit.equals("0")) {
        } else {
            enterUnit.setText(current + digit);
        }

        resultText.setText("Result will appear here");
    }


    private void appendDecimalPoint() {
        String current = enterUnit.getText().toString();

        if (current.isEmpty()) {
            enterUnit.setText("0.");
        } else if (!current.contains(".")) {
            enterUnit.setText(current + ".");
        }


        resultText.setText("Result will appear here");
    }


    private void convertKgToPounds() {
        String input = enterUnit.getText().toString().trim();

        if (input.isEmpty() || input.equals(".")) {
            resultText.setText("⚠ Please enter a valid number.");
            return;
        }

        try {
            double kg     = Double.parseDouble(input);

            if (kg < 0) {
                resultText.setText("⚠ Value cannot be negative.");
                return;
            }

            double pounds = kg * KG_TO_POUNDS;

            String formattedKg     = formatNumber(kg);
            String formattedPounds = formatNumber(pounds);

            resultText.setText(formattedKg + " Kg  =  " + formattedPounds + " Pounds");

        } catch (NumberFormatException e) {
            resultText.setText("⚠ Invalid input. Please try again.");
        }
    }

    private String formatNumber(double value) {
        if (value == Math.floor(value) && !Double.isInfinite(value)) {
            return String.valueOf((long) value);
        } else {

            return String.format("%.4f", value).replaceAll("0+$", "").replaceAll("\\.$", "");
        }
    }
}

