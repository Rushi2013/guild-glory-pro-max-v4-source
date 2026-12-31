package androidx.compose.ui.text;
/* compiled from: TextLayoutResult.kt */
@kotlin.Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ$\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007ø\u0001\u0000¢\u0006\u0004\b(\u0010)J\u0013\u0010*\u001a\u00020\n2\b\u0010+\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\u000e\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u001aJ\u000e\u0010/\u001a\u00020!2\u0006\u0010.\u001a\u00020\u001aJ\u000e\u00100\u001a\u00020!2\u0006\u0010.\u001a\u00020\u001aJ\u0016\u00101\u001a\u00020\u00102\u0006\u0010.\u001a\u00020\u001a2\u0006\u00102\u001a\u00020\nJ\u000e\u00103\u001a\u00020\u00102\u0006\u00104\u001a\u00020\u001aJ\u000e\u00105\u001a\u00020\u00102\u0006\u00104\u001a\u00020\u001aJ\u0018\u00106\u001a\u00020\u001a2\u0006\u00104\u001a\u00020\u001a2\b\b\u0002\u00107\u001a\u00020\nJ\u000e\u00108\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020\u001aJ\u000e\u00109\u001a\u00020\u001a2\u0006\u0010:\u001a\u00020\u0010J\u000e\u0010;\u001a\u00020\u00102\u0006\u00104\u001a\u00020\u001aJ\u000e\u0010<\u001a\u00020\u00102\u0006\u00104\u001a\u00020\u001aJ\u000e\u0010=\u001a\u00020\u001a2\u0006\u00104\u001a\u00020\u001aJ\u000e\u0010>\u001a\u00020\u00102\u0006\u00104\u001a\u00020\u001aJ\u0018\u0010?\u001a\u00020\u001a2\u0006\u0010@\u001a\u00020Aø\u0001\u0000¢\u0006\u0004\bB\u0010CJ\u000e\u0010D\u001a\u00020-2\u0006\u0010.\u001a\u00020\u001aJ\u0016\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020\u001a2\u0006\u0010H\u001a\u00020\u001aJ\u001b\u0010I\u001a\u00020J2\u0006\u0010.\u001a\u00020\u001aø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bK\u0010LJ\b\u0010M\u001a\u00020\u001aH\u0016J\u000e\u0010N\u001a\u00020\n2\u0006\u00104\u001a\u00020\u001aJ\b\u0010O\u001a\u00020PH\u0016R\u0011\u0010\t\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\fR\u0011\u0010\u0015\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!0 ¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0019\u0010\u0006\u001a\u00020\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010&\u001a\u0004\b$\u0010%\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006Q"}, d2 = {"Landroidx/compose/ui/text/TextLayoutResult;", "", "layoutInput", "Landroidx/compose/ui/text/TextLayoutInput;", "multiParagraph", "Landroidx/compose/ui/text/MultiParagraph;", "size", "Landroidx/compose/ui/unit/IntSize;", "(Landroidx/compose/ui/text/TextLayoutInput;Landroidx/compose/ui/text/MultiParagraph;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "didOverflowHeight", "", "getDidOverflowHeight", "()Z", "didOverflowWidth", "getDidOverflowWidth", "firstBaseline", "", "getFirstBaseline", "()F", "hasVisualOverflow", "getHasVisualOverflow", "lastBaseline", "getLastBaseline", "getLayoutInput", "()Landroidx/compose/ui/text/TextLayoutInput;", "lineCount", "", "getLineCount", "()I", "getMultiParagraph", "()Landroidx/compose/ui/text/MultiParagraph;", "placeholderRects", "", "Landroidx/compose/ui/geometry/Rect;", "getPlaceholderRects", "()Ljava/util/List;", "getSize-YbymL2g", "()J", "J", "copy", "copy-O0kMr_c", "(Landroidx/compose/ui/text/TextLayoutInput;J)Landroidx/compose/ui/text/TextLayoutResult;", "equals", "other", "getBidiRunDirection", "Landroidx/compose/ui/text/style/ResolvedTextDirection;", "offset", "getBoundingBox", "getCursorRect", "getHorizontalPosition", "usePrimaryDirection", "getLineBaseline", "lineIndex", "getLineBottom", "getLineEnd", "visibleEnd", "getLineForOffset", "getLineForVerticalPosition", "vertical", "getLineLeft", "getLineRight", "getLineStart", "getLineTop", "getOffsetForPosition", "position", "Landroidx/compose/ui/geometry/Offset;", "getOffsetForPosition-k-4lQ0M", "(J)I", "getParagraphDirection", "getPathForRange", "Landroidx/compose/ui/graphics/Path;", "start", "end", "getWordBoundary", "Landroidx/compose/ui/text/TextRange;", "getWordBoundary--jx7JFs", "(I)J", "hashCode", "isLineEllipsized", "toString", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextLayoutResult {
    public static final int $stable = 8;
    private final float firstBaseline;
    private final float lastBaseline;
    private final androidx.compose.ui.text.TextLayoutInput layoutInput;
    private final androidx.compose.ui.text.MultiParagraph multiParagraph;
    private final java.util.List<androidx.compose.ui.geometry.Rect> placeholderRects;
    private final long size;

    static {
            return
    }

    private TextLayoutResult(androidx.compose.ui.text.TextLayoutInput r1, androidx.compose.ui.text.MultiParagraph r2, long r3) {
            r0 = this;
            r0.<init>()
            r0.layoutInput = r1
            r0.multiParagraph = r2
            r0.size = r3
            float r1 = r2.getFirstBaseline()
            r0.firstBaseline = r1
            float r1 = r2.getLastBaseline()
            r0.lastBaseline = r1
            java.util.List r1 = r2.getPlaceholderRects()
            r0.placeholderRects = r1
            return
    }

    public /* synthetic */ TextLayoutResult(androidx.compose.ui.text.TextLayoutInput r1, androidx.compose.ui.text.MultiParagraph r2, long r3, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            return
    }

    /* renamed from: copy-O0kMr_c$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.text.TextLayoutResult m5754copyO0kMr_c$default(androidx.compose.ui.text.TextLayoutResult r0, androidx.compose.ui.text.TextLayoutInput r1, long r2, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L6
            androidx.compose.ui.text.TextLayoutInput r1 = r0.layoutInput
        L6:
            r4 = r4 & 2
            if (r4 == 0) goto Lc
            long r2 = r0.size
        Lc:
            androidx.compose.ui.text.TextLayoutResult r0 = r0.m5755copyO0kMr_c(r1, r2)
            return r0
    }

    public static /* synthetic */ int getLineEnd$default(androidx.compose.ui.text.TextLayoutResult r0, int r1, boolean r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            int r0 = r0.getLineEnd(r1, r2)
            return r0
    }

    /* renamed from: copy-O0kMr_c  reason: not valid java name */
    public final androidx.compose.ui.text.TextLayoutResult m5755copyO0kMr_c(androidx.compose.ui.text.TextLayoutInput r8, long r9) {
            r7 = this;
            androidx.compose.ui.text.TextLayoutResult r6 = new androidx.compose.ui.text.TextLayoutResult
            androidx.compose.ui.text.MultiParagraph r2 = r7.multiParagraph
            r5 = 0
            r0 = r6
            r1 = r8
            r3 = r9
            r0.<init>(r1, r2, r3, r5)
            return r6
    }

    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof androidx.compose.ui.text.TextLayoutResult
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.text.TextLayoutInput r1 = r7.layoutInput
            androidx.compose.ui.text.TextLayoutResult r8 = (androidx.compose.ui.text.TextLayoutResult) r8
            androidx.compose.ui.text.TextLayoutInput r3 = r8.layoutInput
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            androidx.compose.ui.text.MultiParagraph r1 = r7.multiParagraph
            androidx.compose.ui.text.MultiParagraph r3 = r8.multiParagraph
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            long r3 = r7.size
            long r5 = r8.size
            boolean r1 = androidx.compose.ui.unit.IntSize.m6467equalsimpl0(r3, r5)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            float r1 = r7.firstBaseline
            float r3 = r8.firstBaseline
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L49
            float r1 = r7.lastBaseline
            float r3 = r8.lastBaseline
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L49
            java.util.List<androidx.compose.ui.geometry.Rect> r1 = r7.placeholderRects
            java.util.List<androidx.compose.ui.geometry.Rect> r8 = r8.placeholderRects
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r8)
            if (r8 != 0) goto L48
            return r2
        L48:
            return r0
        L49:
            return r2
    }

    public final androidx.compose.ui.text.style.ResolvedTextDirection getBidiRunDirection(int r2) {
            r1 = this;
            androidx.compose.ui.text.MultiParagraph r0 = r1.multiParagraph
            androidx.compose.ui.text.style.ResolvedTextDirection r2 = r0.getBidiRunDirection(r2)
            return r2
    }

    public final androidx.compose.ui.geometry.Rect getBoundingBox(int r2) {
            r1 = this;
            androidx.compose.ui.text.MultiParagraph r0 = r1.multiParagraph
            androidx.compose.ui.geometry.Rect r2 = r0.getBoundingBox(r2)
            return r2
    }

    public final androidx.compose.ui.geometry.Rect getCursorRect(int r2) {
            r1 = this;
            androidx.compose.ui.text.MultiParagraph r0 = r1.multiParagraph
            androidx.compose.ui.geometry.Rect r2 = r0.getCursorRect(r2)
            return r2
    }

    public final boolean getDidOverflowHeight() {
            r2 = this;
            androidx.compose.ui.text.MultiParagraph r0 = r2.multiParagraph
            boolean r0 = r0.getDidExceedMaxLines()
            if (r0 != 0) goto L1c
            long r0 = r2.size
            int r0 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r0)
            float r0 = (float) r0
            androidx.compose.ui.text.MultiParagraph r1 = r2.multiParagraph
            float r1 = r1.getHeight()
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto L1a
            goto L1c
        L1a:
            r0 = 0
            goto L1d
        L1c:
            r0 = 1
        L1d:
            return r0
    }

    public final boolean getDidOverflowWidth() {
            r2 = this;
            long r0 = r2.size
            int r0 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r0)
            float r0 = (float) r0
            androidx.compose.ui.text.MultiParagraph r1 = r2.multiParagraph
            float r1 = r1.getWidth()
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto L13
            r0 = 1
            goto L14
        L13:
            r0 = 0
        L14:
            return r0
    }

    public final float getFirstBaseline() {
            r1 = this;
            float r0 = r1.firstBaseline
            return r0
    }

    public final boolean getHasVisualOverflow() {
            r1 = this;
            boolean r0 = r1.getDidOverflowWidth()
            if (r0 != 0) goto Lf
            boolean r0 = r1.getDidOverflowHeight()
            if (r0 == 0) goto Ld
            goto Lf
        Ld:
            r0 = 0
            goto L10
        Lf:
            r0 = 1
        L10:
            return r0
    }

    public final float getHorizontalPosition(int r2, boolean r3) {
            r1 = this;
            androidx.compose.ui.text.MultiParagraph r0 = r1.multiParagraph
            float r2 = r0.getHorizontalPosition(r2, r3)
            return r2
    }

    public final float getLastBaseline() {
            r1 = this;
            float r0 = r1.lastBaseline
            return r0
    }

    public final androidx.compose.ui.text.TextLayoutInput getLayoutInput() {
            r1 = this;
            androidx.compose.ui.text.TextLayoutInput r0 = r1.layoutInput
            return r0
    }

    public final float getLineBaseline(int r2) {
            r1 = this;
            androidx.compose.ui.text.MultiParagraph r0 = r1.multiParagraph
            float r2 = r0.getLineBaseline(r2)
            return r2
    }

    public final float getLineBottom(int r2) {
            r1 = this;
            androidx.compose.ui.text.MultiParagraph r0 = r1.multiParagraph
            float r2 = r0.getLineBottom(r2)
            return r2
    }

    public final int getLineCount() {
            r1 = this;
            androidx.compose.ui.text.MultiParagraph r0 = r1.multiParagraph
            int r0 = r0.getLineCount()
            return r0
    }

    public final int getLineEnd(int r2, boolean r3) {
            r1 = this;
            androidx.compose.ui.text.MultiParagraph r0 = r1.multiParagraph
            int r2 = r0.getLineEnd(r2, r3)
            return r2
    }

    public final int getLineForOffset(int r2) {
            r1 = this;
            androidx.compose.ui.text.MultiParagraph r0 = r1.multiParagraph
            int r2 = r0.getLineForOffset(r2)
            return r2
    }

    public final int getLineForVerticalPosition(float r2) {
            r1 = this;
            androidx.compose.ui.text.MultiParagraph r0 = r1.multiParagraph
            int r2 = r0.getLineForVerticalPosition(r2)
            return r2
    }

    public final float getLineLeft(int r2) {
            r1 = this;
            androidx.compose.ui.text.MultiParagraph r0 = r1.multiParagraph
            float r2 = r0.getLineLeft(r2)
            return r2
    }

    public final float getLineRight(int r2) {
            r1 = this;
            androidx.compose.ui.text.MultiParagraph r0 = r1.multiParagraph
            float r2 = r0.getLineRight(r2)
            return r2
    }

    public final int getLineStart(int r2) {
            r1 = this;
            androidx.compose.ui.text.MultiParagraph r0 = r1.multiParagraph
            int r2 = r0.getLineStart(r2)
            return r2
    }

    public final float getLineTop(int r2) {
            r1 = this;
            androidx.compose.ui.text.MultiParagraph r0 = r1.multiParagraph
            float r2 = r0.getLineTop(r2)
            return r2
    }

    public final androidx.compose.ui.text.MultiParagraph getMultiParagraph() {
            r1 = this;
            androidx.compose.ui.text.MultiParagraph r0 = r1.multiParagraph
            return r0
    }

    /* renamed from: getOffsetForPosition-k-4lQ0M  reason: not valid java name */
    public final int m5756getOffsetForPositionk4lQ0M(long r2) {
            r1 = this;
            androidx.compose.ui.text.MultiParagraph r0 = r1.multiParagraph
            int r2 = r0.m5650getOffsetForPositionk4lQ0M(r2)
            return r2
    }

    public final androidx.compose.ui.text.style.ResolvedTextDirection getParagraphDirection(int r2) {
            r1 = this;
            androidx.compose.ui.text.MultiParagraph r0 = r1.multiParagraph
            androidx.compose.ui.text.style.ResolvedTextDirection r2 = r0.getParagraphDirection(r2)
            return r2
    }

    public final androidx.compose.ui.graphics.Path getPathForRange(int r2, int r3) {
            r1 = this;
            androidx.compose.ui.text.MultiParagraph r0 = r1.multiParagraph
            androidx.compose.ui.graphics.Path r2 = r0.getPathForRange(r2, r3)
            return r2
    }

    public final java.util.List<androidx.compose.ui.geometry.Rect> getPlaceholderRects() {
            r1 = this;
            java.util.List<androidx.compose.ui.geometry.Rect> r0 = r1.placeholderRects
            return r0
    }

    /* renamed from: getSize-YbymL2g  reason: not valid java name */
    public final long m5757getSizeYbymL2g() {
            r2 = this;
            long r0 = r2.size
            return r0
    }

    /* renamed from: getWordBoundary--jx7JFs  reason: not valid java name */
    public final long m5758getWordBoundaryjx7JFs(int r3) {
            r2 = this;
            androidx.compose.ui.text.MultiParagraph r0 = r2.multiParagraph
            long r0 = r0.m5652getWordBoundaryjx7JFs(r3)
            return r0
    }

    public int hashCode() {
            r3 = this;
            androidx.compose.ui.text.TextLayoutInput r0 = r3.layoutInput
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            androidx.compose.ui.text.MultiParagraph r1 = r3.multiParagraph
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.size
            int r1 = androidx.compose.ui.unit.IntSize.m6470hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r3.firstBaseline
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r3.lastBaseline
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.util.List<androidx.compose.ui.geometry.Rect> r1 = r3.placeholderRects
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }

    public final boolean isLineEllipsized(int r2) {
            r1 = this;
            androidx.compose.ui.text.MultiParagraph r0 = r1.multiParagraph
            boolean r2 = r0.isLineEllipsized(r2)
            return r2
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TextLayoutResult(layoutInput="
            r0.<init>(r1)
            androidx.compose.ui.text.TextLayoutInput r1 = r3.layoutInput
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", multiParagraph="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.ui.text.MultiParagraph r1 = r3.multiParagraph
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", size="
            java.lang.StringBuilder r0 = r0.append(r1)
            long r1 = r3.size
            java.lang.String r1 = androidx.compose.ui.unit.IntSize.m6472toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", firstBaseline="
            java.lang.StringBuilder r0 = r0.append(r1)
            float r1 = r3.firstBaseline
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", lastBaseline="
            java.lang.StringBuilder r0 = r0.append(r1)
            float r1 = r3.lastBaseline
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", placeholderRects="
            java.lang.StringBuilder r0 = r0.append(r1)
            java.util.List<androidx.compose.ui.geometry.Rect> r1 = r3.placeholderRects
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
