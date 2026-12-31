package androidx.compose.foundation.text.input.internal;
/* compiled from: StatelessInputConnection.android.kt */
@kotlin.Metadata(d1 = {"\u0000¹\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b*\u0001\u0013\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J!\u0010\u0019\u001a\u00020\u00102\u0017\u0010\u001a\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\b\u0011H\u0002J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u001cH\u0002J\u0010\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\bH\u0016J\b\u0010 \u001a\u00020\u0010H\u0016J\u0012\u0010!\u001a\u00020\u001c2\b\u0010\u0015\u001a\u0004\u0018\u00010\"H\u0016J\"\u0010#\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\b2\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J\u0012\u0010)\u001a\u00020\u001c2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\u001a\u0010,\u001a\u00020\u001c2\b\u0010\u0015\u001a\u0004\u0018\u00010-2\u0006\u0010.\u001a\u00020\bH\u0016J\u0018\u0010/\u001a\u00020\u001c2\u0006\u00100\u001a\u00020\b2\u0006\u00101\u001a\u00020\bH\u0016J\u0018\u00102\u001a\u00020\u001c2\u0006\u00100\u001a\u00020\b2\u0006\u00101\u001a\u00020\bH\u0016J\b\u00103\u001a\u00020\u001cH\u0016J\b\u00104\u001a\u00020\u001cH\u0002J\b\u00105\u001a\u00020\u001cH\u0016J\u0010\u00106\u001a\u00020\b2\u0006\u00107\u001a\u00020\bH\u0016J\u001a\u00108\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010;2\u0006\u0010&\u001a\u00020\bH\u0016J\n\u0010<\u001a\u0004\u0018\u00010=H\u0016J\u0012\u0010>\u001a\u0004\u0018\u00010-2\u0006\u0010&\u001a\u00020\bH\u0016J\u0018\u0010?\u001a\u00020-2\u0006\u0010@\u001a\u00020\b2\u0006\u0010&\u001a\u00020\bH\u0016J\u0018\u0010A\u001a\u00020-2\u0006\u0010@\u001a\u00020\b2\u0006\u0010&\u001a\u00020\bH\u0016J\u0010\u0010B\u001a\u00020\u00102\u0006\u0010C\u001a\u00020DH\u0002J\u0010\u0010E\u001a\u00020\u001c2\u0006\u0010F\u001a\u00020\bH\u0016J\u0010\u0010G\u001a\u00020\u001c2\u0006\u0010H\u001a\u00020\bH\u0016J$\u0010I\u001a\u00020\u00102\u0006\u0010J\u001a\u00020K2\b\u0010L\u001a\u0004\u0018\u00010M2\b\u0010N\u001a\u0004\u0018\u00010OH\u0016J\u001c\u0010P\u001a\u00020\u001c2\b\u0010Q\u001a\u0004\u0018\u00010D2\b\u0010R\u001a\u0004\u0018\u00010(H\u0016J\u001a\u0010S\u001a\u00020\u001c2\u0006\u0010J\u001a\u00020T2\b\u0010U\u001a\u0004\u0018\u00010VH\u0016J\u0010\u0010W\u001a\u00020\u001c2\u0006\u0010X\u001a\u00020\u001cH\u0016J\u0010\u0010Y\u001a\u00020\u001c2\u0006\u0010Z\u001a\u00020\bH\u0016J\u0010\u0010[\u001a\u00020\u001c2\u0006\u0010\\\u001a\u00020]H\u0016J\u0010\u0010^\u001a\u00020\u00102\u0006\u0010_\u001a\u00020\bH\u0002J\u0018\u0010`\u001a\u00020\u001c2\u0006\u0010a\u001a\u00020\b2\u0006\u0010b\u001a\u00020\bH\u0016J\u001a\u0010c\u001a\u00020\u001c2\b\u0010\u0015\u001a\u0004\u0018\u00010-2\u0006\u0010.\u001a\u00020\bH\u0016J\u0018\u0010d\u001a\u00020\u001c2\u0006\u0010a\u001a\u00020\b2\u0006\u0010b\u001a\u00020\bH\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\u0001X\u0082\u0004¢\u0006\b\n\u0000\u0012\u0004\b\n\u0010\u000bR%\u0010\f\u001a\u0019\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\b\u00110\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006e"}, d2 = {"Landroidx/compose/foundation/text/input/internal/StatelessInputConnection;", "Landroid/view/inputmethod/InputConnection;", "session", "Landroidx/compose/foundation/text/input/internal/TextInputSession;", "editorInfo", "Landroid/view/inputmethod/EditorInfo;", "(Landroidx/compose/foundation/text/input/internal/TextInputSession;Landroid/view/inputmethod/EditorInfo;)V", "batchDepth", "", "commitContentDelegateInputConnection", "getCommitContentDelegateInputConnection$annotations", "()V", "editCommands", "Landroidx/compose/runtime/collection/MutableVector;", "Lkotlin/Function1;", "Landroidx/compose/foundation/text/input/internal/EditingBuffer;", "", "Lkotlin/ExtensionFunctionType;", "terminalInputConnection", "androidx/compose/foundation/text/input/internal/StatelessInputConnection$terminalInputConnection$1", "Landroidx/compose/foundation/text/input/internal/StatelessInputConnection$terminalInputConnection$1;", "text", "Landroidx/compose/foundation/text/input/TextFieldCharSequence;", "getText", "()Landroidx/compose/foundation/text/input/TextFieldCharSequence;", "addEditCommandWithBatch", "editCommand", "beginBatchEdit", "", "beginBatchEditInternal", "clearMetaKeyStates", "states", "closeConnection", "commitCompletion", "Landroid/view/inputmethod/CompletionInfo;", "commitContent", "inputContentInfo", "Landroid/view/inputmethod/InputContentInfo;", "flags", "opts", "Landroid/os/Bundle;", "commitCorrection", "correctionInfo", "Landroid/view/inputmethod/CorrectionInfo;", "commitText", "", "newCursorPosition", "deleteSurroundingText", "beforeLength", "afterLength", "deleteSurroundingTextInCodePoints", "endBatchEdit", "endBatchEditInternal", "finishComposingText", "getCursorCapsMode", "reqModes", "getExtractedText", "Landroid/view/inputmethod/ExtractedText;", "request", "Landroid/view/inputmethod/ExtractedTextRequest;", "getHandler", "Landroid/os/Handler;", "getSelectedText", "getTextAfterCursor", "maxChars", "getTextBeforeCursor", "logDebug", "message", "", "performContextMenuAction", "id", "performEditorAction", "editorAction", "performHandwritingGesture", "gesture", "Landroid/view/inputmethod/HandwritingGesture;", "executor", "Ljava/util/concurrent/Executor;", "consumer", "Ljava/util/function/IntConsumer;", "performPrivateCommand", "action", "data", "previewHandwritingGesture", "Landroid/view/inputmethod/PreviewableHandwritingGesture;", "cancellationSignal", "Landroid/os/CancellationSignal;", "reportFullscreenMode", "enabled", "requestCursorUpdates", "cursorUpdateMode", "sendKeyEvent", "event", "Landroid/view/KeyEvent;", "sendSynthesizedKeyEvent", "code", "setComposingRegion", "start", "end", "setComposingText", "setSelection", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class StatelessInputConnection implements android.view.inputmethod.InputConnection {
    public static final int $stable = 8;
    private int batchDepth;
    private final android.view.inputmethod.InputConnection commitContentDelegateInputConnection;
    private final androidx.compose.runtime.collection.MutableVector<kotlin.jvm.functions.Function1<androidx.compose.foundation.text.input.internal.EditingBuffer, kotlin.Unit>> editCommands;
    private final androidx.compose.foundation.text.input.internal.TextInputSession session;
    private final androidx.compose.foundation.text.input.internal.StatelessInputConnection$terminalInputConnection$1 terminalInputConnection;

    static {
            return
    }

    public StatelessInputConnection(androidx.compose.foundation.text.input.internal.TextInputSession r3, android.view.inputmethod.EditorInfo r4) {
            r2 = this;
            r2.<init>()
            r2.session = r3
            androidx.compose.runtime.collection.MutableVector r3 = new androidx.compose.runtime.collection.MutableVector
            r0 = 16
            kotlin.jvm.functions.Function1[] r0 = new kotlin.jvm.functions.Function1[r0]
            r1 = 0
            r3.<init>(r0, r1)
            r2.editCommands = r3
            androidx.compose.foundation.text.input.internal.StatelessInputConnection$terminalInputConnection$1 r3 = new androidx.compose.foundation.text.input.internal.StatelessInputConnection$terminalInputConnection$1
            r3.<init>(r2)
            r2.terminalInputConnection = r3
            android.view.inputmethod.InputConnection r3 = (android.view.inputmethod.InputConnection) r3
            androidx.compose.foundation.text.input.internal.StatelessInputConnection$commitContentDelegateInputConnection$1 r0 = new androidx.compose.foundation.text.input.internal.StatelessInputConnection$commitContentDelegateInputConnection$1
            r0.<init>(r2)
            androidx.core.view.inputmethod.InputConnectionCompat$OnCommitContentListener r0 = (androidx.core.view.inputmethod.InputConnectionCompat.OnCommitContentListener) r0
            android.view.inputmethod.InputConnection r3 = androidx.core.view.inputmethod.InputConnectionCompat.createWrapper(r3, r4, r0)
            r2.commitContentDelegateInputConnection = r3
            return
    }

    public static final /* synthetic */ androidx.compose.runtime.collection.MutableVector access$getEditCommands$p(androidx.compose.foundation.text.input.internal.StatelessInputConnection r0) {
            androidx.compose.runtime.collection.MutableVector<kotlin.jvm.functions.Function1<androidx.compose.foundation.text.input.internal.EditingBuffer, kotlin.Unit>> r0 = r0.editCommands
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.text.input.internal.TextInputSession access$getSession$p(androidx.compose.foundation.text.input.internal.StatelessInputConnection r0) {
            androidx.compose.foundation.text.input.internal.TextInputSession r0 = r0.session
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.text.input.TextFieldCharSequence access$getText(androidx.compose.foundation.text.input.internal.StatelessInputConnection r0) {
            androidx.compose.foundation.text.input.TextFieldCharSequence r0 = r0.getText()
            return r0
    }

    public static final /* synthetic */ void access$logDebug(androidx.compose.foundation.text.input.internal.StatelessInputConnection r0, java.lang.String r1) {
            r0.logDebug(r1)
            return
    }

    private final void addEditCommandWithBatch(kotlin.jvm.functions.Function1<? super androidx.compose.foundation.text.input.internal.EditingBuffer, kotlin.Unit> r2) {
            r1 = this;
            r1.beginBatchEditInternal()
            androidx.compose.runtime.collection.MutableVector<kotlin.jvm.functions.Function1<androidx.compose.foundation.text.input.internal.EditingBuffer, kotlin.Unit>> r0 = r1.editCommands     // Catch: java.lang.Throwable -> Lc
            r0.add(r2)     // Catch: java.lang.Throwable -> Lc
            r1.endBatchEditInternal()
            return
        Lc:
            r2 = move-exception
            r1.endBatchEditInternal()
            throw r2
    }

    private final boolean beginBatchEditInternal() {
            r2 = this;
            int r0 = r2.batchDepth
            r1 = 1
            int r0 = r0 + r1
            r2.batchDepth = r0
            return r1
    }

    private final boolean endBatchEditInternal() {
            r2 = this;
            int r0 = r2.batchDepth
            int r0 = r0 + (-1)
            r2.batchDepth = r0
            if (r0 != 0) goto L21
            androidx.compose.runtime.collection.MutableVector<kotlin.jvm.functions.Function1<androidx.compose.foundation.text.input.internal.EditingBuffer, kotlin.Unit>> r0 = r2.editCommands
            boolean r0 = r0.isNotEmpty()
            if (r0 == 0) goto L21
            androidx.compose.foundation.text.input.internal.TextInputSession r0 = r2.session
            androidx.compose.foundation.text.input.internal.StatelessInputConnection$endBatchEditInternal$1 r1 = new androidx.compose.foundation.text.input.internal.StatelessInputConnection$endBatchEditInternal$1
            r1.<init>(r2)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r0.requestEdit(r1)
            androidx.compose.runtime.collection.MutableVector<kotlin.jvm.functions.Function1<androidx.compose.foundation.text.input.internal.EditingBuffer, kotlin.Unit>> r0 = r2.editCommands
            r0.clear()
        L21:
            int r0 = r2.batchDepth
            if (r0 <= 0) goto L27
            r0 = 1
            goto L28
        L27:
            r0 = 0
        L28:
            return r0
    }

    private static /* synthetic */ void getCommitContentDelegateInputConnection$annotations() {
            return
    }

    private final androidx.compose.foundation.text.input.TextFieldCharSequence getText() {
            r1 = this;
            androidx.compose.foundation.text.input.internal.TextInputSession r0 = r1.session
            androidx.compose.foundation.text.input.TextFieldCharSequence r0 = r0.getText()
            return r0
    }

    private final void logDebug(java.lang.String r1) {
            r0 = this;
            return
    }

    private final void sendSynthesizedKeyEvent(int r3) {
            r2 = this;
            android.view.KeyEvent r0 = new android.view.KeyEvent
            r1 = 0
            r0.<init>(r1, r3)
            r2.sendKeyEvent(r0)
            android.view.KeyEvent r0 = new android.view.KeyEvent
            r1 = 1
            r0.<init>(r1, r3)
            r2.sendKeyEvent(r0)
            return
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean beginBatchEdit() {
            r1 = this;
            java.lang.String r0 = "beginBatchEdit()"
            r1.logDebug(r0)
            boolean r0 = r1.beginBatchEditInternal()
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean clearMetaKeyStates(int r3) {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "clearMetaKeyStates("
            r0.<init>(r1)
            java.lang.StringBuilder r3 = r0.append(r3)
            r0 = 41
            java.lang.StringBuilder r3 = r3.append(r0)
            java.lang.String r3 = r3.toString()
            r2.logDebug(r3)
            r3 = 0
            return r3
    }

    @Override // android.view.inputmethod.InputConnection
    public void closeConnection() {
            r1 = this;
            java.lang.String r0 = "closeConnection()"
            r1.logDebug(r0)
            androidx.compose.runtime.collection.MutableVector<kotlin.jvm.functions.Function1<androidx.compose.foundation.text.input.internal.EditingBuffer, kotlin.Unit>> r0 = r1.editCommands
            r0.clear()
            r0 = 0
            r1.batchDepth = r0
            return
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitCompletion(android.view.inputmethod.CompletionInfo r3) {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "commitCompletion("
            r0.<init>(r1)
            if (r3 == 0) goto Le
            java.lang.CharSequence r3 = r3.getText()
            goto Lf
        Le:
            r3 = 0
        Lf:
            java.lang.StringBuilder r3 = r0.append(r3)
            r0 = 41
            java.lang.StringBuilder r3 = r3.append(r0)
            java.lang.String r3 = r3.toString()
            r2.logDebug(r3)
            r3 = 0
            return r3
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitContent(android.view.inputmethod.InputContentInfo r3, int r4, android.os.Bundle r5) {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "commitContent("
            r0.<init>(r1)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r1 = ", "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r4)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r5)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r2.logDebug(r0)
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 25
            if (r0 < r1) goto L39
            androidx.compose.foundation.text.input.internal.Api25CommitContentImpl r0 = androidx.compose.foundation.text.input.internal.Api25CommitContentImpl.INSTANCE
            android.view.inputmethod.InputConnection r1 = r2.commitContentDelegateInputConnection
            boolean r3 = r0.commitContent(r1, r3, r4, r5)
            goto L3a
        L39:
            r3 = 0
        L3a:
            return r3
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitCorrection(android.view.inputmethod.CorrectionInfo r1) {
            r0 = this;
            r1 = 1
            return r1
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitText(java.lang.CharSequence r3, int r4) {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "commitText(\""
            r0.<init>(r1)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r1 = "\", "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r4)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r2.logDebug(r0)
            androidx.compose.foundation.text.input.internal.StatelessInputConnection$commitText$1 r0 = new androidx.compose.foundation.text.input.internal.StatelessInputConnection$commitText$1
            r0.<init>(r3, r4)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r2.addEditCommandWithBatch(r0)
            r3 = 1
            return r3
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean deleteSurroundingText(int r3, int r4) {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "deleteSurroundingText("
            r0.<init>(r1)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r1 = ", "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r4)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r2.logDebug(r0)
            androidx.compose.foundation.text.input.internal.StatelessInputConnection$deleteSurroundingText$1 r0 = new androidx.compose.foundation.text.input.internal.StatelessInputConnection$deleteSurroundingText$1
            r0.<init>(r3, r4)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r2.addEditCommandWithBatch(r0)
            r3 = 1
            return r3
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean deleteSurroundingTextInCodePoints(int r3, int r4) {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "deleteSurroundingTextInCodePoints("
            r0.<init>(r1)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r1 = ", "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r4)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r2.logDebug(r0)
            androidx.compose.foundation.text.input.internal.StatelessInputConnection$deleteSurroundingTextInCodePoints$1 r0 = new androidx.compose.foundation.text.input.internal.StatelessInputConnection$deleteSurroundingTextInCodePoints$1
            r0.<init>(r3, r4)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r2.addEditCommandWithBatch(r0)
            r3 = 1
            return r3
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean endBatchEdit() {
            r1 = this;
            java.lang.String r0 = "endBatchEdit()"
            r1.logDebug(r0)
            boolean r0 = r1.endBatchEditInternal()
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean finishComposingText() {
            r1 = this;
            java.lang.String r0 = "finishComposingText()"
            r1.logDebug(r0)
            androidx.compose.foundation.text.input.internal.StatelessInputConnection$finishComposingText$1 r0 = androidx.compose.foundation.text.input.internal.StatelessInputConnection$finishComposingText$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r1.addEditCommandWithBatch(r0)
            r0 = 1
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public int getCursorCapsMode(int r4) {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "getCursorCapsMode("
            r0.<init>(r1)
            java.lang.StringBuilder r0 = r0.append(r4)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r3.logDebug(r0)
            androidx.compose.foundation.text.input.TextFieldCharSequence r0 = r3.getText()
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            androidx.compose.foundation.text.input.TextFieldCharSequence r1 = r3.getText()
            long r1 = r1.m1108getSelectiond9O1mEE()
            int r1 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r1)
            int r4 = android.text.TextUtils.getCapsMode(r0, r1, r4)
            return r4
    }

    @Override // android.view.inputmethod.InputConnection
    public android.view.inputmethod.ExtractedText getExtractedText(android.view.inputmethod.ExtractedTextRequest r3, int r4) {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "getExtractedText("
            r0.<init>(r1)
            java.lang.StringBuilder r3 = r0.append(r3)
            java.lang.String r0 = ", "
            java.lang.StringBuilder r3 = r3.append(r0)
            java.lang.StringBuilder r3 = r3.append(r4)
            r4 = 41
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            r2.logDebug(r3)
            androidx.compose.foundation.text.input.TextFieldCharSequence r3 = r2.getText()
            android.view.inputmethod.ExtractedText r3 = androidx.compose.foundation.text.input.internal.StatelessInputConnection_androidKt.access$toExtractedText(r3)
            return r3
    }

    @Override // android.view.inputmethod.InputConnection
    public android.os.Handler getHandler() {
            r1 = this;
            java.lang.String r0 = "getHandler()"
            r1.logDebug(r0)
            r0 = 0
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public java.lang.CharSequence getSelectedText(int r4) {
            r3 = this;
            androidx.compose.foundation.text.input.TextFieldCharSequence r0 = r3.getText()
            long r0 = r0.m1108getSelectiond9O1mEE()
            boolean r0 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r0)
            if (r0 == 0) goto L10
            r0 = 0
            goto L1e
        L10:
            androidx.compose.foundation.text.input.TextFieldCharSequence r0 = r3.getText()
            java.lang.CharSequence r0 = androidx.compose.foundation.text.input.TextFieldCharSequenceKt.getSelectedText(r0)
            java.lang.String r0 = r0.toString()
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
        L1e:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "getSelectedText("
            r1.<init>(r2)
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r1 = "): "
            java.lang.StringBuilder r4 = r4.append(r1)
            java.lang.StringBuilder r4 = r4.append(r0)
            java.lang.String r4 = r4.toString()
            r3.logDebug(r4)
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public java.lang.CharSequence getTextAfterCursor(int r4, int r5) {
            r3 = this;
            androidx.compose.foundation.text.input.TextFieldCharSequence r0 = r3.getText()
            java.lang.CharSequence r0 = androidx.compose.foundation.text.input.TextFieldCharSequenceKt.getTextAfterSelection(r0, r4)
            java.lang.String r0 = r0.toString()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "getTextAfterCursor("
            r1.<init>(r2)
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r1 = ", "
            java.lang.StringBuilder r4 = r4.append(r1)
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r5 = "): "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r4 = r4.append(r0)
            java.lang.String r4 = r4.toString()
            r3.logDebug(r4)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public java.lang.CharSequence getTextBeforeCursor(int r4, int r5) {
            r3 = this;
            androidx.compose.foundation.text.input.TextFieldCharSequence r0 = r3.getText()
            java.lang.CharSequence r0 = androidx.compose.foundation.text.input.TextFieldCharSequenceKt.getTextBeforeSelection(r0, r4)
            java.lang.String r0 = r0.toString()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "getTextBeforeCursor("
            r1.<init>(r2)
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r1 = ", "
            java.lang.StringBuilder r4 = r4.append(r1)
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r5 = "): "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r4 = r4.append(r0)
            java.lang.String r4 = r4.toString()
            r3.logDebug(r4)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean performContextMenuAction(int r3) {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "performContextMenuAction("
            r0.<init>(r1)
            java.lang.StringBuilder r0 = r0.append(r3)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r2.logDebug(r0)
            switch(r3) {
                case 16908319: goto L2e;
                case 16908320: goto L28;
                case 16908321: goto L22;
                case 16908322: goto L1c;
                default: goto L1b;
            }
        L1b:
            goto L38
        L1c:
            r3 = 279(0x117, float:3.91E-43)
            r2.sendSynthesizedKeyEvent(r3)
            goto L38
        L22:
            r3 = 278(0x116, float:3.9E-43)
            r2.sendSynthesizedKeyEvent(r3)
            goto L38
        L28:
            r3 = 277(0x115, float:3.88E-43)
            r2.sendSynthesizedKeyEvent(r3)
            goto L38
        L2e:
            androidx.compose.foundation.text.input.internal.StatelessInputConnection$performContextMenuAction$1 r3 = new androidx.compose.foundation.text.input.internal.StatelessInputConnection$performContextMenuAction$1
            r3.<init>(r2)
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r2.addEditCommandWithBatch(r3)
        L38:
            r3 = 0
            return r3
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean performEditorAction(int r3) {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "performEditorAction("
            r0.<init>(r1)
            java.lang.StringBuilder r0 = r0.append(r3)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r2.logDebug(r0)
            if (r3 == 0) goto L60
            switch(r3) {
                case 2: goto L59;
                case 3: goto L52;
                case 4: goto L4b;
                case 5: goto L44;
                case 6: goto L3d;
                case 7: goto L36;
                default: goto L1d;
            }
        L1d:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "IME sent an unrecognized editor action: "
            r0.<init>(r1)
            java.lang.StringBuilder r3 = r0.append(r3)
            java.lang.String r3 = r3.toString()
            r2.logDebug(r3)
            androidx.compose.ui.text.input.ImeAction$Companion r3 = androidx.compose.ui.text.input.ImeAction.Companion
            int r3 = r3.m5962getDefaulteUduSuo()
            goto L66
        L36:
            androidx.compose.ui.text.input.ImeAction$Companion r3 = androidx.compose.ui.text.input.ImeAction.Companion
            int r3 = r3.m5967getPreviouseUduSuo()
            goto L66
        L3d:
            androidx.compose.ui.text.input.ImeAction$Companion r3 = androidx.compose.ui.text.input.ImeAction.Companion
            int r3 = r3.m5963getDoneeUduSuo()
            goto L66
        L44:
            androidx.compose.ui.text.input.ImeAction$Companion r3 = androidx.compose.ui.text.input.ImeAction.Companion
            int r3 = r3.m5965getNexteUduSuo()
            goto L66
        L4b:
            androidx.compose.ui.text.input.ImeAction$Companion r3 = androidx.compose.ui.text.input.ImeAction.Companion
            int r3 = r3.m5969getSendeUduSuo()
            goto L66
        L52:
            androidx.compose.ui.text.input.ImeAction$Companion r3 = androidx.compose.ui.text.input.ImeAction.Companion
            int r3 = r3.m5968getSearcheUduSuo()
            goto L66
        L59:
            androidx.compose.ui.text.input.ImeAction$Companion r3 = androidx.compose.ui.text.input.ImeAction.Companion
            int r3 = r3.m5964getGoeUduSuo()
            goto L66
        L60:
            androidx.compose.ui.text.input.ImeAction$Companion r3 = androidx.compose.ui.text.input.ImeAction.Companion
            int r3 = r3.m5962getDefaulteUduSuo()
        L66:
            androidx.compose.foundation.text.input.internal.TextInputSession r0 = r2.session
            r0.mo1136onImeActionKlQnJC8(r3)
            r3 = 1
            return r3
    }

    public void performHandwritingGesture(android.view.inputmethod.HandwritingGesture r3, java.util.concurrent.Executor r4, java.util.function.IntConsumer r5) {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "performHandwritingGesture("
            r0.<init>(r1)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r1 = ", "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r4)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r5)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r2.logDebug(r0)
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 >= r1) goto L31
            return
        L31:
            androidx.compose.foundation.text.input.internal.Api34PerformHandwritingGestureImpl r0 = androidx.compose.foundation.text.input.internal.Api34PerformHandwritingGestureImpl.INSTANCE
            androidx.compose.foundation.text.input.internal.TextInputSession r1 = r2.session
            r0.performHandwritingGesture(r1, r3, r4, r5)
            return
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean performPrivateCommand(java.lang.String r3, android.os.Bundle r4) {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "performPrivateCommand("
            r0.<init>(r1)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r1 = ", "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r4)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r2.logDebug(r0)
            android.view.inputmethod.InputConnection r0 = r2.commitContentDelegateInputConnection
            boolean r3 = r0.performPrivateCommand(r3, r4)
            return r3
    }

    public boolean previewHandwritingGesture(android.view.inputmethod.PreviewableHandwritingGesture r3, android.os.CancellationSignal r4) {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "previewHandwritingGesture("
            r0.<init>(r1)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r1 = ", "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r4)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r2.logDebug(r0)
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 >= r1) goto L2a
            r3 = 0
            return r3
        L2a:
            androidx.compose.foundation.text.input.internal.Api34PerformHandwritingGestureImpl r0 = androidx.compose.foundation.text.input.internal.Api34PerformHandwritingGestureImpl.INSTANCE
            androidx.compose.foundation.text.input.internal.TextInputSession r1 = r2.session
            boolean r3 = r0.previewHandwritingGesture(r1, r3, r4)
            return r3
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean reportFullscreenMode(boolean r3) {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "reportFullscreenMode("
            r0.<init>(r1)
            java.lang.StringBuilder r3 = r0.append(r3)
            r0 = 41
            java.lang.StringBuilder r3 = r3.append(r0)
            java.lang.String r3 = r3.toString()
            r2.logDebug(r3)
            r3 = 0
            return r3
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean requestCursorUpdates(int r3) {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "requestCursorUpdates("
            r0.<init>(r1)
            java.lang.StringBuilder r0 = r0.append(r3)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r2.logDebug(r0)
            androidx.compose.foundation.text.input.internal.TextInputSession r0 = r2.session
            r0.requestCursorUpdates(r3)
            r3 = 1
            return r3
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean sendKeyEvent(android.view.KeyEvent r3) {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "sendKeyEvent("
            r0.<init>(r1)
            java.lang.StringBuilder r0 = r0.append(r3)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r2.logDebug(r0)
            androidx.compose.foundation.text.input.internal.TextInputSession r0 = r2.session
            r0.sendKeyEvent(r3)
            r3 = 1
            return r3
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setComposingRegion(int r3, int r4) {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "setComposingRegion("
            r0.<init>(r1)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r1 = ", "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r4)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r2.logDebug(r0)
            androidx.compose.foundation.text.input.internal.StatelessInputConnection$setComposingRegion$1 r0 = new androidx.compose.foundation.text.input.internal.StatelessInputConnection$setComposingRegion$1
            r0.<init>(r3, r4)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r2.addEditCommandWithBatch(r0)
            r3 = 1
            return r3
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setComposingText(java.lang.CharSequence r3, int r4) {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "setComposingText(\""
            r0.<init>(r1)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r1 = "\", "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r4)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r2.logDebug(r0)
            androidx.compose.foundation.text.input.internal.StatelessInputConnection$setComposingText$1 r0 = new androidx.compose.foundation.text.input.internal.StatelessInputConnection$setComposingText$1
            r0.<init>(r3, r4)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r2.addEditCommandWithBatch(r0)
            r3 = 1
            return r3
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setSelection(int r3, int r4) {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "setSelection("
            r0.<init>(r1)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r1 = ", "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r4)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r2.logDebug(r0)
            androidx.compose.foundation.text.input.internal.StatelessInputConnection$setSelection$1 r0 = new androidx.compose.foundation.text.input.internal.StatelessInputConnection$setSelection$1
            r0.<init>(r3, r4)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r2.addEditCommandWithBatch(r0)
            r3 = 1
            return r3
    }
}
