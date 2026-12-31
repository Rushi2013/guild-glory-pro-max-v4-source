package androidx.compose.foundation.text.input;
/* compiled from: UndoState.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u000fJ\u0006\u0010\u0011\u001a\u00020\u000fR\u0017\u0010\u0005\u001a\u00020\u00068F¢\u0006\f\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\u00020\u00068F¢\u0006\f\u0012\u0004\b\f\u0010\b\u001a\u0004\b\r\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Landroidx/compose/foundation/text/input/UndoState;", "", "state", "Landroidx/compose/foundation/text/input/TextFieldState;", "(Landroidx/compose/foundation/text/input/TextFieldState;)V", "canRedo", "", "getCanRedo$annotations", "()V", "getCanRedo", "()Z", "canUndo", "getCanUndo$annotations", "getCanUndo", "clearHistory", "", "redo", "undo", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class UndoState {
    public static final int $stable = 0;
    private final androidx.compose.foundation.text.input.TextFieldState state;

    static {
            return
    }

    public UndoState(androidx.compose.foundation.text.input.TextFieldState r1) {
            r0 = this;
            r0.<init>()
            r0.state = r1
            return
    }

    public static /* synthetic */ void getCanRedo$annotations() {
            return
    }

    public static /* synthetic */ void getCanUndo$annotations() {
            return
    }

    public final void clearHistory() {
            r1 = this;
            androidx.compose.foundation.text.input.TextFieldState r0 = r1.state
            androidx.compose.foundation.text.input.TextUndoManager r0 = r0.getTextUndoManager$foundation_release()
            r0.clearHistory()
            return
    }

    public final boolean getCanRedo() {
            r1 = this;
            androidx.compose.foundation.text.input.TextFieldState r0 = r1.state
            androidx.compose.foundation.text.input.TextUndoManager r0 = r0.getTextUndoManager$foundation_release()
            boolean r0 = r0.getCanRedo()
            return r0
    }

    public final boolean getCanUndo() {
            r1 = this;
            androidx.compose.foundation.text.input.TextFieldState r0 = r1.state
            androidx.compose.foundation.text.input.TextUndoManager r0 = r0.getTextUndoManager$foundation_release()
            boolean r0 = r0.getCanUndo()
            return r0
    }

    public final void redo() {
            r2 = this;
            androidx.compose.foundation.text.input.TextFieldState r0 = r2.state
            androidx.compose.foundation.text.input.TextUndoManager r0 = r0.getTextUndoManager$foundation_release()
            androidx.compose.foundation.text.input.TextFieldState r1 = r2.state
            r0.redo(r1)
            return
    }

    public final void undo() {
            r2 = this;
            androidx.compose.foundation.text.input.TextFieldState r0 = r2.state
            androidx.compose.foundation.text.input.TextUndoManager r0 = r0.getTextUndoManager$foundation_release()
            androidx.compose.foundation.text.input.TextFieldState r1 = r2.state
            r0.undo(r1)
            return
    }
}
