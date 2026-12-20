package com.example.lab6views;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.appcompat.app.AppCompatActivity;

public class WebViewActivity extends AppCompatActivity {

    @SuppressLint("SetJavaScriptEnabled")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_webview);

        String appName = getIntent().getStringExtra("APP_NAME");
        String appUrl = getIntent().getStringExtra("APP_URL");

        if (appName != null && getSupportActionBar() != null) {
            getSupportActionBar().setTitle(appName);
        }

        WebView webView = findViewById(R.id.webView);
        webView.setWebViewClient(new WebViewClient());
        webView.getSettings().setJavaScriptEnabled(true);

        if (appUrl != null) {
            webView.loadUrl(appUrl);
        }
    }
}
