package f0;
/* renamed from: f0.b  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0323b extends f0.AbstractC0342u {

    /* renamed from: b  reason: collision with root package name */
    public float[] f4034b;

    /* renamed from: c  reason: collision with root package name */
    public final java.util.ArrayList f4035c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f4036d;

    /* renamed from: e  reason: collision with root package name */
    public long f4037e;

    /* renamed from: f  reason: collision with root package name */
    public java.util.List f4038f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f4039g;

    /* renamed from: h  reason: collision with root package name */
    public Z.C0208i f4040h;

    /* renamed from: i  reason: collision with root package name */
    public D1.j f4041i;

    /* renamed from: j  reason: collision with root package name */
    public final A.h0 f4042j;

    /* renamed from: k  reason: collision with root package name */
    public java.lang.String f4043k;

    /* renamed from: l  reason: collision with root package name */
    public float f4044l;

    /* renamed from: m  reason: collision with root package name */
    public float f4045m;

    /* renamed from: n  reason: collision with root package name */
    public float f4046n;

    /* renamed from: o  reason: collision with root package name */
    public float f4047o;

    /* renamed from: p  reason: collision with root package name */
    public float f4048p;

    /* renamed from: q  reason: collision with root package name */
    public float f4049q;

    /* renamed from: r  reason: collision with root package name */
    public float f4050r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f4051s;

    public C0323b() {
            r3 = this;
            r3.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r3.f4035c = r0
            r0 = 1
            r3.f4036d = r0
            long r1 = Z.C0218t.f3288g
            r3.f4037e = r1
            int r1 = f0.AbstractC0346y.f4164a
            s1.t r1 = s1.t.f7169d
            r3.f4038f = r1
            r3.f4039g = r0
            A.h0 r1 = new A.h0
            r2 = 14
            r1.<init>(r2, r3)
            r3.f4042j = r1
            java.lang.String r1 = ""
            r3.f4043k = r1
            r1 = 1065353216(0x3f800000, float:1.0)
            r3.f4047o = r1
            r3.f4048p = r1
            r3.f4051s = r0
            return
    }

    @Override // f0.AbstractC0342u
    public final void a(b0.InterfaceC0275d r8) {
            r7 = this;
            boolean r0 = r7.f4051s
            r1 = 0
            if (r0 == 0) goto L3a
            float[] r0 = r7.f4034b
            if (r0 != 0) goto L10
            float[] r0 = Z.D.a()
            r7.f4034b = r0
            goto L13
        L10:
            Z.D.d(r0)
        L13:
            float r2 = r7.f4049q
            float r3 = r7.f4045m
            float r2 = r2 + r3
            float r3 = r7.f4050r
            float r4 = r7.f4046n
            float r3 = r3 + r4
            r4 = 0
            Z.D.h(r0, r2, r3, r4)
            float r2 = r7.f4044l
            Z.D.e(r0, r2)
            float r2 = r7.f4047o
            float r3 = r7.f4048p
            r5 = 1065353216(0x3f800000, float:1.0)
            Z.D.f(r0, r2, r3, r5)
            float r2 = r7.f4045m
            float r2 = -r2
            float r3 = r7.f4046n
            float r3 = -r3
            Z.D.h(r0, r2, r3, r4)
            r7.f4051s = r1
        L3a:
            boolean r0 = r7.f4039g
            if (r0 == 0) goto L57
            java.util.List r0 = r7.f4038f
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L55
            Z.i r0 = r7.f4040h
            if (r0 != 0) goto L50
            Z.i r0 = Z.J.h()
            r7.f4040h = r0
        L50:
            java.util.List r2 = r7.f4038f
            Y.h.K(r2, r0)
        L55:
            r7.f4039g = r1
        L57:
            F0.n r0 = r8.S()
            long r2 = r0.p()
            Z.p r4 = r0.h()
            r4.h()
            java.lang.Object r4 = r0.f1269b     // Catch: java.lang.Throwable -> La1
            A.Z r4 = (A.Z) r4     // Catch: java.lang.Throwable -> La1
            float[] r5 = r7.f4034b     // Catch: java.lang.Throwable -> La1
            java.lang.Object r4 = r4.f81e
            F0.n r4 = (F0.n) r4
            if (r5 == 0) goto L79
            Z.p r6 = r4.h()     // Catch: java.lang.Throwable -> La1
            r6.n(r5)     // Catch: java.lang.Throwable -> La1
        L79:
            Z.i r5 = r7.f4040h     // Catch: java.lang.Throwable -> La1
            java.util.List r6 = r7.f4038f     // Catch: java.lang.Throwable -> La1
            boolean r6 = r6.isEmpty()     // Catch: java.lang.Throwable -> La1
            if (r6 != 0) goto L8d
            if (r5 == 0) goto L8d
            Z.p r4 = r4.h()     // Catch: java.lang.Throwable -> La1
            r6 = 1
            r4.k(r5, r6)     // Catch: java.lang.Throwable -> La1
        L8d:
            java.util.ArrayList r4 = r7.f4035c     // Catch: java.lang.Throwable -> La1
            int r5 = r4.size()     // Catch: java.lang.Throwable -> La1
        L93:
            if (r1 >= r5) goto La3
            java.lang.Object r6 = r4.get(r1)     // Catch: java.lang.Throwable -> La1
            f0.u r6 = (f0.AbstractC0342u) r6     // Catch: java.lang.Throwable -> La1
            r6.a(r8)     // Catch: java.lang.Throwable -> La1
            int r1 = r1 + 1
            goto L93
        La1:
            r8 = move-exception
            goto Lae
        La3:
            Z.p r8 = r0.h()
            r8.b()
            r0.A(r2)
            return
        Lae:
            Z.p r1 = r0.h()
            r1.b()
            r0.A(r2)
            throw r8
    }

    @Override // f0.AbstractC0342u
    public final kotlin.jvm.functions.Function1 b() {
            r1 = this;
            D1.j r0 = r1.f4041i
            return r0
    }

    @Override // f0.AbstractC0342u
    public final void d(A.h0 r1) {
            r0 = this;
            r0.f4041i = r1
            return
    }

    public final void e(int r3, f0.AbstractC0342u r4) {
            r2 = this;
            java.util.ArrayList r0 = r2.f4035c
            int r1 = r0.size()
            if (r3 >= r1) goto Lc
            r0.set(r3, r4)
            goto Lf
        Lc:
            r0.add(r4)
        Lf:
            r2.g(r4)
            A.h0 r3 = r2.f4042j
            r4.d(r3)
            r2.c()
            return
    }

    public final void f(long r5) {
            r4 = this;
            boolean r0 = r4.f4036d
            if (r0 != 0) goto L5
            return
        L5:
            r0 = 16
            int r2 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r2 == 0) goto L42
            long r2 = r4.f4037e
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 != 0) goto L14
            r4.f4037e = r5
            goto L42
        L14:
            int r0 = f0.AbstractC0346y.f4164a
            float r0 = Z.C0218t.h(r2)
            float r1 = Z.C0218t.h(r5)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L3b
            float r0 = Z.C0218t.g(r2)
            float r1 = Z.C0218t.g(r5)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L3b
            float r0 = Z.C0218t.e(r2)
            float r5 = Z.C0218t.e(r5)
            int r5 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r5 != 0) goto L3b
            goto L42
        L3b:
            r5 = 0
            r4.f4036d = r5
            long r5 = Z.C0218t.f3288g
            r4.f4037e = r5
        L42:
            return
    }

    public final void g(f0.AbstractC0342u r5) {
            r4 = this;
            boolean r0 = r5 instanceof f0.C0328g
            r1 = 0
            if (r0 == 0) goto L3e
            f0.g r5 = (f0.C0328g) r5
            Z.J r0 = r5.f4088b
            boolean r2 = r4.f4036d
            if (r2 != 0) goto Le
            goto L22
        Le:
            if (r0 == 0) goto L22
            boolean r2 = r0 instanceof Z.Q
            if (r2 == 0) goto L1c
            Z.Q r0 = (Z.Q) r0
            long r2 = r0.f3250e
            r4.f(r2)
            goto L22
        L1c:
            r4.f4036d = r1
            long r2 = Z.C0218t.f3288g
            r4.f4037e = r2
        L22:
            Z.J r5 = r5.f4093g
            boolean r0 = r4.f4036d
            if (r0 != 0) goto L29
            goto L58
        L29:
            if (r5 == 0) goto L58
            boolean r0 = r5 instanceof Z.Q
            if (r0 == 0) goto L37
            Z.Q r5 = (Z.Q) r5
            long r0 = r5.f3250e
            r4.f(r0)
            goto L58
        L37:
            r4.f4036d = r1
            long r0 = Z.C0218t.f3288g
            r4.f4037e = r0
            goto L58
        L3e:
            boolean r0 = r5 instanceof f0.C0323b
            if (r0 == 0) goto L58
            f0.b r5 = (f0.C0323b) r5
            boolean r0 = r5.f4036d
            if (r0 == 0) goto L52
            boolean r0 = r4.f4036d
            if (r0 == 0) goto L52
            long r0 = r5.f4037e
            r4.f(r0)
            goto L58
        L52:
            r4.f4036d = r1
            long r0 = Z.C0218t.f3288g
            r4.f4037e = r0
        L58:
            return
    }

    public final java.lang.String toString() {
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "VGroup: "
            r0.<init>(r1)
            java.lang.String r1 = r6.f4043k
            r0.append(r1)
            java.util.ArrayList r1 = r6.f4035c
            int r2 = r1.size()
            r3 = 0
        L13:
            if (r3 >= r2) goto L2f
            java.lang.Object r4 = r1.get(r3)
            f0.u r4 = (f0.AbstractC0342u) r4
            java.lang.String r5 = "\t"
            r0.append(r5)
            java.lang.String r4 = r4.toString()
            r0.append(r4)
            java.lang.String r4 = "\n"
            r0.append(r4)
            int r3 = r3 + 1
            goto L13
        L2f:
            java.lang.String r0 = r0.toString()
            return r0
    }
}
