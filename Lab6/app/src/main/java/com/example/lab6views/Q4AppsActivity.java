package com.example.lab6views;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class Q4AppsActivity extends AppCompatActivity {

    private final String[] appNames = {
            "YouTube", "Facebook", "Twitter / X", "Instagram", "LinkedIn", "GitHub"
    };

    private final String[] appUrls = {
            "https://www.youtube.com",
            "https://www.facebook.com",
            "https://x.com",
            "https://www.instagram.com",
            "https://www.linkedin.com",
            "https://github.com"
    };

    private final int[] appIcons = {
            R.drawable.ic_app_youtube,
            R.drawable.ic_app_facebook,
            R.drawable.ic_app_twitter,
            R.drawable.ic_app_instagram,
            R.drawable.ic_app_linkedin,
            R.drawable.ic_app_github
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_q4_apps);

        GridView gridView = findViewById(R.id.gridViewApps);
        gridView.setAdapter(new AppAdapter());

        gridView.setOnItemClickListener((parent, view, position, id) -> {
            Intent intent = new Intent(this, WebViewActivity.class);
            intent.putExtra("APP_NAME", appNames[position]);
            intent.putExtra("APP_URL", appUrls[position]);
            startActivity(intent);
        });
    }

    private class AppAdapter extends BaseAdapter {
        @Override
        public int getCount() { return appNames.length; }

        @Override
        public Object getItem(int position) { return appNames[position]; }

        @Override
        public long getItemId(int position) { return position; }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = LayoutInflater.from(Q4AppsActivity.this)
                        .inflate(R.layout.item_grid_card, parent, false);
            }
            ImageView ivIcon = convertView.findViewById(R.id.ivGridIcon);
            TextView tvTitle = convertView.findViewById(R.id.tvGridTitle);

            ivIcon.setImageResource(appIcons[position]);
            tvTitle.setText(appNames[position]);
            return convertView;
        }
    }
}
