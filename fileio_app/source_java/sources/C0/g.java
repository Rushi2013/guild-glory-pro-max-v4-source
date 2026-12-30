package C0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class g implements android.text.style.LineHeightSpan {

    /* renamed from: a  reason: collision with root package name */
    public final float f437a;

    /* renamed from: b  reason: collision with root package name */
    public final int f438b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f439c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f440d;

    /* renamed from: e  reason: collision with root package name */
    public final float f441e;

    /* renamed from: f  reason: collision with root package name */
    public int f442f;

    /* renamed from: g  reason: collision with root package name */
    public int f443g;

    /* renamed from: h  reason: collision with root package name */
    public int f444h;

    /* renamed from: i  reason: collision with root package name */
    public int f445i;

    /* renamed from: j  reason: collision with root package name */
    public int f446j;

    /* renamed from: k  reason: collision with root package name */
    public int f447k;

    public g(float r1, int r2, boolean r3, boolean r4, float r5) {
            r0 = this;
            r0.<init>()
            r0.f437a = r1
            r0.f438b = r2
            r0.f439c = r3
            r0.f440d = r4
            r0.f441e = r5
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0.f442f = r1
            r0.f443g = r1
            r0.f444h = r1
            r0.f445i = r1
            r1 = 0
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r1 > 0) goto L23
            r1 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r1 > 0) goto L23
            goto L29
        L23:
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r1 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r1 != 0) goto L2a
        L29:
            return
        L2a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "topRatio should be in [0..1] range or -1"
            r1.<init>(r2)
            throw r1
    }

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(java.lang.CharSequence r5, int r6, int r7, int r8, int r9, android.graphics.Paint.FontMetricsInt r10) {
            r4 = this;
            int r5 = r10.descent
            int r8 = r10.ascent
            int r9 = r5 - r8
            if (r9 > 0) goto L9
            return
        L9:
            r9 = 0
            r0 = 1
            if (r6 != 0) goto Lf
            r6 = r0
            goto L10
        Lf:
            r6 = r9
        L10:
            int r1 = r4.f438b
            if (r7 != r1) goto L15
            r9 = r0
        L15:
            boolean r7 = r4.f440d
            boolean r0 = r4.f439c
            if (r6 == 0) goto L22
            if (r9 == 0) goto L22
            if (r0 == 0) goto L22
            if (r7 == 0) goto L22
            return
        L22:
            int r1 = r4.f442f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 != r2) goto L7e
            int r5 = r5 - r8
            float r8 = r4.f437a
            double r1 = (double) r8
            double r1 = java.lang.Math.ceil(r1)
            float r8 = (float) r1
            int r8 = (int) r8
            int r5 = r8 - r5
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r2 = r4.f441e
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r1 != 0) goto L4b
            int r1 = r10.ascent
            float r1 = (float) r1
            float r1 = java.lang.Math.abs(r1)
            int r2 = r10.descent
            int r3 = r10.ascent
            int r2 = r2 - r3
            float r2 = (float) r2
            float r2 = r1 / r2
        L4b:
            if (r5 > 0) goto L57
            float r5 = (float) r5
            float r5 = r5 * r2
            double r1 = (double) r5
            double r1 = java.lang.Math.ceil(r1)
        L54:
            float r5 = (float) r1
            int r5 = (int) r5
            goto L62
        L57:
            float r5 = (float) r5
            r1 = 1065353216(0x3f800000, float:1.0)
            float r1 = r1 - r2
            float r1 = r1 * r5
            double r1 = (double) r1
            double r1 = java.lang.Math.ceil(r1)
            goto L54
        L62:
            int r1 = r10.descent
            int r5 = r5 + r1
            r4.f444h = r5
            int r8 = r5 - r8
            r4.f443g = r8
            if (r0 == 0) goto L6f
            int r8 = r10.ascent
        L6f:
            r4.f442f = r8
            if (r7 == 0) goto L74
            r5 = r1
        L74:
            r4.f445i = r5
            int r7 = r10.ascent
            int r7 = r7 - r8
            r4.f446j = r7
            int r5 = r5 - r1
            r4.f447k = r5
        L7e:
            if (r6 == 0) goto L83
            int r5 = r4.f442f
            goto L85
        L83:
            int r5 = r4.f443g
        L85:
            r10.ascent = r5
            if (r9 == 0) goto L8c
            int r5 = r4.f445i
            goto L8e
        L8c:
            int r5 = r4.f444h
        L8e:
            r10.descent = r5
            return
    }
}
