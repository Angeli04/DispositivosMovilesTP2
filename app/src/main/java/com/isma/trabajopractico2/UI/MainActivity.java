 package com.isma.trabajopractico2.UI;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;

import com.isma.trabajopractico2.Model.Libro;
import com.isma.trabajopractico2.R;
import com.isma.trabajopractico2.databinding.ActivityMainBinding;

 public class MainActivity extends AppCompatActivity {

private ActivityMainBinding binding;
private MainViewModel viewModel;


    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        viewModel = new ViewModelProvider(this).get(MainViewModel.class);

        EdgeToEdge.enable(this);
        setContentView(binding.getRoot());

        binding.btBuscar.setOnClickListener(new View.OnClickListener() {//le agregamos el click con un parametro un view anonimo
            @Override
            public void onClick(View v) {
                String titulo = binding.etBuscar.getText().toString();
                viewModel.buscarLibro(titulo);
            }
        });

        viewModel.getVacio().observe(this, mensaje -> {
            Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show();
        });

        viewModel.getLibroSeleccionado().observe(this, libro -> {
            Intent intent = new Intent(this, DetalleActivity.class);
            intent.putExtra("libro", libro);
            startActivity(intent);
        });
    };
}