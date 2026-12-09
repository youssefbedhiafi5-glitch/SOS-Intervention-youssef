package tn.fsegt.sosintervention;
import android.net.Uri;
import android.widget.Toast;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;


import androidx.appcompat.app.AppCompatActivity;

// نشاط عرض تفاصيل المتدخل - DetailActivity (المرحلة 5)
public class DetailActivity extends AppCompatActivity {

    // مفاتيح Intent ببادئة الأحرف الأولى لليلى بن محرز (LBM)
    public static final String EXTRA_NOM = "LBM_EXPERT_NOM";
    public static final String EXTRA_SPECIALITE = "LBM_EXPERT_SPECIALITE";
    public static final String EXTRA_TARIF = "LBM_EXPERT_TARIF";
    public static final String EXTRA_TELEPHONE = "LBM_EXPERT_TELEPHONE";
    public static final String EXTRA_EMAIL = "LBM_EXPERT_EMAIL";
    public static final String EXTRA_LATITUDE = "LBM_EXPERT_LATITUDE";
    public static final String EXTRA_LONGITUDE = "LBM_EXPERT_LONGITUDE";
    public static final String EXTRA_DISPONIBLE = "LBM_EXPERT_DISPONIBLE";
    public static final String EXTRA_ICONE = "LBM_EXPERT_ICONE";
    public static final String EXTRA_POSITION = "LBM_EXPERT_POSITION";
    public static final String EXTRA_TOTAL = "LBM_EXPERT_TOTAL";

    // عناصر الواجهة الخاصة بعرض البيانات والأزرار
    private TextView tvRangExpert;
    private ImageView ivDetailIcone;
    private TextView tvDetailNom;
    private TextView tvDetailSpecialite;
    private TextView tvDetailTarif;
    private TextView tvDetailDisponibilite;
    private TextView tvDetailTelephone;
    private TextView tvDetailEmail;
    private TextView tvDetailCoordonnees;
    private Button btnAppeler;
    private Button btnLocaliser;
    private Button btnDevis;

    // المتغيرات التي ستخزن بيانات المتدخل المستلمة
    private String nomExpert;
    private String specialiteExpert;
    private double tarifHoraire;
    private String telephoneExpert;
    private String emailExpert;
    private double latitudeExpert;
    private double longitudeExpert;
    private boolean estDisponible;
    private int iconeResId;
    // موضع المتدخل في القائمة والعدد الإجمالي للعناصر المعروضة (المرحلة 6)
    private int positionListe;
    private int totalListe;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // استدعاء تهيئة النشاط من الكلاس الأب AppCompatActivity
        super.onCreate(savedInstanceState);

        // ربط هذا النشاط بملف الواجهة activity_detail.xml
        setContentView(R.layout.activity_detail);

