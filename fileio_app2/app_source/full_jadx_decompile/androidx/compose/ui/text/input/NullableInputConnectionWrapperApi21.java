package androidx.compose.ui.text.input;
/* compiled from: NullableInputConnectionWrapper.android.kt */
@kotlin.Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0012\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0006\u0010\u0010\u001a\u00020\u0006J\u0010\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0003H\u0014J\u0012\u0010\u0012\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0013H\u0016J\"\u0010\u0014\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\u0012\u0010\u0019\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u001aH\u0016J\u001a\u0010\u001b\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0016\u001a\u00020\u000fH\u0016J\u0018\u0010\u001d\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u000fH\u0016J\u0018\u0010\u001e\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u000fH\u0016J\u0006\u0010\u001f\u001a\u00020\u0006J\b\u0010 \u001a\u00020\fH\u0016J\b\u0010!\u001a\u00020\fH\u0016J\u0010\u0010\"\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u001a\u0010#\u001a\u00020$2\b\u0010\u000e\u001a\u0004\u0018\u00010%2\u0006\u0010\u0016\u001a\u00020\u000fH\u0016J\n\u0010&\u001a\u0004\u0018\u00010'H\u0016J\u0010\u0010(\u001a\u00020\u001c2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u001a\u0010)\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u000fH\u0016J\u001a\u0010*\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u000fH\u0016J\u0010\u0010+\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010,\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u001c\u0010-\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010.2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0018H\u0016J\u0010\u0010/\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0016J\u0010\u00100\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0012\u00101\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u000102H\u0016J\u0018\u00103\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u000fH\u0016J\u001a\u00104\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0016\u001a\u00020\u000fH\u0016J\u0018\u00105\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u000fH\u0016R\"\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0003@BX\u0084\u000e¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Landroidx/compose/ui/text/input/NullableInputConnectionWrapperApi21;", "Landroidx/compose/ui/text/input/NullableInputConnectionWrapper;", "delegate", "Landroid/view/inputmethod/InputConnection;", "onConnectionClosed", "Lkotlin/Function1;", "", "(Landroid/view/inputmethod/InputConnection;Lkotlin/jvm/functions/Function1;)V", "<set-?>", "getDelegate", "()Landroid/view/inputmethod/InputConnection;", "beginBatchEdit", "", "clearMetaKeyStates", "p0", "", "closeConnection", "closeDelegate", "commitCompletion", "Landroid/view/inputmethod/CompletionInfo;", "commitContent", "Landroid/view/inputmethod/InputContentInfo;", "p1", "p2", "Landroid/os/Bundle;", "commitCorrection", "Landroid/view/inputmethod/CorrectionInfo;", "commitText", "", "deleteSurroundingText", "deleteSurroundingTextInCodePoints", "disposeDelegate", "endBatchEdit", "finishComposingText", "getCursorCapsMode", "getExtractedText", "Landroid/view/inputmethod/ExtractedText;", "Landroid/view/inputmethod/ExtractedTextRequest;", "getHandler", "Landroid/os/Handler;", "getSelectedText", "getTextAfterCursor", "getTextBeforeCursor", "performContextMenuAction", "performEditorAction", "performPrivateCommand", "", "reportFullscreenMode", "requestCursorUpdates", "sendKeyEvent", "Landroid/view/KeyEvent;", "setComposingRegion", "setComposingText", "setSelection", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
class NullableInputConnectionWrapperApi21 implements androidx.compose.ui.text.input.NullableInputConnectionWrapper {
    private android.view.inputmethod.InputConnection delegate;
    private final kotlin.jvm.functions.Function1<androidx.compose.ui.text.input.NullableInputConnectionWrapper, kotlin.Unit> onConnectionClosed;

