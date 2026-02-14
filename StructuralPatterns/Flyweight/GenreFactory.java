import java.util.HashMap;
import java.util.Map;

public class GenreFactory {
    // Cache flyweight (intrinsic state): objek Genre dipakai bersama
    private static final Map<String, Genre> GenreCache = new HashMap<>();

    public static Genre AmbilGenre(String pNamaGenre) {
        if (pNamaGenre == null) return null;

        String key = pNamaGenre.trim().toLowerCase();

        // Return instance yang sudah ada jika pernah dibuat
        if (GenreCache.containsKey(key)) {
            return GenreCache.get(key);
        }

        Genre genreBaru;
        switch (key) {
            case "dewasa":
                genreBaru = new Dewasa();
                break;
            case "lansia":
                genreBaru = new Lansia();
                break;
            default:
                return null;
        }

        GenreCache.put(key, genreBaru);
        return genreBaru;
    }

    public static int JumlahGenreTersimpan() {
        return GenreCache.size();
    }
}
