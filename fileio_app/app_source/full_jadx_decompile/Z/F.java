package Z;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class F extends Z.H {

    /* renamed from: a  reason: collision with root package name */
    public final Y.e f3200a;

    public F(Y.e r1) {
            r0 = this;
            r0.<init>()
            r0.f3200a = r1
            return
    }

    @Override // Z.H
    public final Y.e a() {
            r1 = this;
            Y.e r0 = r1.f3200a
            return r0
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof Z.F
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Z.F r4 = (Z.F) r4
            Y.e r4 = r4.f3200a
            Y.e r1 = r3.f3200a
            boolean r4 = D1.i.a(r1, r4)
            if (r4 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            Y.e r0 = r1.f3200a
            int r0 = r0.hashCode()
            return r0
    }
}
