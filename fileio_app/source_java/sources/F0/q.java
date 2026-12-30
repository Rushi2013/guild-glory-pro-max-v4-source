package F0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public class q implements android.view.inputmethod.InputConnection {

    /* renamed from: a  reason: collision with root package name */
    public final r0.C0854x0 f1273a;

    /* renamed from: b  reason: collision with root package name */
    public y.inputmethod.InputConnectionC0973A f1274b;

    public q(y.inputmethod.InputConnectionC0973A r1, r0.C0854x0 r2) {
            r0 = this;
            r0.<init>()
            r0.f1273a = r2
            r0.f1274b = r1
            return
    }

    public final void a(y.inputmethod.InputConnectionC0973A r1) {
            r0 = this;
            r1.closeConnection()
            return
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
            r1 = this;
            y.A r0 = r1.f1274b
            if (r0 == 0) goto L9
            boolean r0 = r0.beginBatchEdit()
            goto La
        L9:
            r0 = 0
        La:
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int r2) {
            r1 = this;
            y.A r0 = r1.f1274b
            if (r0 == 0) goto L9
            boolean r2 = r0.clearMetaKeyStates(r2)
            goto La
        L9:
            r2 = 0
        La:
            return r2
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
            r1 = this;
            y.A r0 = r1.f1274b
            if (r0 == 0) goto L11
            if (r0 == 0) goto Lc
            r1.a(r0)
            r0 = 0
            r1.f1274b = r0
        Lc:
            r0.x0 r0 = r1.f1273a
            r0.invoke(r1)
        L11:
            return
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCompletion(android.view.inputmethod.CompletionInfo r2) {
            r1 = this;
            y.A r0 = r1.f1274b
            if (r0 == 0) goto L9
            boolean r2 = r0.commitCompletion(r2)
            goto La
        L9:
            r2 = 0
        La:
            return r2
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitContent(android.view.inputmethod.InputContentInfo r1, int r2, android.os.Bundle r3) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(android.view.inputmethod.CorrectionInfo r2) {
            r1 = this;
            y.A r0 = r1.f1274b
            if (r0 == 0) goto L9
            boolean r2 = r0.commitCorrection(r2)
            goto La
        L9:
            r2 = 0
        La:
            return r2
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(java.lang.CharSequence r2, int r3) {
            r1 = this;
            y.A r0 = r1.f1274b
            if (r0 == 0) goto L9
            boolean r2 = r0.commitText(r2, r3)
            goto La
        L9:
            r2 = 0
        La:
            return r2
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int r2, int r3) {
            r1 = this;
            y.A r0 = r1.f1274b
            if (r0 == 0) goto L9
            boolean r2 = r0.deleteSurroundingText(r2, r3)
            goto La
        L9:
            r2 = 0
        La:
            return r2
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int r2, int r3) {
            r1 = this;
            y.A r0 = r1.f1274b
            if (r0 == 0) goto L9
            boolean r2 = r0.deleteSurroundingTextInCodePoints(r2, r3)
            goto La
        L9:
            r2 = 0
        La:
            return r2
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
            r1 = this;
            y.A r0 = r1.f1274b
            if (r0 == 0) goto L9
            boolean r0 = r0.b()
            goto La
        L9:
            r0 = 0
        La:
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
            r1 = this;
            y.A r0 = r1.f1274b
            if (r0 == 0) goto L9
            boolean r0 = r0.finishComposingText()
            goto La
        L9:
            r0 = 0
        La:
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int r2) {
            r1 = this;
            y.A r0 = r1.f1274b
            if (r0 == 0) goto L9
            int r2 = r0.getCursorCapsMode(r2)
            goto La
        L9:
            r2 = 0
        La:
            return r2
    }

    @Override // android.view.inputmethod.InputConnection
    public final android.view.inputmethod.ExtractedText getExtractedText(android.view.inputmethod.ExtractedTextRequest r2, int r3) {
            r1 = this;
            y.A r0 = r1.f1274b
            if (r0 == 0) goto L9
            android.view.inputmethod.ExtractedText r2 = r0.getExtractedText(r2, r3)
            goto La
        L9:
            r2 = 0
        La:
            return r2
    }

    @Override // android.view.inputmethod.InputConnection
    public final android.os.Handler getHandler() {
            r1 = this;
            r0 = 0
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final java.lang.CharSequence getSelectedText(int r2) {
            r1 = this;
            y.A r0 = r1.f1274b
            if (r0 == 0) goto L9
            java.lang.CharSequence r2 = r0.getSelectedText(r2)
            goto La
        L9:
            r2 = 0
        La:
            return r2
    }

    @Override // android.view.inputmethod.InputConnection
    public final java.lang.CharSequence getTextAfterCursor(int r2, int r3) {
            r1 = this;
            y.A r0 = r1.f1274b
            if (r0 == 0) goto L9
            java.lang.CharSequence r2 = r0.getTextAfterCursor(r2, r3)
            goto La
        L9:
            r2 = 0
        La:
            return r2
    }

    @Override // android.view.inputmethod.InputConnection
    public final java.lang.CharSequence getTextBeforeCursor(int r2, int r3) {
            r1 = this;
            y.A r0 = r1.f1274b
            if (r0 == 0) goto L9
            java.lang.CharSequence r2 = r0.getTextBeforeCursor(r2, r3)
            goto La
        L9:
            r2 = 0
        La:
            return r2
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int r2) {
            r1 = this;
            y.A r0 = r1.f1274b
            if (r0 == 0) goto L9
            boolean r2 = r0.performContextMenuAction(r2)
            goto La
        L9:
            r2 = 0
        La:
            return r2
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performEditorAction(int r2) {
            r1 = this;
            y.A r0 = r1.f1274b
            if (r0 == 0) goto L9
            boolean r2 = r0.performEditorAction(r2)
            goto La
        L9:
            r2 = 0
        La:
            return r2
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(java.lang.String r2, android.os.Bundle r3) {
            r1 = this;
            y.A r0 = r1.f1274b
            if (r0 == 0) goto L9
            boolean r2 = r0.performPrivateCommand(r2, r3)
            goto La
        L9:
            r2 = 0
        La:
            return r2
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean reportFullscreenMode(boolean r1) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean requestCursorUpdates(int r2) {
            r1 = this;
            y.A r0 = r1.f1274b
            if (r0 == 0) goto L9
            boolean r2 = r0.requestCursorUpdates(r2)
            goto La
        L9:
            r2 = 0
        La:
            return r2
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(android.view.KeyEvent r2) {
            r1 = this;
            y.A r0 = r1.f1274b
            if (r0 == 0) goto L9
            boolean r2 = r0.sendKeyEvent(r2)
            goto La
        L9:
            r2 = 0
        La:
            return r2
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(int r2, int r3) {
            r1 = this;
            y.A r0 = r1.f1274b
            if (r0 == 0) goto L9
            boolean r2 = r0.setComposingRegion(r2, r3)
            goto La
        L9:
            r2 = 0
        La:
            return r2
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(java.lang.CharSequence r2, int r3) {
            r1 = this;
            y.A r0 = r1.f1274b
            if (r0 == 0) goto L9
            boolean r2 = r0.setComposingText(r2, r3)
            goto La
        L9:
            r2 = 0
        La:
            return r2
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(int r2, int r3) {
            r1 = this;
            y.A r0 = r1.f1274b
            if (r0 == 0) goto L9
            boolean r2 = r0.setSelection(r2, r3)
            goto La
        L9:
            r2 = 0
        La:
            return r2
    }
}
