package androidx.compose.foundation.text.input.internal;
/* compiled from: RecordingInputConnection.android.kt */
@kotlin.Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000eJ\u0010\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u0016H\u0002J\b\u0010*\u001a\u00020\u0007H\u0016J\b\u0010+\u001a\u00020\u0007H\u0002J\u0010\u0010,\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\u0012H\u0016J\b\u0010.\u001a\u00020(H\u0016J\u0012\u0010/\u001a\u00020\u00072\b\u00100\u001a\u0004\u0018\u000101H\u0016J\"\u00102\u001a\u00020\u00072\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u00122\b\u00106\u001a\u0004\u0018\u000107H\u0016J\u0012\u00108\u001a\u00020\u00072\b\u00109\u001a\u0004\u0018\u00010:H\u0016J\u001a\u0010;\u001a\u00020\u00072\b\u00100\u001a\u0004\u0018\u00010<2\u0006\u0010=\u001a\u00020\u0012H\u0016J\u0018\u0010>\u001a\u00020\u00072\u0006\u0010?\u001a\u00020\u00122\u0006\u0010@\u001a\u00020\u0012H\u0016J\u0018\u0010A\u001a\u00020\u00072\u0006\u0010?\u001a\u00020\u00122\u0006\u0010@\u001a\u00020\u0012H\u0016J\b\u0010B\u001a\u00020\u0007H\u0016J\b\u0010C\u001a\u00020\u0007H\u0002J\u0017\u0010D\u001a\u00020\u00072\f\u0010E\u001a\b\u0012\u0004\u0012\u00020(0FH\u0082\bJ\b\u0010G\u001a\u00020\u0007H\u0016J\u0010\u0010H\u001a\u00020\u00122\u0006\u0010I\u001a\u00020\u0012H\u0016J\u001a\u0010J\u001a\u00020K2\b\u0010L\u001a\u0004\u0018\u00010M2\u0006\u00105\u001a\u00020\u0012H\u0016J\n\u0010N\u001a\u0004\u0018\u00010OH\u0016J\u0012\u0010P\u001a\u0004\u0018\u00010<2\u0006\u00105\u001a\u00020\u0012H\u0016J\u0018\u0010Q\u001a\u00020<2\u0006\u0010R\u001a\u00020\u00122\u0006\u00105\u001a\u00020\u0012H\u0016J\u0018\u0010S\u001a\u00020<2\u0006\u0010R\u001a\u00020\u00122\u0006\u00105\u001a\u00020\u0012H\u0016J\u0010\u0010T\u001a\u00020(2\u0006\u0010U\u001a\u00020VH\u0002J\u0010\u0010W\u001a\u00020\u00072\u0006\u0010X\u001a\u00020\u0012H\u0016J\u0010\u0010Y\u001a\u00020\u00072\u0006\u0010Z\u001a\u00020\u0012H\u0016J$\u0010[\u001a\u00020(2\u0006\u0010\\\u001a\u00020]2\b\u0010^\u001a\u0004\u0018\u00010_2\b\u0010`\u001a\u0004\u0018\u00010aH\u0016J\u001c\u0010b\u001a\u00020\u00072\b\u0010c\u001a\u0004\u0018\u00010V2\b\u0010d\u001a\u0004\u0018\u000107H\u0016J\u001a\u0010e\u001a\u00020\u00072\u0006\u0010\\\u001a\u00020f2\b\u0010g\u001a\u0004\u0018\u00010hH\u0016J\u0010\u0010i\u001a\u00020\u00072\u0006\u0010j\u001a\u00020\u0007H\u0016J\u0010\u0010k\u001a\u00020\u00072\u0006\u0010l\u001a\u00020\u0012H\u0016J\u0010\u0010m\u001a\u00020\u00072\u0006\u0010n\u001a\u00020oH\u0016J\u0010\u0010p\u001a\u00020(2\u0006\u0010q\u001a\u00020\u0012H\u0002J\u0018\u0010r\u001a\u00020\u00072\u0006\u0010s\u001a\u00020\u00122\u0006\u0010t\u001a\u00020\u0012H\u0016J\u001a\u0010u\u001a\u00020\u00072\b\u00100\u001a\u0004\u0018\u00010<2\u0006\u0010=\u001a\u00020\u0012H\u0016J\u0018\u0010v\u001a\u00020\u00072\u0006\u0010s\u001a\u00020\u00122\u0006\u0010t\u001a\u00020\u0012H\u0016J\u0016\u0010w\u001a\u00020(2\u0006\u0010x\u001a\u00020\u00032\u0006\u0010y\u001a\u00020zR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR$\u0010 \u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u0003@@X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&¨\u0006{"}, d2 = {"Landroidx/compose/foundation/text/input/internal/RecordingInputConnection;", "Landroid/view/inputmethod/InputConnection;", "initState", "Landroidx/compose/ui/text/input/TextFieldValue;", "eventCallback", "Landroidx/compose/foundation/text/input/internal/InputEventCallback2;", "autoCorrect", "", "legacyTextFieldState", "Landroidx/compose/foundation/text/LegacyTextFieldState;", "textFieldSelectionManager", "Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;", "viewConfiguration", "Landroidx/compose/ui/platform/ViewConfiguration;", "(Landroidx/compose/ui/text/input/TextFieldValue;Landroidx/compose/foundation/text/input/internal/InputEventCallback2;ZLandroidx/compose/foundation/text/LegacyTextFieldState;Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;Landroidx/compose/ui/platform/ViewConfiguration;)V", "getAutoCorrect", "()Z", "batchDepth", "", "currentExtractedTextRequestToken", "editCommands", "", "Landroidx/compose/ui/text/input/EditCommand;", "getEventCallback", "()Landroidx/compose/foundation/text/input/internal/InputEventCallback2;", "extractedTextMonitorMode", "isActive", "getLegacyTextFieldState", "()Landroidx/compose/foundation/text/LegacyTextFieldState;", "getTextFieldSelectionManager", "()Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;", "value", "textFieldValue", "getTextFieldValue$foundation_release", "()Landroidx/compose/ui/text/input/TextFieldValue;", "setTextFieldValue$foundation_release", "(Landroidx/compose/ui/text/input/TextFieldValue;)V", "getViewConfiguration", "()Landroidx/compose/ui/platform/ViewConfiguration;", "addEditCommandWithBatch", "", "editCommand", "beginBatchEdit", "beginBatchEditInternal", "clearMetaKeyStates", "states", "closeConnection", "commitCompletion", "text", "Landroid/view/inputmethod/CompletionInfo;", "commitContent", "inputContentInfo", "Landroid/view/inputmethod/InputContentInfo;", "flags", "opts", "Landroid/os/Bundle;", "commitCorrection", "correctionInfo", "Landroid/view/inputmethod/CorrectionInfo;", "commitText", "", "newCursorPosition", "deleteSurroundingText", "beforeLength", "afterLength", "deleteSurroundingTextInCodePoints", "endBatchEdit", "endBatchEditInternal", "ensureActive", "block", "Lkotlin/Function0;", "finishComposingText", "getCursorCapsMode", "reqModes", "getExtractedText", "Landroid/view/inputmethod/ExtractedText;", "request", "Landroid/view/inputmethod/ExtractedTextRequest;", "getHandler", "Landroid/os/Handler;", "getSelectedText", "getTextAfterCursor", "maxChars", "getTextBeforeCursor", "logDebug", "message", "", "performContextMenuAction", "id", "performEditorAction", "editorAction", "performHandwritingGesture", "gesture", "Landroid/view/inputmethod/HandwritingGesture;", "executor", "Ljava/util/concurrent/Executor;", "consumer", "Ljava/util/function/IntConsumer;", "performPrivateCommand", "action", "data", "previewHandwritingGesture", "Landroid/view/inputmethod/PreviewableHandwritingGesture;", "cancellationSignal", "Landroid/os/CancellationSignal;", "reportFullscreenMode", "enabled", "requestCursorUpdates", "cursorUpdateMode", "sendKeyEvent", "event", "Landroid/view/KeyEvent;", "sendSynthesizedKeyEvent", "code", "setComposingRegion", "start", "end", "setComposingText", "setSelection", "updateInputState", "state", "inputMethodManager", "Landroidx/compose/foundation/text/input/internal/InputMethodManager;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class RecordingInputConnection implements android.view.inputmethod.InputConnection {
    public static final int $stable = 8;
    private final boolean autoCorrect;
    private int batchDepth;
    private int currentExtractedTextRequestToken;
    private final java.util.List<androidx.compose.ui.text.input.EditCommand> editCommands;
    private final androidx.compose.foundation.text.input.internal.InputEventCallback2 eventCallback;
    private boolean extractedTextMonitorMode;
    private boolean isActive;
    private final androidx.compose.foundation.text.LegacyTextFieldState legacyTextFieldState;
    private final androidx.compose.foundation.text.selection.TextFieldSelectionManager textFieldSelectionManager;
    private androidx.compose.ui.text.input.TextFieldValue textFieldValue;
    private final androidx.compose.ui.platform.ViewConfiguration viewConfiguration;

    static {
            return
    }

    public RecordingInputConnection(androidx.compose.ui.text.input.TextFieldValue r1, androidx.compose.foundation.text.input.internal.InputEventCallback2 r2, boolean r3, androidx.compose.foundation.text.LegacyTextFieldState r4, androidx.compose.foundation.text.selection.TextFieldSelectionManager r5, androidx.compose.ui.platform.ViewConfiguration r6) {
            r0 = this;
            r0.<init>()
            r0.eventCallback = r2
            r0.autoCorrect = r3
            r0.legacyTextFieldState = r4
            r0.textFieldSelectionManager = r5
            r0.viewConfiguration = r6
            r0.textFieldValue = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.List r1 = (java.util.List) r1
            r0.editCommands = r1
            r1 = 1
            r0.isActive = r1
            return
    }

    public /* synthetic */ RecordingInputConnection(androidx.compose.ui.text.input.TextFieldValue r10, androidx.compose.foundation.text.input.internal.InputEventCallback2 r11, boolean r12, androidx.compose.foundation.text.LegacyTextFieldState r13, androidx.compose.foundation.text.selection.TextFieldSelectionManager r14, androidx.compose.ui.platform.ViewConfiguration r15, int r16, kotlin.jvm.internal.DefaultConstructorMarker r17) {
            r9 = this;
            r0 = r16 & 8
            r1 = 0
            if (r0 == 0) goto L7
            r6 = r1
            goto L8
        L7:
            r6 = r13
        L8:
            r0 = r16 & 16
            if (r0 == 0) goto Le
            r7 = r1
            goto Lf
        Le:
            r7 = r14
        Lf:
            r0 = r16 & 32
            if (r0 == 0) goto L15
            r8 = r1
            goto L16
        L15:
            r8 = r15
        L16:
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r2.<init>(r3, r4, r5, r6, r7, r8)
            return
    }

    public static final /* synthetic */ void access$addEditCommandWithBatch(androidx.compose.foundation.text.input.internal.RecordingInputConnection r0, androidx.compose.ui.text.input.EditCommand r1) {
            r0.addEditCommandWithBatch(r1)
            return
    }

    private final void addEditCommandWithBatch(androidx.compose.ui.text.input.EditCommand r2) {
            r1 = this;
            r1.beginBatchEditInternal()
            java.util.List<androidx.compose.ui.text.input.EditCommand> r0 = r1.editCommands     // Catch: java.lang.Throwable -> Lc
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
            if (r0 != 0) goto L24
            java.util.List<androidx.compose.ui.text.input.EditCommand> r0 = r2.editCommands
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L24
            androidx.compose.foundation.text.input.internal.InputEventCallback2 r0 = r2.eventCallback
            java.util.List<androidx.compose.ui.text.input.EditCommand> r1 = r2.editCommands
            java.util.Collection r1 = (java.util.Collection) r1
            java.util.List r1 = kotlin.collections.CollectionsKt.toMutableList(r1)
            r0.onEditCommands(r1)
            java.util.List<androidx.compose.ui.text.input.EditCommand> r0 = r2.editCommands
            r0.clear()
        L24:
            int r0 = r2.batchDepth
            if (r0 <= 0) goto L2a
            r0 = 1
            goto L2b
        L2a:
            r0 = 0
        L2b:
            return r0
    }

    private final boolean ensureActive(kotlin.jvm.functions.Function0<kotlin.Unit> r2) {
            r1 = this;
            boolean r0 = r1.isActive
            if (r0 == 0) goto L7
            r2.invoke()
        L7:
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
            boolean r0 = r1.isActive
            if (r0 == 0) goto L8
            boolean r0 = r1.beginBatchEditInternal()
        L8:
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean clearMetaKeyStates(int r1) {
            r0 = this;
            boolean r1 = r0.isActive
            if (r1 == 0) goto L5
            r1 = 0
        L5:
            return r1
    }

    @Override // android.view.inputmethod.InputConnection
    public void closeConnection() {
            r1 = this;
            java.util.List<androidx.compose.ui.text.input.EditCommand> r0 = r1.editCommands
            r0.clear()
            r0 = 0
            r1.batchDepth = r0
            r1.isActive = r0
            androidx.compose.foundation.text.input.internal.InputEventCallback2 r0 = r1.eventCallback
            r0.onConnectionClosed(r1)
            return
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitCompletion(android.view.inputmethod.CompletionInfo r1) {
            r0 = this;
            boolean r1 = r0.isActive
            if (r1 == 0) goto L5
            r1 = 0
        L5:
            return r1
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitContent(android.view.inputmethod.InputContentInfo r1, int r2, android.os.Bundle r3) {
            r0 = this;
            boolean r1 = r0.isActive
            if (r1 == 0) goto L5
            r1 = 0
        L5:
            return r1
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitCorrection(android.view.inputmethod.CorrectionInfo r1) {
            r0 = this;
            boolean r1 = r0.isActive
            if (r1 == 0) goto L6
            boolean r1 = r0.autoCorrect
        L6:
            return r1
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitText(java.lang.CharSequence r3, int r4) {
            r2 = this;
            boolean r0 = r2.isActive
            if (r0 == 0) goto L12
            androidx.compose.ui.text.input.CommitTextCommand r1 = new androidx.compose.ui.text.input.CommitTextCommand
            java.lang.String r3 = java.lang.String.valueOf(r3)
            r1.<init>(r3, r4)
            androidx.compose.ui.text.input.EditCommand r1 = (androidx.compose.ui.text.input.EditCommand) r1
            r2.addEditCommandWithBatch(r1)
        L12:
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean deleteSurroundingText(int r2, int r3) {
            r1 = this;
            boolean r0 = r1.isActive
            if (r0 == 0) goto L10
            androidx.compose.ui.text.input.DeleteSurroundingTextCommand r0 = new androidx.compose.ui.text.input.DeleteSurroundingTextCommand
            r0.<init>(r2, r3)
            androidx.compose.ui.text.input.EditCommand r0 = (androidx.compose.ui.text.input.EditCommand) r0
            r1.addEditCommandWithBatch(r0)
            r2 = 1
            return r2
        L10:
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean deleteSurroundingTextInCodePoints(int r2, int r3) {
            r1 = this;
            boolean r0 = r1.isActive
            if (r0 == 0) goto L10
            androidx.compose.ui.text.input.DeleteSurroundingTextInCodePointsCommand r0 = new androidx.compose.ui.text.input.DeleteSurroundingTextInCodePointsCommand
            r0.<init>(r2, r3)
            androidx.compose.ui.text.input.EditCommand r0 = (androidx.compose.ui.text.input.EditCommand) r0
            r1.addEditCommandWithBatch(r0)
            r2 = 1
            return r2
        L10:
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean endBatchEdit() {
            r1 = this;
            boolean r0 = r1.endBatchEditInternal()
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean finishComposingText() {
            r1 = this;
            boolean r0 = r1.isActive
            if (r0 == 0) goto Lf
            androidx.compose.ui.text.input.FinishComposingTextCommand r0 = new androidx.compose.ui.text.input.FinishComposingTextCommand
            r0.<init>()
            androidx.compose.ui.text.input.EditCommand r0 = (androidx.compose.ui.text.input.EditCommand) r0
            r1.addEditCommandWithBatch(r0)
            r0 = 1
        Lf:
            return r0
    }

    public final boolean getAutoCorrect() {
            r1 = this;
            boolean r0 = r1.autoCorrect
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public int getCursorCapsMode(int r4) {
            r3 = this;
            androidx.compose.ui.text.input.TextFieldValue r0 = r3.textFieldValue
            java.lang.String r0 = r0.getText()
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            androidx.compose.ui.text.input.TextFieldValue r1 = r3.textFieldValue
            long r1 = r1.m6031getSelectiond9O1mEE()
            int r1 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r1)
            int r4 = android.text.TextUtils.getCapsMode(r0, r1, r4)
            return r4
    }

    public final androidx.compose.foundation.text.input.internal.InputEventCallback2 getEventCallback() {
            r1 = this;
            androidx.compose.foundation.text.input.internal.InputEventCallback2 r0 = r1.eventCallback
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public android.view.inputmethod.ExtractedText getExtractedText(android.view.inputmethod.ExtractedTextRequest r3, int r4) {
            r2 = this;
            r0 = 1
            r4 = r4 & r0
            r1 = 0
            if (r4 == 0) goto L6
            goto L7
        L6:
            r0 = r1
        L7:
            r2.extractedTextMonitorMode = r0
            if (r0 == 0) goto L11
            if (r3 == 0) goto Lf
            int r1 = r3.token
        Lf:
            r2.currentExtractedTextRequestToken = r1
        L11:
            androidx.compose.ui.text.input.TextFieldValue r3 = r2.textFieldValue
            android.view.inputmethod.ExtractedText r3 = androidx.compose.foundation.text.input.internal.RecordingInputConnection_androidKt.access$toExtractedText(r3)
            return r3
    }

    @Override // android.view.inputmethod.InputConnection
    public android.os.Handler getHandler() {
            r1 = this;
            r0 = 0
            return r0
    }

    public final androidx.compose.foundation.text.LegacyTextFieldState getLegacyTextFieldState() {
            r1 = this;
            androidx.compose.foundation.text.LegacyTextFieldState r0 = r1.legacyTextFieldState
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public java.lang.CharSequence getSelectedText(int r3) {
            r2 = this;
            androidx.compose.ui.text.input.TextFieldValue r3 = r2.textFieldValue
            long r0 = r3.m6031getSelectiond9O1mEE()
            boolean r3 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r0)
            if (r3 == 0) goto Le
            r3 = 0
            goto L1a
        Le:
            androidx.compose.ui.text.input.TextFieldValue r3 = r2.textFieldValue
            androidx.compose.ui.text.AnnotatedString r3 = androidx.compose.ui.text.input.TextFieldValueKt.getSelectedText(r3)
            java.lang.String r3 = r3.toString()
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
        L1a:
            return r3
    }

    @Override // android.view.inputmethod.InputConnection
    public java.lang.CharSequence getTextAfterCursor(int r1, int r2) {
            r0 = this;
            androidx.compose.ui.text.input.TextFieldValue r2 = r0.textFieldValue
            androidx.compose.ui.text.AnnotatedString r1 = androidx.compose.ui.text.input.TextFieldValueKt.getTextAfterSelection(r2, r1)
            java.lang.String r1 = r1.toString()
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            return r1
    }

    @Override // android.view.inputmethod.InputConnection
    public java.lang.CharSequence getTextBeforeCursor(int r1, int r2) {
            r0 = this;
            androidx.compose.ui.text.input.TextFieldValue r2 = r0.textFieldValue
            androidx.compose.ui.text.AnnotatedString r1 = androidx.compose.ui.text.input.TextFieldValueKt.getTextBeforeSelection(r2, r1)
            java.lang.String r1 = r1.toString()
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            return r1
    }

    public final androidx.compose.foundation.text.selection.TextFieldSelectionManager getTextFieldSelectionManager() {
            r1 = this;
            androidx.compose.foundation.text.selection.TextFieldSelectionManager r0 = r1.textFieldSelectionManager
            return r0
    }

    public final androidx.compose.ui.text.input.TextFieldValue getTextFieldValue$foundation_release() {
            r1 = this;
            androidx.compose.ui.text.input.TextFieldValue r0 = r1.textFieldValue
            return r0
    }

    public final androidx.compose.ui.platform.ViewConfiguration getViewConfiguration() {
            r1 = this;
            androidx.compose.ui.platform.ViewConfiguration r0 = r1.viewConfiguration
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean performContextMenuAction(int r3) {
            r2 = this;
            boolean r0 = r2.isActive
            if (r0 == 0) goto L2f
            r0 = 0
            switch(r3) {
                case 16908319: goto L1b;
                case 16908320: goto L15;
                case 16908321: goto Lf;
                case 16908322: goto L9;
                default: goto L8;
            }
        L8:
            goto L2f
        L9:
            r3 = 279(0x117, float:3.91E-43)
            r2.sendSynthesizedKeyEvent(r3)
            goto L2f
        Lf:
            r3 = 278(0x116, float:3.9E-43)
            r2.sendSynthesizedKeyEvent(r3)
            goto L2f
        L15:
            r3 = 277(0x115, float:3.88E-43)
            r2.sendSynthesizedKeyEvent(r3)
            goto L2f
        L1b:
            androidx.compose.ui.text.input.SetSelectionCommand r3 = new androidx.compose.ui.text.input.SetSelectionCommand
            androidx.compose.ui.text.input.TextFieldValue r1 = r2.textFieldValue
            java.lang.String r1 = r1.getText()
            int r1 = r1.length()
            r3.<init>(r0, r1)
            androidx.compose.ui.text.input.EditCommand r3 = (androidx.compose.ui.text.input.EditCommand) r3
            r2.addEditCommandWithBatch(r3)
        L2f:
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean performEditorAction(int r3) {
            r2 = this;
            boolean r0 = r2.isActive
            if (r0 == 0) goto L5b
            if (r3 == 0) goto L4e
            switch(r3) {
                case 2: goto L47;
                case 3: goto L40;
                case 4: goto L39;
                case 5: goto L32;
                case 6: goto L2b;
                case 7: goto L24;
                default: goto L9;
            }
        L9:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "IME sends unsupported Editor Action: "
            r0.<init>(r1)
            java.lang.StringBuilder r3 = r0.append(r3)
            java.lang.String r3 = r3.toString()
            java.lang.String r0 = "RecordingIC"
            android.util.Log.w(r0, r3)
            androidx.compose.ui.text.input.ImeAction$Companion r3 = androidx.compose.ui.text.input.ImeAction.Companion
            int r3 = r3.m5962getDefaulteUduSuo()
            goto L54
        L24:
            androidx.compose.ui.text.input.ImeAction$Companion r3 = androidx.compose.ui.text.input.ImeAction.Companion
            int r3 = r3.m5967getPreviouseUduSuo()
            goto L54
        L2b:
            androidx.compose.ui.text.input.ImeAction$Companion r3 = androidx.compose.ui.text.input.ImeAction.Companion
            int r3 = r3.m5963getDoneeUduSuo()
            goto L54
        L32:
            androidx.compose.ui.text.input.ImeAction$Companion r3 = androidx.compose.ui.text.input.ImeAction.Companion
            int r3 = r3.m5965getNexteUduSuo()
            goto L54
        L39:
            androidx.compose.ui.text.input.ImeAction$Companion r3 = androidx.compose.ui.text.input.ImeAction.Companion
            int r3 = r3.m5969getSendeUduSuo()
            goto L54
        L40:
            androidx.compose.ui.text.input.ImeAction$Companion r3 = androidx.compose.ui.text.input.ImeAction.Companion
            int r3 = r3.m5968getSearcheUduSuo()
            goto L54
        L47:
            androidx.compose.ui.text.input.ImeAction$Companion r3 = androidx.compose.ui.text.input.ImeAction.Companion
            int r3 = r3.m5964getGoeUduSuo()
            goto L54
        L4e:
            androidx.compose.ui.text.input.ImeAction$Companion r3 = androidx.compose.ui.text.input.ImeAction.Companion
            int r3 = r3.m5962getDefaulteUduSuo()
        L54:
            androidx.compose.foundation.text.input.internal.InputEventCallback2 r0 = r2.eventCallback
            r0.mo1173onImeActionKlQnJC8(r3)
            r3 = 1
            return r3
        L5b:
            return r0
    }

    public void performHandwritingGesture(android.view.inputmethod.HandwritingGesture r11, java.util.concurrent.Executor r12, java.util.function.IntConsumer r13) {
            r10 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto L1c
            androidx.compose.foundation.text.input.internal.Api34LegacyPerformHandwritingGestureImpl r2 = androidx.compose.foundation.text.input.internal.Api34LegacyPerformHandwritingGestureImpl.INSTANCE
            androidx.compose.foundation.text.LegacyTextFieldState r3 = r10.legacyTextFieldState
            androidx.compose.foundation.text.selection.TextFieldSelectionManager r4 = r10.textFieldSelectionManager
            androidx.compose.ui.platform.ViewConfiguration r6 = r10.viewConfiguration
            androidx.compose.foundation.text.input.internal.RecordingInputConnection$performHandwritingGesture$1 r0 = new androidx.compose.foundation.text.input.internal.RecordingInputConnection$performHandwritingGesture$1
            r0.<init>(r10)
            r9 = r0
            kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
            r5 = r11
            r7 = r12
            r8 = r13
            r2.performHandwritingGesture(r3, r4, r5, r6, r7, r8, r9)
        L1c:
            return
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean performPrivateCommand(java.lang.String r1, android.os.Bundle r2) {
            r0 = this;
            boolean r1 = r0.isActive
            if (r1 == 0) goto L5
            r1 = 1
        L5:
            return r1
    }

    public boolean previewHandwritingGesture(android.view.inputmethod.PreviewableHandwritingGesture r4, android.os.CancellationSignal r5) {
            r3 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto L11
            androidx.compose.foundation.text.input.internal.Api34LegacyPerformHandwritingGestureImpl r0 = androidx.compose.foundation.text.input.internal.Api34LegacyPerformHandwritingGestureImpl.INSTANCE
            androidx.compose.foundation.text.LegacyTextFieldState r1 = r3.legacyTextFieldState
            androidx.compose.foundation.text.selection.TextFieldSelectionManager r2 = r3.textFieldSelectionManager
            boolean r4 = r0.previewHandwritingGesture(r1, r2, r4, r5)
            return r4
        L11:
            r4 = 0
            return r4
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean reportFullscreenMode(boolean r1) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean requestCursorUpdates(int r11) {
            r10 = this;
            boolean r0 = r10.isActive
            if (r0 == 0) goto L5f
            r0 = r11 & 1
            r1 = 0
            r2 = 1
            if (r0 == 0) goto Lc
            r4 = r2
            goto Ld
        Lc:
            r4 = r1
        Ld:
            r0 = r11 & 2
            if (r0 == 0) goto L13
            r5 = r2
            goto L14
        L13:
            r5 = r1
        L14:
            int r0 = android.os.Build.VERSION.SDK_INT
            r3 = 33
            if (r0 < r3) goto L55
            r0 = r11 & 16
            if (r0 == 0) goto L20
            r0 = r2
            goto L21
        L20:
            r0 = r1
        L21:
            r3 = r11 & 8
            if (r3 == 0) goto L27
            r3 = r2
            goto L28
        L27:
            r3 = r1
        L28:
            r6 = r11 & 4
            if (r6 == 0) goto L2e
            r6 = r2
            goto L2f
        L2e:
            r6 = r1
        L2f:
            int r7 = android.os.Build.VERSION.SDK_INT
            r8 = 34
            if (r7 < r8) goto L3a
            r11 = r11 & 32
            if (r11 == 0) goto L3a
            r1 = r2
        L3a:
            if (r0 != 0) goto L50
            if (r3 != 0) goto L50
            if (r6 != 0) goto L50
            if (r1 != 0) goto L50
            int r11 = android.os.Build.VERSION.SDK_INT
            if (r11 < r8) goto L4b
            r6 = r2
            r7 = r6
            r8 = r7
            r9 = r8
            goto L59
        L4b:
            r9 = r1
            r6 = r2
            r7 = r6
            r8 = r7
            goto L59
        L50:
            r9 = r1
            r7 = r3
            r8 = r6
            r6 = r0
            goto L59
        L55:
            r8 = r1
            r9 = r8
            r6 = r2
            r7 = r6
        L59:
            androidx.compose.foundation.text.input.internal.InputEventCallback2 r3 = r10.eventCallback
            r3.onRequestCursorAnchorInfo(r4, r5, r6, r7, r8, r9)
            return r2
        L5f:
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean sendKeyEvent(android.view.KeyEvent r2) {
            r1 = this;
            boolean r0 = r1.isActive
            if (r0 == 0) goto Lb
            androidx.compose.foundation.text.input.internal.InputEventCallback2 r0 = r1.eventCallback
            r0.onKeyEvent(r2)
            r2 = 1
            return r2
        Lb:
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setComposingRegion(int r3, int r4) {
            r2 = this;
            boolean r0 = r2.isActive
            if (r0 == 0) goto Le
            androidx.compose.ui.text.input.SetComposingRegionCommand r1 = new androidx.compose.ui.text.input.SetComposingRegionCommand
            r1.<init>(r3, r4)
            androidx.compose.ui.text.input.EditCommand r1 = (androidx.compose.ui.text.input.EditCommand) r1
            r2.addEditCommandWithBatch(r1)
        Le:
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setComposingText(java.lang.CharSequence r3, int r4) {
            r2 = this;
            boolean r0 = r2.isActive
            if (r0 == 0) goto L12
            androidx.compose.ui.text.input.SetComposingTextCommand r1 = new androidx.compose.ui.text.input.SetComposingTextCommand
            java.lang.String r3 = java.lang.String.valueOf(r3)
            r1.<init>(r3, r4)
            androidx.compose.ui.text.input.EditCommand r1 = (androidx.compose.ui.text.input.EditCommand) r1
            r2.addEditCommandWithBatch(r1)
        L12:
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setSelection(int r2, int r3) {
            r1 = this;
            boolean r0 = r1.isActive
            if (r0 == 0) goto L10
            androidx.compose.ui.text.input.SetSelectionCommand r0 = new androidx.compose.ui.text.input.SetSelectionCommand
            r0.<init>(r2, r3)
            androidx.compose.ui.text.input.EditCommand r0 = (androidx.compose.ui.text.input.EditCommand) r0
            r1.addEditCommandWithBatch(r0)
            r2 = 1
            return r2
        L10:
            return r0
    }

    public final void setTextFieldValue$foundation_release(androidx.compose.ui.text.input.TextFieldValue r1) {
            r0 = this;
            r0.textFieldValue = r1
            return
    }

    public final void updateInputState(androidx.compose.ui.text.input.TextFieldValue r6, androidx.compose.foundation.text.input.internal.InputMethodManager r7) {
            r5 = this;
            boolean r0 = r5.isActive
            if (r0 != 0) goto L5
            return
        L5:
            r5.setTextFieldValue$foundation_release(r6)
            boolean r0 = r5.extractedTextMonitorMode
            if (r0 == 0) goto L15
            int r0 = r5.currentExtractedTextRequestToken
            android.view.inputmethod.ExtractedText r1 = androidx.compose.foundation.text.input.internal.RecordingInputConnection_androidKt.access$toExtractedText(r6)
            r7.updateExtractedText(r0, r1)
        L15:
            androidx.compose.ui.text.TextRange r0 = r6.m6030getCompositionMzsxiRA()
            r1 = -1
            if (r0 == 0) goto L25
            long r2 = r0.m5788unboximpl()
            int r0 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r2)
            goto L26
        L25:
            r0 = r1
        L26:
            androidx.compose.ui.text.TextRange r2 = r6.m6030getCompositionMzsxiRA()
            if (r2 == 0) goto L34
            long r1 = r2.m5788unboximpl()
            int r1 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r1)
        L34:
            long r2 = r6.m6031getSelectiond9O1mEE()
            int r2 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r2)
            long r3 = r6.m6031getSelectiond9O1mEE()
            int r6 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r3)
            r7.updateSelection(r2, r6, r0, r1)
            return
    }
}
