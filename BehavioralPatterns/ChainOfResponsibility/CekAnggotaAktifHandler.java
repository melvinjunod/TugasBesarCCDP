public class CekAnggotaAktifHandler extends HandlerPinjam {

    @Override
    protected boolean Tangani(PermintaanPinjam req) {
        if (req == null || req.Anggota() == null) {
            System.out.println("[GAGAL] Data anggota tidak ada.");
            return false;
        }
        if (!req.Anggota().Aktif()) {
            System.out.println("[GAGAL] Anggota '" + req.Anggota().Nama() + "' tidak aktif.");
            return false;
        }
        System.out.println("[OK] Anggota aktif: " + req.Anggota().Nama());
        return true;
    }
}
