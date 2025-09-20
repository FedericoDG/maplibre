package com.example.maplibre;

import android.os.Bundle;


import androidx.appcompat.app.AppCompatActivity;

import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.example.maplibre.databinding.ActivityMainBinding;

import org.maplibre.android.MapLibre;
import org.maplibre.android.WellKnownTileServer;

public class MainActivity extends AppCompatActivity {
    ActivityMainBinding binding;
    MainActivityViewModel vm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Inicializar MapLibre
        MapLibre.getInstance(this, "1hZyStQ0WcHORw66eSgs", WellKnownTileServer.MapTiler);

        // Inflar el layout
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Inicializar el view model
        vm = ViewModelProvider.AndroidViewModelFactory.getInstance(getApplication()).create(MainActivityViewModel.class);

        // Observar cambios en el mutable que contiene el mapa
        vm.getMapaActualMutable().observe(this, new Observer<MainActivityViewModel.MapaActual>() {
            @Override
            public void onChanged(MainActivityViewModel.MapaActual mapaActual) {
                binding.mapa.getMapAsync(mapaActual);
            }
        });

        // Cargar el mapa
        vm.cargarMapa();
    }
    // Delegar los métodos del ciclo de vida al MapView
    @Override
    public void onStart() {
        super.onStart();
        binding.mapa.onStart();
    }

    @Override
    public void onResume() {
        super.onResume();
        binding.mapa.onResume();
    }

    @Override
    public void onPause() {
        binding.mapa.onPause();
        super.onPause();
    }

    @Override
    public void onStop() {
        binding.mapa.onStop();
        super.onStop();
    }

    @Override
    public void onLowMemory() {
        super.onLowMemory();
        binding.mapa.onLowMemory();
    }

    @Override
    public void onDestroy() {
        binding.mapa.onDestroy();
        super.onDestroy();
    }
}