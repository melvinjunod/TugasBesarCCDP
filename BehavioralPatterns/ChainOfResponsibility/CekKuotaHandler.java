public class CekKuotaHandler extends HandlerPinjam {

    @Override
    protected boolean Tangani(PermintaanPinjam req) {
        int jumlah = req.Jumlah();
        if (jumlah <= 0) {
            System.out.println("[GAGAL] Jumlah pinjam tidak valid: " + jumlah);
            return false;
        }
        int kuota = req.Anggota().SisaKuotaPinjam();
        if (kuota < jumlah) {
            System.out.println("[GAGAL] Kuota tidak cukup. Sisa kuota: " + kuota + ", diminta: " + jumlah);
            return false;
        }
        System.out.println("[OK] Kuota cukup. Sisa kuota: " + kuota + ", diminta: " + jumlah);
        return true;
    }
}
