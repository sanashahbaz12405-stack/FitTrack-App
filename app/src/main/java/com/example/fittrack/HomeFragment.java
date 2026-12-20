package com.example.fittrack;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;
import androidx.fragment.app.Fragment;

public class HomeFragment extends Fragment {
    EditText etWeight, etHeight, etAge;
    TextView tvResult, tvCategory;
    String lastResult = "";
    public View onCreateView(LayoutInflater inflater, ViewGroup c, Bundle b) {
        View v = inflater.inflate(R.layout.fragment_home, c, false);
        etWeight = v.findViewById(R.id.etWeight);
        etHeight = v.findViewById(R.id.etHeight);
        etAge = v.findViewById(R.id.etAge);
        tvResult = v.findViewById(R.id.tvResult);
        tvCategory = v.findViewById(R.id.tvCategory);

        v.findViewById(R.id.btnCalculate).setOnClickListener(x -> {
            String w = etWeight.getText().toString().trim();
            String h = etHeight.getText().toString().trim();
            String a = etAge.getText().toString().trim();
            if (w.isEmpty() || h.isEmpty() || a.isEmpty()) {
                Toast.makeText(getContext(), "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }
            double weight = Double.parseDouble(w);
            double heightCm = Double.parseDouble(h);
            double heightM = heightCm / 100;
            double bmi = weight / (heightM * heightM);
            String cat;
            if (bmi < 18.5) cat = "Underweight";
            else if (bmi < 25) cat = "Normal";
            else if (bmi < 30) cat = "Overweight";
            else cat = "Obese";
            lastResult = "My BMI is " + String.format("%.1f", bmi) + " (" + cat + ")";
            tvResult.setText("Your BMI: " + String.format("%.1f", bmi));
            tvCategory.setText("Category: " + cat);
        });

        v.findViewById(R.id.btnClear).setOnClickListener(x -> {
            etWeight.setText(""); etHeight.setText(""); etAge.setText("");
            tvResult.setText("Your BMI will appear here"); tvCategory.setText("");
        });

        v.findViewById(R.id.btnShare).setOnClickListener(x -> {
            if (lastResult.isEmpty()) {
                Toast.makeText(getContext(), "Calculate BMI first", Toast.LENGTH_SHORT).show();
                return;
            }
            Intent i = new Intent(Intent.ACTION_SEND);
            i.setType("text/plain");
            i.putExtra(Intent.EXTRA_TEXT, lastResult + " - via FitTrack");
            startActivity(Intent.createChooser(i, "Share via"));
        });
        return v;
    }
}