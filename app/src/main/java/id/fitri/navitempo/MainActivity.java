package id.fitri.navitempo;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private float currentHeading = 0f;
    private final float targetBearing = 45f;
    private double distanceMeters = 350.0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView tvStatus = findViewById(R.id.tvStatus);
        TextView tvDistance = findViewById(R.id.tvDistance);
        ImageView ivArrow = findViewById(R.id.ivNaviArrow);
        Button btnSim = findViewById(R.id.btnSimulate);

        updateUi(tvStatus, tvDistance, ivArrow);

        btnSim.setOnClickListener(v -> {
            currentHeading = (currentHeading + 35f) % 360f;
            distanceMeters = Math.max(50.0, distanceMeters - 45.0);
            updateUi(tvStatus, tvDistance, ivArrow);
        });
    }

    private void updateUi(TextView tvStatus, TextView tvDistance, ImageView ivArrow) {
        String dir = ArrowDetector.detectDirection(targetBearing, currentHeading);
        tvStatus.setText("V-3 TEMPO AKTIV • " + dir);
        tvDistance.setText(ArrowDetector.formatDistance(distanceMeters));
        float delta = targetBearing - currentHeading;
        ivArrow.setRotation(delta);
    }
}
