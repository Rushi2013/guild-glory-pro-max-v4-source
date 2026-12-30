package E0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class b implements E0.q {

    /* renamed from: a  reason: collision with root package name */
    public final int f979a;

    public b(int r1) {
            r0 = this;
            r0.<init>()
            r0.f979a = r1
            return
    }

    @Override // E0.q
    public final E0.l a(E0.l r3) {
            r2 = this;
            int r0 = r2.f979a
            if (r0 == 0) goto L1a
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r0 != r1) goto La
            goto L1a
        La:
            int r3 = r3.f996d
            int r3 = r3 + r0
            r0 = 1
            r1 = 1000(0x3e8, float:1.401E-42)
            int r3 = a.AbstractC0220a.u(r3, r0, r1)
            E0.l r0 = new E0.l
            r0.<init>(r3)
            return r0
        L1a:
            return r3
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof E0.b
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            E0.b r4 = (E0.b) r4
            int r1 = r3.f979a
            int r4 = r4.f979a
            if (r1 == r4) goto L13
            return r2
        L13:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            int r0 = r1.f979a
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AndroidFontResolveInterceptor(fontWeightAdjustment="
            r0.<init>(r1)
            int r1 = r3.f979a
            r2 = 41
            java.lang.String r0 = A.AbstractC0016m.g(r0, r1, r2)
            return r0
    }
}
