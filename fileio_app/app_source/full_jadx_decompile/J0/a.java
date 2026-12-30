package J0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class a extends android.text.style.CharacterStyle implements android.text.style.UpdateAppearance {

    /* renamed from: a  reason: collision with root package name */
    public final b0.AbstractC0274c f1781a;

    public a(b0.AbstractC0274c r1) {
            r0 = this;
            r0.<init>()
            r0.f1781a = r1
            return
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(android.text.TextPaint r7) {
            r6 = this;
            if (r7 == 0) goto L75
            b0.f r0 = b0.C0277f.f3758b
            b0.c r1 = r6.f1781a
            boolean r0 = D1.i.a(r1, r0)
            if (r0 == 0) goto L12
            android.graphics.Paint$Style r0 = android.graphics.Paint.Style.FILL
            r7.setStyle(r0)
            goto L75
        L12:
            boolean r0 = r1 instanceof b0.g
            if (r0 == 0) goto L75
            android.graphics.Paint$Style r0 = android.graphics.Paint.Style.STROKE
            r7.setStyle(r0)
            b0.g r1 = (b0.g) r1
            float r0 = r1.f3759b
            r7.setStrokeWidth(r0)
            float r0 = r1.f3760c
            r7.setStrokeMiter(r0)
            int r0 = r1.f3762e
            r2 = 0
            boolean r3 = Z.J.q(r0, r2)
            r4 = 2
            r5 = 1
            if (r3 == 0) goto L35
            android.graphics.Paint$Join r0 = android.graphics.Paint.Join.MITER
            goto L49
        L35:
            boolean r3 = Z.J.q(r0, r5)
            if (r3 == 0) goto L3e
            android.graphics.Paint$Join r0 = android.graphics.Paint.Join.ROUND
            goto L49
        L3e:
            boolean r0 = Z.J.q(r0, r4)
            if (r0 == 0) goto L47
            android.graphics.Paint$Join r0 = android.graphics.Paint.Join.BEVEL
            goto L49
        L47:
            android.graphics.Paint$Join r0 = android.graphics.Paint.Join.MITER
        L49:
            r7.setStrokeJoin(r0)
            int r0 = r1.f3761d
            boolean r2 = Z.J.p(r0, r2)
            if (r2 == 0) goto L57
            android.graphics.Paint$Cap r0 = android.graphics.Paint.Cap.BUTT
            goto L6b
        L57:
            boolean r2 = Z.J.p(r0, r5)
            if (r2 == 0) goto L60
            android.graphics.Paint$Cap r0 = android.graphics.Paint.Cap.ROUND
            goto L6b
        L60:
            boolean r0 = Z.J.p(r0, r4)
            if (r0 == 0) goto L69
            android.graphics.Paint$Cap r0 = android.graphics.Paint.Cap.SQUARE
            goto L6b
        L69:
            android.graphics.Paint$Cap r0 = android.graphics.Paint.Cap.BUTT
        L6b:
            r7.setStrokeCap(r0)
            r1.getClass()
            r0 = 0
            r7.setPathEffect(r0)
        L75:
            return
    }
}
