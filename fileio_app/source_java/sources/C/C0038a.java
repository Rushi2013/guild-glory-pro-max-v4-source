package C;
/* renamed from: C.a  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0038a implements G.A0, C.s, n.K {

    /* renamed from: d  reason: collision with root package name */
    public final boolean f341d;

    /* renamed from: e  reason: collision with root package name */
    public final C.F f342e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f343f;

    /* renamed from: g  reason: collision with root package name */
    public final float f344g;

    /* renamed from: h  reason: collision with root package name */
    public final G.InterfaceC0088c0 f345h;

    /* renamed from: i  reason: collision with root package name */
    public final G.InterfaceC0088c0 f346i;

    /* renamed from: j  reason: collision with root package name */
    public final android.view.ViewGroup f347j;

    /* renamed from: k  reason: collision with root package name */
    public C.r f348k;

    /* renamed from: l  reason: collision with root package name */
    public final G.C0102j0 f349l;

    /* renamed from: m  reason: collision with root package name */
    public final G.C0102j0 f350m;

    /* renamed from: n  reason: collision with root package name */
    public long f351n;

    /* renamed from: o  reason: collision with root package name */
    public int f352o;

    /* renamed from: p  reason: collision with root package name */
    public final A.K f353p;

    public C0038a(boolean r4, float r5, G.InterfaceC0088c0 r6, G.InterfaceC0088c0 r7, android.view.ViewGroup r8) {
            r3 = this;
            r3.<init>()
            r3.f341d = r4
            C.F r0 = new C.F
            C.v r1 = new C.v
            r2 = 0
            r1.<init>(r7, r2)
            r0.<init>(r1, r4)
            r3.f342e = r0
            r3.f343f = r4
            r3.f344g = r5
            r3.f345h = r6
            r3.f346i = r7
            r3.f347j = r8
            G.W r4 = G.W.f1429i
            r5 = 0
            G.j0 r5 = G.C0089d.J(r5, r4)
            r3.f349l = r5
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            G.j0 r4 = G.C0089d.J(r5, r4)
            r3.f350m = r4
            r4 = 0
            r3.f351n = r4
            r4 = -1
            r3.f352o = r4
            A.K r4 = new A.K
            r5 = 1
            r4.<init>(r5, r3)
            r3.f353p = r4
            return
    }

    @Override // C.s
    public final void Q() {
            r2 = this;
            G.j0 r0 = r2.f349l
            r1 = 0
            r0.setValue(r1)
            return
    }

    @Override // G.A0
    public final void a() {
            r5 = this;
            C.r r0 = r5.f348k
            if (r0 == 0) goto L36
            r5.Q()
            y.s r1 = r0.f403g
            java.lang.Object r2 = r1.f7949e
            java.util.LinkedHashMap r2 = (java.util.LinkedHashMap) r2
            java.lang.Object r2 = r2.get(r5)
            C.u r2 = (C.u) r2
            if (r2 == 0) goto L36
            r2.c()
            java.lang.Object r3 = r1.f7949e
            java.util.LinkedHashMap r3 = (java.util.LinkedHashMap) r3
            java.lang.Object r4 = r3.get(r5)
            C.u r4 = (C.u) r4
            if (r4 == 0) goto L2e
            java.lang.Object r1 = r1.f7950f
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
            java.lang.Object r1 = r1.remove(r4)
            C.s r1 = (C.s) r1
        L2e:
            r3.remove(r5)
            java.util.ArrayList r0 = r0.f402f
            r0.add(r2)
        L36:
            return
    }

    @Override // G.A0
    public final void b() {
            r0 = this;
            return
    }

    @Override // G.A0
    public final void c() {
            r5 = this;
            C.r r0 = r5.f348k
            if (r0 == 0) goto L36
            r5.Q()
            y.s r1 = r0.f403g
            java.lang.Object r2 = r1.f7949e
            java.util.LinkedHashMap r2 = (java.util.LinkedHashMap) r2
            java.lang.Object r2 = r2.get(r5)
            C.u r2 = (C.u) r2
            if (r2 == 0) goto L36
            r2.c()
            java.lang.Object r3 = r1.f7949e
            java.util.LinkedHashMap r3 = (java.util.LinkedHashMap) r3
            java.lang.Object r4 = r3.get(r5)
            C.u r4 = (C.u) r4
            if (r4 == 0) goto L2e
            java.lang.Object r1 = r1.f7950f
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
            java.lang.Object r1 = r1.remove(r4)
            C.s r1 = (C.s) r1
        L2e:
            r3.remove(r5)
            java.util.ArrayList r0 = r0.f402f
            r0.add(r2)
        L36:
            return
    }

    @Override // n.K
    public final void d(q0.C0745F r10) {
            r9 = this;
            b0.b r0 = r10.f6130d
            long r1 = r0.g()
            r9.f351n = r1
            float r1 = r9.f344g
            boolean r2 = java.lang.Float.isNaN(r1)
            if (r2 == 0) goto L1f
            long r2 = r0.g()
            boolean r4 = r9.f343f
            float r2 = C.q.a(r10, r4, r2)
            int r2 = F1.a.a0(r2)
            goto L23
        L1f:
            int r2 = r0.k(r1)
        L23:
            r9.f352o = r2
            G.c0 r2 = r9.f345h
            java.lang.Object r2 = r2.getValue()
            Z.t r2 = (Z.C0218t) r2
            long r6 = r2.f3290a
            G.c0 r2 = r9.f346i
            java.lang.Object r2 = r2.getValue()
            C.h r2 = (C.C0045h) r2
            float r8 = r2.f371d
            r10.a()
            boolean r2 = java.lang.Float.isNaN(r1)
            if (r2 == 0) goto L4d
            long r1 = r0.g()
            boolean r3 = r9.f341d
            float r1 = C.q.a(r10, r3, r1)
            goto L51
        L4d:
            float r1 = r10.H(r1)
        L51:
            C.F r2 = r9.f342e
            r2.a(r10, r1, r6)
            F0.n r10 = r0.f3754e
            Z.p r10 = r10.h()
            G.j0 r1 = r9.f350m
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            r1.booleanValue()
            G.j0 r1 = r9.f349l
            java.lang.Object r1 = r1.getValue()
            C.u r1 = (C.u) r1
            if (r1 == 0) goto L80
            long r4 = r0.g()
            r3 = r1
            r3.e(r4, r6, r8)
            android.graphics.Canvas r10 = Z.AbstractC0203d.a(r10)
            r1.draw(r10)
        L80:
            return
    }
}
