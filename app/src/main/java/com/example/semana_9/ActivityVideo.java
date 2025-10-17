package com.example.semana_9;

import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.VideoView;
import android.widget.Button;
import android.net.Uri;

public class ActivityVideo extends AppCompatActivity {
    public VideoView  videoView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_video);

        videoView = findViewById(R.id.VideoView);
        videoView.setVideoURI(Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.videito));

        Button playButton= findViewById(R.id.btnPlayVideo);
        Button pauseButton = findViewById(R.id.btnPauseVideo);

        View.OnClickListener playListener = v -> {
            v.startAnimation(AnimationUtils.loadAnimation(this, R.anim.bounce));
            videoView.start();
        };

        View.OnClickListener pauseListener =  v -> {
            v.startAnimation(AnimationUtils.loadAnimation(this, R.anim.bounce));
            videoView.pause();
        };

        playButton.setOnClickListener(playListener);
        pauseButton.setOnClickListener(pauseListener);
    }
}



/*public VideoView  videoView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_video);

        videoView = findViewById(R.id.VideoView);
        videoView.setVideoURI(Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.videito));

        Button PlayVideoButton = findViewById(R.id.btnPlayVideo);
        PlayVideoButton.setOnClickListener(v -> videoView.start());

        Button PauseVideoButton = findViewById(R.id.btnPauseVideo);
        PauseVideoButton.setOnClickListener(v -> videoView.pause());
    }
}
*/