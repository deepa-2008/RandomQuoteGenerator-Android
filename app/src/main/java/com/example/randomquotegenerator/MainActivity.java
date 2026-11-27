package com.example.randomquotegenerator;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    TextView tvQuote, tvAuthor;
    Button btnNext, btnCopy, btnShare;
    Spinner spCategory;

    String[] categories = {"Motivation", "Success", "Life", "Happiness", "Education"};

    String[][] quotes = {
            {"The only way to do great work is to love what you do.|Steve Jobs",
                    "Believe you can and you're halfway there.|Theodore Roosevelt",
                    "It always seems impossible until it's done.|Nelson Mandela",
                    "Don't watch the clock; do what it does. Keep going.|Sam Levenson",
                    "The future depends on what you do today.|Mahatma Gandhi"},
            {"Success is not final, failure is not fatal.|Winston Churchill",
                    "Success usually comes to those who are too busy to be looking for it.|Henry David Thoreau",
                    "Success is the sum of small efforts, repeated day in and day out.|Robert Collier",
                    "The road to success is always under construction.|Lily Tomlin",
                    "Try not to become a man of success, but a man of value.|Albert Einstein"},
            {"Life is what happens when you are busy making other plans.|John Lennon",
                    "In the middle of difficulty lies opportunity.|Albert Einstein",
                    "Life is really simple, but we insist on making it complicated.|Confucius",
                    "The purpose of our lives is to be happy.|Dalai Lama",
                    "Life is 10% what happens to us and 90% how we react to it.|Charles R. Swindoll"},
            {"Happiness depends upon ourselves.|Aristotle",
                    "Happiness is not by chance, but by choice.|Jim Rohn",
                    "Happiness is not something ready made. It comes from your own actions.|Dalai Lama",
                    "Happiness is when what you think, say and do are in harmony.|Mahatma Gandhi",
                    "Be happy for this moment. This moment is your life.|Omar Khayyam"},
            {"Education is the most powerful weapon to change the world.|Nelson Mandela",
                    "The beautiful thing about learning is that no one can take it away from you.|B.B. King",
                    "An investment in knowledge pays the best interest.|Benjamin Franklin",
                    "The roots of education are bitter, but the fruit is sweet.|Aristotle",
                    "Education is the lighting of a fire, not the filling of a pail.|William Butler Yeats"}
    };

    Random random = new Random();
    int selectedCategory = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvQuote = findViewById(R.id.tvQuote);
        tvAuthor = findViewById(R.id.tvAuthor);
        btnNext = findViewById(R.id.btnNext);
        btnCopy = findViewById(R.id.btnCopy);
        btnShare = findViewById(R.id.btnShare);
        spCategory = findViewById(R.id.spCategory);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_dropdown_item, categories);
        spCategory.setAdapter(adapter);

        spCategory.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedCategory = position;
                showRandomQuote();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        btnNext.setOnClickListener(v -> showRandomQuote());

        btnCopy.setOnClickListener(v -> {
            String text = tvQuote.getText() + " " + tvAuthor.getText();
            ClipboardManager cm = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
            cm.setPrimaryClip(ClipData.newPlainText("quote", text));
            Toast.makeText(this, "Quote copied!", Toast.LENGTH_SHORT).show();
        });

        btnShare.setOnClickListener(v -> {
            String text = tvQuote.getText() + " " + tvAuthor.getText();
            Intent intent = new Intent(Intent.ACTION_SEND);
            intent.setType("text/plain");
            intent.putExtra(Intent.EXTRA_TEXT, text);
            startActivity(Intent.createChooser(intent, "Share quote via"));
        });
    }

    void showRandomQuote() {
        String[] list = quotes[selectedCategory];
        String[] parts = list[random.nextInt(list.length)].split("\\|");
        tvQuote.setText("\"" + parts[0] + "\"");
        tvAuthor.setText("- " + parts[1]);
    }
}