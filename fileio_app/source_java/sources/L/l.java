package L;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class l extends s1.a {

    /* renamed from: d  reason: collision with root package name */
    public final L.c f1887d;

    public l(L.c r1) {
            r0 = this;
            r0.<init>()
            r0.f1887d = r1
            return
    }

    @Override // s1.a
    public final int a() {
            r1 = this;
            L.c r0 = r1.f1887d
            r0.getClass()
            int r0 = r0.f1872e
            return r0
    }

    @Override // s1.a, java.util.Collection, java.util.List
    public final boolean contains(java.lang.Object r2) {
            r1 = this;
            L.c r0 = r1.f1887d
            boolean r2 = r0.containsValue(r2)
            return r2
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final java.util.Iterator iterator() {
            r7 = this;
            L.k r0 = new L.k
            L.c r1 = r7.f1887d
            r2 = 8
            L.o[] r3 = new L.o[r2]
            r4 = 0
        L9:
            if (r4 >= r2) goto L16
            L.p r5 = new L.p
            r6 = 2
            r5.<init>(r6)
            r3[r4] = r5
            int r4 = r4 + 1
            goto L9
        L16:
            L.n r1 = r1.f1871d
            r0.<init>(r1, r3)
            return r0
    }
}
