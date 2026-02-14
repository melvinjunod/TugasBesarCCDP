import java.util.ArrayDeque;
import java.util.Deque;

public class RiwayatPerubahanBuku {
    // Caretaker: menyimpan histori snapshot, tapi tidak boleh mengubah isi memento
    private final Deque<BukuMementoState> undoStack = new ArrayDeque<>();
    private final Deque<BukuMementoState> redoStack = new ArrayDeque<>();

    public void SimpanCheckpoint(BukuMementoState memento) {
        if (memento == null) return;
        undoStack.push(memento);
        // setiap ada perubahan baru, redo di-reset (standar behavior undo/redo)
        redoStack.clear();
    }

    public BukuMementoState Undo(BukuEditable originator) {
        if (originator == null) return null;
        if (undoStack.isEmpty()) return null;

        // state sekarang masuk redo
        redoStack.push(originator.Simpan());

        // ambil state sebelumnya untuk dipulihkan
        return undoStack.pop();
    }

    public BukuMementoState Redo(BukuEditable originator) {
        if (originator == null) return null;
        if (redoStack.isEmpty()) return null;

        // state sekarang masuk undo
        undoStack.push(originator.Simpan());

        // restore dari redo
        return redoStack.pop();
    }

    public int JumlahUndo() {
        return undoStack.size();
    }

    public int JumlahRedo() {
        return redoStack.size();
    }
}