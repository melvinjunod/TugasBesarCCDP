public class Majalah extends Bacaan {
    public Majalah(Genre Genre) {
        super(Genre);
    }

    @Override
    public String DeskripsiSingkat() {
        return "Majalah untuk " + Genre.NamaGenre();
    }
}
