package com.example.imagemfrase;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private ImageView imageView;
    private TextView textViewPhrase;
    private Button button;

    private ArrayList<String> phrases = new ArrayList<>();
    private ArrayList<Integer> images = new ArrayList<>();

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

        imageView = findViewById(R.id.imageView);
        textViewPhrase = findViewById(R.id.textViewPhrase);
        button = findViewById(R.id.button);

        phrases.add("A persistência realiza o impossível.");
        phrases.add("Seus sonhos não precisam de plateia, eles só precisam de você.");
        phrases.add("Acredite em milagres, mas não dependa deles.");
        phrases.add("A vida é 10% o que acontece a você e 90% como você reage a isso.");

        images.add(R.drawable.img_1);
        images.add(R.drawable.img_2);
        images.add(R.drawable.img_3);

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                generateRandomPhraseAndImage();
            }
        });
    }

    private void generateRandomPhraseAndImage() {
        Random random = new Random();
        int phraseIndex = random.nextInt(phrases.size());
        int imageIndex = random.nextInt(images.size());

        textViewPhrase.setText(phrases.get(phraseIndex));
        imageView.setImageResource(images.get(imageIndex));
    }
}
