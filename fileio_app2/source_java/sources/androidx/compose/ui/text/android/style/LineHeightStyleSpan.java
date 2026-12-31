package androidx.compose.ui.text.android.style;
/* compiled from: LineHeightStyleSpan.android.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\n\u001a\u00020\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J8\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J'\u0010$\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0000¢\u0006\u0002\b%R\u000e\u0010\f\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006&"}, d2 = {"Landroidx/compose/ui/text/android/style/LineHeightStyleSpan;", "Landroid/text/style/LineHeightSpan;", "lineHeight", "", "startIndex", "", "endIndex", "trimFirstLineTop", "", "trimLastLineBottom", "topRatio", "(FIIZZF)V", "ascent", "descent", "firstAscent", "<set-?>", "firstAscentDiff", "getFirstAscentDiff", "()I", "lastDescent", "lastDescentDiff", "getLastDescentDiff", "getLineHeight", "()F", "getTrimLastLineBottom", "()Z", "calculateTargetMetrics", "", "fontMetricsInt", "Landroid/graphics/Paint$FontMetricsInt;", "chooseHeight", "text", "", "start", "end", "spanStartVertical", "copy", "copy$ui_text_release", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LineHeightStyleSpan implements android.text.style.LineHeightSpan {
    public static final int $stable = 8;
    private int ascent;
    private int descent;
    private final int endIndex;
    private int firstAscent;
    private int firstAscentDiff;
    private int lastDescent;
    private int lastDescentDiff;
    private final float lineHeight;
    private final int startIndex;
    private final float topRatio;
    private final boolean trimFirstLineTop;
    private final boolean trimLastLineBottom;

    static {
            return
    }

    public LineHeightStyleSpan(float r1, int r2, int r3, boolean r4, boolean r5, float r6) {
            r0 = this;
            r0.<init>()
            r0.lineHeight = r1
            r0.startIndex = r2
            r0.endIndex = r3
            r0.trimFirstLineTop = r4
            r0.trimLastLineBottom = r5
            r0.topRatio = r6
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0.firstAscent = r1
            r0.ascent = r1
            r0.descent = r1
            r0.lastDescent = r1
            r1 = 0
            int r1 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r1 > 0) goto L25
            r1 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r1 > 0) goto L25
            goto L2b
        L25:
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r1 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r1 != 0) goto L2c
        L2b:
            return
        L2c:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "topRatio should be in [0..1] range or -1"
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
    }

    private final void calculateTargetMetrics(android.graphics.Paint.FontMetricsInt r5) {
            r4 = this;
            int r0 = androidx.compose.ui.text.android.style.LineHeightStyleSpan_androidKt.lineHeight(r5)
            float r1 = r4.lineHeight
            double r1 = (double) r1
            double r1 = java.lang.Math.ceil(r1)
            float r1 = (float) r1
            int r1 = (int) r1
            int r0 = r1 - r0
            float r2 = r4.topRatio
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r3 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r3 != 0) goto L24
            int r2 = r5.ascent
            float r2 = (float) r2
            float r2 = java.lang.Math.abs(r2)
            int r3 = androidx.compose.ui.text.android.style.LineHeightStyleSpan_androidKt.lineHeight(r5)
            float r3 = (float) r3
            float r2 = r2 / r3
        L24:
            if (r0 > 0) goto L2e
            float r0 = (float) r0
            float r0 = r0 * r2
            double r2 = (double) r0
            double r2 = java.lang.Math.ceil(r2)
            goto L38
        L2e:
            float r0 = (float) r0
            r3 = 1065353216(0x3f800000, float:1.0)
            float r3 = r3 - r2
            float r0 = r0 * r3
            double r2 = (double) r0
            double r2 = java.lang.Math.ceil(r2)
        L38:
            float r0 = (float) r2
            int r0 = (int) r0
            int r2 = r5.descent
            int r2 = r2 + r0
            r4.descent = r2
            int r2 = r2 - r1
            r4.ascent = r2
            boolean r0 = r4.trimFirstLineTop
            if (r0 == 0) goto L48
            int r2 = r5.ascent
        L48:
            r4.firstAscent = r2
            boolean r0 = r4.trimLastLineBottom
            if (r0 == 0) goto L51
            int r0 = r5.descent
            goto L53
        L51:
            int r0 = r4.descent
        L53:
            r4.lastDescent = r0
            int r0 = r5.ascent
            int r1 = r4.firstAscent
            int r0 = r0 - r1
            r4.firstAscentDiff = r0
            int r0 = r4.lastDescent
            int r5 = r5.descent
            int r0 = r0 - r5
            r4.lastDescentDiff = r0
            return
    }

    public static /* synthetic */ androidx.compose.ui.text.android.style.LineHeightStyleSpan copy$ui_text_release$default(androidx.compose.ui.text.android.style.LineHeightStyleSpan r0, int r1, int r2, boolean r3, int r4, java.lang.Object r5) {
            r4 = r4 & 4
            if (r4 == 0) goto L6
            boolean r3 = r0.trimFirstLineTop
        L6:
            androidx.compose.ui.text.android.style.LineHeightStyleSpan r0 = r0.copy$ui_text_release(r1, r2, r3)
            return r0
    }

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(java.lang.CharSequence r1, int r2, int r3, int r4, int r5, android.graphics.Paint.FontMetricsInt r6) {
            r0 = this;
            int r1 = androidx.compose.ui.text.android.style.LineHeightStyleSpan_androidKt.lineHeight(r6)
            if (r1 > 0) goto L7
            return
        L7:
            int r1 = r0.startIndex
            r4 = 1
            r5 = 0
            if (r2 != r1) goto Lf
            r1 = r4
            goto L10
        Lf:
            r1 = r5
        L10:
            int r2 = r0.endIndex
            if (r3 != r2) goto L15
            goto L16
        L15:
            r4 = r5
        L16:
            if (r1 == 0) goto L23
            if (r4 == 0) goto L23
            boolean r2 = r0.trimFirstLineTop
            if (r2 == 0) goto L23
            boolean r2 = r0.trimLastLineBottom
            if (r2 == 0) goto L23
            return
        L23:
            int r2 = r0.firstAscent
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r2 != r3) goto L2c
            r0.calculateTargetMetrics(r6)
        L2c:
            if (r1 == 0) goto L31
            int r1 = r0.firstAscent
            goto L33
        L31:
            int r1 = r0.ascent
        L33:
            r6.ascent = r1
            if (r4 == 0) goto L3a
            int r1 = r0.lastDescent
            goto L3c
        L3a:
            int r1 = r0.descent
        L3c:
            r6.descent = r1
            return
    }

    public final androidx.compose.ui.text.android.style.LineHeightStyleSpan copy$ui_text_release(int r9, int r10, boolean r11) {
            r8 = this;
            androidx.compose.ui.text.android.style.LineHeightStyleSpan r7 = new androidx.compose.ui.text.android.style.LineHeightStyleSpan
            float r1 = r8.lineHeight
            boolean r5 = r8.trimLastLineBottom
            float r6 = r8.topRatio
            r0 = r7
            r2 = r9
            r3 = r10
            r4 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r7
    }

    public final int getFirstAscentDiff() {
            r1 = this;
            int r0 = r1.firstAscentDiff
            return r0
    }

    public final int getLastDescentDiff() {
            r1 = this;
            int r0 = r1.lastDescentDiff
            return r0
    }

    public final float getLineHeight() {
            r1 = this;
            float r0 = r1.lineHeight
            return r0
    }

    public final boolean getTrimLastLineBottom() {
            r1 = this;
            boolean r0 = r1.trimLastLineBottom
            return r0
    }
}
