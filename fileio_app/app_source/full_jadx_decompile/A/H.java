package A;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class H extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: f  reason: collision with root package name */
    public static final A.H f27f = null;

    /* renamed from: g  reason: collision with root package name */
    public static final A.H f28g = null;

    /* renamed from: h  reason: collision with root package name */
    public static final A.H f29h = null;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f30e;

    static {
            A.H r0 = new A.H
            r1 = 1
            r2 = 0
            r0.<init>(r1, r2)
            A.H.f27f = r0
            A.H r0 = new A.H
            r1 = 1
            r2 = 1
            r0.<init>(r1, r2)
            A.H.f28g = r0
            A.H r0 = new A.H
            r1 = 1
            r2 = 2
            r0.<init>(r1, r2)
            A.H.f29h = r0
            return
    }

    public /* synthetic */ H(int r1, int r2) {
            r0 = this;
            r0.f30e = r2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r4) {
            r3 = this;
            int r0 = r3.f30e
            switch(r0) {
                case 0: goto L1a;
                case 1: goto La;
                default: goto L5;
            }
        L5:
            F0.y r4 = (F0.y) r4
            r1.m r4 = r1.C0871m.f7018a
            return r4
        La:
            m.l r4 = (m.C0462l) r4
            float r0 = r4.f4849a
            float r4 = r4.f4850b
            long r0 = Y.d.z(r0, r4)
            Y.c r4 = new Y.c
            r4.<init>(r0)
            return r4
        L1a:
            Y.c r4 = (Y.c) r4
            long r0 = r4.f3093a
            boolean r4 = Y.d.b0(r0)
            if (r4 == 0) goto L32
            m.l r4 = new m.l
            float r2 = Y.c.d(r0)
            float r0 = Y.c.e(r0)
            r4.<init>(r2, r0)
            goto L34
        L32:
            m.l r4 = A.O.f48a
        L34:
            return r4
    }
}
