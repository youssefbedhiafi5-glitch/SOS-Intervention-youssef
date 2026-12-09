package tn.fsegt.sosintervention;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Locale;

public class ExpertAdapter extends ArrayAdapter<Expert> {

    // 1. Constructeur mta3 adapter
    public ExpertAdapter(Context context, ArrayList<Expert> experts) {
        super(context, 0, experts);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        // 2. Njibou expert selon position mte3ou
        Expert expert = getItem(position);

        // 3. N7adhrou affichage mta3 kol ligne
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_expert, parent, false);
        }

        ImageView imgExpert = convertView.findViewById(R.id.imgExpert);
        TextView txtNom = convertView.findViewById(R.id.txtNom);
        TextView txtSpecialite = convertView.findViewById(R.id.txtSpecialite);
        TextView txtTarif = convertView.findViewById(R.id.txtTarif);
        View pastille = convertView.findViewById(R.id.pastilleDisponible);

        if (expert == null) {
            return convertView;
        }

        // 4. N3ardhou les informations mta3 expert
        imgExpert.setImageResource(expert.getIconeResId());
        txtNom.setText(expert.getNom());
        txtSpecialite.setText(expert.getSpecialite());

        txtTarif.setText(String.format(
                Locale.FRANCE, "%.0f DT/h",
                expert.getTarifHoraire()));

        // 5. Na3mlou pastille mdawra
        GradientDrawable cercle = new GradientDrawable();
        cercle.setShape(GradientDrawable.OVAL);

        // 6. A5dher disponible w a7mer indisponible
        if (expert.isEstDisponible()) {
            cercle.setColor(Color.parseColor("#16A34A"));
            pastille.setContentDescription("Disponible");
        } else {
            cercle.setColor(Color.parseColor("#DC2626"));
            pastille.setContentDescription("Indisponible");
        }

        pastille.setBackground(cercle);

        // 7. Ken expert mch disponible w soumou fou9 50 DT
        if (!expert.isEstDisponible()
                && expert.getTarifHoraire() > 50) {

            convertView.setBackgroundColor(
                    Color.parseColor("#E0E0E0"));

            txtTarif.setTextColor(
                    Color.parseColor("#DC2626"));

            txtTarif.setPaintFlags(
                    txtTarif.getPaintFlags()
                            | Paint.STRIKE_THRU_TEXT_FLAG);

        } else {

            // 8. Narj3ou style normal lel ligne
            convertView.setBackgroundColor(Color.WHITE);

            txtTarif.setTextColor(
                    Color.parseColor("#1565C0"));

            txtTarif.setPaintFlags(
                    txtTarif.getPaintFlags()
                            & ~Paint.STRIKE_THRU_TEXT_FLAG);
        }

        return convertView;
    }
}