        // ربط عناصر الواجهة ثم جلب وعرض البيانات
        initialiserVues();
        recupererEtAfficherDonnees();
        // إعداد زر الاتصال بالمتدخل عبر Intent ضمني في المرحلة 7
        configurerBoutonAppeler();
        // إعداد زر تحديد الموقع على الخريطة عبر Intent ضمني في المرحلة 8
        configurerBoutonLocaliser();
        // إعداد زر طلب عرض سعر عبر Intent ضمني في المرحلة 9
        configurerBoutonDevis();

    }

    // ربط عناصر الواجهة XML بعناصر Java عبر findViewById
    private void initialiserVues() {
        tvRangExpert = findViewById(R.id.tvRangExpert);
        ivDetailIcone = findViewById(R.id.ivDetailIcone);
        tvDetailNom = findViewById(R.id.tvDetailNom);
        tvDetailSpecialite = findViewById(R.id.tvDetailSpecialite);
        tvDetailTarif = findViewById(R.id.tvDetailTarif);
        tvDetailDisponibilite = findViewById(R.id.tvDetailDisponibilite);
        tvDetailTelephone = findViewById(R.id.tvDetailTelephone);
        tvDetailEmail = findViewById(R.id.tvDetailEmail);
        tvDetailCoordonnees = findViewById(R.id.tvDetailCoordonnees);
        btnAppeler = findViewById(R.id.btnAppeler);
        btnLocaliser = findViewById(R.id.btnLocaliser);
        btnDevis = findViewById(R.id.btnDevis);
    }

    // استرجاع البيانات من Intent الصريح وعرضها في الواجهة
    private void recupererEtAfficherDonnees() {
        // الحصول على Intent الذي فتح هذا النشاط
        Intent intent = getIntent();

        // التحقق من وجود Intent لتجنب أي خطأ NullPointerException
        if (intent != null) {
            nomExpert = intent.getStringExtra(EXTRA_NOM);
            specialiteExpert = intent.getStringExtra(EXTRA_SPECIALITE);
            tarifHoraire = intent.getDoubleExtra(EXTRA_TARIF, 0.0);
            telephoneExpert = intent.getStringExtra(EXTRA_TELEPHONE);
            emailExpert = intent.getStringExtra(EXTRA_EMAIL);
            latitudeExpert = intent.getDoubleExtra(EXTRA_LATITUDE, 0.0);
            longitudeExpert = intent.getDoubleExtra(EXTRA_LONGITUDE, 0.0);
            estDisponible = intent.getBooleanExtra(EXTRA_DISPONIBLE, false);
            iconeResId = intent.getIntExtra(EXTRA_ICONE, R.mipmap.ic_launcher);
            positionListe = intent.getIntExtra(EXTRA_POSITION, 0);
            totalListe = intent.getIntExtra(EXTRA_TOTAL, 12);
        }

        // تأمين النصوص في حال كانت null
        if (nomExpert == null) {
            nomExpert = "Expert non spécifié";
        }
        if (specialiteExpert == null) {
            specialiteExpert = "Spécialité non spécifiée";
        }
        if (telephoneExpert == null) {
            telephoneExpert = "";
        }
        if (emailExpert == null) {
            emailExpert = "";
        }

        // عرض البيانات داخل عناصر الواجهة
        tvDetailNom.setText(nomExpert);
        tvDetailSpecialite.setText(specialiteExpert);
        tvDetailTarif.setText("Tarif : " + tarifHoraire + " DT/h");
        tvDetailDisponibilite.setText(estDisponible ? "Disponibilité : Disponible" : "Disponibilité : Indisponible");
        tvDetailTelephone.setText("Téléphone : " + (telephoneExpert.isEmpty() ? "-" : telephoneExpert));
        tvDetailCoordonnees.setText("GPS : " + latitudeExpert + ", " + longitudeExpert);
        // عرض البريد الإلكتروني للمتدخل في العنصر المخصص له في المرحلة 10
        tvDetailEmail.setText("Email : " + (emailExpert.isEmpty() ? "-" : emailExpert));

        // عرض أيقونة التخصص إذا كان معرف المورد صالحا
        if (iconeResId != 0) {
            ivDetailIcone.setImageResource(iconeResId);
        }
        // حساب ترتيب المتدخل (يبدأ الفهرس من 0 لذا نضيف 1) وعرضه في الواجهة
        int rang = positionListe + 1;
        if (totalListe <= 0) {
            totalListe = 12;
        }
        tvRangExpert.setText("Intervenant n°" + rang + " sur " + totalListe);
    }

    // برمجة زر الاتصال لفتح شاشة طلب الرقم مسبقة التعبئة برقم المتدخل
    private void configurerBoutonAppeler() {
        btnAppeler.setOnClickListener(v -> {
            // التحقق من وجود رقم هاتف صالح قبل إنشاء Intent
            if (telephoneExpert == null || telephoneExpert.trim().isEmpty()) {
                Toast.makeText(
                        DetailActivity.this,
                        "Numéro de téléphone indisponible pour cet expert",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            // إنشاء Intent ضمني من نوع ACTION_DIAL مع بادئة tel:
            Uri uriTelephone = Uri.parse("tel:" + telephoneExpert.trim());
            Intent intentAppel = new Intent(Intent.ACTION_DIAL, uriTelephone);

            // التحقق من توفر تطبيق هاتف متوافق عبر resolveActivity قبل التشغيل
            if (intentAppel.resolveActivity(getPackageManager()) != null) {
                startActivity(intentAppel);
            } else {
                Toast.makeText(
                        DetailActivity.this,
                        "Aucune application d'appel n'est disponible sur cet appareil",
                        Toast.LENGTH_LONG
                ).show();
            }
        });
    }
    // برمجة زر تحديد الموقع لفتح تطبيق الخرائط على إحداثيات GPS الخاصة بالمتدخل
    private void configurerBoutonLocaliser() {
        btnLocaliser.setOnClickListener(v -> {
            // التحقق من أن الإحداثيات الجغرافية ليست صفرا تماما كتحقق أولي
            if (latitudeExpert == 0.0 && longitudeExpert == 0.0) {
                Toast.makeText(
                        DetailActivity.this,
                        "Coordonnées GPS indisponibles pour cet expert",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            // صياغة رابط geo مع خط العرض وخط الطول واسم المتدخل
            String libelleCarte = Uri.encode(nomExpert);
            String geoUriString = "geo:" + latitudeExpert + "," + longitudeExpert
                    + "?q=" + latitudeExpert + "," + longitudeExpert + "(" + libelleCarte + ")";
            Uri uriLocalisation = Uri.parse(geoUriString);

            // إنشاء Intent ضمني من نوع ACTION_VIEW لفتح تطبيق الخرائط
            Intent intentCarte = new Intent(Intent.ACTION_VIEW, uriLocalisation);

            // التحقق من وجود تطبيق متوافق قبل استدعاء startActivity
            if (intentCarte.resolveActivity(getPackageManager()) != null) {
                startActivity(intentCarte);
            } else {
                Toast.makeText(
                        DetailActivity.this,
                        "Aucune application de cartographie n'est disponible sur cet appareil",
                        Toast.LENGTH_LONG
                ).show();
            }
        });
    }
    // برمجة زر طلب عرض سعر لفتح تطبيق البريد الإلكتروني عبر ACTION_SENDTO و mailto:
    private void configurerBoutonDevis() {
        btnDevis.setOnClickListener(v -> {
            // التحقق من توفر بريد إلكتروني صالح للمتدخل
            if (emailExpert == null || emailExpert.trim().isEmpty()) {
                Toast.makeText(
                        DetailActivity.this,
                        "Adresse email indisponible pour cet expert",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            // تحديد البريد الإلكتروني وتجهيز الموضوع ونص الرسالة مع ذكر الاسم والتخصص والتوقيع الكامل
            String adresseEmail = emailExpert.trim();
            String objetMessage = "Demande de devis - " + specialiteExpert + " (" + nomExpert + ")";
            String corpsMessage = "Bonjour " + nomExpert + ",\n\n"
                    + "Je souhaiterais demander un devis pour une intervention en "
                    + specialiteExpert + " (tarif indicatif : " + tarifHoraire + " DT/h).\n\n"
                    + "Cordialement,\n"
                    + "Leila Ben Mehrez";

            // إنشاء Intent ضمني من نوع ACTION_SENDTO مع مخطط mailto:
            Intent intentDevis = new Intent(Intent.ACTION_SENDTO);
            intentDevis.setData(Uri.parse("mailto:" + Uri.encode(adresseEmail)));
            intentDevis.putExtra(Intent.EXTRA_EMAIL, new String[]{adresseEmail});
            intentDevis.putExtra(Intent.EXTRA_SUBJECT, objetMessage);
            intentDevis.putExtra(Intent.EXTRA_TEXT, corpsMessage);

            // التحقق من وجود تطبيق بريد متوافق قبل استدعاء startActivity
            if (intentDevis.resolveActivity(getPackageManager()) != null) {
                startActivity(intentDevis);
            } else {
                Toast.makeText(
                        DetailActivity.this,
                        "Aucune application de messagerie n'est disponible sur cet appareil",
                        Toast.LENGTH_LONG
                ).show();
            }
        });
    }
}