public class CompositeClient {
    public void main(String[] args) {
        Buku BukuKeren = new Buku("Buku Keren");
        Buku BukuSangatKeren = new Buku("Buku Sangat Keren");

        Buku BukuLucu = new Buku("Buku Lucu");
        Buku BukuSangatLucu = new Buku("Buku Sangat Lucu");

        KoleksiBuku KoleksiKomplit = new KoleksiBuku("Koleksi Komplit");

        KoleksiKomplit.TambahBukuKeKoleksi(BukuKeren);
        KoleksiKomplit.TambahBukuKeKoleksi(BukuSangatKeren);

        KoleksiBuku KoleksiLucu = new KoleksiBuku("Koleksi Lucu");

        KoleksiLucu.TambahBukuKeKoleksi(BukuLucu);
        KoleksiLucu.TambahBukuKeKoleksi(BukuSangatLucu);

        KoleksiKomplit.TambahBukuKeKoleksi(KoleksiLucu);

        KoleksiKomplit.Tampil();
    }
}
