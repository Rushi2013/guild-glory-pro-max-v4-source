package m;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class c0 implements m.b0 {

    /* renamed from: a  reason: collision with root package name */
    public final java.lang.Object f4777a;

    /* renamed from: b  reason: collision with root package name */
    public final java.lang.Object f4778b;

    public c0(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            r0.<init>()
            r0.f4777a = r1
            r0.f4778b = r2
            return
    }

    @Override // m.b0
    public final java.lang.Object b() {
            r1 = this;
            java.lang.Object r0 = r1.f4777a
            return r0
    }

    @Override // m.b0
    public final java.lang.Object c() {
            r1 = this;
            java.lang.Object r0 = r1.f4778b
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof m.b0
            if (r0 == 0) goto L20
            m.b0 r3 = (m.b0) r3
            java.lang.Object r0 = r3.b()
            java.lang.Object r1 = r2.f4777a
            boolean r0 = D1.i.a(r1, r0)
            if (r0 == 0) goto L20
            java.lang.Object r3 = r3.c()
            java.lang.Object r0 = r2.f4778b
            boolean r3 = D1.i.a(r0, r3)
            if (r3 == 0) goto L20
            r3 = 1
            goto L21
        L20:
            r3 = 0
        L21:
            return r3
    }

    public final int hashCode() {
            r3 = this;
            r0 = 0
            java.lang.Object r1 = r3.f4777a
            if (r1 == 0) goto La
            int r1 = r1.hashCode()
            goto Lb
        La:
            r1 = r0
        Lb:
            int r1 = r1 * 31
            java.lang.Object r2 = r3.f4778b
            if (r2 == 0) goto L15
            int r0 = r2.hashCode()
        L15:
            int r1 = r1 + r0
            return r1
    }
}
