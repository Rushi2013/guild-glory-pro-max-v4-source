package M1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class L extends M1.AbstractC0152s {

    /* renamed from: i  reason: collision with root package name */
    public static final /* synthetic */ int f1968i = 0;

    /* renamed from: f  reason: collision with root package name */
    public long f1969f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f1970g;

    /* renamed from: h  reason: collision with root package name */
    public s1.j f1971h;

    public abstract void A();

    public final void l(boolean r5) {
            r4 = this;
            long r0 = r4.f1969f
            if (r5 == 0) goto La
            r2 = 4294967296(0x100000000, double:2.121995791E-314)
            goto Lc
        La:
            r2 = 1
        Lc:
            long r0 = r0 - r2
            r4.f1969f = r0
            r2 = 0
            int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r5 <= 0) goto L16
            return
        L16:
            boolean r5 = r4.f1970g
            if (r5 == 0) goto L1d
            r4.A()
        L1d:
            return
    }

    public final void m(M1.C r2) {
            r1 = this;
            s1.j r0 = r1.f1971h
            if (r0 != 0) goto Lb
            s1.j r0 = new s1.j
            r0.<init>()
            r1.f1971h = r0
        Lb:
            r0.addLast(r2)
            return
    }

    public abstract java.lang.Thread n();

    public final void r(boolean r5) {
            r4 = this;
            long r0 = r4.f1969f
            if (r5 == 0) goto La
            r2 = 4294967296(0x100000000, double:2.121995791E-314)
            goto Lc
        La:
            r2 = 1
        Lc:
            long r2 = r2 + r0
            r4.f1969f = r2
            if (r5 != 0) goto L14
            r5 = 1
            r4.f1970g = r5
        L14:
            return
    }

    public final boolean t() {
            r4 = this;
            long r0 = r4.f1969f
            r2 = 4294967296(0x100000000, double:2.121995791E-314)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto Ld
            r0 = 1
            goto Le
        Ld:
            r0 = 0
        Le:
            return r0
    }

    public abstract long w();

    public final boolean x() {
            r3 = this;
            s1.j r0 = r3.f1971h
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            boolean r2 = r0.isEmpty()
            if (r2 == 0) goto Le
            r0 = 0
            goto L12
        Le:
            java.lang.Object r0 = r0.removeFirst()
        L12:
            M1.C r0 = (M1.C) r0
            if (r0 != 0) goto L17
            return r1
        L17:
            r0.run()
            r0 = 1
            return r0
    }

    public void z(long r2, M1.I r4) {
            r1 = this;
            M1.y r0 = M1.RunnableC0158y.f2046m
            r0.E(r2, r4)
            return
    }
}
