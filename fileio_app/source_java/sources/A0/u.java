package A0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class u {

    /* renamed from: a  reason: collision with root package name */
    public final java.lang.CharSequence f282a;

    /* renamed from: b  reason: collision with root package name */
    public final android.text.TextPaint f283b;

    /* renamed from: c  reason: collision with root package name */
    public final int f284c;

    /* renamed from: d  reason: collision with root package name */
    public float f285d;

    /* renamed from: e  reason: collision with root package name */
    public float f286e;

    /* renamed from: f  reason: collision with root package name */
    public android.text.BoringLayout.Metrics f287f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f288g;

    public u(java.lang.CharSequence r1, android.text.TextPaint r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f282a = r1
            r0.f283b = r2
            r0.f284c = r3
            r1 = 2143289344(0x7fc00000, float:NaN)
            r0.f285d = r1
            r0.f286e = r1
            return
    }

    public final android.text.BoringLayout.Metrics a() {
            r5 = this;
            boolean r0 = r5.f288g
            if (r0 != 0) goto L22
            int r0 = r5.f284c
            android.text.TextDirectionHeuristic r0 = A0.I.a(r0)
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 33
            java.lang.CharSequence r3 = r5.f282a
            android.text.TextPaint r4 = r5.f283b
            if (r1 < r2) goto L19
            android.text.BoringLayout$Metrics r0 = A0.AbstractC0033e.b(r3, r4, r0)
            goto L1d
        L19:
            android.text.BoringLayout$Metrics r0 = A0.AbstractC0034f.b(r3, r4, r0)
        L1d:
            r5.f287f = r0
            r0 = 1
            r5.f288g = r0
        L22:
            android.text.BoringLayout$Metrics r0 = r5.f287f
            return r0
    }

    public final float b() {
            r7 = this;
            float r0 = r7.f285d
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto Lb
            float r0 = r7.f285d
            goto L57
        Lb:
            android.text.BoringLayout$Metrics r0 = r7.a()
            if (r0 == 0) goto L14
            int r0 = r0.width
            goto L15
        L14:
            r0 = -1
        L15:
            float r0 = (float) r0
            r1 = 0
            int r2 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            android.text.TextPaint r3 = r7.f283b
            java.lang.CharSequence r4 = r7.f282a
            if (r2 >= 0) goto L2e
            r0 = 0
            int r2 = r4.length()
            float r0 = android.text.Layout.getDesiredWidth(r4, r0, r2, r3)
            double r5 = (double) r0
            double r5 = java.lang.Math.ceil(r5)
            float r0 = (float) r5
        L2e:
            int r2 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r2 != 0) goto L33
            goto L55
        L33:
            boolean r2 = r4 instanceof android.text.Spanned
            if (r2 == 0) goto L49
            android.text.Spanned r4 = (android.text.Spanned) r4
            java.lang.Class<C0.f> r2 = C0.f.class
            boolean r2 = A0.C.e(r4, r2)
            if (r2 != 0) goto L52
            java.lang.Class<C0.e> r2 = C0.e.class
            boolean r2 = A0.C.e(r4, r2)
            if (r2 != 0) goto L52
        L49:
            float r2 = r3.getLetterSpacing()
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r1 != 0) goto L52
            goto L55
        L52:
            r1 = 1056964608(0x3f000000, float:0.5)
            float r0 = r0 + r1
        L55:
            r7.f285d = r0
        L57:
            return r0
    }
}
