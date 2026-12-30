package o;
/* renamed from: o.c  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0511c {

    /* renamed from: a  reason: collision with root package name */
    public final long f5171a;

    /* renamed from: b  reason: collision with root package name */
    public final long f5172b;

    /* renamed from: c  reason: collision with root package name */
    public final long f5173c;

    /* renamed from: d  reason: collision with root package name */
    public final long f5174d;

    /* renamed from: e  reason: collision with root package name */
    public final long f5175e;

    public C0511c(long r1, long r3, long r5, long r7, long r9) {
            r0 = this;
            r0.<init>()
            r0.f5171a = r1
            r0.f5172b = r3
            r0.f5173c = r5
            r0.f5174d = r7
            r0.f5175e = r9
            return
    }

    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            r1 = 0
            if (r7 == 0) goto L46
            boolean r2 = r7 instanceof o.C0511c
            if (r2 != 0) goto Lc
            goto L46
        Lc:
            o.c r7 = (o.C0511c) r7
            long r2 = r7.f5171a
            long r4 = r6.f5171a
            boolean r2 = Z.C0218t.c(r4, r2)
            if (r2 != 0) goto L19
            return r1
        L19:
            long r2 = r6.f5172b
            long r4 = r7.f5172b
            boolean r2 = Z.C0218t.c(r2, r4)
            if (r2 != 0) goto L24
            return r1
        L24:
            long r2 = r6.f5173c
            long r4 = r7.f5173c
            boolean r2 = Z.C0218t.c(r2, r4)
            if (r2 != 0) goto L2f
            return r1
        L2f:
            long r2 = r6.f5174d
            long r4 = r7.f5174d
            boolean r2 = Z.C0218t.c(r2, r4)
            if (r2 != 0) goto L3a
            return r1
        L3a:
            long r2 = r6.f5175e
            long r4 = r7.f5175e
            boolean r7 = Z.C0218t.c(r2, r4)
            if (r7 != 0) goto L45
            return r1
        L45:
            return r0
        L46:
            return r1
    }

    public final int hashCode() {
            r4 = this;
            int r0 = Z.C0218t.f3289h
            long r0 = r4.f5171a
            int r0 = java.lang.Long.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            long r2 = r4.f5172b
            int r0 = A.AbstractC0016m.b(r0, r1, r2)
            long r2 = r4.f5173c
            int r0 = A.AbstractC0016m.b(r0, r1, r2)
            long r2 = r4.f5174d
            int r0 = A.AbstractC0016m.b(r0, r1, r2)
            long r1 = r4.f5175e
            int r1 = java.lang.Long.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ContextMenuColors(backgroundColor="
            r0.<init>(r1)
            long r1 = r4.f5171a
            java.lang.String r3 = ", textColor="
            A.AbstractC0016m.l(r1, r0, r3)
            long r1 = r4.f5172b
            java.lang.String r3 = ", iconColor="
            A.AbstractC0016m.l(r1, r0, r3)
            long r1 = r4.f5173c
            java.lang.String r3 = ", disabledTextColor="
            A.AbstractC0016m.l(r1, r0, r3)
            long r1 = r4.f5174d
            java.lang.String r3 = ", disabledIconColor="
            A.AbstractC0016m.l(r1, r0, r3)
            long r1 = r4.f5175e
            java.lang.String r1 = Z.C0218t.i(r1)
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
