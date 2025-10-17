package com.example.semana_9;

import android.media.MediaPlayer;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.view.View;

public class ActivityAudio extends AppCompatActivity{
    private MediaPlayer mediaPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_audio);

        //Inicializa Mediaplayer con mi audio "esencia"
        mediaPlayer = MediaPlayer.create(this, R.raw.esencia);

        Button playButton = findViewById(R.id.PlayButton);
        playButton.setOnClickListener(new View.OnClickListener() {
            Animation btnIniciarAnim = AnimationUtils.loadAnimation(ActivityAudio.this,R.anim.bounce);
            @Override
            public void onClick(View v) {
                v.startAnimation(btnIniciarAnim);

                v.postDelayed(() -> {
                    if (mediaPlayer != null) {
                        mediaPlayer.start();
                    }
                }, btnIniciarAnim.getDuration());
            }
        });

        //boton pause: nosotros definimos que si se esta ejecutando el audio llamado con mediaPlayer que seria un
        // evento "isPlaying" (esencia/"start"), entonces utilizamos "pause();, para evitar que si solo presionamos "PauseButton" al inicio
        // entonces no se ejecuta el audio, gracias a que directamente estamos condicionando que solo funcione el PauseButton si el audio se esta ejecutando.
        Button pauseButton = findViewById(R.id.PauseButton);
        pauseButton.setOnClickListener(new View.OnClickListener() {
            Animation btnPauseAnim = AnimationUtils.loadAnimation(ActivityAudio.this, R.anim.bounce);
            @Override
            public void onClick(View v) {
                v.startAnimation(btnPauseAnim);

                v.postDelayed(() -> {
                    if (mediaPlayer.isPlaying()) {
                        mediaPlayer.pause();
                    }
                }, btnPauseAnim.getDuration());
              }
        });
    }
    @Override
    protected void onDestroy() {
    super.onDestroy();
    if (mediaPlayer != null) {
        mediaPlayer.release();
        mediaPlayer = null;
    }
    }
}
