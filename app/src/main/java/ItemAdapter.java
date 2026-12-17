
package com.example.lifesync;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class ItemAdapter extends ArrayAdapter<String> {

    private Context context;
    private ArrayList<String> items;
    private String category;

    public ItemAdapter(Context context, ArrayList<String> items, String category) {

        super(context, R.layout.item_row, items);

        this.context = context;
        this.items = items;
        this.category = category;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        View row = convertView;

        if (row == null) {
            LayoutInflater inflater = LayoutInflater.from(context);
            row = inflater.inflate(R.layout.item_row, parent, false);
        }

        TextView itemTitle = row.findViewById(R.id.itemTitle);
        TextView itemSubtitle = row.findViewById(R.id.itemSubtitle);
        TextView itemIcon = row.findViewById(R.id.itemIcon);

        String title = items.get(position);

        itemTitle.setText(title);

        if (category.equals("Tasks")) {

            itemIcon.setText("✓");
            itemSubtitle.setText("Personal task");

        } else if (category.equals("Habits")) {

            itemIcon.setText("↻");
            itemSubtitle.setText("Daily habit");

        } else if (category.equals("Goals")) {

            itemIcon.setText("★");
            itemSubtitle.setText("Personal goal");

        }

        return row;
    }
}
