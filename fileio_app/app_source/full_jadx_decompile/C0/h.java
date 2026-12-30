package C0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class h extends android.text.style.ReplacementSpan {

    /* renamed from: a  reason: collision with root package name */
    public android.graphics.Paint.FontMetricsInt f448a;

    /* renamed from: b  reason: collision with root package name */
    public int f449b;

    /* renamed from: c  reason: collision with root package name */
    public int f450c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f451d;

    public final android.graphics.Paint.FontMetricsInt a() {
            r1 = this;
            android.graphics.Paint$FontMetricsInt r0 = r1.f448a
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r0 = "fontMetrics"
            D1.i.h(r0)
            r0 = 0
            throw r0
    }

    public final int b() {
            r2 = this;
            boolean r0 = r2.f451d
            if (r0 == 0) goto L7
            int r0 = r2.f450c
            return r0
        L7:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "PlaceholderSpan is not laid out yet."
            r0.<init>(r1)
            throw r0
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(android.graphics.Canvas r1, java.lang.CharSequence r2, int r3, int r4, float r5, int r6, int r7, int r8, android.graphics.Paint r9) {
            r0 = this;
            return
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(android.graphics.Paint r1, java.lang.CharSequence r2, int r3, int r4, android.graphics.Paint.FontMetricsInt r5) {
            r0 = this;
            r2 = 1
            r0.f451d = r2
            r1.getTextSize()
            android.graphics.Paint$FontMetricsInt r1 = r1.getFontMetricsInt()
            r0.f448a = r1
            android.graphics.Paint$FontMetricsInt r1 = r0.a()
            int r1 = r1.descent
            android.graphics.Paint$FontMetricsInt r2 = r0.a()
            int r2 = r2.ascent
            if (r1 <= r2) goto L82
            r1 = 0
            double r2 = (double) r1
            double r2 = java.lang.Math.ceil(r2)
            float r2 = (float) r2
            int r2 = (int) r2
            r0.f449b = r2
            double r1 = (double) r1
            double r1 = java.lang.Math.ceil(r1)
            float r1 = (float) r1
            int r1 = (int) r1
            r0.f450c = r1
            if (r5 == 0) goto L73
            android.graphics.Paint$FontMetricsInt r1 = r0.a()
            int r1 = r1.ascent
            r5.ascent = r1
            android.graphics.Paint$FontMetricsInt r1 = r0.a()
            int r1 = r1.descent
            r5.descent = r1
            android.graphics.Paint$FontMetricsInt r1 = r0.a()
            int r1 = r1.leading
            r5.leading = r1
            int r1 = r5.ascent
            int r2 = r0.b()
            int r2 = -r2
            if (r1 <= r2) goto L57
            int r1 = r0.b()
            int r1 = -r1
            r5.ascent = r1
        L57:
            android.graphics.Paint$FontMetricsInt r1 = r0.a()
            int r1 = r1.top
            int r2 = r5.ascent
            int r1 = java.lang.Math.min(r1, r2)
            r5.top = r1
            android.graphics.Paint$FontMetricsInt r1 = r0.a()
            int r1 = r1.bottom
            int r2 = r5.descent
            int r1 = java.lang.Math.max(r1, r2)
            r5.bottom = r1
        L73:
            boolean r1 = r0.f451d
            if (r1 == 0) goto L7a
            int r1 = r0.f449b
            return r1
        L7a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "PlaceholderSpan is not laid out yet."
            r1.<init>(r2)
            throw r1
        L82:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Invalid fontMetrics: line height can not be negative."
            r1.<init>(r2)
            throw r1
    }
}
