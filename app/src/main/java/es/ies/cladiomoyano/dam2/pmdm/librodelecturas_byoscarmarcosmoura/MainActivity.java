package es.ies.cladiomoyano.dam2.pmdm.librodelecturas_byoscarmarcosmoura;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        //Asigno titulo a la ToolBar
        /*Toolbar toolbar = findViewById(R.id.toolbarMain);
        setSupportActionBar(toolbar);
        setTitle(R.string.titulo);*/

        FloatingActionButton fab = findViewById(R.id.floatingActionButton2);
        fab.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, NuevoLibro.class);
            startActivityForResult(intent, 1); // Código de solicitud 1
        });

    }
}
