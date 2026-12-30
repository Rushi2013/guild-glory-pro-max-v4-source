package E;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class a implements E.f {

    /* renamed from: a  reason: collision with root package name */
    public final S.g f945a;

    /* renamed from: b  reason: collision with root package name */
    public final S.g f946b;

    /* renamed from: c  reason: collision with root package name */
    public final int f947c;

    public a(S.g r1, S.g r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f945a = r1
            r0.f946b = r2
            r0.f947c = r3
            return
    }

    @Override // E.f
    public final int a(L0.i r2, long r3, int r5, L0.k r6) {
            r1 = this;
            int r3 = r2.f1914c
            int r2 = r2.f1912a
            int r3 = r3 - r2
            S.g r4 = r1.f946b
            r0 = 0
            int r3 = r4.a(r0, r3, r6)
            S.g r4 = r1.f945a
            int r4 = r4.a(r0, r5, r6)
            int r4 = -r4
            L0.k r5 = L0.k.f1917d
            int r0 = r1.f947c
            if (r6 != r5) goto L1a
            goto L1b
        L1a:
            int r0 = -r0
        L1b:
            int r2 = r2 + r3
            int r2 = r2 + r4
            int r2 = r2 + r0
            return r2
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof E.a
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            E.a r5 = (E.a) r5
            S.g r1 = r5.f945a
            S.g r3 = r4.f945a
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            S.g r1 = r4.f946b
            S.g r3 = r5.f946b
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            int r1 = r4.f947c
            int r5 = r5.f947c
            if (r1 == r5) goto L29
            return r2
        L29:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            S.g r0 = r3.f945a
            float r0 = r0.f2851a
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            S.g r2 = r3.f946b
            float r2 = r2.f2851a
            int r0 = A.AbstractC0016m.a(r2, r0, r1)
            int r1 = r3.f947c
            int r1 = java.lang.Integer.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Horizontal(menuAlignment="
            r0.<init>(r1)
            S.g r1 = r3.f945a
            r0.append(r1)
            java.lang.String r1 = ", anchorAlignment="
            r0.append(r1)
            S.g r1 = r3.f946b
            r0.append(r1)
            java.lang.String r1 = ", offset="
            r0.append(r1)
            int r1 = r3.f947c
            r2 = 41
            java.lang.String r0 = A.AbstractC0016m.g(r0, r1, r2)
            return r0
    }
}
