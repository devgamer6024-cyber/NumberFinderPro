
package com.example.numberfinderpro;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;
import android.text.InputType;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(30, 50, 30, 30);
        layout.setBackgroundColor(Color.rgb(12, 12, 28));

        TextView title = new TextView(this);
        title.setText("Number Finder Pro");
        title.setTextSize(28);
        title.setTextColor(Color.WHITE);
        title.setGravity(Gravity.CENTER);
        layout.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("Find Public Information");
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setGravity(Gravity.CENTER);
        layout.addView(subtitle);

        EditText number = new EditText(this);
        number.setHint("Enter mobile number");
        number.setTextColor(Color.WHITE);
        number.setHintTextColor(Color.GRAY);
        number.setInputType(InputType.TYPE_CLASS_PHONE);
        layout.addView(number);

        Button search = new Button(this);
        search.setText("Search Number");
        layout.addView(search);

        TextView result = new TextView(this);
        result.setTextColor(Color.WHITE);
        result.setTextSize(17);
        result.setPadding(0, 30, 0, 0);
        layout.addView(result);

        search.setOnClickListener(v -> {
            String n = number.getText().toString().trim();

            if (n.length() < 7) {
                number.setError("Enter a valid number");
                return;
            }

            result.setText(
                "Search Information\n\n" +
                "Number: " + n +
                "\n\nInstagram: Check public profile\n" +
                "Facebook: Check public profile\n" +
                "Snapchat: Check public profile\n" +
                "WhatsApp: Check available public profile\n\n" +
                "Only publicly available information is supported."
            );
        });

        setContentView(layout);
    }
}
