package androidx.compose.ui.text.android;
/* compiled from: PaintExtensions.android.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002\u001a,\u0010\u0004\u001a\u00020\u0001*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002\u001a$\u0010\u000b\u001a\u00020\u0002*\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tH\u0000\u001a$\u0010\u000f\u001a\u00020\u0002*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0001¨\u0006\u0010"}, d2 = {"extendWith", "", "Landroid/graphics/Rect;", "rect", "fillStringBounds", "Landroid/graphics/Paint;", "text", "", "start", "", "end", "getCharSequenceBounds", "Landroid/text/TextPaint;", "startInclusive", "endExclusive", "getStringBounds", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PaintExtensions_androidKt {
    private static final void extendWith(android.graphics.Rect r2, android.graphics.Rect r3) {
            int r0 = r2.right
            int r1 = r3.width()
            int r0 = r0 + r1
            r2.right = r0
            int r0 = r2.top
            int r1 = r3.top
            int r0 = java.lang.Math.min(r0, r1)
            r2.top = r0
            int r0 = r2.bottom
            int r3 = r3.bottom
            int r3 = java.lang.Math.max(r0, r3)
            r2.bottom = r3
            return
    }

    private static final void fillStringBounds(android.graphics.Paint r2, java.lang.CharSequence r3, int r4, int r5, android.graphics.Rect r6) {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            if (r0 < r1) goto La
            androidx.compose.ui.text.android.Paint29.getTextBounds(r2, r3, r4, r5, r6)
            goto L11
        La:
            java.lang.String r3 = r3.toString()
            r2.getTextBounds(r3, r4, r5, r6)
        L11:
            return
    }

    public static final android.graphics.Rect getCharSequenceBounds(android.text.TextPaint r12, java.lang.CharSequence r13, int r14, int r15) {
            java.lang.Class<android.text.style.MetricAffectingSpan> r0 = android.text.style.MetricAffectingSpan.class
            boolean r1 = r13 instanceof android.text.Spanned
            if (r1 == 0) goto L50
            r1 = r13
            android.text.Spanned r1 = (android.text.Spanned) r1
            boolean r2 = androidx.compose.ui.text.android.SpannedExtensions_androidKt.hasSpan(r1, r0, r14, r15)
            if (r2 != 0) goto L10
            goto L50
        L10:
            android.graphics.Rect r2 = new android.graphics.Rect
            r2.<init>()
            android.graphics.Rect r3 = new android.graphics.Rect
            r3.<init>()
            android.text.TextPaint r4 = new android.text.TextPaint
            r4.<init>()
        L1f:
            if (r14 >= r15) goto L4f
            int r5 = r1.nextSpanTransition(r14, r15, r0)
            java.lang.Object[] r6 = r1.getSpans(r14, r5, r0)
            android.text.style.MetricAffectingSpan[] r6 = (android.text.style.MetricAffectingSpan[]) r6
            r4.set(r12)
            int r7 = r6.length
            r8 = 0
        L30:
            if (r8 >= r7) goto L44
            r9 = r6[r8]
            int r10 = r1.getSpanStart(r9)
            int r11 = r1.getSpanEnd(r9)
            if (r10 == r11) goto L41
            r9.updateMeasureState(r4)
        L41:
            int r8 = r8 + 1
            goto L30
        L44:
            r6 = r4
            android.graphics.Paint r6 = (android.graphics.Paint) r6
            fillStringBounds(r6, r13, r14, r5, r3)
            extendWith(r2, r3)
            r14 = r5
            goto L1f
        L4f:
            return r2
        L50:
            android.graphics.Paint r12 = (android.graphics.Paint) r12
            android.graphics.Rect r12 = getStringBounds(r12, r13, r14, r15)
            return r12
    }

    public static final android.graphics.Rect getStringBounds(android.graphics.Paint r1, java.lang.CharSequence r2, int r3, int r4) {
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            fillStringBounds(r1, r2, r3, r4, r0)
            return r0
    }
}
