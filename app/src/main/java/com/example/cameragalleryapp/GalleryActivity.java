package com.example.cameragalleryapp;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.io.File;
import java.util.ArrayList;

public class GalleryActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    ArrayList<File> imageList;
    ImageAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gallery);

        // Initialize RecyclerView
        recyclerView = findViewById(R.id.recyclerView);

        // Set Grid Layout (3 columns)
        recyclerView.setLayoutManager(new GridLayoutManager(this, 3));

        // Get folder where images are stored
        File folder = getExternalFilesDir("Pictures");

        imageList = new ArrayList<>();

        // Check if folder exists
        if (folder != null && folder.exists()) {

            File[] files = folder.listFiles();

            if (files != null && files.length > 0) {

                for (File file : files) {
                    // Add only image files
                    if (file.getName().endsWith(".jpg") ||
                            file.getName().endsWith(".png")) {

                        imageList.add(file);
                    }
                }

            } else {
                Toast.makeText(this, "No images found", Toast.LENGTH_SHORT).show();
            }

        } else {
            Toast.makeText(this, "Folder not found", Toast.LENGTH_SHORT).show();
        }

        // Set Adapter
        adapter = new ImageAdapter(this, imageList);
        recyclerView.setAdapter(adapter);
    }
}