package c1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class p implements c1.o {

    /* renamed from: d  reason: collision with root package name */
    public final int f3927d;

    /* renamed from: e  reason: collision with root package name */
    public int f3928e;

    /* renamed from: f  reason: collision with root package name */
    public int f3929f;

    public p(int r2) {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.f3928e = r0
            r1.f3929f = r0
            r1.f3927d = r2
            return
    }

    @Override // c1.o
    public final java.lang.Object a() {
            r0 = this;
            return r0
    }

    @Override // c1.o
    public final boolean d(java.lang.CharSequence r1, int r2, int r3, c1.u r4) {
            r0 = this;
            r1 = 0
            int r4 = r0.f3927d
            if (r2 > r4) goto Lc
            if (r4 >= r3) goto Lc
            r0.f3928e = r2
            r0.f3929f = r3
            return r1
        Lc:
            if (r3 > r4) goto Lf
            r1 = 1
        Lf:
            return r1
    }
}
