package com.example.weatherapplication;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

public class MainActivity extends AppCompatActivity {

    private TextView tvWeather, tvDate, tvTime;
    private Spinner spinnerTimezone;

    private final Handler handler = new Handler(Looper.getMainLooper());
    private Runnable timeRunnable;

    private String currentTimezone = TimeZone.getDefault().getID();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvWeather = findViewById(R.id.tvWeather);
        tvDate = findViewById(R.id.tvDate);
        tvTime = findViewById(R.id.tvTime);
        spinnerTimezone = findViewById(R.id.spinnerTimezone);

        setupTimezoneSpinner();
        updateWeather();
        startClock();
    }

    private void setupTimezoneSpinner() {
        final String[] timezones = {
                "Asia/Kolkata",
                "UTC",
                "America/New_York",
                "Europe/London",
                "Asia/Tokyo"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                timezones
        );

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerTimezone.setAdapter(adapter);

        spinnerTimezone.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                currentTimezone = timezones[position];
                updateDateTime();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
    }

    private void startClock() {
        timeRunnable = new Runnable() {
            @Override
            public void run() {
                updateDateTime();
                handler.postDelayed(this, 1000);
            }
        };
    }

    private void updateDateTime() {
        TimeZone tz = TimeZone.getTimeZone(currentTimezone);
        Date now = new Date();

        SimpleDateFormat dateFormat = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault());
        dateFormat.setTimeZone(tz);

        SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm:ss", Locale.getDefault());
        timeFormat.setTimeZone(tz);

        tvDate.setText("Date: " + dateFormat.format(now));
        tvTime.setText("Time: " + timeFormat.format(now));
    }

    private void updateWeather() {
        tvWeather.setText("Weather: 28°C, Sunny");
    }

    @Override
    protected void onStart() {
        super.onStart();
        if (timeRunnable != null) {
            handler.post(timeRunnable);
        }
    }

    @Override
    protected void onStop() {
        super.onStop();
        handler.removeCallbacks(timeRunnable);
    }
}