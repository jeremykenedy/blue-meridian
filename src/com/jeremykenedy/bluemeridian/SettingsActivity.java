package com.jeremykenedy.bluemeridian;

import android.app.Activity;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.content.SharedPreferences;
import android.view.Gravity;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Button;
import android.content.Intent;

public final class SettingsActivity extends Activity {
    private SharedPreferences preferences;

    @Override
    public void onCreate(Bundle state) {
        super.onCreate(state);
        preferences = PreferenceManager.getDefaultSharedPreferences(this);
        ScrollView scroll = new ScrollView(this);
        LinearLayout content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(56, 32, 56, 32);
        scroll.addView(content);
        TextView title = new TextView(this);
        title.setText("Blue Meridian settings");
        title.setTextSize(28);
        title.setPadding(0, 0, 0, 20);
        content.addView(title);
        Button preview = new Button(this);
        preview.setText("Preview animation");
        preview.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(SettingsActivity.this, PreviewActivity.class));
            }
        });
        content.addView(preview);
        addChoice(content, "Stars", "star_density",
                new String[] {"sparse", "normal", "dense", "random"},
                new String[] {"Sparse", "Natural", "Dense", "Random"}, "normal");
        addChoice(content, "Planet rotation", "spin_speed",
                new String[] {"slow", "natural", "fast", "random"},
                new String[] {"Slow", "Natural", "Fast", "Random"}, "natural");
        addChoice(content, "Camera movement", "camera_motion",
                new String[] {"still", "gentle", "sweeping", "random"},
                new String[] {"Still", "Gentle", "Sweeping", "Random"}, "gentle");
        addChoice(content, "Atmosphere glow", "atmosphere",
                new String[] {"on", "off", "random"}, new String[] {"On", "Off", "Random"}, "on");
        addChoice(content, "Night lights", "night_lights",
                new String[] {"on", "off", "random"}, new String[] {"On", "Off", "Random"}, "on");
        addChoice(content, "Cloud cover", "clouds",
                new String[] {"on", "off", "random"}, new String[] {"On", "Off", "Random"}, "on");
        addChoice(content,"Camera distance","distance",new String[]{"wide","orbital","close"},new String[]{"Whole Earth with space","Orbital","Close flyby"},"orbital");
        addChoice(content,"Viewing latitude","latitude",new String[]{"equatorial","northern","southern"},new String[]{"Equatorial","Northern hemisphere","Southern hemisphere"},"equatorial");
        addChoice(content,"Sun direction","sunlight",new String[]{"side","front","back"},new String[]{"Day and night","Full daylight","Crescent"},"side");
        addChoice(content,"Cloud movement","cloud_speed",new String[]{"slow","natural","fast"},new String[]{"Slow","Natural","Fast"},"natural");
        addChoice(content,"Exposure","exposure",new String[]{"dark","natural","bright"},new String[]{"Dark","Natural","Bright"},"natural");
        addChoice(content,"Rendering","quality",new String[]{"balanced","detail","smooth"},new String[]{"720p at 30 fps","1080p at 30 fps","720p at 60 fps"},"balanced");
        CheckBox randomize = new CheckBox(this);
        randomize.setText("Randomize all settings each time the screensaver starts");
        randomize.setTextSize(18);
        randomize.setChecked(preferences.getBoolean("randomize_all", false));
        randomize.setOnCheckedChangeListener(new android.widget.CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(android.widget.CompoundButton button, boolean checked) {
                preferences.edit().putBoolean("randomize_all", checked).apply();
            }
        });
        content.addView(randomize);
        Button credits = new Button(this);
        credits.setText("Credits and licenses");
        credits.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                CreditsDialog.show(SettingsActivity.this);
            }
        });
        content.addView(credits);
        setContentView(scroll);
    }

    private void addChoice(LinearLayout content, String title, String key, String[] values,
            String[] labels, String fallback) {
        TextView label = new TextView(this);
        label.setText(title);
        label.setTextSize(18);
        label.setPadding(0, 16, 0, 4);
        content.addView(label);
        Spinner spinner = new Spinner(this);
        spinner.setFocusable(true);
        spinner.setFocusableInTouchMode(true);
        spinner.setGravity(Gravity.CENTER_VERTICAL);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, labels);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
        String selected = preferences.getString(key, fallback);
        int selection = 0;
        for (int i = 0; i < values.length; i++) if (values[i].equals(selected)) selection = i;
        spinner.setSelection(selection);
        spinner.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, View view, int position, long id) {
                preferences.edit().putString(key, values[position]).apply();
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {}
        });
        content.addView(spinner);
    }
}
