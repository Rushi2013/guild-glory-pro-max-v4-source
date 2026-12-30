package L0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class n {

    /* renamed from: a  reason: collision with root package name */
    public final long f1924a;

    public /* synthetic */ n(long r1) {
            r0 = this;
            r0.<init>()
            r0.f1924a = r1
            return
    }

    public static final boolean a(long r0, long r2) {
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            boolean r0 = r7 instanceof L0.n
            r1 = 0
            if (r0 != 0) goto L6
            goto L12
        L6:
            L0.n r7 = (L0.n) r7
            long r2 = r7.f1924a
            long r4 = r6.f1924a
            int r7 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r7 == 0) goto L11
            goto L12
        L11:
            r1 = 1
        L12:
            return r1
    }

    public final int hashCode() {
            r2 = this;
            long r0 = r2.f1924a
            int r0 = java.lang.Long.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r4 = this;
            long r0 = r4.f1924a
            r2 = 0
            boolean r2 = a(r0, r2)
            if (r2 == 0) goto Ld
            java.lang.String r0 = "Unspecified"
            goto L2b
        Ld:
            r2 = 4294967296(0x100000000, double:2.121995791E-314)
            boolean r2 = a(r0, r2)
            if (r2 == 0) goto L1b
            java.lang.String r0 = "Sp"
            goto L2b
        L1b:
            r2 = 8589934592(0x200000000, double:4.243991582E-314)
            boolean r0 = a(r0, r2)
            if (r0 == 0) goto L29
            java.lang.String r0 = "Em"
            goto L2b
        L29:
            java.lang.String r0 = "Invalid"
        L2b:
            return r0
    }
}
