package Z;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class Q extends Z.J {

    /* renamed from: e  reason: collision with root package name */
    public final long f3250e;

    public Q(long r1) {
            r0 = this;
            r0.<init>()
            r0.f3250e = r1
            return
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof Z.Q
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Z.Q r8 = (Z.Q) r8
            long r3 = r8.f3250e
            long r5 = r7.f3250e
            boolean r8 = Z.C0218t.c(r5, r3)
            if (r8 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            int r0 = Z.C0218t.f3289h
            long r0 = r2.f3250e
            int r0 = java.lang.Long.hashCode(r0)
            return r0
    }

    @Override // Z.J
    public final void k(float r3, long r4, Z.C0206g r6) {
            r2 = this;
            r4 = 1065353216(0x3f800000, float:1.0)
            r6.c(r4)
            int r4 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            long r0 = r2.f3250e
            if (r4 != 0) goto Lc
            goto L15
        Lc:
            float r4 = Z.C0218t.d(r0)
            float r4 = r4 * r3
            long r0 = Z.C0218t.b(r4, r0)
        L15:
            r6.e(r0)
            android.graphics.Shader r3 = r6.f3267c
            if (r3 == 0) goto L20
            r3 = 0
            r6.h(r3)
        L20:
            return
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SolidColor(value="
            r0.<init>(r1)
            long r1 = r3.f3250e
            java.lang.String r1 = Z.C0218t.i(r1)
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
