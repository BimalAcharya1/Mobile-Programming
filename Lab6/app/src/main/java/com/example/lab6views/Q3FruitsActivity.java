package com.example.lab6views;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class Q3FruitsActivity extends AppCompatActivity {

    private final String[] fruitNames = {
            "Apple", "Banana", "Mango", "Orange", "Grapes",
            "Pineapple", "Watermelon", "Strawberry", "Cherry", "Kiwi"
    };

    private final int[] fruitImages = {
            R.drawable.ic_fruit_apple,
            R.drawable.ic_fruit_banana,
            R.drawable.ic_fruit_mango,
            R.drawable.ic_fruit_orange,
            R.drawable.ic_fruit_grapes,
            R.drawable.ic_fruit_pineapple,
            R.drawable.ic_fruit_watermelon,
            R.drawable.ic_fruit_strawberry,
            R.drawable.ic_fruit_cherry,
            R.drawable.ic_fruit_kiwi
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_q3_fruits);

        GridView gridView = findViewById(R.id.gridViewFruits);
        gridView.setAdapter(new FruitAdapter());

        gridView.setOnItemClickListener((parent, view, position, id) ->
                Toast.makeText(this, fruitNames[position], Toast.LENGTH_SHORT).show()
        );
    }

    private class FruitAdapter extends BaseAdapter {
        @Override
        public int getCount() { return fruitNames.length; }

        @Override
        public Object getItem(int position) { return fruitNames[position]; }

        @Override
        public long getItemId(int position) { return position; }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = LayoutInflater.from(Q3FruitsActivity.this)
                        .inflate(R.layout.item_grid_card, parent, false);
            }
            ImageView ivIcon = convertView.findViewById(R.id.ivGridIcon);
            TextView tvTitle = convertView.findViewById(R.id.tvGridTitle);

            ivIcon.setImageResource(fruitImages[position]);
            tvTitle.setText(fruitNames[position]);
            return convertView;
        }
    }
}
