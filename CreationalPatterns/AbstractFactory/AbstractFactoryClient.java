import java.util.Scanner;

public class AbstractFactoryClient {

    public static void main(String[] args) {

        Scanner userInput = new Scanner(System.in);
        System.out.println("Input jenis genre ('AnakAnak' atau 'Remaja'): ");

        String genre = userInput.nextLine();

        AbstractFactoryBacaan AbstractFactoryBacaan;

        switch(genre.toLowerCase()) {
            case "anakanak":
                AbstractFactoryBacaan = new FactoryBacaanAnakAnak();
                break;
            case "remaja":
                AbstractFactoryBacaan = new FactoryBacaanRemaja();
                break;
            default:
                System.out.println("Genre itu belum ada, coba lagi");
                System.out.println("Terutama dengan 'AnakAnak' atau 'Remaja'");
                return;
        }

        Buku BukuPilihan;
        Majalah MajalahPilihan;

        BukuPilihan = AbstractFactoryBacaan.BuatBuku();
        MajalahPilihan = AbstractFactoryBacaan.BuatMajalah();

        Buku BukuAsyik = BukuPilihan;
        Majalah MajalahAsyik = MajalahPilihan;

        BukuAsyik.Deskripsi();
        MajalahAsyik.Deskripsi();
    }
}