    public NullableInputConnectionWrapperApi21(android.view.inputmethod.InputConnection r1, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.NullableInputConnectionWrapper, kotlin.Unit> r2) {
            r0 = this;
            r0.<init>()
            r0.onConnectionClosed = r2
            r0.delegate = r1
            return
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean beginBatchEdit() {
            r1 = this;
            android.view.inputmethod.InputConnection r0 = r1.delegate
            if (r0 == 0) goto L9
            boolean r0 = r0.beginBatchEdit()
            goto La
        L9:
            r0 = 0
        La:
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean clearMetaKeyStates(int r2) {
            r1 = this;
            android.view.inputmethod.InputConnection r0 = r1.delegate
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
            android.view.inputmethod.InputConnection r0 = r1.delegate
            if (r0 == 0) goto Lc
            r1.disposeDelegate()
            kotlin.jvm.functions.Function1<androidx.compose.ui.text.input.NullableInputConnectionWrapper, kotlin.Unit> r0 = r1.onConnectionClosed
            r0.invoke(r1)
        Lc:
            return
    }

    protected void closeDelegate(android.view.inputmethod.InputConnection r1) {
            r0 = this;
            return
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitCompletion(android.view.inputmethod.CompletionInfo r2) {
            r1 = this;
            android.view.inputmethod.InputConnection r0 = r1.delegate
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
    public boolean commitCorrection(android.view.inputmethod.CorrectionInfo r2) {
            r1 = this;
            android.view.inputmethod.InputConnection r0 = r1.delegate
            if (r0 == 0) goto L9
            boolean r2 = r0.commitCorrection(r2)
            goto La
        L9:
            r2 = 0
        La:
            return r2
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitText(java.lang.CharSequence r2, int r3) {
            r1 = this;
            android.view.inputmethod.InputConnection r0 = r1.delegate
            if (r0 == 0) goto L9
            boolean r2 = r0.commitText(r2, r3)
            goto La
        L9:
            r2 = 0
        La:
            return r2
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean deleteSurroundingText(int r2, int r3) {
            r1 = this;
            android.view.inputmethod.InputConnection r0 = r1.delegate
            if (r0 == 0) goto L9
            boolean r2 = r0.deleteSurroundingText(r2, r3)
            goto La
        L9:
            r2 = 0
        La:
            return r2
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean deleteSurroundingTextInCodePoints(int r1, int r2) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // androidx.compose.ui.text.input.NullableInputConnectionWrapper
    public final void disposeDelegate() {
            r1 = this;
            android.view.inputmethod.InputConnection r0 = r1.delegate
            if (r0 == 0) goto La
            r1.closeDelegate(r0)
            r0 = 0
            r1.delegate = r0
        La:
            return
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean endBatchEdit() {
            r1 = this;
            android.view.inputmethod.InputConnection r0 = r1.delegate
            if (r0 == 0) goto L9
            boolean r0 = r0.endBatchEdit()
            goto La
        L9:
            r0 = 0
        La:
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean finishComposingText() {
            r1 = this;
            android.view.inputmethod.InputConnection r0 = r1.delegate
            if (r0 == 0) goto L9
            boolean r0 = r0.finishComposingText()
            goto La
        L9:
            r0 = 0
        La:
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public int getCursorCapsMode(int r2) {
            r1 = this;
            android.view.inputmethod.InputConnection r0 = r1.delegate
            if (r0 == 0) goto L9
            int r2 = r0.getCursorCapsMode(r2)
            goto La
        L9:
            r2 = 0
        La:
            return r2
    }

    protected final android.view.inputmethod.InputConnection getDelegate() {
            r1 = this;
            android.view.inputmethod.InputConnection r0 = r1.delegate
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public android.view.inputmethod.ExtractedText getExtractedText(android.view.inputmethod.ExtractedTextRequest r2, int r3) {
            r1 = this;
            android.view.inputmethod.InputConnection r0 = r1.delegate
            if (r0 == 0) goto La
            android.view.inputmethod.ExtractedText r2 = r0.getExtractedText(r2, r3)
            if (r2 != 0) goto Lf
        La:
            android.view.inputmethod.ExtractedText r2 = new android.view.inputmethod.ExtractedText
            r2.<init>()
        Lf:
            return r2
    }

    @Override // android.view.inputmethod.InputConnection
    public android.os.Handler getHandler() {
            r1 = this;
            r0 = 0
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public java.lang.CharSequence getSelectedText(int r2) {
            r1 = this;
            android.view.inputmethod.InputConnection r0 = r1.delegate
            if (r0 == 0) goto La
            java.lang.CharSequence r2 = r0.getSelectedText(r2)
            if (r2 != 0) goto Le
        La:
            java.lang.String r2 = ""
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
        Le:
            return r2
    }

    @Override // android.view.inputmethod.InputConnection
    public java.lang.CharSequence getTextAfterCursor(int r2, int r3) {
            r1 = this;
            android.view.inputmethod.InputConnection r0 = r1.delegate
            if (r0 == 0) goto L9
            java.lang.CharSequence r2 = r0.getTextAfterCursor(r2, r3)
            goto La
        L9:
            r2 = 0
        La:
            return r2
    }

    @Override // android.view.inputmethod.InputConnection
    public java.lang.CharSequence getTextBeforeCursor(int r2, int r3) {
            r1 = this;
            android.view.inputmethod.InputConnection r0 = r1.delegate
            if (r0 == 0) goto L9
            java.lang.CharSequence r2 = r0.getTextBeforeCursor(r2, r3)
            goto La
        L9:
            r2 = 0
        La:
            return r2
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean performContextMenuAction(int r2) {
            r1 = this;
            android.view.inputmethod.InputConnection r0 = r1.delegate
            if (r0 == 0) goto L9
            boolean r2 = r0.performContextMenuAction(r2)
            goto La
        L9:
            r2 = 0
        La:
            return r2
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean performEditorAction(int r2) {
            r1 = this;
            android.view.inputmethod.InputConnection r0 = r1.delegate
            if (r0 == 0) goto L9
            boolean r2 = r0.performEditorAction(r2)
            goto La
        L9:
            r2 = 0
        La:
            return r2
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean performPrivateCommand(java.lang.String r2, android.os.Bundle r3) {
            r1 = this;
            android.view.inputmethod.InputConnection r0 = r1.delegate
            if (r0 == 0) goto L9
            boolean r2 = r0.performPrivateCommand(r2, r3)
            goto La
        L9:
            r2 = 0
        La:
            return r2
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean reportFullscreenMode(boolean r2) {
            r1 = this;
            android.view.inputmethod.InputConnection r0 = r1.delegate
            if (r0 == 0) goto L9
            boolean r2 = r0.reportFullscreenMode(r2)
            goto La
        L9:
            r2 = 0
        La:
            return r2
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean requestCursorUpdates(int r2) {
            r1 = this;
            android.view.inputmethod.InputConnection r0 = r1.delegate
            if (r0 == 0) goto L9
            boolean r2 = r0.requestCursorUpdates(r2)
            goto La
        L9:
            r2 = 0
        La:
            return r2
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean sendKeyEvent(android.view.KeyEvent r2) {
            r1 = this;
            android.view.inputmethod.InputConnection r0 = r1.delegate
            if (r0 == 0) goto L9
            boolean r2 = r0.sendKeyEvent(r2)
            goto La
        L9:
            r2 = 0
        La:
            return r2
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setComposingRegion(int r2, int r3) {
            r1 = this;
            android.view.inputmethod.InputConnection r0 = r1.delegate
            if (r0 == 0) goto L9
            boolean r2 = r0.setComposingRegion(r2, r3)
            goto La
        L9:
            r2 = 0
        La:
            return r2
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setComposingText(java.lang.CharSequence r2, int r3) {
            r1 = this;
            android.view.inputmethod.InputConnection r0 = r1.delegate
            if (r0 == 0) goto L9
            boolean r2 = r0.setComposingText(r2, r3)
            goto La
        L9:
            r2 = 0
        La:
            return r2
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setSelection(int r2, int r3) {
            r1 = this;
            android.view.inputmethod.InputConnection r0 = r1.delegate
            if (r0 == 0) goto L9
            boolean r2 = r0.setSelection(r2, r3)
            goto La
        L9:
            r2 = 0
        La:
            return r2
    }
}
