package n;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class Q extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: f  reason: collision with root package name */
    public static final n.Q f4962f = null;

    /* renamed from: g  reason: collision with root package name */
    public static final n.Q f4963g = null;

    /* renamed from: h  reason: collision with root package name */
    public static final n.Q f4964h = null;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f4965e;

    static {
            n.Q r0 = new n.Q
            r1 = 1
            r2 = 0
            r0.<init>(r1, r2)
            n.Q.f4962f = r0
            n.Q r0 = new n.Q
            r1 = 1
            r2 = 1
            r0.<init>(r1, r2)
            n.Q.f4963g = r0
            n.Q r0 = new n.Q
            r1 = 1
            r2 = 2
            r0.<init>(r1, r2)
            n.Q.f4964h = r0
            return
    }

    public /* synthetic */ Q(int r1, int r2) {
            r0 = this;
            r0.f4965e = r2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r6) {
            r5 = this;
            r1.m r0 = r1.C0871m.f7018a
            int r1 = r5.f4965e
            switch(r1) {
                case 0: goto L24;
                case 1: goto L13;
                default: goto L7;
            }
        L7:
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            n.o0 r0 = new n.o0
            r0.<init>(r6)
            return r0
        L13:
            x0.i r6 = (x0.i) r6
            x0.e r1 = x0.e.f7791c
            J1.d[] r2 = x0.r.f7886a
            x0.s r2 = x0.p.f7861c
            J1.d[] r3 = x0.r.f7886a
            r4 = 1
            r3 = r3[r4]
            r2.a(r6, r1)
            return r0
        L24:
            java.lang.Number r6 = (java.lang.Number) r6
            r6.longValue()
            return r0
    }
}
