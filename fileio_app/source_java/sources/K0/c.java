package K0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class c implements K0.k {

    /* renamed from: a  reason: collision with root package name */
    public final long f1819a;

    public c(long r3) {
            r2 = this;
            r2.<init>()
            r2.f1819a = r3
            r0 = 16
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 == 0) goto Lc
            return
        Lc:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead."
            r3.<init>(r4)
            throw r3
    }

    @Override // K0.k
    public final float a() {
            r2 = this;
            long r0 = r2.f1819a
            float r0 = Z.C0218t.d(r0)
            return r0
    }

    @Override // K0.k
    public final long b() {
            r2 = this;
            long r0 = r2.f1819a
            return r0
    }

    @Override // K0.k
    public final Z.J c() {
            r1 = this;
            r0 = 0
            return r0
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof K0.c
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            K0.c r8 = (K0.c) r8
            long r3 = r7.f1819a
            long r5 = r8.f1819a
            boolean r8 = Z.C0218t.c(r3, r5)
            if (r8 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            int r0 = Z.C0218t.f3289h
            long r0 = r2.f1819a
            int r0 = java.lang.Long.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ColorStyle(value="
            r0.<init>(r1)
            long r1 = r3.f1819a
            java.lang.String r1 = Z.C0218t.i(r1)
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
