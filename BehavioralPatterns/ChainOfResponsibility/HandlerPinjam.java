public abstract class HandlerPinjam {
    protected HandlerPinjam Next;

    public HandlerPinjam SetNext(HandlerPinjam next) {
        this.Next = next;
        return next;
    }

    public final boolean Proses(PermintaanPinjam req) {
        boolean ok = Tangani(req);
        if (!ok) return false;
        if (Next == null) return true;
        return Next.Proses(req);
    }

    protected abstract boolean Tangani(PermintaanPinjam req);
}
