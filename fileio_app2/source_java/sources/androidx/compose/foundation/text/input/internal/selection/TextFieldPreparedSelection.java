package androidx.compose.foundation.text.input.internal.selection;
/* compiled from: TextPreparedSelection.kt */
@kotlin.Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b*\b\u0000\u0018\u0000 P2\u00020\u0001:\u0001PB/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ,\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u001b\u001a\u00020\u00072\u0017\u0010\u001c\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u001e0\u001d¢\u0006\u0002\b\u001fH\u0082\bJ\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020!H\u0002J\u001f\u0010#\u001a\u00020\u00002\u0017\u0010$\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u001e0\u001d¢\u0006\u0002\b\u001fJ\u001f\u0010%\u001a\u00020\u00002\u0017\u0010$\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u001e0\u001d¢\u0006\u0002\b\u001fJ\u0019\u0010&\u001a\u00020\u001e2\u000e\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120'H\u0086\bJ\u0006\u0010(\u001a\u00020\u0000J\u0006\u0010)\u001a\u00020!J\u0006\u0010*\u001a\u00020!J\u0006\u0010+\u001a\u00020!J\u0006\u0010,\u001a\u00020!J\u0006\u0010-\u001a\u00020!J\u0006\u0010.\u001a\u00020!J\b\u0010/\u001a\u00020\u0007H\u0002J\u0010\u00100\u001a\u00020!2\u0006\u00101\u001a\u00020!H\u0002J\u0006\u00102\u001a\u00020\u0000J\u0006\u00103\u001a\u00020\u0000J\u0006\u00104\u001a\u00020\u0000J\u0006\u00105\u001a\u00020\u0000J\b\u00106\u001a\u00020\u0000H\u0002J\u0006\u00107\u001a\u00020\u0000J\b\u00108\u001a\u00020\u0000H\u0002J\b\u00109\u001a\u00020\u0000H\u0002J\u0006\u0010:\u001a\u00020\u0000J\b\u0010;\u001a\u00020\u0000H\u0002J\u0006\u0010<\u001a\u00020\u0000J\u0006\u0010=\u001a\u00020\u0000J\u0006\u0010>\u001a\u00020\u0000J\u0006\u0010?\u001a\u00020\u0000J\u0006\u0010@\u001a\u00020\u0000J\u0006\u0010A\u001a\u00020\u0000J\u0006\u0010B\u001a\u00020\u0000J\u0006\u0010C\u001a\u00020\u0000J\u0006\u0010D\u001a\u00020\u0000J\u0006\u0010E\u001a\u00020\u0000J\u0006\u0010F\u001a\u00020\u0000J\u0006\u0010G\u001a\u00020\u0000J\u0010\u0010H\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020!H\u0002J\u0016\u0010I\u001a\u00020!*\u00020\u00052\b\b\u0002\u0010J\u001a\u00020!H\u0002J\u0016\u0010K\u001a\u00020!*\u00020\u00052\b\b\u0002\u0010J\u001a\u00020!H\u0002J\u0017\u0010L\u001a\u00020!*\u00020\u00052\b\b\u0002\u0010J\u001a\u00020!H\u0082\u0010J\u0017\u0010M\u001a\u00020!*\u00020\u00052\b\b\u0002\u0010J\u001a\u00020!H\u0082\u0010J\u0014\u0010N\u001a\u00020!*\u00020\u00052\u0006\u0010O\u001a\u00020!H\u0002R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0011\u001a\u00020\u0012X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006Q"}, d2 = {"Landroidx/compose/foundation/text/input/internal/selection/TextFieldPreparedSelection;", "", "state", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "textLayoutResult", "Landroidx/compose/ui/text/TextLayoutResult;", "isFromSoftKeyboard", "", "visibleTextLayoutHeight", "", "textPreparedSelectionState", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldPreparedSelectionState;", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroidx/compose/ui/text/TextLayoutResult;ZFLandroidx/compose/foundation/text/input/internal/selection/TextFieldPreparedSelectionState;)V", "initialValue", "Landroidx/compose/foundation/text/input/TextFieldCharSequence;", "getInitialValue", "()Landroidx/compose/foundation/text/input/TextFieldCharSequence;", "selection", "Landroidx/compose/ui/text/TextRange;", "getSelection-d9O1mEE", "()J", "setSelection-5zc-tL8", "(J)V", "J", "text", "", "applyIfNotEmpty", "resetCachedX", "block", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "charOffset", "", "offset", "collapseLeftOr", "or", "collapseRightOr", "deleteIfSelectedOr", "Lkotlin/Function0;", "deselect", "getLineEndByOffset", "getLineStartByOffset", "getNextCharacterIndex", "getNextWordOffset", "getPrecedingCharacterIndex", "getPreviousWordOffset", "isLtr", "jumpByPagesOffset", "pagesAmount", "moveCursorDownByLine", "moveCursorDownByPage", "moveCursorLeft", "moveCursorLeftByWord", "moveCursorNext", "moveCursorNextByParagraph", "moveCursorNextByWord", "moveCursorPrev", "moveCursorPrevByParagraph", "moveCursorPrevByWord", "moveCursorRight", "moveCursorRightByWord", "moveCursorToEnd", "moveCursorToHome", "moveCursorToLineEnd", "moveCursorToLineLeftSide", "moveCursorToLineRightSide", "moveCursorToLineStart", "moveCursorUpByLine", "moveCursorUpByPage", "selectAll", "selectMovement", "setCursor", "getLineEndByOffsetForLayout", "currentOffset", "getLineStartByOffsetForLayout", "getNextWordOffsetForLayout", "getPrevWordOffsetForLayout", "jumpByLinesOffset", "linesAmount", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextFieldPreparedSelection {
    public static final int $stable = 0;
    public static final androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection.Companion Companion = null;
    public static final int NoCharacterFound = -1;
    private final androidx.compose.foundation.text.input.TextFieldCharSequence initialValue;
    private final boolean isFromSoftKeyboard;
    private long selection;
    private final androidx.compose.foundation.text.input.internal.TransformedTextFieldState state;
    private final java.lang.String text;
    private final androidx.compose.ui.text.TextLayoutResult textLayoutResult;
    private final androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelectionState textPreparedSelectionState;
    private final float visibleTextLayoutHeight;

    /* compiled from: TextPreparedSelection.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Landroidx/compose/foundation/text/input/internal/selection/TextFieldPreparedSelection$Companion;", "", "()V", "NoCharacterFound", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }
    }

    static {
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection$Companion r0 = new androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection.Companion = r0
            r0 = 8
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection.$stable = r0
            return
    }

    public TextFieldPreparedSelection(androidx.compose.foundation.text.input.internal.TransformedTextFieldState r1, androidx.compose.ui.text.TextLayoutResult r2, boolean r3, float r4, androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelectionState r5) {
            r0 = this;
            r0.<init>()
            r0.state = r1
            r0.textLayoutResult = r2
            r0.isFromSoftKeyboard = r3
            r0.visibleTextLayoutHeight = r4
            r0.textPreparedSelectionState = r5
            androidx.compose.runtime.snapshots.Snapshot$Companion r2 = androidx.compose.runtime.snapshots.Snapshot.Companion
            androidx.compose.runtime.snapshots.Snapshot r3 = r2.getCurrentThreadSnapshot()
            if (r3 == 0) goto L1a
            kotlin.jvm.functions.Function1 r4 = r3.getReadObserver()
            goto L1b
        L1a:
            r4 = 0
        L1b:
            androidx.compose.runtime.snapshots.Snapshot r5 = r2.makeCurrentNonObservable(r3)
            androidx.compose.foundation.text.input.TextFieldCharSequence r1 = r1.getVisualText()     // Catch: java.lang.Throwable -> L35
            r2.restoreNonObservable(r3, r5, r4)
            r0.initialValue = r1
            long r2 = r1.m1108getSelectiond9O1mEE()
            r0.selection = r2
            java.lang.String r1 = r1.toString()
            r0.text = r1
            return
        L35:
            r1 = move-exception
            r2.restoreNonObservable(r3, r5, r4)
            throw r1
    }

    public static final /* synthetic */ androidx.compose.foundation.text.input.internal.TransformedTextFieldState access$getState$p(androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection r0) {
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r0 = r0.state
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getText$p(androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection r0) {
            java.lang.String r0 = r0.text
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelectionState access$getTextPreparedSelectionState$p(androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection r0) {
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelectionState r0 = r0.textPreparedSelectionState
            return r0
    }

    public static final /* synthetic */ boolean access$isFromSoftKeyboard$p(androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection r0) {
            boolean r0 = r0.isFromSoftKeyboard
            return r0
    }

    private final androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection applyIfNotEmpty(boolean r1, kotlin.jvm.functions.Function1<? super androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection, kotlin.Unit> r2) {
            r0 = this;
            if (r1 == 0) goto L9
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelectionState r1 = access$getTextPreparedSelectionState$p(r0)
            r1.resetCachedX()
        L9:
            java.lang.String r1 = access$getText$p(r0)
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            int r1 = r1.length()
            if (r1 <= 0) goto L18
            r2.invoke(r0)
        L18:
            return r0
    }

    static /* synthetic */ androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection applyIfNotEmpty$default(androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection r0, boolean r1, kotlin.jvm.functions.Function1 r2, int r3, java.lang.Object r4) {
            r4 = 1
            r3 = r3 & r4
            if (r3 == 0) goto L5
            r1 = r4
        L5:
            if (r1 == 0) goto Le
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelectionState r1 = access$getTextPreparedSelectionState$p(r0)
            r1.resetCachedX()
        Le:
            java.lang.String r1 = access$getText$p(r0)
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            int r1 = r1.length()
            if (r1 <= 0) goto L1d
            r2.invoke(r0)
        L1d:
            return r0
    }

    private final int charOffset(int r2) {
            r1 = this;
            java.lang.String r0 = r1.text
            int r0 = r0.length()
            int r0 = r0 + (-1)
            int r2 = kotlin.ranges.RangesKt.coerceAtMost(r2, r0)
            return r2
    }

    private final int getLineEndByOffsetForLayout(androidx.compose.ui.text.TextLayoutResult r2, int r3) {
            r1 = this;
            int r3 = r2.getLineForOffset(r3)
            r0 = 1
            int r2 = r2.getLineEnd(r3, r0)
            return r2
    }

    static /* synthetic */ int getLineEndByOffsetForLayout$default(androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection r0, androidx.compose.ui.text.TextLayoutResult r1, int r2, int r3, java.lang.Object r4) {
            r3 = r3 & 1
            if (r3 == 0) goto La
            long r2 = r0.selection
            int r2 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r2)
        La:
            int r0 = r0.getLineEndByOffsetForLayout(r1, r2)
            return r0
    }

    private final int getLineStartByOffsetForLayout(androidx.compose.ui.text.TextLayoutResult r1, int r2) {
            r0 = this;
            int r2 = r1.getLineForOffset(r2)
            int r1 = r1.getLineStart(r2)
            return r1
    }

    static /* synthetic */ int getLineStartByOffsetForLayout$default(androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection r0, androidx.compose.ui.text.TextLayoutResult r1, int r2, int r3, java.lang.Object r4) {
            r3 = r3 & 1
            if (r3 == 0) goto La
            long r2 = r0.selection
            int r2 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r2)
        La:
            int r0 = r0.getLineStartByOffsetForLayout(r1, r2)
            return r0
    }

    private final int getNextWordOffsetForLayout(androidx.compose.ui.text.TextLayoutResult r4, int r5) {
            r3 = this;
        L0:
            androidx.compose.foundation.text.input.TextFieldCharSequence r0 = r3.initialValue
            int r0 = r0.length()
            if (r5 < r0) goto Lf
            androidx.compose.foundation.text.input.TextFieldCharSequence r4 = r3.initialValue
            int r4 = r4.length()
            return r4
        Lf:
            int r0 = r3.charOffset(r5)
            long r0 = r4.m5758getWordBoundaryjx7JFs(r0)
            int r2 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r0)
            if (r2 > r5) goto L20
            int r5 = r5 + 1
            goto L0
        L20:
            int r4 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r0)
            return r4
    }

    static /* synthetic */ int getNextWordOffsetForLayout$default(androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection r0, androidx.compose.ui.text.TextLayoutResult r1, int r2, int r3, java.lang.Object r4) {
            r3 = r3 & 1
            if (r3 == 0) goto La
            long r2 = r0.selection
            int r2 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r2)
        La:
            int r0 = r0.getNextWordOffsetForLayout(r1, r2)
            return r0
    }

    private final int getPrevWordOffsetForLayout(androidx.compose.ui.text.TextLayoutResult r4, int r5) {
            r3 = this;
        L0:
            if (r5 > 0) goto L4
            r4 = 0
            return r4
        L4:
            int r0 = r3.charOffset(r5)
            long r0 = r4.m5758getWordBoundaryjx7JFs(r0)
            int r2 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r0)
            if (r2 < r5) goto L15
            int r5 = r5 + (-1)
            goto L0
        L15:
            int r4 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r0)
            return r4
    }

    static /* synthetic */ int getPrevWordOffsetForLayout$default(androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection r0, androidx.compose.ui.text.TextLayoutResult r1, int r2, int r3, java.lang.Object r4) {
            r3 = r3 & 1
            if (r3 == 0) goto La
            long r2 = r0.selection
            int r2 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r2)
        La:
            int r0 = r0.getPrevWordOffsetForLayout(r1, r2)
            return r0
    }

    private final boolean isLtr() {
            r4 = this;
            androidx.compose.ui.text.TextLayoutResult r0 = r4.textLayoutResult
            r1 = 1
            if (r0 == 0) goto L18
            long r2 = r4.selection
            int r2 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r2)
            androidx.compose.ui.text.style.ResolvedTextDirection r0 = r0.getParagraphDirection(r2)
            if (r0 != 0) goto L12
            goto L18
        L12:
            androidx.compose.ui.text.style.ResolvedTextDirection r2 = androidx.compose.ui.text.style.ResolvedTextDirection.Ltr
            if (r0 != r2) goto L17
            goto L18
        L17:
            r1 = 0
        L18:
            return r1
    }

    private final int jumpByLinesOffset(androidx.compose.ui.text.TextLayoutResult r5, int r6) {
            r4 = this;
            long r0 = r4.selection
            int r0 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r0)
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelectionState r1 = r4.textPreparedSelectionState
            float r1 = r1.getCachedX()
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 == 0) goto L1f
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelectionState r1 = r4.textPreparedSelectionState
            androidx.compose.ui.geometry.Rect r2 = r5.getCursorRect(r0)
            float r2 = r2.getLeft()
            r1.setCachedX(r2)
        L1f:
            int r0 = r5.getLineForOffset(r0)
            int r0 = r0 + r6
            if (r0 >= 0) goto L28
            r5 = 0
            return r5
        L28:
            int r6 = r5.getLineCount()
            if (r0 < r6) goto L35
            java.lang.String r5 = r4.text
            int r5 = r5.length()
            return r5
        L35:
            float r6 = r5.getLineBottom(r0)
            r1 = 1
            float r2 = (float) r1
            float r6 = r6 - r2
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelectionState r2 = r4.textPreparedSelectionState
            float r2 = r2.getCachedX()
            boolean r3 = r4.isLtr()
            if (r3 == 0) goto L50
            float r3 = r5.getLineRight(r0)
            int r3 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r3 >= 0) goto L5e
        L50:
            boolean r3 = r4.isLtr()
            if (r3 != 0) goto L63
            float r3 = r5.getLineLeft(r0)
            int r3 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r3 > 0) goto L63
        L5e:
            int r5 = r5.getLineEnd(r0, r1)
            return r5
        L63:
            long r0 = androidx.compose.ui.geometry.OffsetKt.Offset(r2, r6)
            int r5 = r5.m5756getOffsetForPositionk4lQ0M(r0)
            return r5
    }

    private final int jumpByPagesOffset(int r4) {
            r3 = this;
            androidx.compose.foundation.text.input.TextFieldCharSequence r0 = r3.initialValue
            long r0 = r0.m1108getSelectiond9O1mEE()
            int r0 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r0)
            androidx.compose.ui.text.TextLayoutResult r1 = r3.textLayoutResult
            if (r1 == 0) goto L62
            float r1 = r3.visibleTextLayoutHeight
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 == 0) goto L17
            goto L62
        L17:
            androidx.compose.ui.text.TextLayoutResult r1 = r3.textLayoutResult
            androidx.compose.ui.geometry.Rect r0 = r1.getCursorRect(r0)
            float r1 = r3.visibleTextLayoutHeight
            float r4 = (float) r4
            float r1 = r1 * r4
            r4 = 0
            androidx.compose.ui.geometry.Rect r4 = r0.translate(r4, r1)
            androidx.compose.ui.text.TextLayoutResult r0 = r3.textLayoutResult
            float r1 = r4.getTop()
            int r0 = r0.getLineForVerticalPosition(r1)
            androidx.compose.ui.text.TextLayoutResult r1 = r3.textLayoutResult
            float r0 = r1.getLineBottom(r0)
            float r1 = r4.getTop()
            float r1 = r1 - r0
            float r1 = java.lang.Math.abs(r1)
            float r2 = r4.getBottom()
            float r2 = r2 - r0
            float r0 = java.lang.Math.abs(r2)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L57
            androidx.compose.ui.text.TextLayoutResult r0 = r3.textLayoutResult
            long r1 = r4.m3634getTopLeftF1C5BW0()
            int r4 = r0.m5756getOffsetForPositionk4lQ0M(r1)
            goto L61
        L57:
            androidx.compose.ui.text.TextLayoutResult r0 = r3.textLayoutResult
            long r1 = r4.m3627getBottomLeftF1C5BW0()
            int r4 = r0.m5756getOffsetForPositionk4lQ0M(r1)
        L61:
            return r4
        L62:
            return r0
    }

    private final androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection moveCursorNext() {
            r4 = this;
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelectionState r0 = access$getTextPreparedSelectionState$p(r4)
            r0.resetCachedX()
            java.lang.String r0 = access$getText$p(r4)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L2a
            r0 = r4
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection r0 = (androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection) r0
            long r0 = r4.selection
            int r0 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r0)
            java.lang.String r1 = r4.text
            r2 = 1
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r3 = r4.state
            int r1 = androidx.compose.foundation.text.input.internal.selection.TextPreparedSelectionKt.calculateAdjacentCursorPosition(r1, r0, r2, r3)
            if (r1 == r0) goto L2a
            r4.setCursor(r1)
        L2a:
            return r4
    }

    private final androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection moveCursorNextByWord() {
            r1 = this;
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelectionState r0 = access$getTextPreparedSelectionState$p(r1)
            r0.resetCachedX()
            java.lang.String r0 = access$getText$p(r1)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L1d
            r0 = r1
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection r0 = (androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection) r0
            int r0 = r1.getNextWordOffset()
            r1.setCursor(r0)
        L1d:
            return r1
    }

    private final androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection moveCursorPrev() {
            r4 = this;
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelectionState r0 = access$getTextPreparedSelectionState$p(r4)
            r0.resetCachedX()
            java.lang.String r0 = access$getText$p(r4)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L2a
            r0 = r4
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection r0 = (androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection) r0
            long r0 = r4.selection
            int r0 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r0)
            java.lang.String r1 = r4.text
            r2 = 0
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r3 = r4.state
            int r1 = androidx.compose.foundation.text.input.internal.selection.TextPreparedSelectionKt.calculateAdjacentCursorPosition(r1, r0, r2, r3)
            if (r1 == r0) goto L2a
            r4.setCursor(r1)
        L2a:
            return r4
    }

    private final androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection moveCursorPrevByWord() {
            r1 = this;
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelectionState r0 = access$getTextPreparedSelectionState$p(r1)
            r0.resetCachedX()
            java.lang.String r0 = access$getText$p(r1)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L1d
            r0 = r1
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection r0 = (androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection) r0
            int r0 = r1.getPreviousWordOffset()
            r1.setCursor(r0)
        L1d:
            return r1
    }

    private final void setCursor(int r3) {
            r2 = this;
            long r0 = androidx.compose.ui.text.TextRangeKt.TextRange(r3, r3)
            r2.selection = r0
            return
    }

    public final androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection collapseLeftOr(kotlin.jvm.functions.Function1<? super androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection, kotlin.Unit> r3) {
            r2 = this;
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelectionState r0 = access$getTextPreparedSelectionState$p(r2)
            r0.resetCachedX()
            java.lang.String r0 = access$getText$p(r2)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L3b
            r0 = r2
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection r0 = (androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection) r0
            long r0 = r2.selection
            boolean r0 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r0)
            if (r0 == 0) goto L22
            r3.invoke(r2)
            goto L3b
        L22:
            boolean r3 = r2.isLtr()
            if (r3 == 0) goto L32
            long r0 = r2.selection
            int r3 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r0)
            r2.setCursor(r3)
            goto L3b
        L32:
            long r0 = r2.selection
            int r3 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r0)
            r2.setCursor(r3)
        L3b:
            return r2
    }

    public final androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection collapseRightOr(kotlin.jvm.functions.Function1<? super androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection, kotlin.Unit> r3) {
            r2 = this;
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelectionState r0 = access$getTextPreparedSelectionState$p(r2)
            r0.resetCachedX()
            java.lang.String r0 = access$getText$p(r2)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L3b
            r0 = r2
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection r0 = (androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection) r0
            long r0 = r2.selection
            boolean r0 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r0)
            if (r0 == 0) goto L22
            r3.invoke(r2)
            goto L3b
        L22:
            boolean r3 = r2.isLtr()
            if (r3 == 0) goto L32
            long r0 = r2.selection
            int r3 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r0)
            r2.setCursor(r3)
            goto L3b
        L32:
            long r0 = r2.selection
            int r3 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r0)
            r2.setCursor(r3)
        L3b:
            return r2
    }

    public final void deleteIfSelectedOr(kotlin.jvm.functions.Function0<androidx.compose.ui.text.TextRange> r11) {
            r10 = this;
            long r0 = r10.m1254getSelectiond9O1mEE()
            boolean r0 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r0)
            java.lang.String r1 = ""
            if (r0 != 0) goto L24
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r2 = access$getState$p(r10)
            r3 = r1
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            long r4 = r10.m1254getSelectiond9O1mEE()
            boolean r11 = access$isFromSoftKeyboard$p(r10)
            r7 = r11 ^ 1
            r8 = 4
            r9 = 0
            r6 = 0
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState.m1226replaceTextM8tDOmk$default(r2, r3, r4, r6, r7, r8, r9)
            goto L43
        L24:
            java.lang.Object r11 = r11.invoke()
            androidx.compose.ui.text.TextRange r11 = (androidx.compose.ui.text.TextRange) r11
            if (r11 == 0) goto L43
            long r4 = r11.m5788unboximpl()
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r2 = access$getState$p(r10)
            r3 = r1
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            boolean r11 = access$isFromSoftKeyboard$p(r10)
            r7 = r11 ^ 1
            r8 = 4
            r9 = 0
            r6 = 0
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState.m1226replaceTextM8tDOmk$default(r2, r3, r4, r6, r7, r8, r9)
        L43:
            return
    }

    public final androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection deselect() {
            r2 = this;
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelectionState r0 = access$getTextPreparedSelectionState$p(r2)
            r0.resetCachedX()
            java.lang.String r0 = access$getText$p(r2)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L1f
            r0 = r2
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection r0 = (androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection) r0
            long r0 = r2.selection
            int r0 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r0)
            r2.setCursor(r0)
        L1f:
            return r2
    }

    public final androidx.compose.foundation.text.input.TextFieldCharSequence getInitialValue() {
            r1 = this;
            androidx.compose.foundation.text.input.TextFieldCharSequence r0 = r1.initialValue
            return r0
    }

    public final int getLineEndByOffset() {
            r4 = this;
            androidx.compose.ui.text.TextLayoutResult r0 = r4.textLayoutResult
            if (r0 == 0) goto Lc
            r1 = 1
            r2 = 0
            r3 = 0
            int r0 = getLineEndByOffsetForLayout$default(r4, r0, r3, r1, r2)
            goto L12
        Lc:
            java.lang.String r0 = r4.text
            int r0 = r0.length()
        L12:
            return r0
    }

    public final int getLineStartByOffset() {
            r4 = this;
            androidx.compose.ui.text.TextLayoutResult r0 = r4.textLayoutResult
            r1 = 0
            if (r0 == 0) goto Lb
            r2 = 1
            r3 = 0
            int r1 = getLineStartByOffsetForLayout$default(r4, r0, r1, r2, r3)
        Lb:
            return r1
    }

    public final int getNextCharacterIndex() {
            r3 = this;
            java.lang.String r0 = r3.text
            long r1 = r3.selection
            int r1 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r1)
            int r0 = androidx.compose.foundation.text.StringHelpers_androidKt.findFollowingBreak(r0, r1)
            return r0
    }

    public final int getNextWordOffset() {
            r4 = this;
            androidx.compose.ui.text.TextLayoutResult r0 = r4.textLayoutResult
            if (r0 == 0) goto Lc
            r1 = 1
            r2 = 0
            r3 = 0
            int r0 = getNextWordOffsetForLayout$default(r4, r0, r3, r1, r2)
            goto L12
        Lc:
            java.lang.String r0 = r4.text
            int r0 = r0.length()
        L12:
            return r0
    }

    public final int getPrecedingCharacterIndex() {
            r3 = this;
            java.lang.String r0 = r3.text
            long r1 = r3.selection
            int r1 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r1)
            int r0 = androidx.compose.foundation.text.StringHelpers_androidKt.findPrecedingBreak(r0, r1)
            return r0
    }

    public final int getPreviousWordOffset() {
            r4 = this;
            androidx.compose.ui.text.TextLayoutResult r0 = r4.textLayoutResult
            r1 = 0
            if (r0 == 0) goto Lb
            r2 = 1
            r3 = 0
            int r1 = getPrevWordOffsetForLayout$default(r4, r0, r1, r2, r3)
        Lb:
            return r1
    }

    /* renamed from: getSelection-d9O1mEE  reason: not valid java name */
    public final long m1254getSelectiond9O1mEE() {
            r2 = this;
            long r0 = r2.selection
            return r0
    }

    public final androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection moveCursorDownByLine() {
            r2 = this;
            androidx.compose.ui.text.TextLayoutResult r0 = r2.textLayoutResult
            if (r0 != 0) goto L5
            return r2
        L5:
            java.lang.String r0 = access$getText$p(r2)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L21
            r0 = r2
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection r0 = (androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection) r0
            androidx.compose.ui.text.TextLayoutResult r0 = r2.textLayoutResult
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r1 = 1
            int r0 = r2.jumpByLinesOffset(r0, r1)
            r2.setCursor(r0)
        L21:
            return r2
    }

    public final androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection moveCursorDownByPage() {
            r1 = this;
            java.lang.String r0 = access$getText$p(r1)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L17
            r0 = r1
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection r0 = (androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection) r0
            r0 = 1
            int r0 = r1.jumpByPagesOffset(r0)
            r1.setCursor(r0)
        L17:
            return r1
    }

    public final androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection moveCursorLeft() {
            r1 = this;
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelectionState r0 = access$getTextPreparedSelectionState$p(r1)
            r0.resetCachedX()
            java.lang.String r0 = access$getText$p(r1)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L23
            r0 = r1
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection r0 = (androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection) r0
            boolean r0 = r1.isLtr()
            if (r0 == 0) goto L20
            r1.moveCursorPrev()
            goto L23
        L20:
            r1.moveCursorNext()
        L23:
            return r1
    }

    public final androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection moveCursorLeftByWord() {
            r1 = this;
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelectionState r0 = access$getTextPreparedSelectionState$p(r1)
            r0.resetCachedX()
            java.lang.String r0 = access$getText$p(r1)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L23
            r0 = r1
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection r0 = (androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection) r0
            boolean r0 = r1.isLtr()
            if (r0 == 0) goto L20
            r1.moveCursorPrevByWord()
            goto L23
        L20:
            r1.moveCursorNextByWord()
        L23:
            return r1
    }

    public final androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection moveCursorNextByParagraph() {
            r3 = this;
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelectionState r0 = access$getTextPreparedSelectionState$p(r3)
            r0.resetCachedX()
            java.lang.String r0 = access$getText$p(r3)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L41
            r0 = r3
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection r0 = (androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection) r0
            java.lang.String r0 = r3.text
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            long r1 = r3.selection
            int r1 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r1)
            int r0 = androidx.compose.foundation.text.StringHelpersKt.findParagraphEnd(r0, r1)
            long r1 = r3.selection
            int r1 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r1)
            if (r0 != r1) goto L3e
            java.lang.String r1 = r3.text
            int r1 = r1.length()
            if (r0 == r1) goto L3e
            java.lang.String r1 = r3.text
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            int r0 = r0 + 1
            int r0 = androidx.compose.foundation.text.StringHelpersKt.findParagraphEnd(r1, r0)
        L3e:
            r3.setCursor(r0)
        L41:
            return r3
    }

    public final androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection moveCursorPrevByParagraph() {
            r3 = this;
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelectionState r0 = access$getTextPreparedSelectionState$p(r3)
            r0.resetCachedX()
            java.lang.String r0 = access$getText$p(r3)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L3b
            r0 = r3
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection r0 = (androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection) r0
            java.lang.String r0 = r3.text
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            long r1 = r3.selection
            int r1 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r1)
            int r0 = androidx.compose.foundation.text.StringHelpersKt.findParagraphStart(r0, r1)
            long r1 = r3.selection
            int r1 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r1)
            if (r0 != r1) goto L38
            if (r0 == 0) goto L38
            java.lang.String r1 = r3.text
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            int r0 = r0 + (-1)
            int r0 = androidx.compose.foundation.text.StringHelpersKt.findParagraphStart(r1, r0)
        L38:
            r3.setCursor(r0)
        L3b:
            return r3
    }

    public final androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection moveCursorRight() {
            r1 = this;
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelectionState r0 = access$getTextPreparedSelectionState$p(r1)
            r0.resetCachedX()
            java.lang.String r0 = access$getText$p(r1)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L23
            r0 = r1
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection r0 = (androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection) r0
            boolean r0 = r1.isLtr()
            if (r0 == 0) goto L20
            r1.moveCursorNext()
            goto L23
        L20:
            r1.moveCursorPrev()
        L23:
            return r1
    }

    public final androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection moveCursorRightByWord() {
            r1 = this;
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelectionState r0 = access$getTextPreparedSelectionState$p(r1)
            r0.resetCachedX()
            java.lang.String r0 = access$getText$p(r1)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L23
            r0 = r1
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection r0 = (androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection) r0
            boolean r0 = r1.isLtr()
            if (r0 == 0) goto L20
            r1.moveCursorNextByWord()
            goto L23
        L20:
            r1.moveCursorPrevByWord()
        L23:
            return r1
    }

    public final androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection moveCursorToEnd() {
            r1 = this;
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelectionState r0 = access$getTextPreparedSelectionState$p(r1)
            r0.resetCachedX()
            java.lang.String r0 = access$getText$p(r1)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L1f
            r0 = r1
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection r0 = (androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection) r0
            java.lang.String r0 = r1.text
            int r0 = r0.length()
            r1.setCursor(r0)
        L1f:
            return r1
    }

    public final androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection moveCursorToHome() {
            r1 = this;
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelectionState r0 = access$getTextPreparedSelectionState$p(r1)
            r0.resetCachedX()
            java.lang.String r0 = access$getText$p(r1)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L1a
            r0 = r1
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection r0 = (androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection) r0
            r0 = 0
            r1.setCursor(r0)
        L1a:
            return r1
    }

    public final androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection moveCursorToLineEnd() {
            r1 = this;
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelectionState r0 = access$getTextPreparedSelectionState$p(r1)
            r0.resetCachedX()
            java.lang.String r0 = access$getText$p(r1)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L1d
            r0 = r1
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection r0 = (androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection) r0
            int r0 = r1.getLineEndByOffset()
            r1.setCursor(r0)
        L1d:
            return r1
    }

    public final androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection moveCursorToLineLeftSide() {
            r1 = this;
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelectionState r0 = access$getTextPreparedSelectionState$p(r1)
            r0.resetCachedX()
            java.lang.String r0 = access$getText$p(r1)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L23
            r0 = r1
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection r0 = (androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection) r0
            boolean r0 = r1.isLtr()
            if (r0 == 0) goto L20
            r1.moveCursorToLineStart()
            goto L23
        L20:
            r1.moveCursorToLineEnd()
        L23:
            return r1
    }

    public final androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection moveCursorToLineRightSide() {
            r1 = this;
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelectionState r0 = access$getTextPreparedSelectionState$p(r1)
            r0.resetCachedX()
            java.lang.String r0 = access$getText$p(r1)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L23
            r0 = r1
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection r0 = (androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection) r0
            boolean r0 = r1.isLtr()
            if (r0 == 0) goto L20
            r1.moveCursorToLineEnd()
            goto L23
        L20:
            r1.moveCursorToLineStart()
        L23:
            return r1
    }

    public final androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection moveCursorToLineStart() {
            r1 = this;
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelectionState r0 = access$getTextPreparedSelectionState$p(r1)
            r0.resetCachedX()
            java.lang.String r0 = access$getText$p(r1)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L1d
            r0 = r1
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection r0 = (androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection) r0
            int r0 = r1.getLineStartByOffset()
            r1.setCursor(r0)
        L1d:
            return r1
    }

    public final androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection moveCursorUpByLine() {
            r2 = this;
            androidx.compose.ui.text.TextLayoutResult r0 = r2.textLayoutResult
            if (r0 != 0) goto L5
            return r2
        L5:
            java.lang.String r0 = access$getText$p(r2)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L21
            r0 = r2
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection r0 = (androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection) r0
            androidx.compose.ui.text.TextLayoutResult r0 = r2.textLayoutResult
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r1 = -1
            int r0 = r2.jumpByLinesOffset(r0, r1)
            r2.setCursor(r0)
        L21:
            return r2
    }

    public final androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection moveCursorUpByPage() {
            r1 = this;
            java.lang.String r0 = access$getText$p(r1)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L17
            r0 = r1
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection r0 = (androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection) r0
            r0 = -1
            int r0 = r1.jumpByPagesOffset(r0)
            r1.setCursor(r0)
        L17:
            return r1
    }

    public final androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection selectAll() {
            r2 = this;
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelectionState r0 = access$getTextPreparedSelectionState$p(r2)
            r0.resetCachedX()
            java.lang.String r0 = access$getText$p(r2)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L23
            r0 = r2
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection r0 = (androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection) r0
            java.lang.String r0 = r2.text
            int r0 = r0.length()
            r1 = 0
            long r0 = androidx.compose.ui.text.TextRangeKt.TextRange(r1, r0)
            r2.selection = r0
        L23:
            return r2
    }

    public final androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection selectMovement() {
            r3 = this;
            java.lang.String r0 = access$getText$p(r3)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L25
            r0 = r3
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection r0 = (androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection) r0
            androidx.compose.foundation.text.input.TextFieldCharSequence r0 = r3.initialValue
            long r0 = r0.m1108getSelectiond9O1mEE()
            int r0 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r0)
            long r1 = r3.selection
            int r1 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r1)
            long r0 = androidx.compose.ui.text.TextRangeKt.TextRange(r0, r1)
            r3.selection = r0
        L25:
            return r3
    }

    /* renamed from: setSelection-5zc-tL8  reason: not valid java name */
    public final void m1255setSelection5zctL8(long r1) {
            r0 = this;
            r0.selection = r1
            return
    }
}
