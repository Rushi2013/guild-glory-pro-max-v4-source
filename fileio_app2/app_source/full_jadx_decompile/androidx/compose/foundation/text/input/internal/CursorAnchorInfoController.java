package androidx.compose.foundation.text.input.internal;
/* compiled from: CursorAnchorInfoController.android.kt */
@kotlin.Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\n\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002J8\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0010H\u0002J\u000e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\"J\b\u0010#\u001a\u00020\u001eH\u0002R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\u00020\u0016X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006$"}, d2 = {"Landroidx/compose/foundation/text/input/internal/CursorAnchorInfoController;", "", "textFieldState", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "textLayoutState", "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "composeImm", "Landroidx/compose/foundation/text/input/internal/ComposeInputMethodManager;", "monitorScope", "Lkotlinx/coroutines/CoroutineScope;", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroidx/compose/foundation/text/input/internal/TextLayoutState;Landroidx/compose/foundation/text/input/internal/ComposeInputMethodManager;Lkotlinx/coroutines/CoroutineScope;)V", "androidMatrix", "Landroid/graphics/Matrix;", "builder", "Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "hasPendingImmediateRequest", "", "includeCharacterBounds", "includeEditorBounds", "includeInsertionMarker", "includeLineBounds", "matrix", "Landroidx/compose/ui/graphics/Matrix;", "[F", "monitorEnabled", "monitorJob", "Lkotlinx/coroutines/Job;", "calculateCursorAnchorInfo", "Landroid/view/inputmethod/CursorAnchorInfo;", "requestUpdates", "", "immediate", "monitor", "cursorUpdateMode", "", "startOrStopMonitoring", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CursorAnchorInfoController {
    public static final int $stable = 8;
    private final android.graphics.Matrix androidMatrix;
    private final android.view.inputmethod.CursorAnchorInfo.Builder builder;
    private final androidx.compose.foundation.text.input.internal.ComposeInputMethodManager composeImm;
    private boolean hasPendingImmediateRequest;
    private boolean includeCharacterBounds;
    private boolean includeEditorBounds;
    private boolean includeInsertionMarker;
    private boolean includeLineBounds;
    private final float[] matrix;
    private boolean monitorEnabled;
    private kotlinx.coroutines.Job monitorJob;
    private final kotlinx.coroutines.CoroutineScope monitorScope;
    private final androidx.compose.foundation.text.input.internal.TransformedTextFieldState textFieldState;
    private final androidx.compose.foundation.text.input.internal.TextLayoutState textLayoutState;

    static {
            return
    }

    public CursorAnchorInfoController(androidx.compose.foundation.text.input.internal.TransformedTextFieldState r1, androidx.compose.foundation.text.input.internal.TextLayoutState r2, androidx.compose.foundation.text.input.internal.ComposeInputMethodManager r3, kotlinx.coroutines.CoroutineScope r4) {
            r0 = this;
            r0.<init>()
            r0.textFieldState = r1
            r0.textLayoutState = r2
            r0.composeImm = r3
            r0.monitorScope = r4
            android.view.inputmethod.CursorAnchorInfo$Builder r1 = new android.view.inputmethod.CursorAnchorInfo$Builder
            r1.<init>()
            r0.builder = r1
            r1 = 0
            r2 = 1
            float[] r1 = androidx.compose.ui.graphics.Matrix.m4071constructorimpl$default(r1, r2, r1)
            r0.matrix = r1
            android.graphics.Matrix r1 = new android.graphics.Matrix
            r1.<init>()
            r0.androidMatrix = r1
            return
    }

    public static final /* synthetic */ android.view.inputmethod.CursorAnchorInfo access$calculateCursorAnchorInfo(androidx.compose.foundation.text.input.internal.CursorAnchorInfoController r0) {
            android.view.inputmethod.CursorAnchorInfo r0 = r0.calculateCursorAnchorInfo()
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.text.input.internal.ComposeInputMethodManager access$getComposeImm$p(androidx.compose.foundation.text.input.internal.CursorAnchorInfoController r0) {
            androidx.compose.foundation.text.input.internal.ComposeInputMethodManager r0 = r0.composeImm
            return r0
    }

    private final android.view.inputmethod.CursorAnchorInfo calculateCursorAnchorInfo() {
            r19 = this;
            r0 = r19
            androidx.compose.foundation.text.input.internal.TextLayoutState r1 = r0.textLayoutState
            androidx.compose.ui.layout.LayoutCoordinates r1 = r1.getTextLayoutNodeCoordinates()
            r2 = 0
            if (r1 == 0) goto L9f
            boolean r3 = r1.isAttached()
            if (r3 == 0) goto L12
            goto L13
        L12:
            r1 = r2
        L13:
            if (r1 == 0) goto L9f
            androidx.compose.foundation.text.input.internal.TextLayoutState r3 = r0.textLayoutState
            androidx.compose.ui.layout.LayoutCoordinates r3 = r3.getCoreNodeCoordinates()
            if (r3 == 0) goto L9f
            boolean r4 = r3.isAttached()
            if (r4 == 0) goto L24
            goto L25
        L24:
            r3 = r2
        L25:
            if (r3 == 0) goto L9f
            androidx.compose.foundation.text.input.internal.TextLayoutState r4 = r0.textLayoutState
            androidx.compose.ui.layout.LayoutCoordinates r4 = r4.getDecoratorNodeCoordinates()
            if (r4 == 0) goto L9f
            boolean r5 = r4.isAttached()
            if (r5 == 0) goto L36
            goto L37
        L36:
            r4 = r2
        L37:
            if (r4 == 0) goto L9f
            androidx.compose.foundation.text.input.internal.TextLayoutState r5 = r0.textLayoutState
            androidx.compose.ui.text.TextLayoutResult r11 = r5.getLayoutResult()
            if (r11 != 0) goto L42
            return r2
        L42:
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r2 = r0.textFieldState
            androidx.compose.foundation.text.input.TextFieldCharSequence r2 = r2.getVisualText()
            float[] r5 = r0.matrix
            androidx.compose.ui.graphics.Matrix.m4080resetimpl(r5)
            float[] r5 = r0.matrix
            r1.mo5191transformToScreen58bKbWc(r5)
            android.graphics.Matrix r5 = r0.androidMatrix
            float[] r6 = r0.matrix
            androidx.compose.ui.graphics.AndroidMatrixConversions_androidKt.m3710setFromEL8BTi8(r5, r6)
            androidx.compose.ui.geometry.Rect r5 = androidx.compose.foundation.text.selection.SelectionManagerKt.visibleBounds(r3)
            androidx.compose.ui.geometry.Offset$Companion r6 = androidx.compose.ui.geometry.Offset.Companion
            long r6 = r6.m3615getZeroF1C5BW0()
            long r6 = r1.mo5184localPositionOfR5De75A(r3, r6)
            androidx.compose.ui.geometry.Rect r13 = r5.m3636translatek4lQ0M(r6)
            androidx.compose.ui.geometry.Rect r3 = androidx.compose.foundation.text.selection.SelectionManagerKt.visibleBounds(r4)
            androidx.compose.ui.geometry.Offset$Companion r5 = androidx.compose.ui.geometry.Offset.Companion
            long r5 = r5.m3615getZeroF1C5BW0()
            long r4 = r1.mo5184localPositionOfR5De75A(r4, r5)
            androidx.compose.ui.geometry.Rect r14 = r3.m3636translatek4lQ0M(r4)
            android.view.inputmethod.CursorAnchorInfo$Builder r6 = r0.builder
            r7 = r2
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            long r8 = r2.m1108getSelectiond9O1mEE()
            androidx.compose.ui.text.TextRange r10 = r2.m1107getCompositionMzsxiRA()
            android.graphics.Matrix r12 = r0.androidMatrix
            boolean r15 = r0.includeInsertionMarker
            boolean r1 = r0.includeCharacterBounds
            boolean r2 = r0.includeEditorBounds
            boolean r3 = r0.includeLineBounds
            r16 = r1
            r17 = r2
            r18 = r3
            android.view.inputmethod.CursorAnchorInfo r1 = androidx.compose.foundation.text.input.internal.CursorAnchorInfoBuilder_androidKt.m1139buildvxqZcH0(r6, r7, r8, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            return r1
        L9f:
            return r2
    }

    private final void requestUpdates(boolean r1, boolean r2, boolean r3, boolean r4, boolean r5, boolean r6) {
            r0 = this;
            r0.includeInsertionMarker = r3
            r0.includeCharacterBounds = r4
            r0.includeEditorBounds = r5
            r0.includeLineBounds = r6
            if (r1 == 0) goto L18
            r1 = 1
            r0.hasPendingImmediateRequest = r1
            android.view.inputmethod.CursorAnchorInfo r1 = r0.calculateCursorAnchorInfo()
            if (r1 == 0) goto L18
            androidx.compose.foundation.text.input.internal.ComposeInputMethodManager r3 = r0.composeImm
            r3.updateCursorAnchorInfo(r1)
        L18:
            r0.monitorEnabled = r2
            r0.startOrStopMonitoring()
            return
    }

    private final void startOrStopMonitoring() {
            r9 = this;
            boolean r0 = r9.monitorEnabled
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L27
            kotlinx.coroutines.Job r0 = r9.monitorJob
            if (r0 == 0) goto L11
            boolean r0 = r0.isActive()
            if (r0 != r1) goto L11
            goto L30
        L11:
            kotlinx.coroutines.CoroutineScope r3 = r9.monitorScope
            kotlinx.coroutines.CoroutineStart r5 = kotlinx.coroutines.CoroutineStart.UNDISPATCHED
            androidx.compose.foundation.text.input.internal.CursorAnchorInfoController$startOrStopMonitoring$1 r0 = new androidx.compose.foundation.text.input.internal.CursorAnchorInfoController$startOrStopMonitoring$1
            r0.<init>(r9, r2)
            r6 = r0
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            r7 = 1
            r8 = 0
            r4 = 0
            kotlinx.coroutines.Job r0 = kotlinx.coroutines.BuildersKt.launch$default(r3, r4, r5, r6, r7, r8)
            r9.monitorJob = r0
            goto L30
        L27:
            kotlinx.coroutines.Job r0 = r9.monitorJob
            if (r0 == 0) goto L2e
            kotlinx.coroutines.Job.DefaultImpls.cancel$default(r0, r2, r1, r2)
        L2e:
            r9.monitorJob = r2
        L30:
            return
    }

    public final void requestUpdates(int r11) {
            r10 = this;
            r0 = r11 & 1
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L8
            r4 = r2
            goto L9
        L8:
            r4 = r1
        L9:
            r0 = r11 & 2
            if (r0 == 0) goto Lf
            r5 = r2
            goto L10
        Lf:
            r5 = r1
        L10:
            int r0 = android.os.Build.VERSION.SDK_INT
            r3 = 33
            if (r0 < r3) goto L51
            r0 = r11 & 16
            if (r0 == 0) goto L1c
            r0 = r2
            goto L1d
        L1c:
            r0 = r1
        L1d:
            r3 = r11 & 8
            if (r3 == 0) goto L23
            r3 = r2
            goto L24
        L23:
            r3 = r1
        L24:
            r6 = r11 & 4
            if (r6 == 0) goto L2a
            r6 = r2
            goto L2b
        L2a:
            r6 = r1
        L2b:
            int r7 = android.os.Build.VERSION.SDK_INT
            r8 = 34
            if (r7 < r8) goto L36
            r11 = r11 & 32
            if (r11 == 0) goto L36
            r1 = r2
        L36:
            if (r0 != 0) goto L4c
            if (r3 != 0) goto L4c
            if (r6 != 0) goto L4c
            if (r1 != 0) goto L4c
            int r11 = android.os.Build.VERSION.SDK_INT
            if (r11 < r8) goto L47
            r6 = r2
            r7 = r6
            r8 = r7
            r9 = r8
            goto L55
        L47:
            r9 = r1
            r6 = r2
            r7 = r6
            r8 = r7
            goto L55
        L4c:
            r9 = r1
            r7 = r3
            r8 = r6
            r6 = r0
            goto L55
        L51:
            r8 = r1
            r9 = r8
            r6 = r2
            r7 = r6
        L55:
            r3 = r10
            r3.requestUpdates(r4, r5, r6, r7, r8, r9)
            return
    }
}
