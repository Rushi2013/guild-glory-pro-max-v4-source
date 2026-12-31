package androidx.compose.foundation.text.input.internal;
/* compiled from: LegacyCursorAnchorInfoController.android.kt */
@kotlin.Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0006\u0010 \u001a\u00020\u0005J6\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0010J\b\u0010$\u001a\u00020\u0005H\u0002J.\u0010%\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0017\u001a\u00020\u0004X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006&"}, d2 = {"Landroidx/compose/foundation/text/input/internal/LegacyCursorAnchorInfoController;", "", "localToScreen", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/Matrix;", "", "inputMethodManager", "Landroidx/compose/foundation/text/input/internal/InputMethodManager;", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/input/internal/InputMethodManager;)V", "androidMatrix", "Landroid/graphics/Matrix;", "builder", "Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "decorationBoxBounds", "Landroidx/compose/ui/geometry/Rect;", "hasPendingImmediateRequest", "", "includeCharacterBounds", "includeEditorBounds", "includeInsertionMarker", "includeLineBounds", "innerTextFieldBounds", "lock", "matrix", "[F", "monitorEnabled", "offsetMapping", "Landroidx/compose/ui/text/input/OffsetMapping;", "textFieldValue", "Landroidx/compose/ui/text/input/TextFieldValue;", "textLayoutResult", "Landroidx/compose/ui/text/TextLayoutResult;", "invalidate", "requestUpdate", "immediate", "monitor", "updateCursorAnchorInfo", "updateTextLayoutResult", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LegacyCursorAnchorInfoController {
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
    private final androidx.compose.foundation.text.input.internal.InputMethodManager inputMethodManager;
    private final kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.Matrix, kotlin.Unit> localToScreen;
    private final java.lang.Object lock;
    private final float[] matrix;
    private boolean monitorEnabled;
    private androidx.compose.ui.text.input.OffsetMapping offsetMapping;
    private androidx.compose.ui.text.input.TextFieldValue textFieldValue;
    private androidx.compose.ui.text.TextLayoutResult textLayoutResult;

    static {
            return
    }

    public LegacyCursorAnchorInfoController(kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.Matrix, kotlin.Unit> r1, androidx.compose.foundation.text.input.internal.InputMethodManager r2) {
            r0 = this;
            r0.<init>()
            r0.localToScreen = r1
            r0.inputMethodManager = r2
            java.lang.Object r1 = new java.lang.Object
            r1.<init>()
            r0.lock = r1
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
            androidx.compose.foundation.text.input.internal.InputMethodManager r0 = r12.inputMethodManager
            boolean r0 = r0.isActive()
            if (r0 != 0) goto L9
            return
        L9:
            float[] r0 = r12.matrix
            androidx.compose.ui.graphics.Matrix.m4080resetimpl(r0)
            kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.Matrix, kotlin.Unit> r0 = r12.localToScreen
            float[] r1 = r12.matrix
            androidx.compose.ui.graphics.Matrix r1 = androidx.compose.ui.graphics.Matrix.m4069boximpl(r1)
            r0.invoke(r1)
            float[] r0 = r12.matrix
            androidx.compose.ui.geometry.Rect r1 = r12.decorationBoxBounds
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            float r1 = r1.getLeft()
            float r1 = -r1
            androidx.compose.ui.geometry.Rect r2 = r12.decorationBoxBounds
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            float r2 = r2.getTop()
            float r2 = -r2
            r3 = 0
            androidx.compose.ui.graphics.Matrix.m4090translateimpl(r0, r1, r2, r3)
            android.graphics.Matrix r0 = r12.androidMatrix
            float[] r1 = r12.matrix
            androidx.compose.ui.graphics.AndroidMatrixConversions_androidKt.m3710setFromEL8BTi8(r0, r1)
            androidx.compose.foundation.text.input.internal.InputMethodManager r0 = r12.inputMethodManager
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
            android.view.inputmethod.CursorAnchorInfo r1 = androidx.compose.foundation.text.input.internal.LegacyCursorAnchorInfoBuilder_androidKt.build(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r0.updateCursorAnchorInfo(r1)
            r0 = 0
            r12.hasPendingImmediateRequest = r0
            return
    }

    public final void invalidate() {
            r2 = this;
            java.lang.Object r0 = r2.lock
            monitor-enter(r0)
            r1 = 0
            r2.textFieldValue = r1     // Catch: java.lang.Throwable -> L12
            r2.offsetMapping = r1     // Catch: java.lang.Throwable -> L12
            r2.textLayoutResult = r1     // Catch: java.lang.Throwable -> L12
            r2.innerTextFieldBounds = r1     // Catch: java.lang.Throwable -> L12
            r2.decorationBoxBounds = r1     // Catch: java.lang.Throwable -> L12
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L12
            monitor-exit(r0)
            return
        L12:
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

    public final void updateTextLayoutResult(androidx.compose.ui.text.input.TextFieldValue r2, androidx.compose.ui.text.input.OffsetMapping r3, androidx.compose.ui.text.TextLayoutResult r4, androidx.compose.ui.geometry.Rect r5, androidx.compose.ui.geometry.Rect r6) {
            r1 = this;
            java.lang.Object r0 = r1.lock
            monitor-enter(r0)
            r1.textFieldValue = r2     // Catch: java.lang.Throwable -> L1c
            r1.offsetMapping = r3     // Catch: java.lang.Throwable -> L1c
            r1.textLayoutResult = r4     // Catch: java.lang.Throwable -> L1c
            r1.innerTextFieldBounds = r5     // Catch: java.lang.Throwable -> L1c
            r1.decorationBoxBounds = r6     // Catch: java.lang.Throwable -> L1c
            boolean r2 = r1.hasPendingImmediateRequest     // Catch: java.lang.Throwable -> L1c
            if (r2 != 0) goto L15
            boolean r2 = r1.monitorEnabled     // Catch: java.lang.Throwable -> L1c
            if (r2 == 0) goto L18
        L15:
            r1.updateCursorAnchorInfo()     // Catch: java.lang.Throwable -> L1c
        L18:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L1c
            monitor-exit(r0)
            return
        L1c:
            r2 = move-exception
            monitor-exit(r0)
            throw r2
    }
}
