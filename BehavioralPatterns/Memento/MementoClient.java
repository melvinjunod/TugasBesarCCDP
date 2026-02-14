public class MementoClient {
    public static void main(String[] args) {
        BukuEditable buku = new BukuEditable("Laskar Pelangi", "Andrea Hirata", "Remaja");
        RiwayatPerubahanBuku riwayat = new RiwayatPerubahanBuku();

        System.out.println("=== STATE AWAL ===");
        System.out.println(buku.Info());

        // checkpoint 1
        riwayat.SimpanCheckpoint(buku.Simpan());

        System.out.println("\n=== EDIT 1: Ubah Judul ===");
        buku.UbahJudul("Laskar Pelangi (Edisi Revisi)");
        System.out.println(buku.Info());
        System.out.println("Undo tersedia: " + riwayat.JumlahUndo() + ", Redo: " + riwayat.JumlahRedo());

        // checkpoint 2
        riwayat.SimpanCheckpoint(buku.Simpan());

        System.out.println("\n=== EDIT 2: Ubah Genre ===");
        buku.UbahGenre("Dewasa");
        System.out.println(buku.Info());
        System.out.println("Undo tersedia: " + riwayat.JumlahUndo() + ", Redo: " + riwayat.JumlahRedo());

        System.out.println("\n=== UNDO 1 ===");
        BukuMementoState prev1 = riwayat.Undo(buku);
        buku.Pulihkan(prev1);
        System.out.println(buku.Info());
        System.out.println("Undo tersedia: " + riwayat.JumlahUndo() + ", Redo: " + riwayat.JumlahRedo());

        System.out.println("\n=== UNDO 2 ===");
        BukuMementoState prev2 = riwayat.Undo(buku);
        buku.Pulihkan(prev2);
        System.out.println(buku.Info());
        System.out.println("Undo tersedia: " + riwayat.JumlahUndo() + ", Redo: " + riwayat.JumlahRedo());

        System.out.println("\n=== REDO 1 ===");
        BukuMementoState next1 = riwayat.Redo(buku);
        buku.Pulihkan(next1);
        System.out.println(buku.Info());
        System.out.println("Undo tersedia: " + riwayat.JumlahUndo() + ", Redo: " + riwayat.JumlahRedo());
    }
}