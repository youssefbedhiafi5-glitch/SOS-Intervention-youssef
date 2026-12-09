package tn.fsegt.sosintervention;

import java.util.ArrayList;

public class ExpertData {

    // 1. Fonction bech n7adhrou liste mta3 les experts
    public static ArrayList<Expert> getExperts() {

        ArrayList<Expert> experts = new ArrayList<>();

        // 2. Nzidou 12 experts b specialites mo5talfa

        experts.add(new Expert(
                "Ahmed Ben Ali", "Plombier", 45,
                "20000001", "ahmed@example.com",
                36.8065, 10.1815, true,
                android.R.drawable.ic_menu_manage));

        experts.add(new Expert(
                "Sami Trabelsi", "Serrurier", 65,
                "20000002", "sami@example.com",
                36.8180, 10.1650, false,
                android.R.drawable.ic_menu_manage));

        experts.add(new Expert(
                "Amine Mansour", "Electricien", 40,
                "20000003", "amine@example.com",
                36.8200, 10.1700, true,
                android.R.drawable.ic_menu_manage));

        experts.add(new Expert(
                "Mohamed Salah", "Reparateur Telecom", 55,
                "20000004", "mohamed@example.com",
                36.8300, 10.1800, false,
                android.R.drawable.ic_menu_call));

        experts.add(new Expert(
                "Ali Gharbi", "Menuisier", 35,
                "20000005", "ali@example.com",
                36.8400, 10.1900, true,
                android.R.drawable.ic_menu_manage));

        experts.add(new Expert(
                "Meriem Jaziri", "Climatisation", 70,
                "20000006", "meriem@example.com",
                36.8500, 10.2000, true,
                android.R.drawable.ic_menu_manage));

        experts.add(new Expert(
                "Karim Ayari", "Reparateur machine a cafe", 50,
                "20000007", "karim@example.com",
                36.8600, 10.2100, false,
                android.R.drawable.ic_menu_manage));

        experts.add(new Expert(
                "Yassine Hamdi", "Peintre", 30,
                "20000008", "yassine@example.com",
                36.8700, 10.2200, true,
                android.R.drawable.ic_menu_edit));

        experts.add(new Expert(
                "Nour Ben Salem", "Reparateur electromenager", 80,
                "20000009", "nour@example.com",
                36.8800, 10.2300, false,
                android.R.drawable.ic_menu_manage));

        experts.add(new Expert(
                "Houssem Mami", "Technicien informatique", 60,
                "20000010", "houssem@example.com",
                36.8900, 10.2400, true,
                android.R.drawable.ic_menu_info_details));

        experts.add(new Expert(
                "Fares Khelifi", "Vitrier", 45,
                "20000011", "fares@example.com",
                36.9000, 10.2500, false,
                android.R.drawable.ic_menu_manage));

        experts.add(new Expert(
                "Malek Saidi", "Reparateur chauffage", 75,
                "20000012", "malek@example.com",
                36.9100, 10.2600, true,
                android.R.drawable.ic_menu_manage));

        // 3. Narj3ou liste kemla mta3 les experts
        return experts;
    }
}