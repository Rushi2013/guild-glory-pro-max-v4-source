package L;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public class c extends s1.f {

    /* renamed from: f  reason: collision with root package name */
    public static final L.c f1870f = null;

    /* renamed from: d  reason: collision with root package name */
    public final L.n f1871d;

    /* renamed from: e  reason: collision with root package name */
    public final int f1872e;

    static {
            L.c r0 = new L.c
            L.n r1 = L.n.f1891e
            r2 = 0
            r0.<init>(r1, r2)
            L.c.f1870f = r0
            return
    }

    public c(L.n r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f1871d = r1
            r0.f1872e = r2
            return
    }

    public final L.c a(java.lang.Object r4, M.a r5) {
            r3 = this;
            r0 = 0
            if (r4 == 0) goto L8
            int r1 = r4.hashCode()
            goto L9
        L8:
            r1 = r0
        L9:
            L.n r2 = r3.f1871d
            L.m r4 = r2.u(r1, r0, r4, r5)
            if (r4 != 0) goto L12
            return r3
        L12:
            L.c r5 = new L.c
            java.lang.Object r0 = r4.f1890c
            L.n r0 = (L.n) r0
            int r1 = r3.f1872e
            int r4 = r4.f1889b
            int r1 = r1 + r4
            r5.<init>(r0, r1)
            return r5
    }

    @Override // java.util.Map
    public boolean containsKey(java.lang.Object r4) {
            r3 = this;
            r0 = 0
            if (r4 == 0) goto L8
            int r1 = r4.hashCode()
            goto L9
        L8:
            r1 = r0
        L9:
            L.n r2 = r3.f1871d
            boolean r4 = r2.d(r1, r0, r4)
            return r4
    }

    @Override // java.util.Map
    public java.lang.Object get(java.lang.Object r4) {
            r3 = this;
            r0 = 0
            if (r4 == 0) goto L8
            int r1 = r4.hashCode()
            goto L9
        L8:
            r1 = r0
        L9:
            L.n r2 = r3.f1871d
            java.lang.Object r4 = r2.g(r1, r0, r4)
            return r4
    }
}
