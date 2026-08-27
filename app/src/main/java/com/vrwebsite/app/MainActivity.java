package com.vrwebsite.app;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    private WebView webView;
    private FrameLayout webViewContainer;
    private LinearLayout fileManagerLayout;
    private ListView fileListView;
    private File currentDirectory;
    private static final int PERMISSION_REQUEST_CODE = 100;
    private boolean showingFileManager = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        webViewContainer = findViewById(R.id.webview_container);
        fileManagerLayout = findViewById(R.id.file_manager_layout);
        fileListView = findViewById(R.id.file_list);

        // Request permissions
        requestPermissions();

        // Initialize WebView
        setupWebView();

        // Load default website
        loadWebsite("https://fun-project-builder-29.lovable.app/");
    }

    private void requestPermissions() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            if (!Environment.isExternalStorageManager()) {
                Intent intent = new Intent(android.provider.Settings.ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION);
                intent.setData(Uri.parse("package:" + getPackageName()));
                startActivity(intent);
            }
        } else {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE)
                    != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.READ_EXTERNAL_STORAGE,
                                Manifest.permission.WRITE_EXTERNAL_STORAGE},
                        PERMISSION_REQUEST_CODE);
            }
        }
    }

    private void setupWebView() {
        webView = new WebView(this);
        webView.setWebViewClient(new WebViewClient());
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setDomStorageEnabled(true);
        webView.getSettings().setDatabaseEnabled(true);
        webViewContainer.addView(webView);
    }

    private void loadWebsite(String url) {
        if (webView != null) {
            webView.loadUrl(url);
        }
    }

    public void toggleFileManager(View view) {
        showingFileManager = !showingFileManager;
        if (showingFileManager) {
            webViewContainer.setVisibility(View.GONE);
            fileManagerLayout.setVisibility(View.VISIBLE);
            openFileManager(Environment.getExternalStorageDirectory());
        } else {
            webViewContainer.setVisibility(View.VISIBLE);
            fileManagerLayout.setVisibility(View.GONE);
        }
    }

    private void openFileManager(File directory) {
        currentDirectory = directory;
        File[] files = directory.listFiles();
        List<Map<String, String>> fileList = new ArrayList<>();

        if (directory.getParentFile() != null) {
            Map<String, String> parentMap = new HashMap<>();
            parentMap.put("name", "..");
            parentMap.put("icon", "📁");
            fileList.add(parentMap);
        }

        if (files != null) {
            for (File file : files) {
                Map<String, String> fileMap = new HashMap<>();
                fileMap.put("name", file.getName());
                fileMap.put("icon", file.isDirectory() ? "📁" : "📄");
                fileList.add(fileMap);
            }
        }

        SimpleAdapter adapter = new SimpleAdapter(this, fileList,
                android.R.layout.simple_list_item_2,
                new String[]{"icon", "name"},
                new int[]{android.R.id.text1, android.R.id.text2});

        fileListView.setAdapter(adapter);
        fileListView.setOnItemClickListener((parent, view, position, id) -> {
            Map<String, String> item = fileList.get(position);
            String fileName = item.get("name");

            if (fileName.equals("..")) {
                if (currentDirectory.getParentFile() != null) {
                    openFileManager(currentDirectory.getParentFile());
                }
            } else {
                File selectedFile = new File(currentDirectory, fileName);
                if (selectedFile.isDirectory()) {
                    openFileManager(selectedFile);
                } else {
                    handleFileSelection(selectedFile);
                }
            }
        });
    }

    private void handleFileSelection(File file) {
        String fileName = file.getName().toLowerCase();

        if (fileName.endsWith(".zip") || fileName.endsWith(".rar")) {
            Toast.makeText(this, "Archive detected: " + file.getName(), Toast.LENGTH_SHORT).show();
        } else if (fileName.endsWith(".html") || fileName.endsWith(".htm")) {
            loadWebsite("file://" + file.getAbsolutePath());
            toggleFileManager(null);
        } else if (fileName.endsWith(".txt")) {
            Toast.makeText(this, "Text file: " + file.getAbsolutePath(), Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "File: " + file.getName(), Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onBackPressed() {
        if (showingFileManager) {
            toggleFileManager(null);
        } else if (webView.canGoBack()) {
            webView.goBack();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    protected void onDestroy() {
        if (webView != null) {
            webView.destroy();
        }
        super.onDestroy();
    }
}