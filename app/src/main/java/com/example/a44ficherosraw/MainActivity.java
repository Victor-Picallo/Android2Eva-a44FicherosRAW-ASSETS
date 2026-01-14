package com.example.a44ficherosraw;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        TextView textViewRaw = findViewById(R.id.textViewRaw);
        textViewRaw.setText(getText(this.getResources().openRawResource(R.raw.raw_text)));
        TextView textViewAsset = findViewById(R.id.textViewAsset);
        try {
            textViewAsset.setText(getText(this.getAssets().open("assets.txt")));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Lee todo el texto de un InputStream (por ejemplo, un fichero en raw/assets)
     * y devuelve su contenido como un String, línea a línea.
     */
    private String getText(InputStream inputStream) {
        StringBuilder stringBuilder = new StringBuilder();
        try {
            if (inputStream != null) {
                InputStreamReader inputStreamReader = new InputStreamReader(inputStream);
                BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
                String newLine;
                while ((newLine = bufferedReader.readLine()) != null) {
                    stringBuilder.append(newLine).append("\n");
                }
                inputStream.close();
            }
        } catch (java.io.IOException e) {
            e.printStackTrace();
        }
        return stringBuilder.toString();
    }

}