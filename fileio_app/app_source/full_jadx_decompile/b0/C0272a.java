package b0;
/* renamed from: b0.a  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0272a {

    /* renamed from: a  reason: collision with root package name */
    public L0.b f3749a;

    /* renamed from: b  reason: collision with root package name */
    public L0.k f3750b;

    /* renamed from: c  reason: collision with root package name */
    public Z.InterfaceC0215p f3751c;

    /* renamed from: d  reason: collision with root package name */
    public long f3752d;

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof b0.C0272a
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            b0.a r8 = (b0.C0272a) r8
            L0.b r1 = r7.f3749a
            L0.b r3 = r8.f3749a
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            L0.k r1 = r7.f3750b
            L0.k r3 = r8.f3750b
            if (r1 == r3) goto L1e
            return r2
        L1e:
            Z.p r1 = r7.f3751c
            Z.p r3 = r8.f3751c
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L29
            return r2
        L29:
            long r3 = r7.f3752d
            long r5 = r8.f3752d
            boolean r8 = Y.i.a(r3, r5)
            if (r8 != 0) goto L34
            return r2
        L34:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            L0.b r0 = r3.f3749a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            L0.k r1 = r3.f3750b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            Z.p r0 = r3.f3751c
            int r0 = r0.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.f3752d
            int r1 = java.lang.Long.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DrawParams(density="
            r0.<init>(r1)
            L0.b r1 = r3.f3749a
            r0.append(r1)
            java.lang.String r1 = ", layoutDirection="
            r0.append(r1)
            L0.k r1 = r3.f3750b
            r0.append(r1)
            java.lang.String r1 = ", canvas="
            r0.append(r1)
            Z.p r1 = r3.f3751c
            r0.append(r1)
            java.lang.String r1 = ", size="
            r0.append(r1)
            long r1 = r3.f3752d
            java.lang.String r1 = Y.i.f(r1)
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
