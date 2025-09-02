package com.isma.trabajopractico2.UI;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.isma.trabajopractico2.Model.Libro;
import com.isma.trabajopractico2.R;
import com.isma.trabajopractico2.databinding.ActivityDetalleBinding;
import com.isma.trabajopractico2.databinding.ActivityMainBinding;

public class DetalleActivity extends AppCompatActivity {

    private ActivityDetalleBinding binding;
    private DetalleViewModel viewModel;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDetalleBinding.inflate(getLayoutInflater());

        EdgeToEdge.enable(this);
        setContentView(binding.getRoot());

        viewModel = new ViewModelProvider(this).get(DetalleViewModel.class);

        Libro LibroRecibido = (Libro) getIntent().getSerializableExtra("libro");

        viewModel.setMutableLibro(LibroRecibido);

        viewModel.getMutableLibro().observe(this, libro -> {
                binding.textTitulo.setText(libro.getTitulo());
                binding.textAutor.setText(libro.getAutor());
                binding.textAnio.setText(String.valueOf(libro.getAño()));
                binding.textGenero.setText(libro.getGenero());
                binding.textDescripcion.setText(libro.getDescripcion());
                binding.imageView.setImageResource(libro.getImagen());
        });

        binding.btVolver.setOnClickListener(v -> {
            Intent intent = new Intent(this, MainActivity.class);
            startActivity(intent);
        });

    }
}
