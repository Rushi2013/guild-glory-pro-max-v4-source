package M;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class b extends s1.h implements J.b {

    /* renamed from: g  reason: collision with root package name */
    public static final M.b f1944g = null;

    /* renamed from: d  reason: collision with root package name */
    public final java.lang.Object f1945d;

    /* renamed from: e  reason: collision with root package name */
    public final java.lang.Object f1946e;

    /* renamed from: f  reason: collision with root package name */
    public final L.c f1947f;

    static {
            M.b r0 = new M.b
            N.b r1 = N.b.f2050a
            L.c r2 = L.c.f1870f
            r0.<init>(r1, r1, r2)
            M.b.f1944g = r0
            return
    }

    public b(java.lang.Object r1, java.lang.Object r2, L.c r3) {
            r0 = this;
            r0.<init>()
            r0.f1945d = r1
            r0.f1946e = r2
            r0.f1947f = r3
            return
    }

    @Override // s1.a
    public final int a() {
            r1 = this;
            L.c r0 = r1.f1947f
            r0.getClass()
            int r0 = r0.f1872e
            return r0
    }

    @Override // s1.a, java.util.Collection, java.util.List
    public final boolean contains(java.lang.Object r2) {
            r1 = this;
            L.c r0 = r1.f1947f
            boolean r2 = r0.containsKey(r2)
            return r2
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final java.util.Iterator iterator() {
            r3 = this;
            K1.e r0 = new K1.e
            L.c r1 = r3.f1947f
            java.lang.Object r2 = r3.f1945d
            r0.<init>(r2, r1)
            return r0
    }
}
