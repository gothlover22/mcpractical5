package com.example.mcpractical5;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.databinding.DataBindingUtil;

import com.example.mcpractical5.databinding.ActivityMainBinding;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.logging.FileHandler;


public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;
    private FileHandler fileHandler;
    String fileName = "sampleFile.txt";
    File directory;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Initialize Data Binding
        binding = DataBindingUtil.setContentView(this, R.layout.activity_main);

        directory = getExternalFilesDir(null);
        // You correctly define the file here:
        File file = new File(directory, fileName);

        // Write into the file
        binding.writeButton.setOnClickListener(v -> {
            String text = binding.inputText.getText().toString();
            try (FileOutputStream fos = new FileOutputStream(file)) {
                fos.write(text.getBytes());
                Toast.makeText(this, "Data written to file", Toast.LENGTH_SHORT).show();
            } catch (IOException e) {
                Log.e("FileWrite", "Error writing to file", e);
            }
        });


        // Read from the file and display in TextView
        binding.readButton.setOnClickListener(v -> {
            try (FileInputStream fis = new FileInputStream(file)) {
                byte[] data = new byte[(int) file.length()];
                fis.read(data);
                String fileContent = new String(data);
                binding.fileContentTextView.setText(fileContent);
            } catch (IOException e) {
                Log.e("FileRead", "Error reading file", e);
                binding.fileContentTextView.setText("Error reading file");
            }
        });

        // Delete the file
        binding.deleteButton.setOnClickListener(v -> {
            if (file.exists() && file.delete()) {
                Toast.makeText(this, "File deleted", Toast.LENGTH_SHORT).show();
                binding.fileContentTextView.setText("");
            } else {
                Toast.makeText(this, "File not found", Toast.LENGTH_SHORT).show();
            }
        });
    }
}