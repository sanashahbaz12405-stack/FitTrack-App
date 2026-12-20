package com.example.fittrack;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.Fragment;

public class TipsFragment extends Fragment {
    String[] tips = {
            "Drink 8 glasses of water daily.",
            "Walk 30 minutes every day.",
            "Eat more fruits and vegetables.",
            "Sleep 7-8 hours daily.",
            "Avoid junk food and sugary drinks."
    };
    int index = 0;
    public View onCreateView(LayoutInflater inflater, ViewGroup c, Bundle b) {
        View v = inflater.inflate(R.layout.fragment_tips, c, false);
        TextView tvTip = v.findViewById(R.id.tvTip);
        v.findViewById(R.id.btnNextTip).setOnClickListener(x -> {
            index = (index + 1) % tips.length;
            tvTip.setText(tips[index]);
        });
        v.findViewById(R.id.btnHelp).setOnClickListener(x -> {
            Toast.makeText(getContext(), "Tap Next Tip for more health tips. For help, drink water and walk daily!", Toast.LENGTH_LONG).show();
        });
        return v;
    }
}