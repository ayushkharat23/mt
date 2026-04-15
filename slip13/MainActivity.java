package com.example.a5b2;


import androidx.appcompat.app.AppCompatActivity;

import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.widget.MediaController;
import android.widget.Toast;
import android.widget.VideoView;

public class MainActivity extends AppCompatActivity {

    VideoView v1;
    MediaController mediaController;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        v1 = findViewById(R.id.videoView);

        if(mediaController == null)
        {
            mediaController = new MediaController(MainActivity.this);
            mediaController.setAnchorView(v1);
        }
        v1.setMediaController(mediaController);

        Uri uri = Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.sample);

        v1.setVideoURI(uri);
        v1.start();
        
        mediaController = new MediaController(this);

        v1.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {

            public void onCompletion(MediaPlayer mediaPlayer) {
                Toast.makeText(MainActivity.this,"Thank You...",Toast.LENGTH_LONG).show();
            }
        });

        v1.setOnErrorListener(new MediaPlayer.OnErrorListener() {

            public boolean onError(MediaPlayer mediaPlayer, int i, int i1) {
                Toast.makeText(MainActivity.this,"Error Occured while playing audio",Toast.LENGTH_LONG).show();

                return false;
            }
        });


    }
}