package n;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class Z implements n.K, n.c0, Z.O {

    /* renamed from: e  reason: collision with root package name */
    public static final n.Z f5003e = null;

    /* renamed from: f  reason: collision with root package name */
    public static final n.Z f5004f = null;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f5005d;

    static {
            n.Z r0 = new n.Z
            r1 = 0
            r0.<init>(r1)
            n.Z.f5003e = r0
            n.Z r0 = new n.Z
            r1 = 1
            r0.<init>(r1)
            n.Z.f5004f = r0
            return
    }

    public /* synthetic */ Z(int r1) {
            r0 = this;
            r0.f5005d = r1
            r0.<init>()
            return
    }

    @Override // n.c0
    public S.q a() {
            r1 = this;
            S.n r0 = S.n.f2860a
            return r0
    }

    @Override // Z.O
    public Z.H b(long r4, L0.k r6, L0.b r7) {
            r3 = this;
            int r6 = r3.f5005d
            switch(r6) {
                case 3: goto L22;
                default: goto L5;
            }
        L5:
            float r6 = n.AbstractC0500u.f5121a
            int r6 = r7.k(r6)
            float r6 = (float) r6
            Z.F r7 = new Z.F
            Y.e r0 = new Y.e
            float r1 = -r6
            float r2 = Y.i.d(r4)
            float r2 = r2 + r6
            float r4 = Y.i.b(r4)
            r5 = 0
            r0.<init>(r1, r5, r2, r4)
            r7.<init>(r0)
            return r7
        L22:
            float r6 = n.AbstractC0500u.f5121a
            int r6 = r7.k(r6)
            float r6 = (float) r6
            Z.F r7 = new Z.F
            Y.e r0 = new Y.e
            float r1 = -r6
            float r2 = Y.i.d(r4)
            float r4 = Y.i.b(r4)
            float r4 = r4 + r6
            r5 = 0
            r0.<init>(r5, r1, r2, r4)
            r7.<init>(r0)
            return r7
    }

    @Override // n.c0
    public java.lang.Object c(long r2, p.C0669s0 r4, v1.d r5) {
            r1 = this;
            p.s0 r0 = new p.s0
            p.u0 r4 = r4.f5861k
            r0.<init>(r4, r5)
            r0.f5860j = r2
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r3 = r0.d(r2)
            w1.a r4 = w1.a.f7763d
            if (r3 != r4) goto L14
            return r3
        L14:
            return r2
    }

    @Override // n.K
    public void d(q0.C0745F r1) {
            r0 = this;
            r1.a()
            return
    }

    @Override // n.c0
    public boolean e() {
            r1 = this;
            r0 = 0
            return r0
    }

    @Override // n.c0
    public long f(long r2, int r4, A.h0 r5) {
            r1 = this;
            r5.getClass()
            java.lang.Object r4 = r5.f153f
            p.u0 r4 = (p.C0673u0) r4
            p.U r5 = r4.f5875h
            int r0 = r4.f5874g
            long r2 = p.C0673u0.a(r4, r5, r2, r0)
            Y.c r4 = new Y.c
            r4.<init>(r2)
            long r2 = r4.f3093a
            return r2
    }
}
