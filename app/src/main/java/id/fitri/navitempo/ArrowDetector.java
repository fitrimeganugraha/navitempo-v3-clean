package id.fitri.navitempo;

public class ArrowDetector {

    public static String detectDirection(float bearingDeg, float headingDeg) {
        float diff = ((bearingDeg - headingDeg + 540f) % 360f) - 180f;
        if (Math.abs(diff) < 20f) {
            return "LURUS";
        } else if (diff >= 20f && diff < 70f) {
            return "SERONG KANAN";
        } else if (diff >= 70f && diff < 135f) {
            return "BELOK KANAN";
        } else if (diff <= -20f && diff > -70f) {
            return "SERONG KIRI";
        } else if (diff <= -70f && diff > -135f) {
            return "BELOK KIRI";
        } else {
            return "PUTAR BALIK";
        }
    }

    public static String formatDistance(double meters) {
        if (meters >= 1000.0) {
            return String.format("%.1f km", meters / 1000.0);
        }
        return String.format("%d m", (int) Math.round(meters));
    }
}
