package D;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class U {

    /* renamed from: a  reason: collision with root package name */
    public final long f600a;

    /* renamed from: b  reason: collision with root package name */
    public final long f601b;

    /* renamed from: c  reason: collision with root package name */
    public final long f602c;

    /* renamed from: d  reason: collision with root package name */
    public final long f603d;

    /* renamed from: e  reason: collision with root package name */
    public final long f604e;

    /* renamed from: f  reason: collision with root package name */
    public final long f605f;

    public U(long r1, long r3, long r5, long r7, long r9, long r11) {
            r0 = this;
            r0.<init>()
            r0.f600a = r1
            r0.f601b = r3
            r0.f602c = r5
            r0.f603d = r7
            r0.f604e = r9
            r0.f605f = r11
            return
    }

    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            r1 = 0
            if (r7 == 0) goto L51
            boolean r2 = r7 instanceof D.U
            if (r2 != 0) goto Lc
            goto L51
        Lc:
            D.U r7 = (D.U) r7
            long r2 = r7.f600a
            long r4 = r6.f600a
            boolean r2 = Z.C0218t.c(r4, r2)
            if (r2 != 0) goto L19
            return r1
        L19:
            long r2 = r6.f601b
            long r4 = r7.f601b
            boolean r2 = Z.C0218t.c(r2, r4)
            if (r2 != 0) goto L24
            return r1
        L24:
            long r2 = r6.f602c
            long r4 = r7.f602c
            boolean r2 = Z.C0218t.c(r2, r4)
            if (r2 != 0) goto L2f
            return r1
        L2f:
            long r2 = r6.f603d
            long r4 = r7.f603d
            boolean r2 = Z.C0218t.c(r2, r4)
            if (r2 != 0) goto L3a
            return r1
        L3a:
            long r2 = r6.f604e
            long r4 = r7.f604e
            boolean r2 = Z.C0218t.c(r2, r4)
            if (r2 != 0) goto L45
            return r1
        L45:
            long r2 = r6.f605f
            long r4 = r7.f605f
            boolean r7 = Z.C0218t.c(r2, r4)
            if (r7 != 0) goto L50
            return r1
        L50:
            return r0
        L51:
            return r1
    }

    public final int hashCode() {
            r4 = this;
            int r0 = Z.C0218t.f3289h
            long r0 = r4.f600a
            int r0 = java.lang.Long.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            long r2 = r4.f601b
            int r0 = A.AbstractC0016m.b(r0, r1, r2)
            long r2 = r4.f602c
            int r0 = A.AbstractC0016m.b(r0, r1, r2)
            long r2 = r4.f603d
            int r0 = A.AbstractC0016m.b(r0, r1, r2)
            long r2 = r4.f604e
            int r0 = A.AbstractC0016m.b(r0, r1, r2)
            long r1 = r4.f605f
            int r1 = java.lang.Long.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }
}
