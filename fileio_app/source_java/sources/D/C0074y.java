package D;
/* renamed from: D.y  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0074y extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: f  reason: collision with root package name */
    public static final D.C0074y f891f = null;

    /* renamed from: g  reason: collision with root package name */
    public static final D.C0074y f892g = null;

    /* renamed from: h  reason: collision with root package name */
    public static final D.C0074y f893h = null;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f894e;

    static {
            D.y r0 = new D.y
            r1 = 1
            r2 = 0
            r0.<init>(r1, r2)
            D.C0074y.f891f = r0
            D.y r0 = new D.y
            r1 = 1
            r2 = 1
            r0.<init>(r1, r2)
            D.C0074y.f892g = r0
            D.y r0 = new D.y
            r1 = 1
            r2 = 2
            r0.<init>(r1, r2)
            D.C0074y.f893h = r0
            return
    }

    public /* synthetic */ C0074y(int r1, int r2) {
            r0 = this;
            r0.f894e = r2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r5) {
            r4 = this;
            r1.m r0 = r1.C0871m.f7018a
            int r1 = r4.f894e
            switch(r1) {
                case 0: goto L1b;
                case 1: goto L18;
                default: goto L7;
            }
        L7:
            x0.i r5 = (x0.i) r5
            J1.d[] r1 = x0.r.f7886a
            x0.s r1 = x0.p.f7870l
            J1.d[] r2 = x0.r.f7886a
            r3 = 5
            r2 = r2[r3]
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r1.a(r5, r2)
            return r0
        L18:
            x0.i r5 = (x0.i) r5
            return r0
        L1b:
            x0.i r5 = (x0.i) r5
            r1 = 0
            x0.r.d(r5, r1)
            return r0
    }
}
