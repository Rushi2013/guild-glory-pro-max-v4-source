package c1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class v extends android.text.style.ReplacementSpan {

    /* renamed from: a  reason: collision with root package name */
    public final android.graphics.Paint.FontMetricsInt f3952a;

    /* renamed from: b  reason: collision with root package name */
    public final c1.u f3953b;

    /* renamed from: c  reason: collision with root package name */
    public short f3954c;

    /* renamed from: d  reason: collision with root package name */
    public float f3955d;

    /* renamed from: e  reason: collision with root package name */
    public android.text.TextPaint f3956e;

    public v(c1.u r2) {
            r1 = this;
            r1.<init>()
            android.graphics.Paint$FontMetricsInt r0 = new android.graphics.Paint$FontMetricsInt
            r0.<init>()
            r1.f3952a = r0
            r0 = -1
            r1.f3954c = r0
            r0 = 1065353216(0x3f800000, float:1.0)
            r1.f3955d = r0
            java.lang.String r0 = "rasterizer cannot be null"
            F1.a.s(r2, r0)
            r1.f3953b = r2
            return
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(android.graphics.Canvas r14, java.lang.CharSequence r15, int r16, int r17, float r18, int r19, int r20, int r21, android.graphics.Paint r22) {
            r13 = this;
            r0 = r13
            r1 = r15
            r2 = r22
            boolean r3 = r1 instanceof android.text.Spanned
            r4 = 0
            if (r3 == 0) goto L46
            android.text.Spanned r1 = (android.text.Spanned) r1
            java.lang.Class<android.text.style.CharacterStyle> r3 = android.text.style.CharacterStyle.class
            r5 = r16
            r6 = r17
            java.lang.Object[] r1 = r1.getSpans(r5, r6, r3)
            android.text.style.CharacterStyle[] r1 = (android.text.style.CharacterStyle[]) r1
            int r3 = r1.length
            if (r3 == 0) goto L3e
            int r3 = r1.length
            r5 = 1
            r6 = 0
            if (r3 != r5) goto L24
            r3 = r1[r6]
            if (r3 != r0) goto L24
            goto L3e
        L24:
            android.text.TextPaint r3 = r0.f3956e
            if (r3 != 0) goto L2f
            android.text.TextPaint r3 = new android.text.TextPaint
            r3.<init>()
            r0.f3956e = r3
        L2f:
            r4 = r3
            r4.set(r2)
        L33:
            int r3 = r1.length
            if (r6 >= r3) goto L4d
            r3 = r1[r6]
            r3.updateDrawState(r4)
            int r6 = r6 + 1
            goto L33
        L3e:
            boolean r1 = r2 instanceof android.text.TextPaint
            if (r1 == 0) goto L4d
            r4 = r2
            android.text.TextPaint r4 = (android.text.TextPaint) r4
            goto L4d
        L46:
            boolean r1 = r2 instanceof android.text.TextPaint
            if (r1 == 0) goto L4d
            r4 = r2
            android.text.TextPaint r4 = (android.text.TextPaint) r4
        L4d:
            if (r4 == 0) goto L7d
            int r1 = r4.bgColor
            if (r1 == 0) goto L7d
            short r1 = r0.f3954c
            float r1 = (float) r1
            float r8 = r18 + r1
            r1 = r19
            float r7 = (float) r1
            r1 = r21
            float r9 = (float) r1
            int r1 = r4.getColor()
            android.graphics.Paint$Style r3 = r4.getStyle()
            int r5 = r4.bgColor
            r4.setColor(r5)
            android.graphics.Paint$Style r5 = android.graphics.Paint.Style.FILL
            r4.setStyle(r5)
            r5 = r14
            r6 = r18
            r10 = r4
            r5.drawRect(r6, r7, r8, r9, r10)
            r4.setStyle(r3)
            r4.setColor(r1)
        L7d:
            c1.i r1 = c1.i.a()
            r1.getClass()
            r1 = r20
            float r10 = (float) r1
            if (r4 == 0) goto L8a
            r2 = r4
        L8a:
            c1.u r1 = r0.f3953b
            c1.t r3 = r1.f3950b
            java.lang.Object r4 = r3.f3947g
            android.graphics.Typeface r4 = (android.graphics.Typeface) r4
            android.graphics.Typeface r12 = r2.getTypeface()
            r2.setTypeface(r4)
            int r1 = r1.f3949a
            int r7 = r1 * 2
            r8 = 2
            java.lang.Object r1 = r3.f3945e
            r6 = r1
            char[] r6 = (char[]) r6
            r5 = r14
            r9 = r18
            r11 = r2
            r5.drawText(r6, r7, r8, r9, r10, r11)
            r2.setTypeface(r12)
            return
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(android.graphics.Paint r5, java.lang.CharSequence r6, int r7, int r8, android.graphics.Paint.FontMetricsInt r9) {
            r4 = this;
            android.graphics.Paint$FontMetricsInt r6 = r4.f3952a
            r5.getFontMetricsInt(r6)
            int r5 = r6.descent
            int r7 = r6.ascent
            int r5 = r5 - r7
            int r5 = java.lang.Math.abs(r5)
            float r5 = (float) r5
            r7 = 1065353216(0x3f800000, float:1.0)
            float r5 = r5 * r7
            c1.u r7 = r4.f3953b
            d1.a r8 = r7.c()
            r0 = 14
            int r1 = r8.a(r0)
            r2 = 0
            if (r1 == 0) goto L2b
            java.nio.ByteBuffer r3 = r8.f3972b
            int r8 = r8.f3971a
            int r1 = r1 + r8
            short r8 = r3.getShort(r1)
            goto L2c
        L2b:
            r8 = r2
        L2c:
            float r8 = (float) r8
            float r5 = r5 / r8
            r4.f3955d = r5
            d1.a r5 = r7.c()
            int r8 = r5.a(r0)
            if (r8 == 0) goto L42
            java.nio.ByteBuffer r0 = r5.f3972b
            int r5 = r5.f3971a
            int r8 = r8 + r5
            r0.getShort(r8)
        L42:
            d1.a r5 = r7.c()
            r7 = 12
            int r7 = r5.a(r7)
            if (r7 == 0) goto L57
            java.nio.ByteBuffer r8 = r5.f3972b
            int r5 = r5.f3971a
            int r7 = r7 + r5
            short r2 = r8.getShort(r7)
        L57:
            float r5 = (float) r2
            float r7 = r4.f3955d
            float r5 = r5 * r7
            int r5 = (int) r5
            short r5 = (short) r5
            r4.f3954c = r5
            if (r9 == 0) goto L71
            int r7 = r6.ascent
            r9.ascent = r7
            int r7 = r6.descent
            r9.descent = r7
            int r7 = r6.top
            r9.top = r7
            int r6 = r6.bottom
            r9.bottom = r6
        L71:
            return r5
    }
}
