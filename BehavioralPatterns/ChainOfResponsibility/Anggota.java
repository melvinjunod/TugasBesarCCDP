public class Anggota {
    private final String sNama;
    private final boolean bAktif;
    private int iSisaKuotaPinjam;

    public Anggota(String nama, boolean aktif, int sisaKuotaPinjam) {
        this.sNama = nama;
        this.bAktif = aktif;
        this.iSisaKuotaPinjam = sisaKuotaPinjam;
    }

    public String Nama() {
        return sNama;
    }

    public boolean Aktif() {
        return bAktif;
    }

    public int SisaKuotaPinjam() {
        return iSisaKuotaPinjam;
    }

    public void KurangiKuota(int jumlah) {
        if (jumlah <= 0) return;
        if (iSisaKuotaPinjam >= jumlah) {
            iSisaKuotaPinjam -= jumlah;
        }
    }
}
