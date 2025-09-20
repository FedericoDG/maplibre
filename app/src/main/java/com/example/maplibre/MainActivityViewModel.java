package com.example.maplibre;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import org.maplibre.android.annotations.MarkerOptions;
import org.maplibre.android.camera.CameraPosition;
import org.maplibre.android.camera.CameraUpdateFactory;
import org.maplibre.android.geometry.LatLng;
import org.maplibre.android.maps.MapLibreMap;
import org.maplibre.android.maps.OnMapReadyCallback;
import org.maplibre.android.maps.Style;

public class MainActivityViewModel extends AndroidViewModel{
    private MutableLiveData<MapaActual> mapaActualMutable;

    public MainActivityViewModel(android.app.Application application) {
        super(application);
    }

    public LiveData<MapaActual> getMapaActualMutable() {
        if (mapaActualMutable == null) {
            mapaActualMutable = new MutableLiveData<>();
        }
        return mapaActualMutable;
    }

    public void cargarMapa() {
        MapaActual mapa = new MapaActual();
        mapaActualMutable.setValue(mapa);
    }

    public static class MapaActual implements OnMapReadyCallback {
        private LatLng sanLuis = new LatLng(-33.280576, -66.332482);
        private LatLng ulp = new LatLng(-33.150720, -66.306684);
        @Override
        public void onMapReady(@NonNull MapLibreMap mapLibreMap) {
            mapLibreMap.setStyle("https://api.maptiler.com/maps/satellite/style.json?key=1hZyStQ0WcHORw66eSgs", new Style.OnStyleLoaded() {
                @Override
                public void onStyleLoaded(@NonNull Style style) {
                    mapLibreMap.addMarker(new MarkerOptions().position(sanLuis).title("San Luis"));
                    mapLibreMap.addMarker(new MarkerOptions().position(ulp).title("ULP"));

                    CameraPosition posicionDeLaCamara = new CameraPosition.Builder()
                            .target(sanLuis)
                            .zoom(10)
                            .bearing(0)
                            .tilt(0)
                            .build();

                    // mapLibreMap.setCameraPosition(posicionDeLaCamara);
                    mapLibreMap.easeCamera(
                            CameraUpdateFactory.newCameraPosition(posicionDeLaCamara),
                            2000
                    );
                }
            });
        }
    }
}
