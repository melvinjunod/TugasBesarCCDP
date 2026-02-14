public class CekStokBacaanHandler extends HandlerPinjam {

    @Override
    protected boolean Tangani(PermintaanPinjam req) {
        if (req.Bacaan() == null) {
            System.out.println("[GAGAL] Data bacaan tidak ada.");
            return false;
        }
        int stok = req.Bacaan().Stok();
        int jumlah = req.Jumlah();
        if (stok < jumlah) {
            System.out.println("[GAGAL] Stok bacaan tidak cukup. '" + req.Bacaan().Judul() +
                    "' stok: " + stok + ", diminta: " + jumlah);
            return false;
        }
        System.out.println("[OK] Stok cukup untuk '" + req.Bacaan().Judul() + "'. Stok: " + stok + ", diminta: " + jumlah);
        return true;
    }
}
