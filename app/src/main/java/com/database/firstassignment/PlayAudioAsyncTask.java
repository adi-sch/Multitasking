package com.database.firstassignment;

import android.content.Context;
import android.media.MediaPlayer;
import android.os.AsyncTask;
import android.util.Log;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

public class PlayAudioAsyncTask extends AsyncTask<Void, Void, Void>
{
    private static final String TAG = "PlayAudioAsyncTask";
    private final WeakReference<Context> context;
    private MediaPlayer mediaPlayer;

    public PlayAudioAsyncTask(Context context)
    {
        this.context = new WeakReference<>(context);
    }

    @Override
    protected Void doInBackground(Void... voids)
    {
        if (!isCancelled())
        {
            mediaPlayer = MediaPlayer.create(context.get(), R.raw.audio_sample);
            mediaPlayer.start();
            while(!isCancelled() && mediaPlayer.isPlaying())
            {
                try
                {
                    Thread.sleep(1000);
                }
                catch (InterruptedException e)
                {
                    mediaPlayer.stop();
                }
            }
        }
        return null;
    }

    @Override
    protected void onCancelled(Void aVoid)
    {
        if (mediaPlayer.isPlaying())
        {
            mediaPlayer.stop();
        }
        mediaPlayer.release();
        mediaPlayer = null;
    }
}
