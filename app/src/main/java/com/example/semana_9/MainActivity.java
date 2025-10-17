package com.example.semana_9;

import android.os.Bundle;
import android.content.Intent;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.view.View;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ImageView imageAudio = findViewById(R.id.imgAudio);
        ImageView imageVideo = findViewById(R.id.imgVideo);
        // agregamos una animacion desde res/anim/bounce para el evento que ocurre al seleccionar
        // el widget llamado "imageAudio y imageVideo" en este caso.
        Animation animation = AnimationUtils.loadAnimation(this, R.anim.bounce);
        Animation animaciones = AnimationUtils.loadAnimation(this, R.anim.bounce);

        imageAudio.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                v.startAnimation(animation);

                // Esperar a que termine la animación antes de cambiar de Activity
                v.postDelayed(() -> {
                    Intent intent = new Intent(MainActivity.this, ActivityAudio.class);
                    startActivity(intent);
                }, animation.getDuration());
            }
        });

        imageVideo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                v.startAnimation(animaciones);

                v.postDelayed(() -> {
                    Intent intent = new Intent(MainActivity.this, ActivityVideo.class);
                    startActivity(intent);
                }, animaciones.getDuration());
            }
        });
    }
}
