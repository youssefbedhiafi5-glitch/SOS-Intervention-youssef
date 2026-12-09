package tn.fsegt.sosintervention;

import android.content.Intent;
import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ArrayList<Expert> tousExperts;
    private ArrayList<Expert> expertsAffiches;
    private ExpertAdapter adapter;
    private CheckBox checkDisponible;
    private ListView listExperts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (v, insets) -> {
                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars());
                    v.setPadding(systemBars.left, systemBars.top,
                            systemBars.right, systemBars.bottom);
                    return insets;
                });

        // 1. Narbtou les composants m3a interface XML
        checkDisponible = findViewById(R.id.checkDisponible);
        listExperts = findViewById(R.id.listExperts);

        // 2. Njibou liste kemla mta3 les 12 experts
        tousExperts = ExpertData.getExperts();

        // 3. Na3mlou copie mel liste originale
        expertsAffiches = new ArrayList<>(tousExperts);

        // 4. Nans2ou adapter marra wa7da
        adapter = new ExpertAdapter(this, expertsAffiches);
        listExperts.setAdapter(adapter);

        // 5. Nbadlou liste ki utilisateur ycochi filtre
        checkDisponible.setOnCheckedChangeListener(
                (buttonView, isChecked) -> {

                    expertsAffiches.clear();

                    for (Expert expert : tousExperts) {
                        if (!isChecked || expert.isEstDisponible()) {
                            expertsAffiches.add(expert);
                        }
                    }

                    // 6. N7addthou liste bla adapter jdid
                    adapter.notifyDataSetChanged();
                });

        // 7. Ki utilisateur yenzel 3ala expert
        listExperts.setOnItemClickListener(
                (parent, view, position, id) -> {

                    Expert expert = adapter.getItem(position);

                    if (expert == null) {
                        return;
                    }

                    // 8. N7ellou fiche detail b Intent explicite
                    Intent intent = new Intent(
                            MainActivity.this,
                            DetailActivity.class);

                    // 9. Nab3thou les informations mta3 expert
                    intent.putExtra(DetailActivity.EXTRA_NOM,
                            expert.getNom());

                    intent.putExtra(DetailActivity.EXTRA_SPECIALITE,
                            expert.getSpecialite());

                    intent.putExtra(DetailActivity.EXTRA_TARIF,
                            expert.getTarifHoraire());

                    intent.putExtra(DetailActivity.EXTRA_TELEPHONE,
                            expert.getTelephone());

                    intent.putExtra(DetailActivity.EXTRA_EMAIL,
                            expert.getEmail());

                    intent.putExtra(DetailActivity.EXTRA_LATITUDE,
                            expert.getLatitude());

                    intent.putExtra(DetailActivity.EXTRA_LONGITUDE,
                            expert.getLongitude());

                    intent.putExtra(DetailActivity.EXTRA_DISPONIBLE,
                            expert.isEstDisponible());

                    intent.putExtra(DetailActivity.EXTRA_ICONE,
                            expert.getIconeResId());

                    // 10. Nab3thou position w nombre des experts
                    intent.putExtra(DetailActivity.EXTRA_POSITION,
                            position);

                    intent.putExtra(DetailActivity.EXTRA_TOTAL,
                            adapter.getCount());

                    // 11. N7ellou DetailActivity
                    startActivity(intent);
                });
    }
}