package E;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class j implements E.f {

    /* renamed from: a  reason: collision with root package name */
    public final S.e f974a;

    public j(S.e r1) {
            r0 = this;
            r0.<init>()
            r0.f974a = r1
            return
    }

    @Override // E.f
    public final int a(L0.i r1, long r2, int r4, L0.k r5) {
            r0 = this;
            r1 = 32
            long r1 = r2 >> r1
            int r1 = (int) r1
            if (r4 < r1) goto L1e
            int r1 = r1 - r4
            float r1 = (float) r1
            r2 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 / r2
            L0.k r2 = L0.k.f1917d
            r3 = 0
            if (r5 != r2) goto L12
            goto L15
        L12:
            r2 = -1
            float r2 = (float) r2
            float r3 = r3 * r2
        L15:
            r2 = 1
            float r2 = (float) r2
            float r2 = r2 + r3
            float r2 = r2 * r1
            int r1 = java.lang.Math.round(r2)
            return r1
        L1e:
            S.e r2 = r0.f974a
            int r2 = r2.a(r4, r1, r5)
            int r1 = r1 - r4
            r3 = 0
            int r1 = a.AbstractC0220a.u(r2, r3, r1)
            return r1
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof E.j
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            E.j r4 = (E.j) r4
            S.e r4 = r4.f974a
            S.e r1 = r3.f974a
            boolean r4 = r1.equals(r4)
            if (r4 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            S.e r0 = r2.f974a
            float r0 = r0.f2849a
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 * 31
            r1 = 0
            int r1 = java.lang.Integer.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Horizontal(alignment="
            r0.<init>(r1)
            S.e r1 = r2.f974a
            r0.append(r1)
            java.lang.String r1 = ", margin=0)"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
