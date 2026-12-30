package t;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class w {

    /* renamed from: a  reason: collision with root package name */
    public final java.lang.Object f7281a;

    /* renamed from: b  reason: collision with root package name */
    public final t.x f7282b;

    /* renamed from: c  reason: collision with root package name */
    public final G.C0096g0 f7283c;

    /* renamed from: d  reason: collision with root package name */
    public final G.C0096g0 f7284d;

    /* renamed from: e  reason: collision with root package name */
    public final G.C0102j0 f7285e;

    /* renamed from: f  reason: collision with root package name */
    public final G.C0102j0 f7286f;

    public w(java.lang.Object r2, t.x r3) {
            r1 = this;
            r1.<init>()
            r1.f7281a = r2
            r1.f7282b = r3
            r2 = -1
            G.g0 r2 = G.C0089d.I(r2)
            r1.f7283c = r2
            r2 = 0
            G.g0 r2 = G.C0089d.I(r2)
            r1.f7284d = r2
            G.W r2 = G.W.f1429i
            r3 = 0
            G.j0 r0 = G.C0089d.J(r3, r2)
            r1.f7285e = r0
            G.j0 r2 = G.C0089d.J(r3, r2)
            r1.f7286f = r2
            return
    }

    public final t.w a() {
            r3 = this;
            G.g0 r0 = r3.f7284d
            int r1 = r0.g()
            if (r1 != 0) goto L23
            t.x r1 = r3.f7282b
            Q.s r1 = r1.f7287d
            r1.add(r3)
            G.j0 r1 = r3.f7286f
            java.lang.Object r1 = r1.getValue()
            t.w r1 = (t.w) r1
            if (r1 == 0) goto L1d
            r1.a()
            goto L1e
        L1d:
            r1 = 0
        L1e:
            G.j0 r2 = r3.f7285e
            r2.setValue(r1)
        L23:
            int r1 = r0.g()
            int r1 = r1 + 1
            r0.h(r1)
            return r3
    }

    public final void b() {
            r2 = this;
            G.g0 r0 = r2.f7284d
            int r1 = r0.g()
            if (r1 <= 0) goto L30
            int r1 = r0.g()
            int r1 = r1 + (-1)
            r0.h(r1)
            int r0 = r0.g()
            if (r0 != 0) goto L2f
            t.x r0 = r2.f7282b
            Q.s r0 = r0.f7287d
            r0.remove(r2)
            G.j0 r0 = r2.f7285e
            java.lang.Object r1 = r0.getValue()
            t.w r1 = (t.w) r1
            if (r1 == 0) goto L2b
            r1.b()
        L2b:
            r1 = 0
            r0.setValue(r1)
        L2f:
            return
        L30:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Release should only be called once"
            r0.<init>(r1)
            throw r0
    }
}
