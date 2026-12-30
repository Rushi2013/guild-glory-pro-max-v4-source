package t;
/* renamed from: t.C  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0895C extends D1.j implements kotlin.jvm.functions.Function0 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f7190e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ t.C0898F f7191f;

    public /* synthetic */ C0895C(t.C0898F r1, int r2) {
            r0 = this;
            r0.f7190e = r2
            r0.f7191f = r1
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function0
    public final java.lang.Object invoke() {
            r5 = this;
            int r0 = r5.f7190e
            switch(r0) {
                case 0: goto L5a;
                case 1: goto L37;
                default: goto L5;
            }
        L5:
            t.F r0 = r5.f7191f
            s.d r0 = r0.f7198r
            s.u r0 = r0.f7038a
            C.F r1 = r0.f7133d
            java.lang.Object r1 = r1.f332b
            G.g0 r1 = (G.C0096g0) r1
            int r1 = r1.g()
            C.F r2 = r0.f7133d
            java.lang.Object r2 = r2.f333c
            G.g0 r2 = (G.C0096g0) r2
            int r2 = r2.g()
            boolean r0 = r0.a()
            if (r0 == 0) goto L2e
            int r1 = r1 * 500
            int r1 = r1 + r2
            float r0 = (float) r1
            r1 = 100
            float r1 = (float) r1
            float r0 = r0 + r1
            goto L32
        L2e:
            int r1 = r1 * 500
            int r1 = r1 + r2
            float r0 = (float) r1
        L32:
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            return r0
        L37:
            t.F r0 = r5.f7191f
            s.d r0 = r0.f7198r
            s.u r0 = r0.f7038a
            C.F r1 = r0.f7133d
            java.lang.Object r1 = r1.f332b
            G.g0 r1 = (G.C0096g0) r1
            int r1 = r1.g()
            C.F r0 = r0.f7133d
            java.lang.Object r0 = r0.f333c
            G.g0 r0 = (G.C0096g0) r0
            int r0 = r0.g()
            int r1 = r1 * 500
            int r1 = r1 + r0
            float r0 = (float) r1
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            return r0
        L5a:
            t.F r0 = r5.f7191f
            s.d r1 = r0.f7198r
            s.u r1 = r1.f7038a
            s.l r2 = r1.g()
            p.N r2 = r2.f7093n
            p.N r3 = p.EnumC0631N.f5646d
            if (r2 != r3) goto L84
            s.l r1 = r1.g()
            o0.F r1 = r1.f7096q
            int r2 = r1.f()
            int r1 = r1.h()
            long r1 = i0.c.c(r2, r1)
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r3
        L82:
            int r1 = (int) r1
            goto L9a
        L84:
            s.l r1 = r1.g()
            o0.F r1 = r1.f7096q
            int r2 = r1.f()
            int r1 = r1.h()
            long r1 = i0.c.c(r2, r1)
            r3 = 32
            long r1 = r1 >> r3
            goto L82
        L9a:
            s.d r0 = r0.f7198r
            s.u r0 = r0.f7038a
            s.l r2 = r0.g()
            int r2 = r2.f7090k
            int r2 = -r2
            s.l r0 = r0.g()
            int r0 = r0.f7094o
            int r2 = r2 + r0
            int r1 = r1 - r2
            float r0 = (float) r1
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            return r0
    }
}
