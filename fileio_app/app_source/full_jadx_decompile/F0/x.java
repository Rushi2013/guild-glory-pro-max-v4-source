package F0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class x implements F0.i {

    /* renamed from: a  reason: collision with root package name */
    public final int f1287a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1288b;

    public x(int r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f1287a = r1
            r0.f1288b = r2
            return
    }

    @Override // F0.i
    public final void a(F0.j r5) {
            r4 = this;
            B0.f r0 = r5.f1255a
            int r0 = r0.b()
            int r1 = r4.f1287a
            r2 = 0
            int r0 = a.AbstractC0220a.u(r1, r2, r0)
            B0.f r1 = r5.f1255a
            int r1 = r1.b()
            int r3 = r4.f1288b
            int r1 = a.AbstractC0220a.u(r3, r2, r1)
            if (r0 >= r1) goto L1f
            r5.f(r0, r1)
            goto L22
        L1f:
            r5.f(r1, r0)
        L22:
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof F0.x
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            F0.x r5 = (F0.x) r5
            int r1 = r5.f1287a
            int r3 = r4.f1287a
            if (r3 == r1) goto L13
            return r2
        L13:
            int r1 = r4.f1288b
            int r5 = r5.f1288b
            if (r1 == r5) goto L1a
            return r2
        L1a:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            int r0 = r2.f1287a
            int r0 = r0 * 31
            int r1 = r2.f1288b
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SetSelectionCommand(start="
            r0.<init>(r1)
            int r1 = r3.f1287a
            r0.append(r1)
            java.lang.String r1 = ", end="
            r0.append(r1)
            int r1 = r3.f1288b
            r2 = 41
            java.lang.String r0 = A.AbstractC0016m.g(r0, r1, r2)
            return r0
    }
}
