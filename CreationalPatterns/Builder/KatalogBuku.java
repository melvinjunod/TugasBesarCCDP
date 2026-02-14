public class KatalogBuku {
    private final String sJudul;
    private final int iJumlahHalaman;
    private final String sPenulis;
    private final String sGenre;

    public KatalogBuku(BuilderKatalogBuku pBuilder) {
        this.sJudul = pBuilder.sJudul;
        this.iJumlahHalaman = pBuilder.iJumlahHalaman;
        this.sPenulis = pBuilder.sPenulis;
        this.sGenre = pBuilder.sGenre;
    }

    public static class BuilderKatalogBuku {
        private String sJudul = "Buku Tidak Diketahui";
        private int iJumlahHalaman = 0;
        private String sPenulis = "Tidak diketahui";
        private String sGenre = "Tidak diketahui";

        public BuilderKatalogBuku(String pJudul) {
            this.sJudul = pJudul;
        }

        public BuilderKatalogBuku SetJumlahHalaman(int pJumlahHalaman)
        {
            this.iJumlahHalaman = pJumlahHalaman;
            return this;
        }
        public BuilderKatalogBuku SetPenulis(String pPenulis)
        {
            this.sPenulis = pPenulis;
            return this;
        }
        public BuilderKatalogBuku SetGenre(String pGenre)
        {
            this.sGenre = pGenre;
            return this;
        }

        public KatalogBuku build()
        {
            return new KatalogBuku(this);
        }
    }

    public void Judul() {
        System.out.println("Judul Buku: " + sJudul);
    }

    public void JumlahHalaman() {
        System.out.println("Jumlah Halaman Buku: " + iJumlahHalaman);
    }

    public void Penulis() {
        System.out.println("Nama Penulis Buku: " + sPenulis);
    }

    public void Genre() {
        System.out.println("Genre Buku: " + sGenre);
    }
}
