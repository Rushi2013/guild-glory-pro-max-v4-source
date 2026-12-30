package D;
/* renamed from: D.t  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0069t {

    /* renamed from: a  reason: collision with root package name */
    public final long f857a;

    /* renamed from: b  reason: collision with root package name */
    public final long f858b;

    /* renamed from: c  reason: collision with root package name */
    public final long f859c;

    /* renamed from: d  reason: collision with root package name */
    public final long f860d;

    public C0069t(long r1, long r3, long r5, long r7) {
            r0 = this;
            r0.<init>()
            r0.f857a = r1
            r0.f858b = r3
            r0.f859c = r5
            r0.f860d = r7
            return
    }

    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            r1 = 0
            if (r7 == 0) goto L3b
            boolean r2 = r7 instanceof D.C0069t
            if (r2 != 0) goto Lc
            goto L3b
        Lc:
            D.t r7 = (D.C0069t) r7
            long r2 = r7.f857a
            long r4 = r6.f857a
            boolean r2 = Z.C0218t.c(r4, r2)
            if (r2 != 0) goto L19
            return r1
        L19:
            long r2 = r6.f858b
            long r4 = r7.f858b
            boolean r2 = Z.C0218t.c(r2, r4)
            if (r2 != 0) goto L24
            return r1
        L24:
            long r2 = r6.f859c
            long r4 = r7.f859c
            boolean r2 = Z.C0218t.c(r2, r4)
            if (r2 != 0) goto L2f
            return r1
        L2f:
            long r2 = r6.f860d
            long r4 = r7.f860d
            boolean r7 = Z.C0218t.c(r2, r4)
            if (r7 != 0) goto L3a
            return r1
        L3a:
            return r0
        L3b:
            return r1
    }

    public final int hashCode() {
            r4 = this;
            int r0 = Z.C0218t.f3289h
            long r0 = r4.f857a
            int r0 = java.lang.Long.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            long r2 = r4.f858b
            int r0 = A.AbstractC0016m.b(r0, r1, r2)
            long r2 = r4.f859c
            int r0 = A.AbstractC0016m.b(r0, r1, r2)
            long r1 = r4.f860d
            int r1 = java.lang.Long.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }
}
