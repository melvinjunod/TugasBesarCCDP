public class BukuEditable {
    private String judul;
    private String penulis;
    private String genre;

    public BukuEditable(String judul, String penulis, String genre) {
        this.judul = judul;
        this.penulis = penulis;
        this.genre = genre;
    }

    // ====== Operasi edit (yang ingin di-undo) ======
    public void UbahJudul(String judulBaru) {
        this.judul = judulBaru;
    }

    public void UbahPenulis(String penulisBaru) {
        this.penulis = penulisBaru;
    }

    public void UbahGenre(String genreBaru) {
        this.genre = genreBaru;
    }

    // ====== Memento API (Originator) ======
    public BukuMementoState Simpan() {
        // Snapshot state saat ini (immutable)
        return new BukuMementoState(judul, penulis, genre);
    }

    public void Pulihkan(BukuMementoState memento) {
        if (memento == null) return;
        this.judul = memento.getJudul();
        this.penulis = memento.getPenulis();
        this.genre = memento.getGenre();
    }

    public String Info() {
        return "Buku{judul='" + judul + "', penulis='" + penulis + "', genre='" + genre + "'}";
    }
}