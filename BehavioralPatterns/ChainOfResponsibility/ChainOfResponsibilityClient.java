public class ChainOfResponsibilityClient {

    public static void main(String[] args) {
        // 1) Susun rantai handler
        HandlerPinjam cekAktif = new CekAnggotaAktifHandler();
        HandlerPinjam cekKuota = new CekKuotaHandler();
        HandlerPinjam cekStok = new CekStokBacaanHandler();
        HandlerPinjam approve = new ApprovePinjamHandler();

        cekAktif.SetNext(cekKuota).SetNext(cekStok).SetNext(approve);

        // 2) Data contoh bacaan
        Bacaan bukuAI = new Buku("Buku AI Dasar", 2);

        // 3) Test case A: sukses
        System.out.println("\n=== TEST A (SUKSES) ===");
        Anggota a1 = new Anggota("Mizan", true, 3);
        PermintaanPinjam reqA = new PermintaanPinjam(a1, bukuAI, 1);
        boolean hasilA = cekAktif.Proses(reqA);
        System.out.println("Hasil: " + (hasilA ? "SUKSES" : "GAGAL"));

        // 4) Test case B: kuota tidak cukup
        System.out.println("\n=== TEST B (KUOTA TIDAK CUKUP) ===");
        Anggota a2 = new Anggota("Budi", true, 0);
        PermintaanPinjam reqB = new PermintaanPinjam(a2, bukuAI, 1);
        boolean hasilB = cekAktif.Proses(reqB);
        System.out.println("Hasil: " + (hasilB ? "SUKSES" : "GAGAL"));

        // 5) Test case C: anggota tidak aktif
        System.out.println("\n=== TEST C (ANGGOTA TIDAK AKTIF) ===");
        Anggota a3 = new Anggota("Sari", false, 5);
        PermintaanPinjam reqC = new PermintaanPinjam(a3, bukuAI, 1);
        boolean hasilC = cekAktif.Proses(reqC);
        System.out.println("Hasil: " + (hasilC ? "SUKSES" : "GAGAL"));

        // 6) Test case D: stok tidak cukup
        System.out.println("\n=== TEST D (STOK TIDAK CUKUP) ===");
        Anggota a4 = new Anggota("Rina", true, 5);
        PermintaanPinjam reqD = new PermintaanPinjam(a4, bukuAI, 5);
        boolean hasilD = cekAktif.Proses(reqD);
        System.out.println("Hasil: " + (hasilD ? "SUKSES" : "GAGAL"));
    }
}
