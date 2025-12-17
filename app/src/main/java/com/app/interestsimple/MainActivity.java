package com.app.interestsimple;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {

    private EditText editTextPrincipal, editTextRate;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textInterestSimpleResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextPrincipal = findViewById(R.id.editTextPrincipal);
        editTextRate = findViewById(R.id.editTextRate);
        btnCalculate = findViewById(R.id.btnCalculateInterest);
        btnCopy = findViewById(R.id.btnCopyInterest);
        btnShare = findViewById(R.id.btnShareInterest);
        btnReset = findViewById(R.id.btnResetInterest);
        resultCard = findViewById(R.id.resultCardInterestSimple);
        textInterestSimpleResult = findViewById(R.id.textInterestSimpleResult);

        resultCard.setVisibility(View.VISIBLE);
        textInterestSimpleResult.setText("Yearly interest will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateInterest();
            }
        });

        btnCopy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyResult();
            }
        });

        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareResult();
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetFields();
            }
        });
    }

    private void calculateInterest() {
        String principalStr = editTextPrincipal.getText().toString().trim();
        String rateStr = editTextRate.getText().toString().trim();

        if (principalStr.isEmpty() || rateStr.isEmpty()) {
            Toast.makeText(this, "Enter principal and rate.", Toast.LENGTH_SHORT).show();
            return;
        }

        double principal, rate;
        try {
            principal = Double.parseDouble(principalStr.replaceAll("[^0-9.]", ""));
            rate = Double.parseDouble(rateStr.replaceAll("[^0-9.]", ""));
        } catch (Exception e) {
            Toast.makeText(this, "Enter valid numbers.", Toast.LENGTH_SHORT).show();
            return;
        }

        double interest = principal * rate / 100;
        resultText = String.format("Yearly interest: %.2f", interest);

        textInterestSimpleResult.setText(resultText);
        btnCopy.setVisibility(View.VISIBLE);
        btnShare.setVisibility(View.VISIBLE);
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("InterestSimple Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextPrincipal.setText("");
        editTextRate.setText("");
        resultText = "";
        textInterestSimpleResult.setText("Yearly interest will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}