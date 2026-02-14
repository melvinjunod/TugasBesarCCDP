public class PrototypeClient {

    public void main(String[] args) {
        Buku BukuKeren = new Buku("Buku Keren");
        Buku BukuSangatKeren = new Buku("Buku Sangat Keren");
        Buku BukuPalingKeren = new Buku("Buku Paling Keren");
        Buku[] DaftarBukuKeren = {BukuKeren, BukuSangatKeren, BukuPalingKeren};
        KoleksiBuku KoleksiBukuKeren = new KoleksiBuku(DaftarBukuKeren, "Koleksi keren");


        KoleksiBuku KoleksiBukuLebihKeren = (KoleksiBuku) KoleksiBukuKeren.salinKoleksi();
        KoleksiBukuLebihKeren.UbahNamaKoleksi("Koleksi yang lebih keren");

        Buku BukuBaruPalingKerenDiDunia = new Buku("Buku Paling Keren di Dunia Edisi 2027 (Paling Keren)");

        KoleksiBukuLebihKeren.TambahBukuKeKoleksi(BukuBaruPalingKerenDiDunia);

        System.out.println("Daftar buku di " + KoleksiBukuKeren.NamaKoleksi() + ": ");
        KoleksiBukuKeren.DaftarKoleksi();

        System.out.println("Daftar buku di " + KoleksiBukuLebihKeren.NamaKoleksi() + ": ");
        KoleksiBukuLebihKeren.DaftarKoleksi();
    }
}
