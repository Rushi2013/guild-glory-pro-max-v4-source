package E;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class i extends D1.j implements kotlin.jvm.functions.Function2 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f969e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ long f970f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ int f971g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f972h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f973i;

    public i(long r2, z0.C1003G r4, O.o r5, int r6) {
            r1 = this;
            r0 = 0
            r1.f969e = r0
            r1.f970f = r2
            r1.f972h = r4
            r1.f973i = r5
            r1.f971g = r6
            r2 = 2
            r1.<init>(r2)
            return
    }

    public i(A.InterfaceC0018o r2, S.q r3, long r4, int r6) {
            r1 = this;
            r0 = 1
            r1.f969e = r0
            r1.f972h = r2
            r1.f973i = r3
            r1.f970f = r4
            r1.f971g = r6
            r2 = 2
            r1.<init>(r2)
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r8, java.lang.Object r9) {
            r7 = this;
            int r0 = r7.f969e
            switch(r0) {
                case 0: goto L27;
                default: goto L5;
            }
        L5:
            r5 = r8
            G.p r5 = (G.C0113p) r5
            java.lang.Number r9 = (java.lang.Number) r9
            r9.intValue()
            int r8 = r7.f971g
            r8 = r8 | 1
            int r6 = G.C0089d.T(r8)
            long r3 = r7.f970f
            java.lang.Object r8 = r7.f972h
            r1 = r8
            A.o r1 = (A.InterfaceC0018o) r1
            java.lang.Object r8 = r7.f973i
            r2 = r8
            S.q r2 = (S.q) r2
            w.AbstractC0942d.a(r1, r2, r3, r5, r6)
            r1.m r8 = r1.C0871m.f7018a
            return r8
        L27:
            r4 = r8
            G.p r4 = (G.C0113p) r4
            java.lang.Number r9 = (java.lang.Number) r9
            r9.intValue()
            int r8 = r7.f971g
            r8 = r8 | 1
            int r5 = G.C0089d.T(r8)
            java.lang.Object r8 = r7.f973i
            r3 = r8
            O.o r3 = (O.o) r3
            long r0 = r7.f970f
            java.lang.Object r8 = r7.f972h
            r2 = r8
            z0.G r2 = (z0.C1003G) r2
            E.c.a(r0, r2, r3, r4, r5)
            r1.m r8 = r1.C0871m.f7018a
            return r8
    }
}
