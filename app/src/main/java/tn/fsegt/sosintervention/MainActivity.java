package tn.fsegt.sosintervention;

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
    }
}