package androidx.compose.foundation.text.input.internal;
/* compiled from: LegacyPlatformTextInputServiceAdapter.android.kt */
@kotlin.Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u00101\u001a\u00020\u001c2\u0006\u00102\u001a\u000203H\u0016J\u000e\u00104\u001a\u00020\u00072\u0006\u00105\u001a\u000206J\b\u00107\u001a\u00020\u0007H\u0002JN\u00108\u001a\u00020\u00072\u0006\u00109\u001a\u00020'2\b\u0010:\u001a\u0004\u0018\u00010;2\u0006\u0010\u001d\u001a\u00020\u001e2\u0018\u0010!\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\"\u0012\u0004\u0012\u00020\u00070\u00052\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00070\u0005J\u0018\u0010<\u001a\u00020\u00072\b\u0010=\u001a\u0004\u0018\u00010'2\u0006\u0010>\u001a\u00020'J.\u0010?\u001a\u00020\u00072\u0006\u0010@\u001a\u00020'2\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u0002062\u0006\u0010F\u001a\u000206R\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010!\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\"\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010$\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020'@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0010\u0010+\u001a\u0004\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0010\u0010/\u001a\u0004\u0018\u000100X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006G"}, d2 = {"Landroidx/compose/foundation/text/input/internal/LegacyTextInputMethodRequest;", "Landroidx/compose/ui/platform/PlatformTextInputMethodRequest;", "view", "Landroid/view/View;", "localToScreen", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/Matrix;", "", "inputMethodManager", "Landroidx/compose/foundation/text/input/internal/InputMethodManager;", "(Landroid/view/View;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/input/internal/InputMethodManager;)V", "baseInputConnection", "Landroid/view/inputmethod/BaseInputConnection;", "getBaseInputConnection", "()Landroid/view/inputmethod/BaseInputConnection;", "baseInputConnection$delegate", "Lkotlin/Lazy;", "cursorAnchorInfoController", "Landroidx/compose/foundation/text/input/internal/LegacyCursorAnchorInfoController;", "focusedRect", "Landroid/graphics/Rect;", "getFocusedRect$foundation_release", "()Landroid/graphics/Rect;", "setFocusedRect$foundation_release", "(Landroid/graphics/Rect;)V", "ics", "", "Ljava/lang/ref/WeakReference;", "Landroidx/compose/foundation/text/input/internal/RecordingInputConnection;", "imeOptions", "Landroidx/compose/ui/text/input/ImeOptions;", "legacyTextFieldState", "Landroidx/compose/foundation/text/LegacyTextFieldState;", "onEditCommand", "", "Landroidx/compose/ui/text/input/EditCommand;", "onImeActionPerformed", "Landroidx/compose/ui/text/input/ImeAction;", "<set-?>", "Landroidx/compose/ui/text/input/TextFieldValue;", "state", "getState", "()Landroidx/compose/ui/text/input/TextFieldValue;", "textFieldSelectionManager", "Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;", "getView", "()Landroid/view/View;", "viewConfiguration", "Landroidx/compose/ui/platform/ViewConfiguration;", "createInputConnection", "outAttributes", "Landroid/view/inputmethod/EditorInfo;", "notifyFocusedRect", "rect", "Landroidx/compose/ui/geometry/Rect;", "restartInputImmediately", "startInput", "value", "textInputNode", "Landroidx/compose/foundation/text/input/internal/LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode;", "updateState", "oldValue", "newValue", "updateTextLayoutResult", "textFieldValue", "offsetMapping", "Landroidx/compose/ui/text/input/OffsetMapping;", "textLayoutResult", "Landroidx/compose/ui/text/TextLayoutResult;", "innerTextFieldBounds", "decorationBoxBounds", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LegacyTextInputMethodRequest implements androidx.compose.ui.platform.PlatformTextInputMethodRequest {
    public static final int $stable = 8;
    private final kotlin.Lazy baseInputConnection$delegate;
    private final androidx.compose.foundation.text.input.internal.LegacyCursorAnchorInfoController cursorAnchorInfoController;
    private android.graphics.Rect focusedRect;
    private java.util.List<java.lang.ref.WeakReference<androidx.compose.foundation.text.input.internal.RecordingInputConnection>> ics;
    private androidx.compose.ui.text.input.ImeOptions imeOptions;
    private final androidx.compose.foundation.text.input.internal.InputMethodManager inputMethodManager;
    private androidx.compose.foundation.text.LegacyTextFieldState legacyTextFieldState;
    private kotlin.jvm.functions.Function1<? super java.util.List<? extends androidx.compose.ui.text.input.EditCommand>, kotlin.Unit> onEditCommand;
    private kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.ImeAction, kotlin.Unit> onImeActionPerformed;
    private androidx.compose.ui.text.input.TextFieldValue state;
    private androidx.compose.foundation.text.selection.TextFieldSelectionManager textFieldSelectionManager;
    private final android.view.View view;
    private androidx.compose.ui.platform.ViewConfiguration viewConfiguration;

    static {
            return
    }

    public LegacyTextInputMethodRequest(android.view.View r8, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.Matrix, kotlin.Unit> r9, androidx.compose.foundation.text.input.internal.InputMethodManager r10) {
            r7 = this;
            r7.<init>()
            r7.view = r8
            r7.inputMethodManager = r10
            androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest$onEditCommand$1 r8 = androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest$onEditCommand$1.INSTANCE
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            r7.onEditCommand = r8
            androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest$onImeActionPerformed$1 r8 = androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest$onImeActionPerformed$1.INSTANCE
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            r7.onImeActionPerformed = r8
            androidx.compose.ui.text.input.TextFieldValue r8 = new androidx.compose.ui.text.input.TextFieldValue
            androidx.compose.ui.text.TextRange$Companion r0 = androidx.compose.ui.text.TextRange.Companion
            long r2 = r0.m5789getZerod9O1mEE()
            r5 = 4
            r6 = 0
            java.lang.String r1 = ""
            r4 = 0
            r0 = r8
            r0.<init>(r1, r2, r4, r5, r6)
            r7.state = r8
            androidx.compose.ui.text.input.ImeOptions$Companion r8 = androidx.compose.ui.text.input.ImeOptions.Companion
            androidx.compose.ui.text.input.ImeOptions r8 = r8.getDefault()
            r7.imeOptions = r8
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.List r8 = (java.util.List) r8
            r7.ics = r8
            kotlin.LazyThreadSafetyMode r8 = kotlin.LazyThreadSafetyMode.NONE
            androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest$baseInputConnection$2 r0 = new androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest$baseInputConnection$2
            r0.<init>(r7)
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            kotlin.Lazy r8 = kotlin.LazyKt.lazy(r8, r0)
            r7.baseInputConnection$delegate = r8
            androidx.compose.foundation.text.input.internal.LegacyCursorAnchorInfoController r8 = new androidx.compose.foundation.text.input.internal.LegacyCursorAnchorInfoController
            r8.<init>(r9, r10)
            r7.cursorAnchorInfoController = r8
            return
    }

    public static final /* synthetic */ android.view.inputmethod.BaseInputConnection access$getBaseInputConnection(androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest r0) {
            android.view.inputmethod.BaseInputConnection r0 = r0.getBaseInputConnection()
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.text.input.internal.LegacyCursorAnchorInfoController access$getCursorAnchorInfoController$p(androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest r0) {
            androidx.compose.foundation.text.input.internal.LegacyCursorAnchorInfoController r0 = r0.cursorAnchorInfoController
            return r0
    }

    public static final /* synthetic */ java.util.List access$getIcs$p(androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest r0) {
            java.util.List<java.lang.ref.WeakReference<androidx.compose.foundation.text.input.internal.RecordingInputConnection>> r0 = r0.ics
            return r0
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function1 access$getOnEditCommand$p(androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest r0) {
            kotlin.jvm.functions.Function1<? super java.util.List<? extends androidx.compose.ui.text.input.EditCommand>, kotlin.Unit> r0 = r0.onEditCommand
            return r0
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function1 access$getOnImeActionPerformed$p(androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest r0) {
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.ImeAction, kotlin.Unit> r0 = r0.onImeActionPerformed
            return r0
    }

    private final android.view.inputmethod.BaseInputConnection getBaseInputConnection() {
            r1 = this;
            kotlin.Lazy r0 = r1.baseInputConnection$delegate
            java.lang.Object r0 = r0.getValue()
            android.view.inputmethod.BaseInputConnection r0 = (android.view.inputmethod.BaseInputConnection) r0
            return r0
    }

    private final void restartInputImmediately() {
            r1 = this;
            androidx.compose.foundation.text.input.internal.InputMethodManager r0 = r1.inputMethodManager
            r0.restartInput()
            return
    }

    @Override // androidx.compose.ui.platform.PlatformTextInputMethodRequest
    public /* bridge */ /* synthetic */ android.view.inputmethod.InputConnection createInputConnection(android.view.inputmethod.EditorInfo r1) {
            r0 = this;
            androidx.compose.foundation.text.input.internal.RecordingInputConnection r1 = r0.createInputConnection(r1)
            android.view.inputmethod.InputConnection r1 = (android.view.inputmethod.InputConnection) r1
            return r1
    }

    @Override // androidx.compose.ui.platform.PlatformTextInputMethodRequest
    public androidx.compose.foundation.text.input.internal.RecordingInputConnection createInputConnection(android.view.inputmethod.EditorInfo r18) {
            r17 = this;
            r0 = r17
            androidx.compose.ui.text.input.TextFieldValue r1 = r0.state
            java.lang.String r1 = r1.getText()
            r3 = r1
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            androidx.compose.ui.text.input.TextFieldValue r1 = r0.state
            long r4 = r1.m6031getSelectiond9O1mEE()
            androidx.compose.ui.text.input.ImeOptions r6 = r0.imeOptions
            r8 = 8
            r9 = 0
            r7 = 0
            r2 = r18
            androidx.compose.foundation.text.input.internal.EditorInfo_androidKt.m1146updatepLxbY9I$default(r2, r3, r4, r6, r7, r8, r9)
            androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter_androidKt.access$updateWithEmojiCompat(r18)
            androidx.compose.ui.text.input.TextFieldValue r11 = r0.state
            androidx.compose.ui.text.input.ImeOptions r1 = r0.imeOptions
            boolean r13 = r1.getAutoCorrect()
            androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest$createInputConnection$1 r1 = new androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest$createInputConnection$1
            r1.<init>(r0)
            androidx.compose.foundation.text.LegacyTextFieldState r14 = r0.legacyTextFieldState
            androidx.compose.foundation.text.selection.TextFieldSelectionManager r15 = r0.textFieldSelectionManager
            androidx.compose.ui.platform.ViewConfiguration r2 = r0.viewConfiguration
            androidx.compose.foundation.text.input.internal.RecordingInputConnection r3 = new androidx.compose.foundation.text.input.internal.RecordingInputConnection
            r12 = r1
            androidx.compose.foundation.text.input.internal.InputEventCallback2 r12 = (androidx.compose.foundation.text.input.internal.InputEventCallback2) r12
            r10 = r3
            r16 = r2
            r10.<init>(r11, r12, r13, r14, r15, r16)
            java.util.List<java.lang.ref.WeakReference<androidx.compose.foundation.text.input.internal.RecordingInputConnection>> r1 = r0.ics
            java.lang.ref.WeakReference r2 = new java.lang.ref.WeakReference
            r2.<init>(r3)
            r1.add(r2)
            return r3
    }

    public final android.graphics.Rect getFocusedRect$foundation_release() {
            r1 = this;
            android.graphics.Rect r0 = r1.focusedRect
            return r0
    }

    public final androidx.compose.ui.text.input.TextFieldValue getState() {
            r1 = this;
            androidx.compose.ui.text.input.TextFieldValue r0 = r1.state
            return r0
    }

    public final android.view.View getView() {
            r1 = this;
            android.view.View r0 = r1.view
            return r0
    }

    public final void notifyFocusedRect(androidx.compose.ui.geometry.Rect r5) {
            r4 = this;
            android.graphics.Rect r0 = new android.graphics.Rect
            float r1 = r5.getLeft()
            int r1 = kotlin.math.MathKt.roundToInt(r1)
            float r2 = r5.getTop()
            int r2 = kotlin.math.MathKt.roundToInt(r2)
            float r3 = r5.getRight()
            int r3 = kotlin.math.MathKt.roundToInt(r3)
            float r5 = r5.getBottom()
            int r5 = kotlin.math.MathKt.roundToInt(r5)
            r0.<init>(r1, r2, r3, r5)
            r4.focusedRect = r0
            java.util.List<java.lang.ref.WeakReference<androidx.compose.foundation.text.input.internal.RecordingInputConnection>> r5 = r4.ics
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L3d
            android.graphics.Rect r5 = r4.focusedRect
            if (r5 == 0) goto L3d
            android.view.View r0 = r4.view
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>(r5)
            r0.requestRectangleOnScreen(r1)
        L3d:
            return
    }

    public final void setFocusedRect$foundation_release(android.graphics.Rect r1) {
            r0 = this;
            r0.focusedRect = r1
            return
    }

    public final void startInput(androidx.compose.ui.text.input.TextFieldValue r1, androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter.LegacyPlatformTextInputNode r2, androidx.compose.ui.text.input.ImeOptions r3, kotlin.jvm.functions.Function1<? super java.util.List<? extends androidx.compose.ui.text.input.EditCommand>, kotlin.Unit> r4, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.ImeAction, kotlin.Unit> r5) {
            r0 = this;
            r0.state = r1
            r0.imeOptions = r3
            r0.onEditCommand = r4
            r0.onImeActionPerformed = r5
            r1 = 0
            if (r2 == 0) goto L10
            androidx.compose.foundation.text.LegacyTextFieldState r3 = r2.getLegacyTextFieldState()
            goto L11
        L10:
            r3 = r1
        L11:
            r0.legacyTextFieldState = r3
            if (r2 == 0) goto L1a
            androidx.compose.foundation.text.selection.TextFieldSelectionManager r3 = r2.getTextFieldSelectionManager()
            goto L1b
        L1a:
            r3 = r1
        L1b:
            r0.textFieldSelectionManager = r3
            if (r2 == 0) goto L23
            androidx.compose.ui.platform.ViewConfiguration r1 = r2.getViewConfiguration()
        L23:
            r0.viewConfiguration = r1
            return
    }

    public final void updateState(androidx.compose.ui.text.input.TextFieldValue r7, androidx.compose.ui.text.input.TextFieldValue r8) {
            r6 = this;
            androidx.compose.ui.text.input.TextFieldValue r0 = r6.state
            long r0 = r0.m6031getSelectiond9O1mEE()
            long r2 = r8.m6031getSelectiond9O1mEE()
            boolean r0 = androidx.compose.ui.text.TextRange.m5777equalsimpl0(r0, r2)
            r1 = 0
            if (r0 == 0) goto L24
            androidx.compose.ui.text.input.TextFieldValue r0 = r6.state
            androidx.compose.ui.text.TextRange r0 = r0.m6030getCompositionMzsxiRA()
            androidx.compose.ui.text.TextRange r2 = r8.m6030getCompositionMzsxiRA()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 != 0) goto L22
            goto L24
        L22:
            r0 = r1
            goto L25
        L24:
            r0 = 1
        L25:
            r6.state = r8
            java.util.List<java.lang.ref.WeakReference<androidx.compose.foundation.text.input.internal.RecordingInputConnection>> r2 = r6.ics
            int r2 = r2.size()
            r3 = r1
        L2e:
            if (r3 >= r2) goto L47
            java.util.List<java.lang.ref.WeakReference<androidx.compose.foundation.text.input.internal.RecordingInputConnection>> r4 = r6.ics
            java.lang.Object r4 = r4.get(r3)
            java.lang.ref.WeakReference r4 = (java.lang.ref.WeakReference) r4
            java.lang.Object r4 = r4.get()
            androidx.compose.foundation.text.input.internal.RecordingInputConnection r4 = (androidx.compose.foundation.text.input.internal.RecordingInputConnection) r4
            if (r4 != 0) goto L41
            goto L44
        L41:
            r4.setTextFieldValue$foundation_release(r8)
        L44:
            int r3 = r3 + 1
            goto L2e
        L47:
            androidx.compose.foundation.text.input.internal.LegacyCursorAnchorInfoController r2 = r6.cursorAnchorInfoController
            r2.invalidate()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r8)
            if (r2 == 0) goto L8d
            if (r0 == 0) goto L8c
            androidx.compose.foundation.text.input.internal.InputMethodManager r7 = r6.inputMethodManager
            long r0 = r8.m6031getSelectiond9O1mEE()
            int r0 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r0)
            long r1 = r8.m6031getSelectiond9O1mEE()
            int r8 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r1)
            androidx.compose.ui.text.input.TextFieldValue r1 = r6.state
            androidx.compose.ui.text.TextRange r1 = r1.m6030getCompositionMzsxiRA()
            r2 = -1
            if (r1 == 0) goto L78
            long r3 = r1.m5788unboximpl()
            int r1 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r3)
            goto L79
        L78:
            r1 = r2
        L79:
            androidx.compose.ui.text.input.TextFieldValue r3 = r6.state
            androidx.compose.ui.text.TextRange r3 = r3.m6030getCompositionMzsxiRA()
            if (r3 == 0) goto L89
            long r2 = r3.m5788unboximpl()
            int r2 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r2)
        L89:
            r7.updateSelection(r0, r8, r1, r2)
        L8c:
            return
        L8d:
            if (r7 == 0) goto Lbd
            java.lang.String r0 = r7.getText()
            java.lang.String r2 = r8.getText()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 == 0) goto Lb9
            long r2 = r7.m6031getSelectiond9O1mEE()
            long r4 = r8.m6031getSelectiond9O1mEE()
            boolean r0 = androidx.compose.ui.text.TextRange.m5777equalsimpl0(r2, r4)
            if (r0 == 0) goto Lbd
            androidx.compose.ui.text.TextRange r7 = r7.m6030getCompositionMzsxiRA()
            androidx.compose.ui.text.TextRange r8 = r8.m6030getCompositionMzsxiRA()
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r8)
            if (r7 != 0) goto Lbd
        Lb9:
            r6.restartInputImmediately()
            goto Ldf
        Lbd:
            java.util.List<java.lang.ref.WeakReference<androidx.compose.foundation.text.input.internal.RecordingInputConnection>> r7 = r6.ics
            int r7 = r7.size()
        Lc3:
            if (r1 >= r7) goto Ldf
            java.util.List<java.lang.ref.WeakReference<androidx.compose.foundation.text.input.internal.RecordingInputConnection>> r8 = r6.ics
            java.lang.Object r8 = r8.get(r1)
            java.lang.ref.WeakReference r8 = (java.lang.ref.WeakReference) r8
            java.lang.Object r8 = r8.get()
            androidx.compose.foundation.text.input.internal.RecordingInputConnection r8 = (androidx.compose.foundation.text.input.internal.RecordingInputConnection) r8
            if (r8 == 0) goto Ldc
            androidx.compose.ui.text.input.TextFieldValue r0 = r6.state
            androidx.compose.foundation.text.input.internal.InputMethodManager r2 = r6.inputMethodManager
            r8.updateInputState(r0, r2)
        Ldc:
            int r1 = r1 + 1
            goto Lc3
        Ldf:
            return
    }

    public final void updateTextLayoutResult(androidx.compose.ui.text.input.TextFieldValue r7, androidx.compose.ui.text.input.OffsetMapping r8, androidx.compose.ui.text.TextLayoutResult r9, androidx.compose.ui.geometry.Rect r10, androidx.compose.ui.geometry.Rect r11) {
            r6 = this;
            androidx.compose.foundation.text.input.internal.LegacyCursorAnchorInfoController r0 = r6.cursorAnchorInfoController
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r0.updateTextLayoutResult(r1, r2, r3, r4, r5)
            return
    }
}
