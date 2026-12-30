package J;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class a extends s1.e {

    /* renamed from: d  reason: collision with root package name */
    public final K.c f1778d;

    /* renamed from: e  reason: collision with root package name */
    public final int f1779e;

    /* renamed from: f  reason: collision with root package name */
    public final int f1780f;

    public a(K.c r1, int r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f1778d = r1
            r0.f1779e = r2
            int r1 = r1.a()
            a.AbstractC0220a.n(r2, r3, r1)
            int r3 = r3 - r2
            r0.f1780f = r3
            return
    }

    @Override // s1.a
    public final int a() {
            r1 = this;
            int r0 = r1.f1780f
            return r0
    }

    @Override // java.util.List
    public final java.lang.Object get(int r2) {
            r1 = this;
            int r0 = r1.f1780f
            a.AbstractC0220a.l(r2, r0)
            int r0 = r1.f1779e
            int r0 = r0 + r2
            K.c r2 = r1.f1778d
            java.lang.Object r2 = r2.get(r0)
            return r2
    }

    @Override // s1.e, java.util.List
    public final java.util.List subList(int r3, int r4) {
            r2 = this;
            int r0 = r2.f1780f
            a.AbstractC0220a.n(r3, r4, r0)
            J.a r0 = new J.a
            int r1 = r2.f1779e
            int r3 = r3 + r1
            int r1 = r1 + r4
            K.c r4 = r2.f1778d
            r0.<init>(r4, r3, r1)
            return r0
    }
}
