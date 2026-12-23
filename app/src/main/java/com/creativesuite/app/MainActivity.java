package com.creativesuite.app;

import android.os.Bundle;
import android.widget.Toast;
import android.app.Activity;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Toast.makeText(this, "CreativeSuite - use CreativeSuiteActivity for main interface", Toast.LENGTH_SHORT).show();
    }
}