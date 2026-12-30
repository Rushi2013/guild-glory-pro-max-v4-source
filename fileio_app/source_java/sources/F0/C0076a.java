package F0;
/* renamed from: F0.a  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0076a implements F0.i {

    /* renamed from: a  reason: collision with root package name */
    public final z0.C1011f f1224a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1225b;

    public C0076a(java.lang.String r4, int r5) {
            r3 = this;
            z0.f r0 = new z0.f
            r1 = 6
            r2 = 0
            r0.<init>(r4, r2, r1)
            r3.<init>(r0, r5)
            return
    }

    public C0076a(z0.C1011f r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f1224a = r1
            r0.f1225b = r2
            return
    }

    @Override // F0.i
    public final void a(F0.j r8) {
            r7 = this;
            int r0 = r8.f1258d
            r1 = 0
            r2 = 1
            r3 = -1
            if (r0 == r3) goto L9
            r4 = r2
            goto La
        L9:
            r4 = r1
        La:
            z0.f r5 = r7.f1224a
            if (r4 == 0) goto L16
            int r4 = r8.f1259e
            java.lang.String r6 = r5.f8132a
            r8.d(r6, r0, r4)
            goto L1f
        L16:
            int r0 = r8.f1256b
            int r4 = r8.f1257c
            java.lang.String r6 = r5.f8132a
            r8.d(r6, r0, r4)
        L1f:
            int r0 = r8.f1256b
            int r4 = r8.f1257c
            if (r0 != r4) goto L26
            r3 = r4
        L26:
            int r0 = r7.f1225b
            if (r0 <= 0) goto L2d
            int r3 = r3 + r0
            int r3 = r3 - r2
            goto L35
        L2d:
            int r3 = r3 + r0
            java.lang.String r0 = r5.f8132a
            int r0 = r0.length()
            int r3 = r3 - r0
        L35:
            B0.f r0 = r8.f1255a
            int r0 = r0.b()
            int r0 = a.AbstractC0220a.u(r3, r1, r0)
            r8.f(r0, r0)
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof F0.C0076a
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            z0.f r1 = r4.f1224a
            java.lang.String r1 = r1.f8132a
            F0.a r5 = (F0.C0076a) r5
            z0.f r3 = r5.f1224a
            java.lang.String r3 = r3.f8132a
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L1b
            return r2
        L1b:
            int r1 = r4.f1225b
            int r5 = r5.f1225b
            if (r1 == r5) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            z0.f r0 = r2.f1224a
            java.lang.String r0 = r0.f8132a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            int r1 = r2.f1225b
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "CommitTextCommand(text='"
            r0.<init>(r1)
            z0.f r1 = r3.f1224a
            java.lang.String r1 = r1.f8132a
            r0.append(r1)
            java.lang.String r1 = "', newCursorPosition="
            r0.append(r1)
            int r1 = r3.f1225b
            r2 = 41
            java.lang.String r0 = A.AbstractC0016m.g(r0, r1, r2)
            return r0
    }
}
