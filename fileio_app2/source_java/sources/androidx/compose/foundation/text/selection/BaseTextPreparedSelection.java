package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.selection.BaseTextPreparedSelection;
/* compiled from: TextPreparedSelection.kt */
@kotlin.Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b)\b \u0018\u0000 a*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00002\u00020\u0002:\u0001aB/\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\u0010\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&H\u0002J$\u0010(\u001a\u00028\u00002\u0017\u0010)\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020+0*¢\u0006\u0002\b,¢\u0006\u0002\u0010-J$\u0010.\u001a\u00028\u00002\u0017\u0010)\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020+0*¢\u0006\u0002\b,¢\u0006\u0002\u0010-J\u000b\u0010/\u001a\u00028\u0000¢\u0006\u0002\u00100J\r\u00101\u001a\u0004\u0018\u00010&¢\u0006\u0002\u00102J\r\u00103\u001a\u0004\u0018\u00010&¢\u0006\u0002\u00102J\u0006\u00104\u001a\u00020&J\r\u00105\u001a\u0004\u0018\u00010&¢\u0006\u0002\u00102J\u0006\u00106\u001a\u00020&J\r\u00107\u001a\u0004\u0018\u00010&¢\u0006\u0002\u00102J\b\u00108\u001a\u000209H\u0002J\u000b\u0010:\u001a\u00028\u0000¢\u0006\u0002\u00100J\u000b\u0010;\u001a\u00028\u0000¢\u0006\u0002\u00100J\u000b\u0010<\u001a\u00028\u0000¢\u0006\u0002\u00100J\r\u0010=\u001a\u00028\u0000H\u0002¢\u0006\u0002\u00100J\u000b\u0010>\u001a\u00028\u0000¢\u0006\u0002\u00100J\r\u0010?\u001a\u00028\u0000H\u0002¢\u0006\u0002\u00100J\r\u0010@\u001a\u00028\u0000H\u0002¢\u0006\u0002\u00100J\u000b\u0010A\u001a\u00028\u0000¢\u0006\u0002\u00100J\r\u0010B\u001a\u00028\u0000H\u0002¢\u0006\u0002\u00100J\u000b\u0010C\u001a\u00028\u0000¢\u0006\u0002\u00100J\u000b\u0010D\u001a\u00028\u0000¢\u0006\u0002\u00100J\u000b\u0010E\u001a\u00028\u0000¢\u0006\u0002\u00100J\u000b\u0010F\u001a\u00028\u0000¢\u0006\u0002\u00100J\u000b\u0010G\u001a\u00028\u0000¢\u0006\u0002\u00100J\u000b\u0010H\u001a\u00028\u0000¢\u0006\u0002\u00100J\u000b\u0010I\u001a\u00028\u0000¢\u0006\u0002\u00100J\u000b\u0010J\u001a\u00028\u0000¢\u0006\u0002\u00100J\u000b\u0010K\u001a\u00028\u0000¢\u0006\u0002\u00100J\u000b\u0010L\u001a\u00028\u0000¢\u0006\u0002\u00100J\u000b\u0010M\u001a\u00028\u0000¢\u0006\u0002\u00100J\u0010\u0010N\u001a\u00020+2\u0006\u0010'\u001a\u00020&H\u0004J\u0018\u0010O\u001a\u00020+2\u0006\u0010P\u001a\u00020&2\u0006\u0010Q\u001a\u00020&H\u0004J\b\u0010R\u001a\u00020&H\u0002J\b\u0010S\u001a\u00020&H\u0002J\b\u0010T\u001a\u00020&H\u0002J;\u0010U\u001a\u00028\u0000\"\u0004\b\u0001\u0010V*\u0002HV2\b\b\u0002\u0010W\u001a\u0002092\u0017\u0010X\u001a\u0013\u0012\u0004\u0012\u0002HV\u0012\u0004\u0012\u00020+0*¢\u0006\u0002\b,H\u0084\b¢\u0006\u0002\u0010YJ\u0016\u0010Z\u001a\u00020&*\u00020\b2\b\b\u0002\u0010[\u001a\u00020&H\u0002J\u0016\u0010\\\u001a\u00020&*\u00020\b2\b\b\u0002\u0010[\u001a\u00020&H\u0002J\u0017\u0010]\u001a\u00020&*\u00020\b2\b\b\u0002\u0010[\u001a\u00020&H\u0082\u0010J\u0017\u0010^\u001a\u00020&*\u00020\b2\b\b\u0002\u0010[\u001a\u00020&H\u0082\u0010J\u0014\u0010_\u001a\u00020&*\u00020\b2\u0006\u0010`\u001a\u00020&H\u0002R\u001a\u0010\u000e\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u00020\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0010R\"\u0010\u001b\u001a\u00020\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\"8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006b"}, d2 = {"Landroidx/compose/foundation/text/selection/BaseTextPreparedSelection;", "T", "", "originalText", "Landroidx/compose/ui/text/AnnotatedString;", "originalSelection", "Landroidx/compose/ui/text/TextRange;", "layoutResult", "Landroidx/compose/ui/text/TextLayoutResult;", "offsetMapping", "Landroidx/compose/ui/text/input/OffsetMapping;", "state", "Landroidx/compose/foundation/text/selection/TextPreparedSelectionState;", "(Landroidx/compose/ui/text/AnnotatedString;JLandroidx/compose/ui/text/TextLayoutResult;Landroidx/compose/ui/text/input/OffsetMapping;Landroidx/compose/foundation/text/selection/TextPreparedSelectionState;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "annotatedString", "getAnnotatedString", "()Landroidx/compose/ui/text/AnnotatedString;", "setAnnotatedString", "(Landroidx/compose/ui/text/AnnotatedString;)V", "getLayoutResult", "()Landroidx/compose/ui/text/TextLayoutResult;", "getOffsetMapping", "()Landroidx/compose/ui/text/input/OffsetMapping;", "getOriginalSelection-d9O1mEE", "()J", "J", "getOriginalText", "selection", "getSelection-d9O1mEE", "setSelection-5zc-tL8", "(J)V", "getState", "()Landroidx/compose/foundation/text/selection/TextPreparedSelectionState;", "text", "", "getText$foundation_release", "()Ljava/lang/String;", "charOffset", "", "offset", "collapseLeftOr", "or", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/text/selection/BaseTextPreparedSelection;", "collapseRightOr", "deselect", "()Landroidx/compose/foundation/text/selection/BaseTextPreparedSelection;", "getLineEndByOffset", "()Ljava/lang/Integer;", "getLineStartByOffset", "getNextCharacterIndex", "getNextWordOffset", "getPrecedingCharacterIndex", "getPreviousWordOffset", "isLtr", "", "moveCursorDownByLine", "moveCursorLeft", "moveCursorLeftByWord", "moveCursorNext", "moveCursorNextByParagraph", "moveCursorNextByWord", "moveCursorPrev", "moveCursorPrevByParagraph", "moveCursorPrevByWord", "moveCursorRight", "moveCursorRightByWord", "moveCursorToEnd", "moveCursorToHome", "moveCursorToLineEnd", "moveCursorToLineLeftSide", "moveCursorToLineRightSide", "moveCursorToLineStart", "moveCursorUpByLine", "selectAll", "selectMovement", "setCursor", "setSelection", "start", "end", "transformedEndOffset", "transformedMaxOffset", "transformedMinOffset", "apply", "U", "resetCachedX", "block", "(Ljava/lang/Object;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/text/selection/BaseTextPreparedSelection;", "getLineEndByOffsetForLayout", "currentOffset", "getLineStartByOffsetForLayout", "getNextWordOffsetForLayout", "getPrevWordOffset", "jumpByLinesOffset", "linesAmount", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class BaseTextPreparedSelection<T extends androidx.compose.foundation.text.selection.BaseTextPreparedSelection<T>> {
    public static final int $stable = 0;
    public static final androidx.compose.foundation.text.selection.BaseTextPreparedSelection.Companion Companion = null;
    public static final int NoCharacterFound = -1;
    private androidx.compose.ui.text.AnnotatedString annotatedString;
    private final androidx.compose.ui.text.TextLayoutResult layoutResult;
    private final androidx.compose.ui.text.input.OffsetMapping offsetMapping;
    private final long originalSelection;
    private final androidx.compose.ui.text.AnnotatedString originalText;
    private long selection;
    private final androidx.compose.foundation.text.selection.TextPreparedSelectionState state;

    /* compiled from: TextPreparedSelection.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Landroidx/compose/foundation/text/selection/BaseTextPreparedSelection$Companion;", "", "()V", "NoCharacterFound", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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
            androidx.compose.foundation.text.selection.BaseTextPreparedSelection$Companion r0 = new androidx.compose.foundation.text.selection.BaseTextPreparedSelection$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.text.selection.BaseTextPreparedSelection.Companion = r0
            r0 = 8
            androidx.compose.foundation.text.selection.BaseTextPreparedSelection.$stable = r0
            return
    }

    private BaseTextPreparedSelection(androidx.compose.ui.text.AnnotatedString r1, long r2, androidx.compose.ui.text.TextLayoutResult r4, androidx.compose.ui.text.input.OffsetMapping r5, androidx.compose.foundation.text.selection.TextPreparedSelectionState r6) {
            r0 = this;
            r0.<init>()
            r0.originalText = r1
            r0.originalSelection = r2
            r0.layoutResult = r4
            r0.offsetMapping = r5
            r0.state = r6
            r0.selection = r2
            r0.annotatedString = r1
            return
    }

    public /* synthetic */ BaseTextPreparedSelection(androidx.compose.ui.text.AnnotatedString r1, long r2, androidx.compose.ui.text.TextLayoutResult r4, androidx.compose.ui.text.input.OffsetMapping r5, androidx.compose.foundation.text.selection.TextPreparedSelectionState r6, kotlin.jvm.internal.DefaultConstructorMarker r7) {
            r0 = this;
            r0.<init>(r1, r2, r4, r5, r6)
            return
    }

    public static /* synthetic */ androidx.compose.foundation.text.selection.BaseTextPreparedSelection apply$default(androidx.compose.foundation.text.selection.BaseTextPreparedSelection r0, java.lang.Object r1, boolean r2, kotlin.jvm.functions.Function1 r3, int r4, java.lang.Object r5) {
            if (r5 != 0) goto L27
            r5 = 1
            r4 = r4 & r5
            if (r4 == 0) goto L7
            r2 = r5
        L7:
            if (r2 == 0) goto L10
            androidx.compose.foundation.text.selection.TextPreparedSelectionState r2 = r0.getState()
            r2.resetCachedX()
        L10:
            java.lang.String r0 = r0.getText$foundation_release()
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L1f
            r3.invoke(r1)
        L1f:
            java.lang.String r0 = "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            androidx.compose.foundation.text.selection.BaseTextPreparedSelection r1 = (androidx.compose.foundation.text.selection.BaseTextPreparedSelection) r1
            return r1
        L27:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: apply"
            r0.<init>(r1)
            throw r0
    }

    private final int charOffset(int r2) {
            r1 = this;
            java.lang.String r0 = r1.getText$foundation_release()
            int r0 = r0.length()
            int r0 = r0 + (-1)
            int r2 = kotlin.ranges.RangesKt.coerceAtMost(r2, r0)
            return r2
    }

    private final int getLineEndByOffsetForLayout(androidx.compose.ui.text.TextLayoutResult r3, int r4) {
            r2 = this;
            int r4 = r3.getLineForOffset(r4)
            androidx.compose.ui.text.input.OffsetMapping r0 = r2.offsetMapping
            r1 = 1
            int r3 = r3.getLineEnd(r4, r1)
            int r3 = r0.transformedToOriginal(r3)
            return r3
    }

    static /* synthetic */ int getLineEndByOffsetForLayout$default(androidx.compose.foundation.text.selection.BaseTextPreparedSelection r0, androidx.compose.ui.text.TextLayoutResult r1, int r2, int r3, java.lang.Object r4) {
            if (r4 != 0) goto Lf
            r3 = r3 & 1
            if (r3 == 0) goto La
            int r2 = r0.transformedMaxOffset()
        La:
            int r0 = r0.getLineEndByOffsetForLayout(r1, r2)
            return r0
        Lf:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: getLineEndByOffsetForLayout"
            r0.<init>(r1)
            throw r0
    }

    private final int getLineStartByOffsetForLayout(androidx.compose.ui.text.TextLayoutResult r2, int r3) {
            r1 = this;
            int r3 = r2.getLineForOffset(r3)
            androidx.compose.ui.text.input.OffsetMapping r0 = r1.offsetMapping
            int r2 = r2.getLineStart(r3)
            int r2 = r0.transformedToOriginal(r2)
            return r2
    }

    static /* synthetic */ int getLineStartByOffsetForLayout$default(androidx.compose.foundation.text.selection.BaseTextPreparedSelection r0, androidx.compose.ui.text.TextLayoutResult r1, int r2, int r3, java.lang.Object r4) {
            if (r4 != 0) goto Lf
            r3 = r3 & 1
            if (r3 == 0) goto La
            int r2 = r0.transformedMinOffset()
        La:
            int r0 = r0.getLineStartByOffsetForLayout(r1, r2)
            return r0
        Lf:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: getLineStartByOffsetForLayout"
            r0.<init>(r1)
            throw r0
    }

    private final int getNextWordOffsetForLayout(androidx.compose.ui.text.TextLayoutResult r4, int r5) {
            r3 = this;
        L0:
            androidx.compose.ui.text.AnnotatedString r0 = r3.originalText
            int r0 = r0.length()
            if (r5 < r0) goto Lf
            androidx.compose.ui.text.AnnotatedString r4 = r3.originalText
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
            androidx.compose.ui.text.input.OffsetMapping r4 = r3.offsetMapping
            int r5 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r0)
            int r4 = r4.transformedToOriginal(r5)
            return r4
    }

    static /* synthetic */ int getNextWordOffsetForLayout$default(androidx.compose.foundation.text.selection.BaseTextPreparedSelection r0, androidx.compose.ui.text.TextLayoutResult r1, int r2, int r3, java.lang.Object r4) {
            if (r4 != 0) goto Lf
            r3 = r3 & 1
            if (r3 == 0) goto La
            int r2 = r0.transformedEndOffset()
        La:
            int r0 = r0.getNextWordOffsetForLayout(r1, r2)
            return r0
        Lf:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: getNextWordOffsetForLayout"
            r0.<init>(r1)
            throw r0
    }

    private final int getPrevWordOffset(androidx.compose.ui.text.TextLayoutResult r4, int r5) {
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
            androidx.compose.ui.text.input.OffsetMapping r4 = r3.offsetMapping
            int r5 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r0)
            int r4 = r4.transformedToOriginal(r5)
            return r4
    }

    static /* synthetic */ int getPrevWordOffset$default(androidx.compose.foundation.text.selection.BaseTextPreparedSelection r0, androidx.compose.ui.text.TextLayoutResult r1, int r2, int r3, java.lang.Object r4) {
            if (r4 != 0) goto Lf
            r3 = r3 & 1
            if (r3 == 0) goto La
            int r2 = r0.transformedEndOffset()
        La:
            int r0 = r0.getPrevWordOffset(r1, r2)
            return r0
        Lf:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: getPrevWordOffset"
            r0.<init>(r1)
            throw r0
    }

    private final boolean isLtr() {
            r2 = this;
            androidx.compose.ui.text.TextLayoutResult r0 = r2.layoutResult
            if (r0 == 0) goto Ld
            int r1 = r2.transformedEndOffset()
            androidx.compose.ui.text.style.ResolvedTextDirection r0 = r0.getParagraphDirection(r1)
            goto Le
        Ld:
            r0 = 0
        Le:
            androidx.compose.ui.text.style.ResolvedTextDirection r1 = androidx.compose.ui.text.style.ResolvedTextDirection.Rtl
            if (r0 == r1) goto L14
            r0 = 1
            goto L15
        L14:
            r0 = 0
        L15:
            return r0
    }

    private final int jumpByLinesOffset(androidx.compose.ui.text.TextLayoutResult r6, int r7) {
            r5 = this;
            int r0 = r5.transformedEndOffset()
            androidx.compose.foundation.text.selection.TextPreparedSelectionState r1 = r5.state
            java.lang.Float r1 = r1.getCachedX()
            if (r1 != 0) goto L1d
            androidx.compose.foundation.text.selection.TextPreparedSelectionState r1 = r5.state
            androidx.compose.ui.geometry.Rect r2 = r6.getCursorRect(r0)
            float r2 = r2.getLeft()
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            r1.setCachedX(r2)
        L1d:
            int r0 = r6.getLineForOffset(r0)
            int r0 = r0 + r7
            if (r0 >= 0) goto L26
            r6 = 0
            return r6
        L26:
            int r7 = r6.getLineCount()
            if (r0 < r7) goto L35
            java.lang.String r6 = r5.getText$foundation_release()
            int r6 = r6.length()
            return r6
        L35:
            float r7 = r6.getLineBottom(r0)
            r1 = 1
            float r2 = (float) r1
            float r7 = r7 - r2
            androidx.compose.foundation.text.selection.TextPreparedSelectionState r2 = r5.state
            java.lang.Float r2 = r2.getCachedX()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            java.lang.Number r2 = (java.lang.Number) r2
            float r3 = r2.floatValue()
            boolean r4 = r5.isLtr()
            if (r4 == 0) goto L59
            float r4 = r6.getLineRight(r0)
            int r4 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r4 >= 0) goto L67
        L59:
            boolean r4 = r5.isLtr()
            if (r4 != 0) goto L6c
            float r4 = r6.getLineLeft(r0)
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 > 0) goto L6c
        L67:
            int r6 = r6.getLineEnd(r0, r1)
            return r6
        L6c:
            float r0 = r2.floatValue()
            long r0 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r7)
            int r6 = r6.m5756getOffsetForPositionk4lQ0M(r0)
            androidx.compose.ui.text.input.OffsetMapping r7 = r5.offsetMapping
            int r6 = r7.transformedToOriginal(r6)
            return r6
    }

    private final T moveCursorNext() {
            r2 = this;
            androidx.compose.foundation.text.selection.TextPreparedSelectionState r0 = r2.getState()
            r0.resetCachedX()
            java.lang.String r0 = r2.getText$foundation_release()
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L20
            r0 = r2
            androidx.compose.foundation.text.selection.BaseTextPreparedSelection r0 = (androidx.compose.foundation.text.selection.BaseTextPreparedSelection) r0
            int r0 = r2.getNextCharacterIndex()
            r1 = -1
            if (r0 == r1) goto L20
            r2.setCursor(r0)
        L20:
            java.lang.String r0 = "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            r0 = r2
            androidx.compose.foundation.text.selection.BaseTextPreparedSelection r0 = (androidx.compose.foundation.text.selection.BaseTextPreparedSelection) r0
            return r2
    }

    private final T moveCursorNextByWord() {
            r1 = this;
            androidx.compose.foundation.text.selection.TextPreparedSelectionState r0 = r1.getState()
            r0.resetCachedX()
            java.lang.String r0 = r1.getText$foundation_release()
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L25
            r0 = r1
            androidx.compose.foundation.text.selection.BaseTextPreparedSelection r0 = (androidx.compose.foundation.text.selection.BaseTextPreparedSelection) r0
            java.lang.Integer r0 = r1.getNextWordOffset()
            if (r0 == 0) goto L25
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r1.setCursor(r0)
        L25:
            java.lang.String r0 = "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            r0 = r1
            androidx.compose.foundation.text.selection.BaseTextPreparedSelection r0 = (androidx.compose.foundation.text.selection.BaseTextPreparedSelection) r0
            return r1
    }

    private final T moveCursorPrev() {
            r2 = this;
            androidx.compose.foundation.text.selection.TextPreparedSelectionState r0 = r2.getState()
            r0.resetCachedX()
            java.lang.String r0 = r2.getText$foundation_release()
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L20
            r0 = r2
            androidx.compose.foundation.text.selection.BaseTextPreparedSelection r0 = (androidx.compose.foundation.text.selection.BaseTextPreparedSelection) r0
            int r0 = r2.getPrecedingCharacterIndex()
            r1 = -1
            if (r0 == r1) goto L20
            r2.setCursor(r0)
        L20:
            java.lang.String r0 = "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            r0 = r2
            androidx.compose.foundation.text.selection.BaseTextPreparedSelection r0 = (androidx.compose.foundation.text.selection.BaseTextPreparedSelection) r0
            return r2
    }

    private final T moveCursorPrevByWord() {
            r1 = this;
            androidx.compose.foundation.text.selection.TextPreparedSelectionState r0 = r1.getState()
            r0.resetCachedX()
            java.lang.String r0 = r1.getText$foundation_release()
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L25
            r0 = r1
            androidx.compose.foundation.text.selection.BaseTextPreparedSelection r0 = (androidx.compose.foundation.text.selection.BaseTextPreparedSelection) r0
            java.lang.Integer r0 = r1.getPreviousWordOffset()
            if (r0 == 0) goto L25
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r1.setCursor(r0)
        L25:
            java.lang.String r0 = "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            r0 = r1
            androidx.compose.foundation.text.selection.BaseTextPreparedSelection r0 = (androidx.compose.foundation.text.selection.BaseTextPreparedSelection) r0
            return r1
    }

    private final int transformedEndOffset() {
            r3 = this;
            androidx.compose.ui.text.input.OffsetMapping r0 = r3.offsetMapping
            long r1 = r3.selection
            int r1 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r1)
            int r0 = r0.originalToTransformed(r1)
            return r0
    }

    private final int transformedMaxOffset() {
            r3 = this;
            androidx.compose.ui.text.input.OffsetMapping r0 = r3.offsetMapping
            long r1 = r3.selection
            int r1 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r1)
            int r0 = r0.originalToTransformed(r1)
            return r0
    }

    private final int transformedMinOffset() {
            r3 = this;
            androidx.compose.ui.text.input.OffsetMapping r0 = r3.offsetMapping
            long r1 = r3.selection
            int r1 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r1)
            int r0 = r0.originalToTransformed(r1)
            return r0
    }

    protected final <U> T apply(U r1, boolean r2, kotlin.jvm.functions.Function1<? super U, kotlin.Unit> r3) {
            r0 = this;
            if (r2 == 0) goto L9
            androidx.compose.foundation.text.selection.TextPreparedSelectionState r2 = r0.getState()
            r2.resetCachedX()
        L9:
            java.lang.String r2 = r0.getText$foundation_release()
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            int r2 = r2.length()
            if (r2 <= 0) goto L18
            r3.invoke(r1)
        L18:
            java.lang.String r2 = "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
            androidx.compose.foundation.text.selection.BaseTextPreparedSelection r1 = (androidx.compose.foundation.text.selection.BaseTextPreparedSelection) r1
            return r1
    }

    public final T collapseLeftOr(kotlin.jvm.functions.Function1<? super T, kotlin.Unit> r3) {
            r2 = this;
            androidx.compose.foundation.text.selection.TextPreparedSelectionState r0 = r2.getState()
            r0.resetCachedX()
            java.lang.String r0 = r2.getText$foundation_release()
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L40
            r0 = r2
            androidx.compose.foundation.text.selection.BaseTextPreparedSelection r0 = (androidx.compose.foundation.text.selection.BaseTextPreparedSelection) r0
            long r0 = r2.selection
            boolean r0 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r0)
            if (r0 == 0) goto L27
            java.lang.String r0 = "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection.collapseLeftOr$lambda$4"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            r3.invoke(r2)
            goto L40
        L27:
            boolean r3 = r2.isLtr()
            if (r3 == 0) goto L37
            long r0 = r2.selection
            int r3 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r0)
            r2.setCursor(r3)
            goto L40
        L37:
            long r0 = r2.selection
            int r3 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r0)
            r2.setCursor(r3)
        L40:
            java.lang.String r3 = "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r3)
            r3 = r2
            androidx.compose.foundation.text.selection.BaseTextPreparedSelection r3 = (androidx.compose.foundation.text.selection.BaseTextPreparedSelection) r3
            return r2
    }

    public final T collapseRightOr(kotlin.jvm.functions.Function1<? super T, kotlin.Unit> r3) {
            r2 = this;
            androidx.compose.foundation.text.selection.TextPreparedSelectionState r0 = r2.getState()
            r0.resetCachedX()
            java.lang.String r0 = r2.getText$foundation_release()
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L40
            r0 = r2
            androidx.compose.foundation.text.selection.BaseTextPreparedSelection r0 = (androidx.compose.foundation.text.selection.BaseTextPreparedSelection) r0
            long r0 = r2.selection
            boolean r0 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r0)
            if (r0 == 0) goto L27
            java.lang.String r0 = "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection.collapseRightOr$lambda$5"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            r3.invoke(r2)
            goto L40
        L27:
            boolean r3 = r2.isLtr()
            if (r3 == 0) goto L37
            long r0 = r2.selection
            int r3 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r0)
            r2.setCursor(r3)
            goto L40
        L37:
            long r0 = r2.selection
            int r3 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r0)
            r2.setCursor(r3)
        L40:
            java.lang.String r3 = "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r3)
            r3 = r2
            androidx.compose.foundation.text.selection.BaseTextPreparedSelection r3 = (androidx.compose.foundation.text.selection.BaseTextPreparedSelection) r3
            return r2
    }

    public final T deselect() {
            r2 = this;
            androidx.compose.foundation.text.selection.TextPreparedSelectionState r0 = r2.getState()
            r0.resetCachedX()
            java.lang.String r0 = r2.getText$foundation_release()
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L1f
            r0 = r2
            androidx.compose.foundation.text.selection.BaseTextPreparedSelection r0 = (androidx.compose.foundation.text.selection.BaseTextPreparedSelection) r0
            long r0 = r2.selection
            int r0 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r0)
            r2.setCursor(r0)
        L1f:
            java.lang.String r0 = "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            r0 = r2
            androidx.compose.foundation.text.selection.BaseTextPreparedSelection r0 = (androidx.compose.foundation.text.selection.BaseTextPreparedSelection) r0
            return r2
    }

    public final androidx.compose.ui.text.AnnotatedString getAnnotatedString() {
            r1 = this;
            androidx.compose.ui.text.AnnotatedString r0 = r1.annotatedString
            return r0
    }

    public final androidx.compose.ui.text.TextLayoutResult getLayoutResult() {
            r1 = this;
            androidx.compose.ui.text.TextLayoutResult r0 = r1.layoutResult
            return r0
    }

    public final java.lang.Integer getLineEndByOffset() {
            r4 = this;
            androidx.compose.ui.text.TextLayoutResult r0 = r4.layoutResult
            r1 = 0
            if (r0 == 0) goto Lf
            r2 = 0
            r3 = 1
            int r0 = getLineEndByOffsetForLayout$default(r4, r0, r2, r3, r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        Lf:
            return r1
    }

    public final java.lang.Integer getLineStartByOffset() {
            r4 = this;
            androidx.compose.ui.text.TextLayoutResult r0 = r4.layoutResult
            r1 = 0
            if (r0 == 0) goto Lf
            r2 = 0
            r3 = 1
            int r0 = getLineStartByOffsetForLayout$default(r4, r0, r2, r3, r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        Lf:
            return r1
    }

    public final int getNextCharacterIndex() {
            r3 = this;
            androidx.compose.ui.text.AnnotatedString r0 = r3.annotatedString
            java.lang.String r0 = r0.getText()
            long r1 = r3.selection
            int r1 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r1)
            int r0 = androidx.compose.foundation.text.StringHelpers_androidKt.findFollowingBreak(r0, r1)
            return r0
    }

    public final java.lang.Integer getNextWordOffset() {
            r4 = this;
            androidx.compose.ui.text.TextLayoutResult r0 = r4.layoutResult
            r1 = 0
            if (r0 == 0) goto Lf
            r2 = 0
            r3 = 1
            int r0 = getNextWordOffsetForLayout$default(r4, r0, r2, r3, r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        Lf:
            return r1
    }

    public final androidx.compose.ui.text.input.OffsetMapping getOffsetMapping() {
            r1 = this;
            androidx.compose.ui.text.input.OffsetMapping r0 = r1.offsetMapping
            return r0
    }

    /* renamed from: getOriginalSelection-d9O1mEE  reason: not valid java name */
    public final long m1324getOriginalSelectiond9O1mEE() {
            r2 = this;
            long r0 = r2.originalSelection
            return r0
    }

    public final androidx.compose.ui.text.AnnotatedString getOriginalText() {
            r1 = this;
            androidx.compose.ui.text.AnnotatedString r0 = r1.originalText
            return r0
    }

    public final int getPrecedingCharacterIndex() {
            r3 = this;
            androidx.compose.ui.text.AnnotatedString r0 = r3.annotatedString
            java.lang.String r0 = r0.getText()
            long r1 = r3.selection
            int r1 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r1)
            int r0 = androidx.compose.foundation.text.StringHelpers_androidKt.findPrecedingBreak(r0, r1)
            return r0
    }

    public final java.lang.Integer getPreviousWordOffset() {
            r4 = this;
            androidx.compose.ui.text.TextLayoutResult r0 = r4.layoutResult
            r1 = 0
            if (r0 == 0) goto Lf
            r2 = 0
            r3 = 1
            int r0 = getPrevWordOffset$default(r4, r0, r2, r3, r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        Lf:
            return r1
    }

    /* renamed from: getSelection-d9O1mEE  reason: not valid java name */
    public final long m1325getSelectiond9O1mEE() {
            r2 = this;
            long r0 = r2.selection
            return r0
    }

    public final androidx.compose.foundation.text.selection.TextPreparedSelectionState getState() {
            r1 = this;
            androidx.compose.foundation.text.selection.TextPreparedSelectionState r0 = r1.state
            return r0
    }

    public final java.lang.String getText$foundation_release() {
            r1 = this;
            androidx.compose.ui.text.AnnotatedString r0 = r1.annotatedString
            java.lang.String r0 = r0.getText()
            return r0
    }

    public final T moveCursorDownByLine() {
            r2 = this;
            java.lang.String r0 = r2.getText$foundation_release()
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L1b
            r0 = r2
            androidx.compose.foundation.text.selection.BaseTextPreparedSelection r0 = (androidx.compose.foundation.text.selection.BaseTextPreparedSelection) r0
            androidx.compose.ui.text.TextLayoutResult r0 = r2.layoutResult
            if (r0 == 0) goto L1b
            r1 = 1
            int r0 = r2.jumpByLinesOffset(r0, r1)
            r2.setCursor(r0)
        L1b:
            java.lang.String r0 = "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            r0 = r2
            androidx.compose.foundation.text.selection.BaseTextPreparedSelection r0 = (androidx.compose.foundation.text.selection.BaseTextPreparedSelection) r0
            return r2
    }

    public final T moveCursorLeft() {
            r1 = this;
            androidx.compose.foundation.text.selection.TextPreparedSelectionState r0 = r1.getState()
            r0.resetCachedX()
            java.lang.String r0 = r1.getText$foundation_release()
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L23
            r0 = r1
            androidx.compose.foundation.text.selection.BaseTextPreparedSelection r0 = (androidx.compose.foundation.text.selection.BaseTextPreparedSelection) r0
            boolean r0 = r1.isLtr()
            if (r0 == 0) goto L20
            r1.moveCursorPrev()
            goto L23
        L20:
            r1.moveCursorNext()
        L23:
            java.lang.String r0 = "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            r0 = r1
            androidx.compose.foundation.text.selection.BaseTextPreparedSelection r0 = (androidx.compose.foundation.text.selection.BaseTextPreparedSelection) r0
            return r1
    }

    public final T moveCursorLeftByWord() {
            r1 = this;
            androidx.compose.foundation.text.selection.TextPreparedSelectionState r0 = r1.getState()
            r0.resetCachedX()
            java.lang.String r0 = r1.getText$foundation_release()
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L23
            r0 = r1
            androidx.compose.foundation.text.selection.BaseTextPreparedSelection r0 = (androidx.compose.foundation.text.selection.BaseTextPreparedSelection) r0
            boolean r0 = r1.isLtr()
            if (r0 == 0) goto L20
            r1.moveCursorPrevByWord()
            goto L23
        L20:
            r1.moveCursorNextByWord()
        L23:
            java.lang.String r0 = "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            r0 = r1
            androidx.compose.foundation.text.selection.BaseTextPreparedSelection r0 = (androidx.compose.foundation.text.selection.BaseTextPreparedSelection) r0
            return r1
    }

    public final T moveCursorNextByParagraph() {
            r3 = this;
            androidx.compose.foundation.text.selection.TextPreparedSelectionState r0 = r3.getState()
            r0.resetCachedX()
            java.lang.String r0 = r3.getText$foundation_release()
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L47
            r0 = r3
            androidx.compose.foundation.text.selection.BaseTextPreparedSelection r0 = (androidx.compose.foundation.text.selection.BaseTextPreparedSelection) r0
            java.lang.String r0 = r3.getText$foundation_release()
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            long r1 = r3.selection
            int r1 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r1)
            int r0 = androidx.compose.foundation.text.StringHelpersKt.findParagraphEnd(r0, r1)
            long r1 = r3.selection
            int r1 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r1)
            if (r0 != r1) goto L44
            java.lang.String r1 = r3.getText$foundation_release()
            int r1 = r1.length()
            if (r0 == r1) goto L44
            java.lang.String r1 = r3.getText$foundation_release()
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            int r0 = r0 + 1
            int r0 = androidx.compose.foundation.text.StringHelpersKt.findParagraphEnd(r1, r0)
        L44:
            r3.setCursor(r0)
        L47:
            java.lang.String r0 = "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r0)
            r0 = r3
            androidx.compose.foundation.text.selection.BaseTextPreparedSelection r0 = (androidx.compose.foundation.text.selection.BaseTextPreparedSelection) r0
            return r3
    }

    public final T moveCursorPrevByParagraph() {
            r3 = this;
            androidx.compose.foundation.text.selection.TextPreparedSelectionState r0 = r3.getState()
            r0.resetCachedX()
            java.lang.String r0 = r3.getText$foundation_release()
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L3f
            r0 = r3
            androidx.compose.foundation.text.selection.BaseTextPreparedSelection r0 = (androidx.compose.foundation.text.selection.BaseTextPreparedSelection) r0
            java.lang.String r0 = r3.getText$foundation_release()
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            long r1 = r3.selection
            int r1 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r1)
            int r0 = androidx.compose.foundation.text.StringHelpersKt.findParagraphStart(r0, r1)
            long r1 = r3.selection
            int r1 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r1)
            if (r0 != r1) goto L3c
            if (r0 == 0) goto L3c
            java.lang.String r1 = r3.getText$foundation_release()
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            int r0 = r0 + (-1)
            int r0 = androidx.compose.foundation.text.StringHelpersKt.findParagraphStart(r1, r0)
        L3c:
            r3.setCursor(r0)
        L3f:
            java.lang.String r0 = "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r0)
            r0 = r3
            androidx.compose.foundation.text.selection.BaseTextPreparedSelection r0 = (androidx.compose.foundation.text.selection.BaseTextPreparedSelection) r0
            return r3
    }

    public final T moveCursorRight() {
            r1 = this;
            androidx.compose.foundation.text.selection.TextPreparedSelectionState r0 = r1.getState()
            r0.resetCachedX()
            java.lang.String r0 = r1.getText$foundation_release()
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L23
            r0 = r1
            androidx.compose.foundation.text.selection.BaseTextPreparedSelection r0 = (androidx.compose.foundation.text.selection.BaseTextPreparedSelection) r0
            boolean r0 = r1.isLtr()
            if (r0 == 0) goto L20
            r1.moveCursorNext()
            goto L23
        L20:
            r1.moveCursorPrev()
        L23:
            java.lang.String r0 = "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            r0 = r1
            androidx.compose.foundation.text.selection.BaseTextPreparedSelection r0 = (androidx.compose.foundation.text.selection.BaseTextPreparedSelection) r0
            return r1
    }

    public final T moveCursorRightByWord() {
            r1 = this;
            androidx.compose.foundation.text.selection.TextPreparedSelectionState r0 = r1.getState()
            r0.resetCachedX()
            java.lang.String r0 = r1.getText$foundation_release()
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L23
            r0 = r1
            androidx.compose.foundation.text.selection.BaseTextPreparedSelection r0 = (androidx.compose.foundation.text.selection.BaseTextPreparedSelection) r0
            boolean r0 = r1.isLtr()
            if (r0 == 0) goto L20
            r1.moveCursorNextByWord()
            goto L23
        L20:
            r1.moveCursorPrevByWord()
        L23:
            java.lang.String r0 = "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            r0 = r1
            androidx.compose.foundation.text.selection.BaseTextPreparedSelection r0 = (androidx.compose.foundation.text.selection.BaseTextPreparedSelection) r0
            return r1
    }

    public final T moveCursorToEnd() {
            r1 = this;
            androidx.compose.foundation.text.selection.TextPreparedSelectionState r0 = r1.getState()
            r0.resetCachedX()
            java.lang.String r0 = r1.getText$foundation_release()
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L21
            r0 = r1
            androidx.compose.foundation.text.selection.BaseTextPreparedSelection r0 = (androidx.compose.foundation.text.selection.BaseTextPreparedSelection) r0
            java.lang.String r0 = r1.getText$foundation_release()
            int r0 = r0.length()
            r1.setCursor(r0)
        L21:
            java.lang.String r0 = "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            r0 = r1
            androidx.compose.foundation.text.selection.BaseTextPreparedSelection r0 = (androidx.compose.foundation.text.selection.BaseTextPreparedSelection) r0
            return r1
    }

    public final T moveCursorToHome() {
            r1 = this;
            androidx.compose.foundation.text.selection.TextPreparedSelectionState r0 = r1.getState()
            r0.resetCachedX()
            java.lang.String r0 = r1.getText$foundation_release()
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L1a
            r0 = r1
            androidx.compose.foundation.text.selection.BaseTextPreparedSelection r0 = (androidx.compose.foundation.text.selection.BaseTextPreparedSelection) r0
            r0 = 0
            r1.setCursor(r0)
        L1a:
            java.lang.String r0 = "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            r0 = r1
            androidx.compose.foundation.text.selection.BaseTextPreparedSelection r0 = (androidx.compose.foundation.text.selection.BaseTextPreparedSelection) r0
            return r1
    }

    public final T moveCursorToLineEnd() {
            r1 = this;
            androidx.compose.foundation.text.selection.TextPreparedSelectionState r0 = r1.getState()
            r0.resetCachedX()
            java.lang.String r0 = r1.getText$foundation_release()
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L25
            r0 = r1
            androidx.compose.foundation.text.selection.BaseTextPreparedSelection r0 = (androidx.compose.foundation.text.selection.BaseTextPreparedSelection) r0
            java.lang.Integer r0 = r1.getLineEndByOffset()
            if (r0 == 0) goto L25
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r1.setCursor(r0)
        L25:
            java.lang.String r0 = "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            r0 = r1
            androidx.compose.foundation.text.selection.BaseTextPreparedSelection r0 = (androidx.compose.foundation.text.selection.BaseTextPreparedSelection) r0
            return r1
    }

    public final T moveCursorToLineLeftSide() {
            r1 = this;
            androidx.compose.foundation.text.selection.TextPreparedSelectionState r0 = r1.getState()
            r0.resetCachedX()
            java.lang.String r0 = r1.getText$foundation_release()
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L23
            r0 = r1
            androidx.compose.foundation.text.selection.BaseTextPreparedSelection r0 = (androidx.compose.foundation.text.selection.BaseTextPreparedSelection) r0
            boolean r0 = r1.isLtr()
            if (r0 == 0) goto L20
            r1.moveCursorToLineStart()
            goto L23
        L20:
            r1.moveCursorToLineEnd()
        L23:
            java.lang.String r0 = "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            r0 = r1
            androidx.compose.foundation.text.selection.BaseTextPreparedSelection r0 = (androidx.compose.foundation.text.selection.BaseTextPreparedSelection) r0
            return r1
    }

    public final T moveCursorToLineRightSide() {
            r1 = this;
            androidx.compose.foundation.text.selection.TextPreparedSelectionState r0 = r1.getState()
            r0.resetCachedX()
            java.lang.String r0 = r1.getText$foundation_release()
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L23
            r0 = r1
            androidx.compose.foundation.text.selection.BaseTextPreparedSelection r0 = (androidx.compose.foundation.text.selection.BaseTextPreparedSelection) r0
            boolean r0 = r1.isLtr()
            if (r0 == 0) goto L20
            r1.moveCursorToLineEnd()
            goto L23
        L20:
            r1.moveCursorToLineStart()
        L23:
            java.lang.String r0 = "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            r0 = r1
            androidx.compose.foundation.text.selection.BaseTextPreparedSelection r0 = (androidx.compose.foundation.text.selection.BaseTextPreparedSelection) r0
            return r1
    }

    public final T moveCursorToLineStart() {
            r1 = this;
            androidx.compose.foundation.text.selection.TextPreparedSelectionState r0 = r1.getState()
            r0.resetCachedX()
            java.lang.String r0 = r1.getText$foundation_release()
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L25
            r0 = r1
            androidx.compose.foundation.text.selection.BaseTextPreparedSelection r0 = (androidx.compose.foundation.text.selection.BaseTextPreparedSelection) r0
            java.lang.Integer r0 = r1.getLineStartByOffset()
            if (r0 == 0) goto L25
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r1.setCursor(r0)
        L25:
            java.lang.String r0 = "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            r0 = r1
            androidx.compose.foundation.text.selection.BaseTextPreparedSelection r0 = (androidx.compose.foundation.text.selection.BaseTextPreparedSelection) r0
            return r1
    }

    public final T moveCursorUpByLine() {
            r2 = this;
            java.lang.String r0 = r2.getText$foundation_release()
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L1b
            r0 = r2
            androidx.compose.foundation.text.selection.BaseTextPreparedSelection r0 = (androidx.compose.foundation.text.selection.BaseTextPreparedSelection) r0
            androidx.compose.ui.text.TextLayoutResult r0 = r2.layoutResult
            if (r0 == 0) goto L1b
            r1 = -1
            int r0 = r2.jumpByLinesOffset(r0, r1)
            r2.setCursor(r0)
        L1b:
            java.lang.String r0 = "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            r0 = r2
            androidx.compose.foundation.text.selection.BaseTextPreparedSelection r0 = (androidx.compose.foundation.text.selection.BaseTextPreparedSelection) r0
            return r2
    }

    public final T selectAll() {
            r2 = this;
            androidx.compose.foundation.text.selection.TextPreparedSelectionState r0 = r2.getState()
            r0.resetCachedX()
            java.lang.String r0 = r2.getText$foundation_release()
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L22
            r0 = r2
            androidx.compose.foundation.text.selection.BaseTextPreparedSelection r0 = (androidx.compose.foundation.text.selection.BaseTextPreparedSelection) r0
            java.lang.String r0 = r2.getText$foundation_release()
            int r0 = r0.length()
            r1 = 0
            r2.setSelection(r1, r0)
        L22:
            java.lang.String r0 = "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            r0 = r2
            androidx.compose.foundation.text.selection.BaseTextPreparedSelection r0 = (androidx.compose.foundation.text.selection.BaseTextPreparedSelection) r0
            return r2
    }

    public final T selectMovement() {
            r3 = this;
            java.lang.String r0 = r3.getText$foundation_release()
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L21
            r0 = r3
            androidx.compose.foundation.text.selection.BaseTextPreparedSelection r0 = (androidx.compose.foundation.text.selection.BaseTextPreparedSelection) r0
            long r0 = r3.originalSelection
            int r0 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r0)
            long r1 = r3.selection
            int r1 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r1)
            long r0 = androidx.compose.ui.text.TextRangeKt.TextRange(r0, r1)
            r3.selection = r0
        L21:
            java.lang.String r0 = "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r0)
            r0 = r3
            androidx.compose.foundation.text.selection.BaseTextPreparedSelection r0 = (androidx.compose.foundation.text.selection.BaseTextPreparedSelection) r0
            return r3
    }

    public final void setAnnotatedString(androidx.compose.ui.text.AnnotatedString r1) {
            r0 = this;
            r0.annotatedString = r1
            return
    }

    protected final void setCursor(int r1) {
            r0 = this;
            r0.setSelection(r1, r1)
            return
    }

    protected final void setSelection(int r1, int r2) {
            r0 = this;
            long r1 = androidx.compose.ui.text.TextRangeKt.TextRange(r1, r2)
            r0.selection = r1
            return
    }

    /* renamed from: setSelection-5zc-tL8  reason: not valid java name */
    public final void m1326setSelection5zctL8(long r1) {
            r0 = this;
            r0.selection = r1
            return
    }
}
