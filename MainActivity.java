package com.example.numberfinderpro;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import android.text.InputType;

public class MainActivity extends Activity {
    int dp(float v) { return (int)(v * getResources().getDisplayMetrics().density); }
    TextView text(String s, int size, int color) {
        TextView t = new TextView(this); t.setText(s); t.setTextSize(size); t.setTextColor(color); return t;
    }
    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        ScrollView scroll = new ScrollView(this);
        LinearLayout root = new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(22), dp(34), dp(22), dp(28)); root.setBackgroundColor(Color.rgb(247,249,252));
        scroll.addView(root);
        TextView title = text("Number Finder Pro", 28, Color.rgb(20,35,60)); title.setTypeface(null, Typeface.BOLD); root.addView(title);
        TextView sub = text("Public information • Consent-based lookup", 14, Color.DKGRAY); sub.setPadding(0,dp(6),0,dp(22)); root.addView(sub);
        EditText number = new EditText(this); number.setSingleLine(true); number.setHint("Enter mobile number (e.g. +91...)"); number.setInputType(InputType.TYPE_CLASS_PHONE); number.setPadding(dp(14),0,dp(14),0); number.setBackgroundColor(Color.WHITE); root.addView(number, new LinearLayout.LayoutParams(-1, dp(54)));
        Button search = new Button(this); search.setText("Search number"); LinearLayout.LayoutParams bp = new LinearLayout.LayoutParams(-1, dp(52)); bp.topMargin=dp(12); root.addView(search,bp);
        TextView result = text("Enter a number to see safe lookup guidance.", 15, Color.DKGRAY); result.setPadding(0,dp(20),0,dp(12)); root.addView(result);
        search.setOnClickListener(v -> {
            String n = number.getText().toString().trim();
            String digits = n.replaceAll("[^0-9]", "");
            if (digits.length() < 7 || digits.length() > 15) { result.setText("Please enter a valid phone number (7–15 digits)."); return; }
            result.setText("Number entered: " + n + "\n\nSocial platforms do not provide a public service that reveals every account linked to a phone number. This app will not guess or expose private accounts.\n\nFor a person's Instagram, Snapchat, WhatsApp or Facebook details, ask them to share their public profile links or use information they have explicitly made public.\n\nThis demo does not contact a database or retrieve personal records.");
        });
        TextView note = text("Privacy note\nOnly use information shared by the account owner or lawfully published for public viewing. No hidden profiles, messages, location, passwords or private records are accessed.", 13, Color.rgb(85,95,110)); note.setPadding(0,dp(18),0,0); root.addView(note);
        setContentView(scroll);
    }
}
