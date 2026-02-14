public class ApprovePinjamHandler extends HandlerPinjam {

    @Override
    protected boolean Tangani(PermintaanPinjam req) {
        req.Bacaan().KurangiStok(req.Jumlah());
        req.Anggota().KurangiKuota(req.Jumlah());

        System.out.println("[BERHASIL] Peminjaman disetujui!");
        System.out.println("          Anggota : " + req.Anggota().Nama());
        System.out.println("          Bacaan  : " + req.Bacaan().Judul());
        System.out.println("          Jumlah  : " + req.Jumlah());
        System.out.println("          Sisa kuota anggota: " + req.Anggota().SisaKuotaPinjam());
        System.out.println("          Sisa stok bacaan  : " + req.Bacaan().Stok());
        return true;
    }
}
