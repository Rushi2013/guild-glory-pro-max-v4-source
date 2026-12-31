package androidx.compose.ui.text.input;
/* compiled from: CursorAnchorInfoController.android.kt */
@kotlin.Deprecated(message = "Only exists to support the legacy TextInputService APIs. It is not used by any Compose code. A copy of this class in foundation is used by the legacy BasicTextField.")
@kotlin.Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\"\u001a\u00020\u001dJ6\u0010#\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000eJ\b\u0010&\u001a\u00020\u001dH\u0002JB\u0010'\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020!2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\u00020\u0016X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u001d0\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006("}, d2 = {"Landroidx/compose/ui/text/input/CursorAnchorInfoController;", "", "rootPositionCalculator", "Landroidx/compose/ui/input/pointer/PositionCalculator;", "inputMethodManager", "Landroidx/compose/ui/text/input/InputMethodManager;", "(Landroidx/compose/ui/input/pointer/PositionCalculator;Landroidx/compose/ui/text/input/InputMethodManager;)V", "androidMatrix", "Landroid/graphics/Matrix;", "builder", "Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "decorationBoxBounds", "Landroidx/compose/ui/geometry/Rect;", "hasPendingImmediateRequest", "", "includeCharacterBounds", "includeEditorBounds", "includeInsertionMarker", "includeLineBounds", "innerTextFieldBounds", "lock", "matrix", "Landroidx/compose/ui/graphics/Matrix;", "[F", "monitorEnabled", "offsetMapping", "Landroidx/compose/ui/text/input/OffsetMapping;", "textFieldToRootTransform", "Lkotlin/Function1;", "", "textFieldValue", "Landroidx/compose/ui/text/input/TextFieldValue;", "textLayoutResult", "Landroidx/compose/ui/text/TextLayoutResult;", "invalidate", "requestUpdate", "immediate", "monitor", "updateCursorAnchorInfo", "updateTextLayoutResult", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CursorAnchorInfoController {
    public static final int $stable = 8;
    private final android.graphics.Matrix androidMatrix;
    private final android.view.inputmethod.CursorAnchorInfo.Builder builder;
    private androidx.compose.ui.geometry.Rect decorationBoxBounds;
    private boolean hasPendingImmediateRequest;
    private boolean includeCharacterBounds;
    private boolean includeEditorBounds;
    private boolean includeInsertionMarker;
    private boolean includeLineBounds;
    private androidx.compose.ui.geometry.Rect innerTextFieldBounds;
    private final androidx.compose.ui.text.input.InputMethodManager inputMethodManager;
    private final java.lang.Object lock;
    private final float[] matrix;
    private boolean monitorEnabled;
    private androidx.compose.ui.text.input.OffsetMapping offsetMapping;
    private final androidx.compose.ui.input.pointer.PositionCalculator rootPositionCalculator;
    private kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.Matrix, kotlin.Unit> textFieldToRootTransform;
    private androidx.compose.ui.text.input.TextFieldValue textFieldValue;
    private androidx.compose.ui.text.TextLayoutResult textLayoutResult;

    static {
            return
    }

    public CursorAnchorInfoController(androidx.compose.ui.input.pointer.PositionCalculator r1, androidx.compose.ui.text.input.InputMethodManager r2) {
            r0 = this;
            r0.<init>()
            r0.rootPositionCalculator = r1
            r0.inputMethodManager = r2
            java.lang.Object r1 = new java.lang.Object
            r1.<init>()
            r0.lock = r1
            androidx.compose.ui.text.input.CursorAnchorInfoController$textFieldToRootTransform$1 r1 = androidx.compose.ui.text.input.CursorAnchorInfoController$textFieldToRootTransform$1.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r0.textFieldToRootTransform = r1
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

    private final void updateCursorAnchorInfo() {
            r12 = this;
            androidx.compose.ui.text.input.InputMethodManager r0 = r12.inputMethodManager
            boolean r0 = r0.isActive()
            if (r0 != 0) goto L9
            return
        L9:
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.Matrix, kotlin.Unit> r0 = r12.textFieldToRootTransform
            float[] r1 = r12.matrix
            androidx.compose.ui.graphics.Matrix r1 = androidx.compose.ui.graphics.Matrix.m4069boximpl(r1)
            r0.invoke(r1)
            androidx.compose.ui.input.pointer.PositionCalculator r0 = r12.rootPositionCalculator
            float[] r1 = r12.matrix
            r0.mo5127localToScreen58bKbWc(r1)
            android.graphics.Matrix r0 = r12.androidMatrix
            float[] r1 = r12.matrix
            androidx.compose.ui.graphics.AndroidMatrixConversions_androidKt.m3710setFromEL8BTi8(r0, r1)
            androidx.compose.ui.text.input.InputMethodManager r0 = r12.inputMethodManager
            android.view.inputmethod.CursorAnchorInfo$Builder r1 = r12.builder
            androidx.compose.ui.text.input.TextFieldValue r2 = r12.textFieldValue
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            androidx.compose.ui.text.input.OffsetMapping r3 = r12.offsetMapping
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            androidx.compose.ui.text.TextLayoutResult r4 = r12.textLayoutResult
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            android.graphics.Matrix r5 = r12.androidMatrix
            androidx.compose.ui.geometry.Rect r6 = r12.innerTextFieldBounds
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            androidx.compose.ui.geometry.Rect r7 = r12.decorationBoxBounds
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            boolean r8 = r12.includeInsertionMarker
            boolean r9 = r12.includeCharacterBounds
            boolean r10 = r12.includeEditorBounds
            boolean r11 = r12.includeLineBounds
            android.view.inputmethod.CursorAnchorInfo r1 = androidx.compose.ui.text.input.CursorAnchorInfoBuilder_androidKt.build(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r0.updateCursorAnchorInfo(r1)
            r0 = 0
            r12.hasPendingImmediateRequest = r0
            return
    }

    public final void invalidate() {
            r3 = this;
            java.lang.Object r0 = r3.lock
            monitor-enter(r0)
            r1 = 0
            r3.textFieldValue = r1     // Catch: java.lang.Throwable -> L18
            r3.offsetMapping = r1     // Catch: java.lang.Throwable -> L18
            r3.textLayoutResult = r1     // Catch: java.lang.Throwable -> L18
            androidx.compose.ui.text.input.CursorAnchorInfoController$invalidate$1$1 r2 = androidx.compose.ui.text.input.CursorAnchorInfoController$invalidate$1$1.INSTANCE     // Catch: java.lang.Throwable -> L18
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2     // Catch: java.lang.Throwable -> L18
            r3.textFieldToRootTransform = r2     // Catch: java.lang.Throwable -> L18
            r3.innerTextFieldBounds = r1     // Catch: java.lang.Throwable -> L18
            r3.decorationBoxBounds = r1     // Catch: java.lang.Throwable -> L18
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L18
            monitor-exit(r0)
            return
        L18:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    public final void requestUpdate(boolean r2, boolean r3, boolean r4, boolean r5, boolean r6, boolean r7) {
            r1 = this;
            java.lang.Object r0 = r1.lock
            monitor-enter(r0)
            r1.includeInsertionMarker = r4     // Catch: java.lang.Throwable -> L1d
            r1.includeCharacterBounds = r5     // Catch: java.lang.Throwable -> L1d
            r1.includeEditorBounds = r6     // Catch: java.lang.Throwable -> L1d
            r1.includeLineBounds = r7     // Catch: java.lang.Throwable -> L1d
            if (r2 == 0) goto L17
            r2 = 1
            r1.hasPendingImmediateRequest = r2     // Catch: java.lang.Throwable -> L1d
            androidx.compose.ui.text.input.TextFieldValue r2 = r1.textFieldValue     // Catch: java.lang.Throwable -> L1d
            if (r2 == 0) goto L17
            r1.updateCursorAnchorInfo()     // Catch: java.lang.Throwable -> L1d
        L17:
            r1.monitorEnabled = r3     // Catch: java.lang.Throwable -> L1d
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r0)
            return
        L1d:
            r2 = move-exception
            monitor-exit(r0)
            throw r2
    }

    public final void updateTextLayoutResult(androidx.compose.ui.text.input.TextFieldValue r2, androidx.compose.ui.text.input.OffsetMapping r3, androidx.compose.ui.text.TextLayoutResult r4, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.Matrix, kotlin.Unit> r5, androidx.compose.ui.geometry.Rect r6, androidx.compose.ui.geometry.Rect r7) {
            r1 = this;
            java.lang.Object r0 = r1.lock
            monitor-enter(r0)
            r1.textFieldValue = r2     // Catch: java.lang.Throwable -> L1e
            r1.offsetMapping = r3     // Catch: java.lang.Throwable -> L1e
            r1.textLayoutResult = r4     // Catch: java.lang.Throwable -> L1e
            r1.textFieldToRootTransform = r5     // Catch: java.lang.Throwable -> L1e
            r1.innerTextFieldBounds = r6     // Catch: java.lang.Throwable -> L1e
            r1.decorationBoxBounds = r7     // Catch: java.lang.Throwable -> L1e
            boolean r2 = r1.hasPendingImmediateRequest     // Catch: java.lang.Throwable -> L1e
            if (r2 != 0) goto L17
            boolean r2 = r1.monitorEnabled     // Catch: java.lang.Throwable -> L1e
            if (r2 == 0) goto L1a
        L17:
            r1.updateCursorAnchorInfo()     // Catch: java.lang.Throwable -> L1e
        L1a:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L1e
            monitor-exit(r0)
            return
        L1e:
            r2 = move-exception
            monitor-exit(r0)
            throw r2
    }
}
