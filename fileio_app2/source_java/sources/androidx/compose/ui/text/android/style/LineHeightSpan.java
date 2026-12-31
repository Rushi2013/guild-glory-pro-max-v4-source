package androidx.compose.ui.text.android.style;
/* compiled from: LineHeightSpan.android.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J8\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/text/android/style/LineHeightSpan;", "Landroid/text/style/LineHeightSpan;", "lineHeight", "", "(F)V", "getLineHeight", "()F", "chooseHeight", "", "text", "", "start", "", "end", "spanstartVertical", "fontMetricsInt", "Landroid/graphics/Paint$FontMetricsInt;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LineHeightSpan implements android.text.style.LineHeightSpan {
    public static final int $stable = 0;
    private final float lineHeight;

    static {
            return
    }

    public LineHeightSpan(float r1) {
            r0 = this;
            r0.<init>()
            r0.lineHeight = r1
            return
    }

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(java.lang.CharSequence r3, int r4, int r5, int r6, int r7, android.graphics.Paint.FontMetricsInt r8) {
            r2 = this;
            int r3 = androidx.compose.ui.text.android.style.LineHeightStyleSpan_androidKt.lineHeight(r8)
            if (r3 > 0) goto L7
            return
        L7:
            float r4 = r2.lineHeight
            double r4 = (double) r4
            double r4 = java.lang.Math.ceil(r4)
            float r4 = (float) r4
            int r4 = (int) r4
            float r5 = (float) r4
            r6 = 1065353216(0x3f800000, float:1.0)
            float r5 = r5 * r6
            float r3 = (float) r3
            float r5 = r5 / r3
            int r3 = r8.descent
            double r6 = (double) r3
            double r0 = (double) r5
            double r6 = r6 * r0
            double r5 = java.lang.Math.ceil(r6)
            int r3 = (int) r5
            r8.descent = r3
            int r3 = r8.descent
            int r3 = r3 - r4
            r8.ascent = r3
            return
    }

    public final float getLineHeight() {
            r1 = this;
            float r0 = r1.lineHeight
            return r0
    }
}
