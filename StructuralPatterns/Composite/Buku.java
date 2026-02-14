public class Buku implements Bacaan {
    private String sJudul;

    public Buku(String pJudul) {
        sJudul = pJudul;
    }

    public String Judul() {
        return sJudul;
    }

    public void UbahJudul(String pJudul) {
        this.sJudul = pJudul;
    }

    public void Tampil() {
        System.out.println(sJudul);
    }
}
