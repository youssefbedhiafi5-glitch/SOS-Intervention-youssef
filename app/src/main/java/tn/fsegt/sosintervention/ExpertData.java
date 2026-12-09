package tn.fsegt.sosintervention;

import java.util.ArrayList;

public class ExpertData {

    // 1. N7adhrou liste mta3 les experts
    public static ArrayList<Expert> getExperts() {

        ArrayList<Expert> experts = new ArrayList<>();

        // 2. Nzidou 12 experts m3a les icones mte3hom

        experts.add(new Expert(
                "Ahmed Ben Ali", "Plombier", 45,
                "20000001", "ahmed@example.com",
                36.8065, 10.1815, true,
                R.drawable.ic_plombier));

        experts.add(new Expert(
                "Sami Trabelsi", "Serrurier", 65,
                "20000002", "sami@example.com",
                36.8180, 10.1650, false,
                R.drawable.ic_serrurier));

        experts.add(new Expert(
                "Amine Mansour", "Électricien", 40,
                "20000003", "amine@example.com",
                36.8200, 10.1700, true,
                R.drawable.ic_electricien));

        experts.add(new Expert(
                "Mohamed Salah", "Réparateur Telecom", 55,
                "20000004", "mohamed@example.com",
                36.8300, 10.1800, false,
                R.drawable.ic_telecom));

        experts.add(new Expert(
                "Ali Gharbi", "Menuisier", 35,
                "20000005", "ali@example.com",
                36.8400, 10.1900, true,
                R.drawable.ic_menuisier));

        experts.add(new Expert(
                "Meriem Jaziri", "Climatisation", 70,
                "20000006", "meriem@example.com",
                36.8500, 10.2000, true,
                R.drawable.ic_climatisation));

        experts.add(new Expert(
                "Karim Ayari", "Réparateur machine à café", 50,
                "20000007", "karim@example.com",
                36.8600, 10.2100, false,
                R.drawable.ic_machine_cafe));

        experts.add(new Expert(
                "Yassine Hamdi", "Peintre", 30,
                "20000008", "yassine@example.com",
                36.8700, 10.2200, true,
                R.drawable.ic_peintre));

        experts.add(new Expert(
                "Nour Ben Salem", "Réparateur électroménager", 80,
                "20000009", "nour@example.com",
                36.8800, 10.2300, false,
                R.drawable.ic_electromenager));

        experts.add(new Expert(
                "Houssem Mami", "Technicien informatique", 60,
                "20000010", "houssem@example.com",
                36.8900, 10.2400, true,
                R.drawable.ic_informatique));

        experts.add(new Expert(
                "Fares Khelifi", "Vitrier", 45,
                "20000011", "fares@example.com",
                36.9000, 10.2500, false,
                R.drawable.ic_vitrier));

        experts.add(new Expert(
                "Malek Saidi", "Réparateur chauffage", 75,
                "20000012", "malek@example.com",
                36.9100, 10.2600, true,
                R.drawable.ic_chauffage));

        // 3. Narj3ou liste kemla mta3 les experts
        return experts;
    }
}