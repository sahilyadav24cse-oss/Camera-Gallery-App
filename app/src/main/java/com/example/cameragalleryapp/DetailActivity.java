package com.example.cameragalleryapp;

import android.net.Uri;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AlertDialog;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DetailActivity extends AppCompatActivity {

    ImageView imageView;
    TextView name, path, size, date;
    Button deleteBtn;

    File file;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // Initialize views
        imageView = findViewById(R.id.imageView);
        name = findViewById(R.id.name);
        path = findViewById(R.id.path);
        size = findViewById(R.id.size);
        date = findViewById(R.id.date);
        deleteBtn = findViewById(R.id.deleteBtn);

        // Get file path from intent
        String filePath = getIntent().getStringExtra("path");
        file = new File(filePath);

        // Set image
        imageView.setImageURI(Uri.fromFile(file));

        // Set details
        name.setText("Name: " + file.getName());
        path.setText("Path: " + file.getAbsolutePath());
        size.setText("Size: " + file.length() + " bytes");

        // Date
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        date.setText("Date: " + sdf.format(new Date(file.lastModified())));

        // Delete button
        deleteBtn.setOnClickListener(v -> showDeleteDialog());
    }

    private void showDeleteDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Delete Image")
                .setMessage("Are you sure you want to delete this image?")
                .setPositiveButton("Yes", (dialog, which) -> {
                    if (file.exists()) {
                        file.delete();
                        Toast.makeText(this, "Deleted", Toast.LENGTH_SHORT).show();
                        finish(); // go back to gallery
                    }
                })
                .setNegativeButton("No", null)
                .show();
    }
}