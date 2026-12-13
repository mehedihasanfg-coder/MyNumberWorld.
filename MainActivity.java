package com.mynumberworld.tv;

import android.app.Activity;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import java.util.Locale;

public class MainActivity extends Activity implements TextToSpeech.OnInitListener {
    private TextToSpeech tts;
    private boolean ttsReady = false;
    private boolean bangla = false;
    private TextView status;
    private Button languageButton;
    private final String[] english = {
        "one","two","three","four","five","six","seven","eight","nine","ten",
        "eleven","twelve","thirteen","fourteen","fifteen","sixteen","seventeen","eighteen","nineteen","twenty",
        "twenty-one","twenty-two","twenty-three","twenty-four","twenty-five","twenty-six","twenty-seven","twenty-eight","twenty-nine","thirty",
        "thirty-one","thirty-two","thirty-three","thirty-four","thirty-five","thirty-six","thirty-seven","thirty-eight","thirty-nine","forty",
        "forty-one","forty-two","forty-three","forty-four","forty-five","forty-six","forty-seven","forty-eight","forty-nine","fifty"
    };
    private final String[] banglaWords = {
        "এক","দুই","তিন","চার","পাঁচ","ছয়","সাত","আট","নয়","দশ",
        "এগারো","বারো","তেরো","চৌদ্দ","পনেরো","ষোলো","সতেরো","আঠারো","উনিশ","বিশ",
        "একুশ","বাইশ","তেইশ","চব্বিশ","পঁচিশ","ছাব্বিশ","সাতাশ","আটাশ","ঊনত্রিশ","ত্রিশ",
        "একত্রিশ","বত্রিশ","তেত্রিশ","চৌত্রিশ","পঁয়ত্রিশ","ছত্রিশ","সাঁইত্রিশ","আটত্রিশ","ঊনচল্লিশ","চল্লিশ",
        "একচল্লিশ","বিয়াল্লিশ","তেতাল্লিশ","চুয়াল্লিশ","পঁয়তাল্লিশ","ছেচল্লিশ","সাতচল্লিশ","আটচল্লিশ","ঊনপঞ্চাশ","পঞ্চাশ"
    };

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().getDecorView().setSystemUiVisibility(
            View.SYSTEM_UI_FLAG_FULLSCREEN | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION |
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
        getWindow().setStatusBarColor(Color.rgb(35, 35, 92));
        getWindow().setNavigationBarColor(Color.rgb(35, 35, 92));
        tts = new TextToSpeech(this, this);
        buildScreen();
    }

    private GradientDrawable shape(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(radius);
        return d;
    }

    private void buildScreen() {
        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(28, 12, 28, 18);
        page.setBackgroundColor(Color.rgb(245, 248, 255));

        LinearLayout header = new LinearLayout(this);
        header.setGravity(Gravity.CENTER_VERTICAL);
        header.setOrientation(LinearLayout.HORIZONTAL);

        TextView title = new TextView(this);
        title.setText("🌈  MY NUMBER WORLD");
        title.setTextColor(Color.rgb(47, 52, 125));
        title.setTextSize(29);
        title.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        header.addView(title, new LinearLayout.LayoutParams(0, -2, 1));

        languageButton = new Button(this);
        languageButton.setText("English 🔊");
        languageButton.setTextSize(16);
        languageButton.setAllCaps(false);
        languageButton.setOnClickListener(v -> toggleLanguage());
        header.addView(languageButton);
        page.addView(header);

        TextView instruction = new TextView(this);
        instruction.setText("Use the remote arrows to choose a number, then press OK!");
        instruction.setTextColor(Color.rgb(74, 82, 117));
        instruction.setTextSize(18);
        instruction.setGravity(Gravity.CENTER);
        instruction.setPadding(4, 5, 4, 8);
        page.addView(instruction);

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        GridLayout grid = new GridLayout(this);
        grid.setColumnCount(10);
        grid.setRowCount(5);
        grid.setUseDefaultMargins(false);

        int[] colors = {
            0xFFFFD166, 0xFF8ECAE6, 0xFFFFA6C1, 0xFFB8E0A5, 0xFFCDB4DB,
            0xFFFFC8A2, 0xFFA0E7E5, 0xFFFFE29A, 0xFFBDE0FE, 0xFFF1C0E8
        };

        for (int n = 1; n <= 50; n++) {
            final int value = n;
            Button b = new Button(this);
            b.setText(String.valueOf(n));
            b.setTextSize(27);
            b.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
            b.setTextColor(Color.rgb(39, 45, 86));
            b.setAllCaps(false);
            b.setPadding(0, 0, 0, 0);
            b.setBackground(shape(colors[(n - 1) % colors.length], 20));
            b.setFocusable(true);
            b.setFocusableInTouchMode(false);
            b.setOnClickListener(v -> sayNumber(value));
            b.setOnFocusChangeListener((v, focused) -> {
                if (focused) {
                    v.setScaleX(1.08f); v.setScaleY(1.08f);
                    v.setElevation(12f);
                } else {
                    v.setScaleX(1f); v.setScaleY(1f);
                    v.setElevation(0f);
                }
            });
            GridLayout.LayoutParams lp = new GridLayout.LayoutParams();
            lp.width = 0;
            lp.height = 0;
            lp.columnSpec = GridLayout.spec((n - 1) % 10, 1f);
            lp.rowSpec = GridLayout.spec((n - 1) / 10, 1f);
            lp.setMargins(5, 5, 5, 5);
            grid.addView(b, lp);
        }
        scroll.addView(grid, new ScrollView.LayoutParams(-1, -1));
        page.addView(scroll, new LinearLayout.LayoutParams(-1, 0, 1));

        status = new TextView(this);
        status.setText("Pick any number from 1 to 50! ⭐");
        status.setTextColor(Color.rgb(47, 52, 125));
        status.setTextSize(20);
        status.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        status.setGravity(Gravity.CENTER);
        status.setPadding(5, 7, 5, 0);
        page.addView(status);

        setContentView(page);
        // Start focus on number 1 for immediate remote-control play.
        grid.getChildAt(0).requestFocus();
    }

    private void sayNumber(int n) {
        String word = bangla ? banglaWords[n - 1] : english[n - 1];
        status.setText("⭐  " + n + "  —  " + word + "  ⭐");
        if (ttsReady) {
            tts.setLanguage(bangla ? new Locale("bn", "BD") : Locale.US);
            tts.speak(word, TextToSpeech.QUEUE_FLUSH, null, "number_" + n);
        }
    }

    private void toggleLanguage() {
        bangla = !bangla;
        languageButton.setText(bangla ? "বাংলা 🔊" : "English 🔊");
        if (ttsReady) tts.setLanguage(bangla ? new Locale("bn", "BD") : Locale.US);
        status.setText(bangla ? "এক থেকে পঞ্চাশ বেছে নাও! ⭐" : "Pick any number from 1 to 50! ⭐");
    }

    @Override public void onInit(int result) {
        if (result == TextToSpeech.SUCCESS) {
            ttsReady = true;
            tts.setLanguage(Locale.US);
        }
    }

    @Override public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode == KeyEvent.KEYCODE_BACK) return true;
        return super.onKeyDown(keyCode, event);
    }

    @Override protected void onDestroy() {
        if (tts != null) { tts.stop(); tts.shutdown(); }
        super.onDestroy();
    }
}
