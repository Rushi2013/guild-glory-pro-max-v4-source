package O0;
/* renamed from: O0.d  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0163d extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: f  reason: collision with root package name */
    public static final O0.C0163d f2311f = null;

    /* renamed from: g  reason: collision with root package name */
    public static final O0.C0163d f2312g = null;

    /* renamed from: h  reason: collision with root package name */
    public static final O0.C0163d f2313h = null;

    /* renamed from: i  reason: collision with root package name */
    public static final O0.C0163d f2314i = null;

    /* renamed from: j  reason: collision with root package name */
    public static final O0.C0163d f2315j = null;

    /* renamed from: k  reason: collision with root package name */
    public static final O0.C0163d f2316k = null;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f2317e;

    static {
            O0.d r0 = new O0.d
            r1 = 1
            r2 = 0
            r0.<init>(r1, r2)
            O0.C0163d.f2311f = r0
            O0.d r0 = new O0.d
            r1 = 1
            r2 = 1
            r0.<init>(r1, r2)
            O0.C0163d.f2312g = r0
            O0.d r0 = new O0.d
            r1 = 1
            r2 = 2
            r0.<init>(r1, r2)
            O0.C0163d.f2313h = r0
            O0.d r0 = new O0.d
            r1 = 1
            r2 = 3
            r0.<init>(r1, r2)
            O0.C0163d.f2314i = r0
            O0.d r0 = new O0.d
            r1 = 1
            r2 = 4
            r0.<init>(r1, r2)
            O0.C0163d.f2315j = r0
            O0.d r0 = new O0.d
            r1 = 1
            r2 = 5
            r0.<init>(r1, r2)
            O0.C0163d.f2316k = r0
            return
    }

    public /* synthetic */ C0163d(int r1, int r2) {
            r0 = this;
            r0.f2317e = r2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r3) {
            r2 = this;
            r1.m r0 = r1.C0871m.f7018a
            int r1 = r2.f2317e
            switch(r1) {
                case 0: goto L29;
                case 1: goto L23;
                case 2: goto L20;
                case 3: goto L16;
                case 4: goto L13;
                default: goto L7;
            }
        L7:
            O0.B r3 = (O0.B) r3
            boolean r1 = r3.isAttachedToWindow()
            if (r1 == 0) goto L12
            r3.l()
        L12:
            return r0
        L13:
            o0.L r3 = (o0.AbstractC0536L) r3
            return r0
        L16:
            x0.i r3 = (x0.i) r3
            J1.d[] r1 = x0.r.f7886a
            x0.s r1 = x0.p.f7875q
            r3.c(r1, r0)
            return r0
        L20:
            o0.L r3 = (o0.AbstractC0536L) r3
            return r0
        L23:
            java.lang.Number r3 = (java.lang.Number) r3
            r3.longValue()
            return r0
        L29:
            x0.i r3 = (x0.i) r3
            J1.d[] r1 = x0.r.f7886a
            x0.s r1 = x0.p.f7876r
            r3.c(r1, r0)
            return r0
    }
}
