package sd.alena.alenapos.utils;

public class CardTrackParser {

    public static String getCardNumber(String track2) {
        if (track2 == null || !track2.contains("=")) return "";
        return track2.substring(0, track2.indexOf("="));
    }

    public static String getExpiryDate(String track2) {
        if (track2 == null || track2.length() < 7) return "";

        int index = track2.indexOf("=");
        if (index == -1 || track2.length() < index + 5) return "";

        String yymm = track2.substring(index + 1, index + 5);
        return yymm.substring(2) + "/" + yymm.substring(0, 2); // MM/YY
    }

    public static String getCardHolderName(String track1) {
        if (track1 == null || !track1.contains("^")) return "";

        String[] parts = track1.split("\\^");
        if (parts.length < 2) return "";

        return parts[1].trim();
    }
}

