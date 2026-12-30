package l;
/* renamed from: l.c  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0429c extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: f  reason: collision with root package name */
    public static final l.C0429c f4555f = null;

    /* renamed from: g  reason: collision with root package name */
    public static final l.C0429c f4556g = null;

    /* renamed from: h  reason: collision with root package name */
    public static final l.C0429c f4557h = null;

    /* renamed from: i  reason: collision with root package name */
    public static final l.C0429c f4558i = null;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f4559e;

    static {
            l.c r0 = new l.c
            r1 = 1
            r2 = 0
            r0.<init>(r1, r2)
            l.C0429c.f4555f = r0
            l.c r0 = new l.c
            r1 = 1
            r2 = 1
            r0.<init>(r1, r2)
            l.C0429c.f4556g = r0
            l.c r0 = new l.c
            r1 = 1
            r2 = 2
            r0.<init>(r1, r2)
            l.C0429c.f4557h = r0
            l.c r0 = new l.c
            r1 = 1
            r2 = 3
            r0.<init>(r1, r2)
            l.C0429c.f4558i = r0
            return
    }

    public /* synthetic */ C0429c(int r1, int r2) {
            r0 = this;
            r0.f4559e = r2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r4) {
            r3 = this;
            int r0 = r3.f4559e
            switch(r0) {
                case 0: goto L30;
                case 1: goto L1f;
                case 2: goto Lf;
                default: goto L5;
            }
        L5:
            m.b0 r4 = (m.b0) r4
            r4 = 0
            r0 = 0
            r1 = 7
            m.Q r4 = m.AbstractC0455e.k(r4, r0, r1)
            return r4
        Lf:
            m.l r4 = (m.C0462l) r4
            float r0 = r4.f4849a
            float r4 = r4.f4850b
            long r0 = Z.J.i(r0, r4)
            Z.T r4 = new Z.T
            r4.<init>(r0)
            return r4
        L1f:
            Z.T r4 = (Z.T) r4
            long r0 = r4.f3254a
            m.l r4 = new m.l
            float r2 = Z.T.b(r0)
            float r0 = Z.T.c(r0)
            r4.<init>(r2, r0)
        L30:
            return r4
    }
}
