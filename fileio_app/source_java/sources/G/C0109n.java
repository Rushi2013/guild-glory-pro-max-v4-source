package G;
/* renamed from: G.n  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0109n extends G.r {

    /* renamed from: a  reason: collision with root package name */
    public final int f1485a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f1486b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f1487c;

    /* renamed from: d  reason: collision with root package name */
    public java.util.HashSet f1488d;

    /* renamed from: e  reason: collision with root package name */
    public final java.util.LinkedHashSet f1489e;

    /* renamed from: f  reason: collision with root package name */
    public final G.C0102j0 f1490f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ G.C0113p f1491g;

    public C0109n(G.C0113p r1, int r2, boolean r3, boolean r4, G.C0128x r5) {
            r0 = this;
            r0.<init>()
            r0.f1491g = r1
            r0.f1485a = r2
            r0.f1486b = r3
            r0.f1487c = r4
            java.util.LinkedHashSet r1 = new java.util.LinkedHashSet
            r1.<init>()
            r0.f1489e = r1
            O.r r1 = O.r.f2269g
            G.W r2 = G.W.f1427g
            G.j0 r1 = G.C0089d.J(r1, r2)
            r0.f1490f = r1
            return
    }

    @Override // G.r
    public final void a(G.C0122u r2, O.o r3) {
            r1 = this;
            G.p r0 = r1.f1491g
            G.r r0 = r0.f1512b
            r0.a(r2, r3)
            return
    }

    @Override // G.r
    public final void b() {
            r2 = this;
            G.p r0 = r2.f1491g
            int r1 = r0.f1536z
            int r1 = r1 + (-1)
            r0.f1536z = r1
            return
    }

    @Override // G.r
    public final boolean c() {
            r1 = this;
            G.p r0 = r1.f1491g
            G.r r0 = r0.f1512b
            boolean r0 = r0.c()
            return r0
    }

    @Override // G.r
    public final boolean d() {
            r1 = this;
            boolean r0 = r1.f1486b
            return r0
    }

    @Override // G.r
    public final boolean e() {
            r1 = this;
            boolean r0 = r1.f1487c
            return r0
    }

    @Override // G.r
    public final G.InterfaceC0110n0 f() {
            r1 = this;
            G.j0 r0 = r1.f1490f
            java.lang.Object r0 = r0.getValue()
            G.n0 r0 = (G.InterfaceC0110n0) r0
            return r0
    }

    @Override // G.r
    public final int g() {
            r1 = this;
            int r0 = r1.f1485a
            return r0
    }

    @Override // G.r
    public final v1.i h() {
            r1 = this;
            G.p r0 = r1.f1491g
            G.r r0 = r0.f1512b
            v1.i r0 = r0.h()
            return r0
    }

    @Override // G.r
    public final void i(G.C0122u r4) {
            r3 = this;
            G.p r0 = r3.f1491g
            G.r r1 = r0.f1512b
            G.u r2 = r0.f1517g
            r1.i(r2)
            G.r r0 = r0.f1512b
            r0.i(r4)
            return
    }

    @Override // G.r
    public final void j(java.util.Set r2) {
            r1 = this;
            java.util.HashSet r0 = r1.f1488d
            if (r0 != 0) goto Lb
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r1.f1488d = r0
        Lb:
            r0.add(r2)
            return
    }

    @Override // G.r
    public final void k(G.C0113p r2) {
            r1 = this;
            java.util.LinkedHashSet r0 = r1.f1489e
            r0.add(r2)
            return
    }

    @Override // G.r
    public final void l(G.C0122u r2) {
            r1 = this;
            G.p r0 = r1.f1491g
            G.r r0 = r0.f1512b
            r0.l(r2)
            return
    }

    @Override // G.r
    public final void m() {
            r2 = this;
            G.p r0 = r2.f1491g
            int r1 = r0.f1536z
            int r1 = r1 + 1
            r0.f1536z = r1
            return
    }

    @Override // G.r
    public final void n(G.C0113p r4) {
            r3 = this;
            java.util.HashSet r0 = r3.f1488d
            if (r0 == 0) goto L1f
            java.util.Iterator r0 = r0.iterator()
        L8:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1f
            java.lang.Object r1 = r0.next()
            java.util.Set r1 = (java.util.Set) r1
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl"
            D1.i.c(r4, r2)
            G.F0 r2 = r4.f1513c
            r1.remove(r2)
            goto L8
        L1f:
            java.util.LinkedHashSet r0 = r3.f1489e
            D1.w.a(r0)
            r0.remove(r4)
            return
    }

    @Override // G.r
    public final void o(G.C0122u r2) {
            r1 = this;
            G.p r0 = r1.f1491g
            G.r r0 = r0.f1512b
            r0.o(r2)
            return
    }

    public final void p() {
            r7 = this;
            java.util.LinkedHashSet r0 = r7.f1489e
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L35
            java.util.HashSet r1 = r7.f1488d
            if (r1 == 0) goto L32
            java.util.Iterator r2 = r0.iterator()
        L10:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L32
            java.lang.Object r3 = r2.next()
            G.p r3 = (G.C0113p) r3
            java.util.Iterator r4 = r1.iterator()
        L20:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L10
            java.lang.Object r5 = r4.next()
            java.util.Set r5 = (java.util.Set) r5
            G.F0 r6 = r3.f1513c
            r5.remove(r6)
            goto L20
        L32:
            r0.clear()
        L35:
            return
    }
}
