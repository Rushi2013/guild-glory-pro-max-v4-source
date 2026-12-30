package F0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class v implements F0.i {

    /* renamed from: a  reason: collision with root package name */
    public final int f1283a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1284b;

    public v(int r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f1283a = r1
            r0.f1284b = r2
            return
    }

    @Override // F0.i
    public final void a(F0.j r5) {
            r4 = this;
            int r0 = r5.f1258d
            r1 = -1
            if (r0 == r1) goto L9
            r5.f1258d = r1
            r5.f1259e = r1
        L9:
            B0.f r0 = r5.f1255a
            int r1 = r0.b()
            int r2 = r4.f1283a
            r3 = 0
            int r1 = a.AbstractC0220a.u(r2, r3, r1)
            int r0 = r0.b()
            int r2 = r4.f1284b
            int r0 = a.AbstractC0220a.u(r2, r3, r0)
            if (r1 == r0) goto L2b
            if (r1 >= r0) goto L28
            r5.e(r1, r0)
            goto L2b
        L28:
            r5.e(r0, r1)
        L2b:
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof F0.v
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            F0.v r5 = (F0.v) r5
            int r1 = r5.f1283a
            int r3 = r4.f1283a
            if (r3 == r1) goto L13
            return r2
        L13:
            int r1 = r4.f1284b
            int r5 = r5.f1284b
            if (r1 == r5) goto L1a
            return r2
        L1a:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            int r0 = r2.f1283a
            int r0 = r0 * 31
            int r1 = r2.f1284b
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SetComposingRegionCommand(start="
            r0.<init>(r1)
            int r1 = r3.f1283a
            r0.append(r1)
            java.lang.String r1 = ", end="
            r0.append(r1)
            int r1 = r3.f1284b
            r2 = 41
            java.lang.String r0 = A.AbstractC0016m.g(r0, r1, r2)
            return r0
    }
}
