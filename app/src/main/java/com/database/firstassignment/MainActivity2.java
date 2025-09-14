package com.database.firstassignment;

import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {

    private PlayAudioRunnable playAudioRunnable;
    private Thread playAudioThread;
    private Button btnStart;
    private Button btnStop;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);

        initalizeButtons();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu)
    {
        getMenuInflater().inflate(R.menu.main, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item)
    {
        if (item.getTitle().equals("Async Task"))
        {
            if (playAudioThread != null)
            {
                stop(new View(this));
            }

            Intent intent = new Intent(this, MainActivity.class);
            startActivity(intent);
        }
        return super.onOptionsItemSelected(item);
    }

    private void initalizeButtons()
    {
        btnStart = findViewById(R.id.start_btn);
        btnStop = findViewById(R.id.stop_btn);
        btnStop.setEnabled(false);
    }

    public void start(View view)
    {
        if (playAudioThread == null ||
                !playAudioThread.isAlive())
        {
            playAudioRunnable = new PlayAudioRunnable(this);
            playAudioThread = new Thread(playAudioRunnable);
            playAudioThread.start();

            btnStart.setEnabled(false);
            btnStop.setEnabled(true);
        }
    }

    public void stop(View view)
    {
        if (playAudioThread != null)
        {
            playAudioThread.interrupt();
            btnStart.setEnabled(true);
            btnStop.setEnabled(false);
        }
    }
}