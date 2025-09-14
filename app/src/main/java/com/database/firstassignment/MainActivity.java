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

public class MainActivity extends AppCompatActivity {

    private PlayAudioAsyncTask playAudioAsyncTask;
    private Button btnStart;
    private Button btnStop;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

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
        if (item.getTitle().equals("Threads"))
        {
            if (playAudioAsyncTask != null)
            {
                stop(new View(this));
            }
            Intent intent = new Intent(this, MainActivity2.class);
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
        if (playAudioAsyncTask == null ||
                playAudioAsyncTask.getStatus() == AsyncTask.Status.FINISHED)
        {
            playAudioAsyncTask = new PlayAudioAsyncTask(this);
            playAudioAsyncTask.execute();
            btnStart.setEnabled(false);
            btnStop.setEnabled(true);
        }
    }

    public void stop(View view)
    {
        if (playAudioAsyncTask != null)
        {
            playAudioAsyncTask.cancel(true);
            btnStart.setEnabled(true);
            btnStop.setEnabled(false);
        }
    }
}