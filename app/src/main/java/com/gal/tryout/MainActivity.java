package com.gal.tryout;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gal.tryout.adapters.SpotAdapter;
import com.gal.tryout.models.Spot;
import com.gal.tryout.models.SpotRepository;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerViewSpots;
    private SpotAdapter spotAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerViewSpots = findViewById(R.id.recyclerViewSpots);
        recyclerViewSpots.setLayoutManager(new LinearLayoutManager(this));

        List<Spot> spotList = SpotRepository.getInitialSpots();

        spotAdapter = new SpotAdapter(spotList, spot -> {
            Toast.makeText(MainActivity.this, "נבחר חוף: " + spot.getName(), Toast.LENGTH_SHORT).show();
            // TODO: Navigate to SpotDetailActivity
        });

        recyclerViewSpots.setAdapter(spotAdapter);
    }
}
