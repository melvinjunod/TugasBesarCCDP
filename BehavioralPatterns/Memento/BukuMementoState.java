public final class BukuMementoState {
    private final String judul;
    private final String penulis;
    private final String genre;

    public BukuMementoState(String judul, String penulis, String genre) {
        this.judul = judul;
        this.penulis = penulis;
        this.genre = genre;
    }

    public String getJudul() {
        return judul;
    }

    public String getPenulis() {
        return penulis;
    }

    public String getGenre() {
        return genre;
    }
}