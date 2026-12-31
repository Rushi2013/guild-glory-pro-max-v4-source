package androidx.compose.ui.text;
/* compiled from: MultiParagraph.kt */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0080\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0002\u0010\fJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\nHÆ\u0003J\t\u0010%\u001a\u00020\nHÆ\u0003JO\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\u0005HÖ\u0001J\t\u0010+\u001a\u00020,HÖ\u0001J\n\u0010-\u001a\u00020.*\u00020.J\n\u0010-\u001a\u00020/*\u00020/J\u001e\u0010-\u001a\u000200*\u0002002\b\b\u0002\u00101\u001a\u00020(ø\u0001\u0000¢\u0006\u0004\b2\u00103J\n\u00104\u001a\u00020\u0005*\u00020\u0005J\n\u00105\u001a\u00020\u0005*\u00020\u0005J\n\u00106\u001a\u00020\n*\u00020\nJ\u0014\u00107\u001a\u000208*\u000208ø\u0001\u0000¢\u0006\u0004\b9\u0010:J\n\u00107\u001a\u00020.*\u00020.J\n\u0010;\u001a\u00020\u0005*\u00020\u0005J\n\u0010<\u001a\u00020\u0005*\u00020\u0005J\n\u0010=\u001a\u00020\n*\u00020\nR\u001a\u0010\u000b\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0012\"\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0012\"\u0004\b\u001c\u0010\u0015R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u000e\"\u0004\b\u001e\u0010\u0010\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006>"}, d2 = {"Landroidx/compose/ui/text/ParagraphInfo;", "", "paragraph", "Landroidx/compose/ui/text/Paragraph;", "startIndex", "", "endIndex", "startLineIndex", "endLineIndex", "top", "", "bottom", "(Landroidx/compose/ui/text/Paragraph;IIIIFF)V", "getBottom", "()F", "setBottom", "(F)V", "getEndIndex", "()I", "getEndLineIndex", "setEndLineIndex", "(I)V", "length", "getLength", "getParagraph", "()Landroidx/compose/ui/text/Paragraph;", "getStartIndex", "getStartLineIndex", "setStartLineIndex", "getTop", "setTop", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "", "toGlobal", "Landroidx/compose/ui/geometry/Rect;", "Landroidx/compose/ui/graphics/Path;", "Landroidx/compose/ui/text/TextRange;", "treatZeroAsNull", "toGlobal-xdX6-G0", "(JZ)J", "toGlobalIndex", "toGlobalLineIndex", "toGlobalYPosition", "toLocal", "Landroidx/compose/ui/geometry/Offset;", "toLocal-MK-Hz9U", "(J)J", "toLocalIndex", "toLocalLineIndex", "toLocalYPosition", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ParagraphInfo {
    public static final int $stable = 8;
    private float bottom;
    private final int endIndex;
    private int endLineIndex;
    private final androidx.compose.ui.text.Paragraph paragraph;
    private final int startIndex;
    private int startLineIndex;
    private float top;

    static {
            return
    }

    public ParagraphInfo(androidx.compose.ui.text.Paragraph r1, int r2, int r3, int r4, int r5, float r6, float r7) {
            r0 = this;
            r0.<init>()
            r0.paragraph = r1
            r0.startIndex = r2
            r0.endIndex = r3
            r0.startLineIndex = r4
            r0.endLineIndex = r5
            r0.top = r6
            r0.bottom = r7
            return
    }

    public /* synthetic */ ParagraphInfo(androidx.compose.ui.text.Paragraph r11, int r12, int r13, int r14, int r15, float r16, float r17, int r18, kotlin.jvm.internal.DefaultConstructorMarker r19) {
            r10 = this;
            r0 = r18 & 8
            r1 = -1
            if (r0 == 0) goto L7
            r6 = r1
            goto L8
        L7:
            r6 = r14
        L8:
            r0 = r18 & 16
            if (r0 == 0) goto Le
            r7 = r1
            goto Lf
        Le:
            r7 = r15
        Lf:
            r0 = r18 & 32
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r0 == 0) goto L17
            r8 = r1
            goto L19
        L17:
            r8 = r16
        L19:
            r0 = r18 & 64
            if (r0 == 0) goto L1f
            r9 = r1
            goto L21
        L1f:
            r9 = r17
        L21:
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            return
    }

    public static /* synthetic */ androidx.compose.ui.text.ParagraphInfo copy$default(androidx.compose.ui.text.ParagraphInfo r5, androidx.compose.ui.text.Paragraph r6, int r7, int r8, int r9, int r10, float r11, float r12, int r13, java.lang.Object r14) {
            r14 = r13 & 1
            if (r14 == 0) goto L6
            androidx.compose.ui.text.Paragraph r6 = r5.paragraph
        L6:
            r14 = r13 & 2
            if (r14 == 0) goto Lc
            int r7 = r5.startIndex
        Lc:
            r14 = r7
            r7 = r13 & 4
            if (r7 == 0) goto L13
            int r8 = r5.endIndex
        L13:
            r0 = r8
            r7 = r13 & 8
            if (r7 == 0) goto L1a
            int r9 = r5.startLineIndex
        L1a:
            r1 = r9
            r7 = r13 & 16
            if (r7 == 0) goto L21
            int r10 = r5.endLineIndex
        L21:
            r2 = r10
            r7 = r13 & 32
            if (r7 == 0) goto L28
            float r11 = r5.top
        L28:
            r3 = r11
            r7 = r13 & 64
            if (r7 == 0) goto L2f
            float r12 = r5.bottom
        L2f:
            r4 = r12
            r7 = r5
            r8 = r6
            r9 = r14
            r10 = r0
            r11 = r1
            r12 = r2
            r13 = r3
            r14 = r4
            androidx.compose.ui.text.ParagraphInfo r5 = r7.copy(r8, r9, r10, r11, r12, r13, r14)
            return r5
    }

    /* renamed from: toGlobal-xdX6-G0$default  reason: not valid java name */
    public static /* synthetic */ long m5663toGlobalxdX6G0$default(androidx.compose.ui.text.ParagraphInfo r0, long r1, boolean r3, int r4, java.lang.Object r5) {
            r5 = 1
            r4 = r4 & r5
            if (r4 == 0) goto L5
            r3 = r5
        L5:
            long r0 = r0.m5664toGlobalxdX6G0(r1, r3)
            return r0
    }

    public final androidx.compose.ui.text.Paragraph component1() {
            r1 = this;
            androidx.compose.ui.text.Paragraph r0 = r1.paragraph
            return r0
    }

    public final int component2() {
            r1 = this;
            int r0 = r1.startIndex
            return r0
    }

    public final int component3() {
            r1 = this;
            int r0 = r1.endIndex
            return r0
    }

    public final int component4() {
            r1 = this;
            int r0 = r1.startLineIndex
            return r0
    }

    public final int component5() {
            r1 = this;
            int r0 = r1.endLineIndex
            return r0
    }

    public final float component6() {
            r1 = this;
            float r0 = r1.top
            return r0
    }

    public final float component7() {
            r1 = this;
            float r0 = r1.bottom
            return r0
    }

    public final androidx.compose.ui.text.ParagraphInfo copy(androidx.compose.ui.text.Paragraph r10, int r11, int r12, int r13, int r14, float r15, float r16) {
            r9 = this;
            androidx.compose.ui.text.ParagraphInfo r8 = new androidx.compose.ui.text.ParagraphInfo
            r0 = r8
            r1 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            r7 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r8
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.ui.text.ParagraphInfo
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.text.ParagraphInfo r5 = (androidx.compose.ui.text.ParagraphInfo) r5
            androidx.compose.ui.text.Paragraph r1 = r4.paragraph
            androidx.compose.ui.text.Paragraph r3 = r5.paragraph
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            int r1 = r4.startIndex
            int r3 = r5.startIndex
            if (r1 == r3) goto L1e
            return r2
        L1e:
            int r1 = r4.endIndex
            int r3 = r5.endIndex
            if (r1 == r3) goto L25
            return r2
        L25:
            int r1 = r4.startLineIndex
            int r3 = r5.startLineIndex
            if (r1 == r3) goto L2c
            return r2
        L2c:
            int r1 = r4.endLineIndex
            int r3 = r5.endLineIndex
            if (r1 == r3) goto L33
            return r2
        L33:
            float r1 = r4.top
            float r3 = r5.top
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L3e
            return r2
        L3e:
            float r1 = r4.bottom
            float r5 = r5.bottom
            int r5 = java.lang.Float.compare(r1, r5)
            if (r5 == 0) goto L49
            return r2
        L49:
            return r0
    }

    public final float getBottom() {
            r1 = this;
            float r0 = r1.bottom
            return r0
    }

    public final int getEndIndex() {
            r1 = this;
            int r0 = r1.endIndex
            return r0
    }

    public final int getEndLineIndex() {
            r1 = this;
            int r0 = r1.endLineIndex
            return r0
    }

    public final int getLength() {
            r2 = this;
            int r0 = r2.endIndex
            int r1 = r2.startIndex
            int r0 = r0 - r1
            return r0
    }

    public final androidx.compose.ui.text.Paragraph getParagraph() {
            r1 = this;
            androidx.compose.ui.text.Paragraph r0 = r1.paragraph
            return r0
    }

    public final int getStartIndex() {
            r1 = this;
            int r0 = r1.startIndex
            return r0
    }

    public final int getStartLineIndex() {
            r1 = this;
            int r0 = r1.startLineIndex
            return r0
    }

    public final float getTop() {
            r1 = this;
            float r0 = r1.top
            return r0
    }

    public int hashCode() {
            r2 = this;
            androidx.compose.ui.text.Paragraph r0 = r2.paragraph
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            int r1 = r2.startIndex
            int r1 = java.lang.Integer.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.endIndex
            int r1 = java.lang.Integer.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.startLineIndex
            int r1 = java.lang.Integer.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.endLineIndex
            int r1 = java.lang.Integer.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.top
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.bottom
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }

    public final void setBottom(float r1) {
            r0 = this;
            r0.bottom = r1
            return
    }

    public final void setEndLineIndex(int r1) {
            r0 = this;
            r0.endLineIndex = r1
            return
    }

    public final void setStartLineIndex(int r1) {
            r0 = this;
            r0.startLineIndex = r1
            return
    }

    public final void setTop(float r1) {
            r0 = this;
            r0.top = r1
            return
    }

    public final androidx.compose.ui.geometry.Rect toGlobal(androidx.compose.ui.geometry.Rect r3) {
            r2 = this;
            r0 = 0
            float r1 = r2.top
            long r0 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r1)
            androidx.compose.ui.geometry.Rect r3 = r3.m3636translatek4lQ0M(r0)
            return r3
    }

    public final androidx.compose.ui.graphics.Path toGlobal(androidx.compose.ui.graphics.Path r3) {
            r2 = this;
            r0 = 0
            float r1 = r2.top
            long r0 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r1)
            r3.mo3735translatek4lQ0M(r0)
            return r3
    }

    /* renamed from: toGlobal-xdX6-G0  reason: not valid java name */
    public final long m5664toGlobalxdX6G0(long r3, boolean r5) {
            r2 = this;
            if (r5 == 0) goto L15
            androidx.compose.ui.text.TextRange$Companion r5 = androidx.compose.ui.text.TextRange.Companion
            long r0 = r5.m5789getZerod9O1mEE()
            boolean r5 = androidx.compose.ui.text.TextRange.m5777equalsimpl0(r3, r0)
            if (r5 == 0) goto L15
            androidx.compose.ui.text.TextRange$Companion r3 = androidx.compose.ui.text.TextRange.Companion
            long r3 = r3.m5789getZerod9O1mEE()
            return r3
        L15:
            int r5 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r3)
            int r5 = r2.toGlobalIndex(r5)
            int r3 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r3)
            int r3 = r2.toGlobalIndex(r3)
            long r3 = androidx.compose.ui.text.TextRangeKt.TextRange(r5, r3)
            return r3
    }

    public final int toGlobalIndex(int r2) {
            r1 = this;
            int r0 = r1.startIndex
            int r2 = r2 + r0
            return r2
    }

    public final int toGlobalLineIndex(int r2) {
            r1 = this;
            int r0 = r1.startLineIndex
            int r2 = r2 + r0
            return r2
    }

    public final float toGlobalYPosition(float r2) {
            r1 = this;
            float r0 = r1.top
            float r2 = r2 + r0
            return r2
    }

    public final androidx.compose.ui.geometry.Rect toLocal(androidx.compose.ui.geometry.Rect r3) {
            r2 = this;
            float r0 = r2.top
            float r0 = -r0
            r1 = 0
            long r0 = androidx.compose.ui.geometry.OffsetKt.Offset(r1, r0)
            androidx.compose.ui.geometry.Rect r3 = r3.m3636translatek4lQ0M(r0)
            return r3
    }

    /* renamed from: toLocal-MK-Hz9U  reason: not valid java name */
    public final long m5665toLocalMKHz9U(long r2) {
            r1 = this;
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r2)
            float r2 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r2)
            float r3 = r1.top
            float r2 = r2 - r3
            long r2 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r2)
            return r2
    }

    public final int toLocalIndex(int r3) {
            r2 = this;
            int r0 = r2.startIndex
            int r1 = r2.endIndex
            int r3 = kotlin.ranges.RangesKt.coerceIn(r3, r0, r1)
            int r0 = r2.startIndex
            int r3 = r3 - r0
            return r3
    }

    public final int toLocalLineIndex(int r2) {
            r1 = this;
            int r0 = r1.startLineIndex
            int r2 = r2 - r0
            return r2
    }

    public final float toLocalYPosition(float r2) {
            r1 = this;
            float r0 = r1.top
            float r2 = r2 - r0
            return r2
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ParagraphInfo(paragraph="
            r0.<init>(r1)
            androidx.compose.ui.text.Paragraph r1 = r2.paragraph
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", startIndex="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.startIndex
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", endIndex="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.endIndex
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", startLineIndex="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.startLineIndex
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", endLineIndex="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.endLineIndex
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", top="
            java.lang.StringBuilder r0 = r0.append(r1)
            float r1 = r2.top
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", bottom="
            java.lang.StringBuilder r0 = r0.append(r1)
            float r1 = r2.bottom
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
