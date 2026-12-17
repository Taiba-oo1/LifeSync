
package com.example.lifesync;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.ContextMenu;
import android.view.View;
import android.view.Gravity;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toolbar;
import android.widget.PopupMenu;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.drawerlayout.widget.DrawerLayout;

import java.util.ArrayList;

public class MainActivity extends Activity {

    // Dashboard views
    private TextView welcomeText;
    private TextView titleText;

    private Button tasksTab;
    private Button habitsTab;
    private Button goalsTab;
    private Button addButton;

    private Button navDashboard;
    private Button navTasks;
    private Button navHabits;
    private Button navGoals;
    private Button navAbout;

    private ListView listView;
    private DrawerLayout drawerLayout;
    private Toolbar toolbar;

    // Database
    private DatabaseHelper databaseHelper;

    // Lists
    private ArrayList<String> items;
    private ArrayList<Integer> itemIds;

    private ItemAdapter adapter;

    // Current section
    private String currentTab = "Tasks";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Connect XML views
        welcomeText = findViewById(R.id.welcomeText);
        titleText = findViewById(R.id.titleText);

        tasksTab = findViewById(R.id.tasksTab);
        habitsTab = findViewById(R.id.habitsTab);
        goalsTab = findViewById(R.id.goalsTab);
        addButton = findViewById(R.id.addButton);

        listView = findViewById(R.id.listView);

        drawerLayout = findViewById(R.id.drawerLayout);
        toolbar = findViewById(R.id.toolbar);

        navDashboard = findViewById(R.id.navDashboard);
        navTasks = findViewById(R.id.navTasks);
        navHabits = findViewById(R.id.navHabits);
        navGoals = findViewById(R.id.navGoals);
        navAbout = findViewById(R.id.navAbout);

        // Set toolbar
        setActionBar(toolbar);

        toolbar.setNavigationIcon(android.R.drawable.ic_menu_sort_by_size);

        toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                drawerLayout.openDrawer(Gravity.LEFT);
            }
        });

        // Database initialization
        databaseHelper = new DatabaseHelper(this);

        welcomeText.setText("Welcome to LifeSync");

        // Load initial data
        showData();

        // Register context menu
        registerForContextMenu(listView);

        // Tab buttons
        tasksTab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                selectSection("Tasks");
            }
        });

        habitsTab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                selectSection("Habits");
            }
        });

        goalsTab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                selectSection("Goals");
            }
        });

        // Add button
        addButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                addNewItem();
            }
        });

        // Drawer buttons
        navDashboard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                selectSection("Tasks");
                drawerLayout.closeDrawer(Gravity.LEFT);
            }
        });

        navTasks.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                selectSection("Tasks");
                drawerLayout.closeDrawer(Gravity.LEFT);
            }
        });

        navHabits.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                selectSection("Habits");
                drawerLayout.closeDrawer(Gravity.LEFT);
            }
        });

        navGoals.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                selectSection("Goals");
                drawerLayout.closeDrawer(Gravity.LEFT);
            }
        });

        navAbout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showAbout();
                drawerLayout.closeDrawer(Gravity.LEFT);
                String requestedSection = getIntent().getStringExtra("section");

                if (requestedSection != null) {
                    selectSection(requestedSection);
                }
            }
        });

        // Popup menu on item click
        listView.setOnItemClickListener(
                new AdapterView.OnItemClickListener() {
                    @Override
                    public void onItemClick(
                            AdapterView<?> parent,
                            View view,
                            int position,
                            long id) {

                        showPopupMenu(view, position);
                    }
                }
        );
    }

    // Change section
    private void selectSection(String section) {

        currentTab = section;

        showData();
    }

    // Load database data
    private void showData() {

        titleText.setText("Your " + currentTab);

        items = databaseHelper.getItems(currentTab);
        itemIds = databaseHelper.getItemIds(currentTab);

        adapter = new ItemAdapter(this, items, currentTab);

        listView.setAdapter(adapter);
    }

    // Add new item
    private void addNewItem() {

        final EditText input = new EditText(this);

        input.setHint("Enter " + currentTab + " name");
        input.setSingleLine(true);
        input.setPadding(35, 25, 35, 25);

        new AlertDialog.Builder(this)
                .setTitle("Add New " + currentTab)
                .setView(input)
                .setPositiveButton("Save", (dialog, which) -> {

                    String title = input.getText().toString().trim();

                    if (title.isEmpty()) {
                        Toast.makeText(
                                this,
                                "Please enter a name",
                                Toast.LENGTH_SHORT
                        ).show();
                        return;
                    }

                    boolean inserted =
                            databaseHelper.addItem(currentTab, title);

                    if (inserted) {
                        Toast.makeText(
                                this,
                                "Item added successfully",
                                Toast.LENGTH_SHORT
                        ).show();

                        showData();
                    } else {
                        Toast.makeText(
                                this,
                                "Unable to add item",
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    // Edit item
    private void editItem(int position) {

        if (position < 0 || position >= itemIds.size()) {
            return;
        }

        final int itemId = itemIds.get(position);

        final EditText input = new EditText(this);
        input.setText(items.get(position));
        input.setSingleLine(true);
        input.setPadding(35, 25, 35, 25);

        new AlertDialog.Builder(this)
                .setTitle("Edit Item")
                .setView(input)
                .setPositiveButton("Update", (dialog, which) -> {

                    String newTitle = input.getText().toString().trim();

                    if (newTitle.isEmpty()) {
                        Toast.makeText(
                                this,
                                "Name cannot be empty",
                                Toast.LENGTH_SHORT
                        ).show();
                        return;
                    }

                    databaseHelper.updateItem(itemId, newTitle);

                    showData();

                    Toast.makeText(
                            this,
                            "Item updated",
                            Toast.LENGTH_SHORT
                    ).show();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    // Delete item
    private void deleteItem(int position) {

        if (position < 0 || position >= itemIds.size()) {
            return;
        }

        final int itemId = itemIds.get(position);

        new AlertDialog.Builder(this)
                .setTitle("Delete Item")
                .setMessage("Are you sure you want to delete this item?")
                .setPositiveButton("Delete", (dialog, which) -> {

                    databaseHelper.deleteItem(itemId);

                    showData();

                    Toast.makeText(
                            this,
                            "Item deleted",
                            Toast.LENGTH_SHORT
                    ).show();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    // Popup menu
    private void showPopupMenu(View view, final int position) {

        PopupMenu popupMenu = new PopupMenu(this, view);

        popupMenu.getMenu().add("Edit");
        popupMenu.getMenu().add("Delete");

        popupMenu.setOnMenuItemClickListener(
                new PopupMenu.OnMenuItemClickListener() {
                    @Override
                    public boolean onMenuItemClick(MenuItem item) {

                        if (item.getTitle().equals("Edit")) {
                            editItem(position);
                            return true;
                        }

                        if (item.getTitle().equals("Delete")) {
                            deleteItem(position);
                            return true;
                        }

                        return false;
                    }
                }
        );

        popupMenu.show();
    }

    // Context menu
    @Override
    public void onCreateContextMenu(
            ContextMenu menu,
            View view,
            ContextMenu.ContextMenuInfo menuInfo) {

        super.onCreateContextMenu(menu, view, menuInfo);

        menu.setHeaderTitle("Manage Item");

        menu.add(0, 1, 0, "Edit");
        menu.add(0, 2, 1, "Delete");
    }

    @Override
    public boolean onContextItemSelected(MenuItem item) {

        AdapterView.AdapterContextMenuInfo info =
                (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();

        if (info == null) {
            return super.onContextItemSelected(item);
        }

        int position = info.position;

        if (item.getItemId() == 1) {
            editItem(position);
            return true;
        }

        if (item.getItemId() == 2) {
            deleteItem(position);
            return true;
        }

        return super.onContextItemSelected(item);
    }

    // Options menu
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {

        menu.add(0, 1, 0, "Refresh");
        menu.add(0, 2, 1, "About LifeSync");

        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        if (item.getItemId() == 1) {

            showData();

            Toast.makeText(
                    this,
                    "List refreshed",
                    Toast.LENGTH_SHORT
            ).show();

            return true;
        }

        if (item.getItemId() == 2) {
            showAbout();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    // About dialog
    private void showAbout() {

        new AlertDialog.Builder(this)
                .setTitle("About LifeSync")
                .setMessage(
                        "LifeSync is a personal life organizer.\n\n" +
                                "Manage your Tasks, Habits and Goals " +
                                "in one simple application."
                )
                .setPositiveButton("OK", null)
                .show();
    }

    // Close drawer when back button is pressed
    @Override
    public void onBackPressed() {

        if (drawerLayout.isDrawerOpen(Gravity.LEFT)) {
            drawerLayout.closeDrawer(Gravity.LEFT);
        } else {
            super.onBackPressed();
        }
    }
}
