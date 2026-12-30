package r0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class E0 {

    /* renamed from: a  reason: collision with root package name */
    public boolean f6575a;

    /* renamed from: b  reason: collision with root package name */
    public final android.graphics.Outline f6576b;

    /* renamed from: c  reason: collision with root package name */
    public Z.H f6577c;

    /* renamed from: d  reason: collision with root package name */
    public Z.C0208i f6578d;

    /* renamed from: e  reason: collision with root package name */
    public Z.I f6579e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f6580f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f6581g;

    /* renamed from: h  reason: collision with root package name */
    public Z.I f6582h;

    /* renamed from: i  reason: collision with root package name */
    public Y.g f6583i;

    /* renamed from: j  reason: collision with root package name */
    public float f6584j;

    /* renamed from: k  reason: collision with root package name */
    public long f6585k;

    /* renamed from: l  reason: collision with root package name */
    public long f6586l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f6587m;

    public E0() {
            r2 = this;
            r2.<init>()
            r0 = 1
            r2.f6575a = r0
            android.graphics.Outline r0 = new android.graphics.Outline
            r0.<init>()
            r1 = 1065353216(0x3f800000, float:1.0)
            r0.setAlpha(r1)
            r2.f6576b = r0
            r0 = 0
            r2.f6585k = r0
            r2.f6586l = r0
            return
    }

    public final void a(Z.InterfaceC0215p r21) {
            r20 = this;
            r0 = r20
            r1 = r21
            r20.d()
            Z.I r2 = r0.f6579e
            r3 = 1
            if (r2 == 0) goto L11
            r1.k(r2, r3)
            goto Lf2
        L11:
            float r2 = r0.f6584j
            r4 = 0
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 <= 0) goto Lc6
            Z.I r4 = r0.f6582h
            Y.g r5 = r0.f6583i
            if (r4 == 0) goto L68
            long r6 = r0.f6585k
            long r8 = r0.f6586l
            if (r5 == 0) goto L68
            boolean r10 = Y.h.x(r5)
            if (r10 != 0) goto L2b
            goto L68
        L2b:
            float r10 = Y.c.d(r6)
            float r11 = r5.f3103a
            int r10 = (r11 > r10 ? 1 : (r11 == r10 ? 0 : -1))
            if (r10 != 0) goto L68
            float r10 = Y.c.e(r6)
            float r11 = r5.f3104b
            int r10 = (r11 > r10 ? 1 : (r11 == r10 ? 0 : -1))
            if (r10 != 0) goto L68
            float r10 = Y.c.d(r6)
            float r11 = Y.i.d(r8)
            float r11 = r11 + r10
            float r10 = r5.f3105c
            int r10 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            if (r10 != 0) goto L68
            float r6 = Y.c.e(r6)
            float r7 = Y.i.b(r8)
            float r7 = r7 + r6
            float r6 = r5.f3106d
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 != 0) goto L68
            long r5 = r5.f3107e
            float r5 = Y.a.b(r5)
            int r2 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r2 != 0) goto L68
            goto Lc2
        L68:
            long r5 = r0.f6585k
            float r8 = Y.c.d(r5)
            long r5 = r0.f6585k
            float r9 = Y.c.e(r5)
            long r5 = r0.f6585k
            float r2 = Y.c.d(r5)
            long r5 = r0.f6586l
            float r5 = Y.i.d(r5)
            float r10 = r5 + r2
            long r5 = r0.f6585k
            float r2 = Y.c.e(r5)
            long r5 = r0.f6586l
            float r5 = Y.i.b(r5)
            float r11 = r5 + r2
            float r2 = r0.f6584j
            long r5 = a.AbstractC0220a.a(r2, r2)
            float r2 = Y.a.b(r5)
            float r5 = Y.a.c(r5)
            long r18 = a.AbstractC0220a.a(r2, r5)
            Y.g r2 = new Y.g
            r7 = r2
            r12 = r18
            r14 = r18
            r16 = r18
            r7.<init>(r8, r9, r10, r11, r12, r14, r16, r18)
            if (r4 != 0) goto Lb5
            Z.i r4 = Z.J.h()
            goto Lbb
        Lb5:
            r5 = r4
            Z.i r5 = (Z.C0208i) r5
            r5.b()
        Lbb:
            Z.I.a(r4, r2)
            r0.f6583i = r2
            r0.f6582h = r4
        Lc2:
            r1.k(r4, r3)
            goto Lf2
        Lc6:
            long r2 = r0.f6585k
            float r2 = Y.c.d(r2)
            long r3 = r0.f6585k
            float r3 = Y.c.e(r3)
            long r4 = r0.f6585k
            float r4 = Y.c.d(r4)
            long r5 = r0.f6586l
            float r5 = Y.i.d(r5)
            float r4 = r4 + r5
            long r5 = r0.f6585k
            float r5 = Y.c.e(r5)
            long r6 = r0.f6586l
            float r6 = Y.i.b(r6)
            float r5 = r5 + r6
            r6 = 1
            r1 = r21
            r1.p(r2, r3, r4, r5, r6)
        Lf2:
            return
    }

    public final android.graphics.Outline b() {
            r1 = this;
            r1.d()
            boolean r0 = r1.f6587m
            if (r0 == 0) goto Lf
            boolean r0 = r1.f6575a
            if (r0 != 0) goto Lc
            goto Lf
        Lc:
            android.graphics.Outline r0 = r1.f6576b
            goto L10
        Lf:
            r0 = 0
        L10:
            return r0
    }

    public final boolean c(Z.H r3, float r4, boolean r5, float r6, long r7) {
            r2 = this;
            android.graphics.Outline r0 = r2.f6576b
            r0.setAlpha(r4)
            Z.H r4 = r2.f6577c
            boolean r4 = D1.i.a(r4, r3)
            r0 = r4 ^ 1
            r1 = 1
            if (r4 != 0) goto L14
            r2.f6577c = r3
            r2.f6580f = r1
        L14:
            r2.f6586l = r7
            if (r3 == 0) goto L21
            if (r5 != 0) goto L1f
            r3 = 0
            int r3 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r3 <= 0) goto L21
        L1f:
            r3 = r1
            goto L22
        L21:
            r3 = 0
        L22:
            boolean r4 = r2.f6587m
            if (r4 == r3) goto L2a
            r2.f6587m = r3
            r2.f6580f = r1
        L2a:
            return r0
    }

    public final void d() {
            r9 = this;
            boolean r0 = r9.f6580f
            if (r0 == 0) goto Ld8
            r0 = 0
            r9.f6585k = r0
            r0 = 0
            r9.f6584j = r0
            r1 = 0
            r9.f6579e = r1
            r1 = 0
            r9.f6580f = r1
            r9.f6581g = r1
            Z.H r1 = r9.f6577c
            android.graphics.Outline r2 = r9.f6576b
            if (r1 == 0) goto Ld5
            boolean r3 = r9.f6587m
            if (r3 == 0) goto Ld5
            long r3 = r9.f6586l
            float r3 = Y.i.d(r3)
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 <= 0) goto Ld5
            long r3 = r9.f6586l
            float r3 = Y.i.b(r3)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 <= 0) goto Ld5
            r0 = 1
            r9.f6575a = r0
            boolean r0 = r1 instanceof Z.F
            if (r0 == 0) goto L6c
            Z.F r1 = (Z.F) r1
            Y.e r0 = r1.f3200a
            float r1 = r0.f3097a
            float r3 = r0.f3098b
            long r4 = Y.d.z(r1, r3)
            r9.f6585k = r4
            float r4 = r0.c()
            float r5 = r0.b()
            long r4 = Y.d.E(r4, r5)
            r9.f6586l = r4
            int r1 = java.lang.Math.round(r1)
            int r3 = java.lang.Math.round(r3)
            float r4 = r0.f3099c
            int r4 = java.lang.Math.round(r4)
            float r0 = r0.f3100d
            int r0 = java.lang.Math.round(r0)
            r2.setRect(r1, r3, r4, r0)
            goto Ld8
        L6c:
            boolean r0 = r1 instanceof Z.G
            if (r0 == 0) goto Lc9
            Z.G r1 = (Z.G) r1
            Y.g r0 = r1.f3201a
            long r1 = r0.f3107e
            float r1 = Y.a.b(r1)
            float r2 = r0.f3103a
            float r3 = r0.f3104b
            long r4 = Y.d.z(r2, r3)
            r9.f6585k = r4
            float r4 = r0.b()
            float r5 = r0.a()
            long r4 = Y.d.E(r4, r5)
            r9.f6586l = r4
            boolean r4 = Y.h.x(r0)
            if (r4 == 0) goto Lb5
            int r4 = java.lang.Math.round(r2)
            int r5 = java.lang.Math.round(r3)
            float r2 = r0.f3105c
            int r6 = java.lang.Math.round(r2)
            float r0 = r0.f3106d
            int r7 = java.lang.Math.round(r0)
            android.graphics.Outline r3 = r9.f6576b
            r8 = r1
            r3.setRoundRect(r4, r5, r6, r7, r8)
            r9.f6584j = r1
            goto Ld8
        Lb5:
            Z.i r1 = r9.f6578d
            if (r1 != 0) goto Lbf
            Z.i r1 = Z.J.h()
            r9.f6578d = r1
        Lbf:
            r1.b()
            Z.I.a(r1, r0)
            r9.e(r1)
            goto Ld8
        Lc9:
            boolean r0 = r1 instanceof Z.E
            if (r0 == 0) goto Ld8
            Z.E r1 = (Z.E) r1
            Z.i r0 = r1.f3199a
            r9.e(r0)
            goto Ld8
        Ld5:
            r2.setEmpty()
        Ld8:
            return
    }

    public final void e(Z.I r5) {
            r4 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            r2 = 1
            android.graphics.Outline r3 = r4.f6576b
            if (r0 > r1) goto L1e
            r0 = r5
            Z.i r0 = (Z.C0208i) r0
            android.graphics.Path r0 = r0.f3271a
            boolean r0 = r0.isConvex()
            if (r0 == 0) goto L15
            goto L1e
        L15:
            r0 = 0
            r4.f6575a = r0
            r3.setEmpty()
            r4.f6581g = r2
            goto L31
        L1e:
            boolean r0 = r5 instanceof Z.C0208i
            if (r0 == 0) goto L34
            r0 = r5
            Z.i r0 = (Z.C0208i) r0
            android.graphics.Path r0 = r0.f3271a
            r3.setConvexPath(r0)
            boolean r0 = r3.canClip()
            r0 = r0 ^ r2
            r4.f6581g = r0
        L31:
            r4.f6579e = r5
            return
        L34:
            java.lang.UnsupportedOperationException r5 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Unable to obtain android.graphics.Path"
            r5.<init>(r0)
            throw r5
    }
}
