package androidx.compose.foundation.text.input.internal.undo;
/* compiled from: TextUndoOperation.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0000\u001a\u0014\u0010\u0005\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0000¨\u0006\u0006"}, d2 = {"redo", "", "Landroidx/compose/foundation/text/input/TextFieldState;", "op", "Landroidx/compose/foundation/text/input/internal/undo/TextUndoOperation;", "undo", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextUndoOperationKt {
    public static final void redo(androidx.compose.foundation.text.input.TextFieldState r10, androidx.compose.foundation.text.input.internal.undo.TextUndoOperation r11) {
            androidx.compose.foundation.text.input.internal.EditingBuffer r0 = r10.getMainBuffer$foundation_release()
            androidx.compose.foundation.text.input.internal.ChangeTracker r0 = r0.getChangeTracker()
            r0.clearChanges()
            androidx.compose.foundation.text.input.internal.EditingBuffer r0 = r10.getMainBuffer$foundation_release()
            int r1 = r11.getIndex()
            int r2 = r11.getIndex()
            java.lang.String r3 = r11.getPreText()
            int r3 = r3.length()
            int r2 = r2 + r3
            java.lang.String r3 = r11.getPostText()
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            r0.replace(r1, r2, r3)
            long r1 = r11.m1285getPostSelectiond9O1mEE()
            int r1 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r1)
            long r2 = r11.m1285getPostSelectiond9O1mEE()
            int r11 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r2)
            r0.setSelection(r1, r11)
            androidx.compose.foundation.text.input.TextFieldCharSequence r11 = new androidx.compose.foundation.text.input.TextFieldCharSequence
            androidx.compose.foundation.text.input.internal.EditingBuffer r0 = r10.getMainBuffer$foundation_release()
            java.lang.String r0 = r0.toString()
            r3 = r0
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            androidx.compose.foundation.text.input.internal.EditingBuffer r0 = r10.getMainBuffer$foundation_release()
            long r4 = r0.m1142getSelectiond9O1mEE()
            androidx.compose.foundation.text.input.internal.EditingBuffer r0 = r10.getMainBuffer$foundation_release()
            androidx.compose.ui.text.TextRange r6 = r0.m1141getCompositionMzsxiRA()
            r8 = 8
            r9 = 0
            r7 = 0
            r2 = r11
            r2.<init>(r3, r4, r6, r7, r8, r9)
            androidx.compose.foundation.text.input.TextFieldCharSequence r0 = r10.getValue$foundation_release()
            r1 = 1
            androidx.compose.foundation.text.input.TextFieldState.access$updateValueAndNotifyListeners(r10, r0, r11, r1)
            return
    }

    public static final void undo(androidx.compose.foundation.text.input.TextFieldState r10, androidx.compose.foundation.text.input.internal.undo.TextUndoOperation r11) {
            androidx.compose.foundation.text.input.internal.EditingBuffer r0 = r10.getMainBuffer$foundation_release()
            androidx.compose.foundation.text.input.internal.ChangeTracker r0 = r0.getChangeTracker()
            r0.clearChanges()
            androidx.compose.foundation.text.input.internal.EditingBuffer r0 = r10.getMainBuffer$foundation_release()
            int r1 = r11.getIndex()
            int r2 = r11.getIndex()
            java.lang.String r3 = r11.getPostText()
            int r3 = r3.length()
            int r2 = r2 + r3
            java.lang.String r3 = r11.getPreText()
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            r0.replace(r1, r2, r3)
            long r1 = r11.m1286getPreSelectiond9O1mEE()
            int r1 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r1)
            long r2 = r11.m1286getPreSelectiond9O1mEE()
            int r11 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r2)
            r0.setSelection(r1, r11)
            androidx.compose.foundation.text.input.TextFieldCharSequence r11 = new androidx.compose.foundation.text.input.TextFieldCharSequence
            androidx.compose.foundation.text.input.internal.EditingBuffer r0 = r10.getMainBuffer$foundation_release()
            java.lang.String r0 = r0.toString()
            r3 = r0
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            androidx.compose.foundation.text.input.internal.EditingBuffer r0 = r10.getMainBuffer$foundation_release()
            long r4 = r0.m1142getSelectiond9O1mEE()
            androidx.compose.foundation.text.input.internal.EditingBuffer r0 = r10.getMainBuffer$foundation_release()
            androidx.compose.ui.text.TextRange r6 = r0.m1141getCompositionMzsxiRA()
            r8 = 8
            r9 = 0
            r7 = 0
            r2 = r11
            r2.<init>(r3, r4, r6, r7, r8, r9)
            androidx.compose.foundation.text.input.TextFieldCharSequence r0 = r10.getValue$foundation_release()
            r1 = 1
            androidx.compose.foundation.text.input.TextFieldState.access$updateValueAndNotifyListeners(r10, r0, r11, r1)
            return
    }
}
