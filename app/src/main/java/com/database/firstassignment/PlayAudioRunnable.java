package com.database.firstassignment;

import android.content.Context;
import android.media.MediaPlayer;

import java.lang.ref.WeakReference;

public class PlayAudioRunnable implements Runnable
{
    private final WeakReference<Context> context;

    public PlayAudioRunnable(Context context)
    {
        this.context = new WeakReference<>(context);
    }

    @Override
    public void run()
    {
        if (!Thread.currentThread().isInterrupted())
        {
            MediaPlayer mediaPlayer = MediaPlayer.create(context.get(), R.raw.audio_sample);
            mediaPlayer.start();
            while(!Thread.currentThread().isInterrupted() && mediaPlayer.isPlaying())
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

            if (mediaPlayer.isPlaying())
            {
                mediaPlayer.stop();
            }
            mediaPlayer.release();
        }
    }
}
