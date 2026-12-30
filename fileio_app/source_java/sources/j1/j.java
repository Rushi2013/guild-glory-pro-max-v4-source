package j1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class j {

    /* renamed from: a  reason: collision with root package name */
    public final int f4390a;

    /* renamed from: b  reason: collision with root package name */
    public final int f4391b;

    /* renamed from: c  reason: collision with root package name */
    public final long f4392c;

    /* renamed from: d  reason: collision with root package name */
    public final long f4393d;

    public j(int r1, int r2, long r3, long r5) {
            r0 = this;
            r0.<init>()
            r0.f4390a = r1
            r0.f4391b = r2
            r0.f4392c = r3
            r0.f4393d = r5
            return
    }

    public static j1.j a(java.io.File r9) {
            java.io.DataInputStream r0 = new java.io.DataInputStream
            java.io.FileInputStream r1 = new java.io.FileInputStream
            r1.<init>(r9)
            r0.<init>(r1)
            j1.j r9 = new j1.j     // Catch: java.lang.Throwable -> L24
            int r3 = r0.readInt()     // Catch: java.lang.Throwable -> L24
            int r4 = r0.readInt()     // Catch: java.lang.Throwable -> L24
            long r5 = r0.readLong()     // Catch: java.lang.Throwable -> L24
            long r7 = r0.readLong()     // Catch: java.lang.Throwable -> L24
            r2 = r9
            r2.<init>(r3, r4, r5, r7)     // Catch: java.lang.Throwable -> L24
            r0.close()
            return r9
        L24:
            r9 = move-exception
            r0.close()     // Catch: java.lang.Throwable -> L29
            goto L2d
        L29:
            r0 = move-exception
            r9.addSuppressed(r0)
        L2d:
            throw r9
    }

    public final void b(java.io.File r4) {
            r3 = this;
            r4.delete()
            java.io.DataOutputStream r0 = new java.io.DataOutputStream
            java.io.FileOutputStream r1 = new java.io.FileOutputStream
            r1.<init>(r4)
            r0.<init>(r1)
            int r4 = r3.f4390a     // Catch: java.lang.Throwable -> L25
            r0.writeInt(r4)     // Catch: java.lang.Throwable -> L25
            int r4 = r3.f4391b     // Catch: java.lang.Throwable -> L25
            r0.writeInt(r4)     // Catch: java.lang.Throwable -> L25
            long r1 = r3.f4392c     // Catch: java.lang.Throwable -> L25
            r0.writeLong(r1)     // Catch: java.lang.Throwable -> L25
            long r1 = r3.f4393d     // Catch: java.lang.Throwable -> L25
            r0.writeLong(r1)     // Catch: java.lang.Throwable -> L25
            r0.close()
            return
        L25:
            r4 = move-exception
            r0.close()     // Catch: java.lang.Throwable -> L2a
            goto L2e
        L2a:
            r0 = move-exception
            r4.addSuppressed(r0)
        L2e:
            throw r4
    }

    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            r1 = 0
            if (r7 == 0) goto L2d
            boolean r2 = r7 instanceof j1.j
            if (r2 != 0) goto Lc
            goto L2d
        Lc:
            j1.j r7 = (j1.j) r7
            int r2 = r6.f4391b
            int r3 = r7.f4391b
            if (r2 != r3) goto L2b
            long r2 = r6.f4392c
            long r4 = r7.f4392c
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L2b
            int r2 = r6.f4390a
            int r3 = r7.f4390a
            if (r2 != r3) goto L2b
            long r2 = r6.f4393d
            long r4 = r7.f4393d
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 != 0) goto L2b
            goto L2c
        L2b:
            r0 = r1
        L2c:
            return r0
        L2d:
            return r1
    }

    public final int hashCode() {
            r5 = this;
            int r0 = r5.f4391b
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            long r1 = r5.f4392c
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            int r2 = r5.f4390a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            long r3 = r5.f4393d
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r1, r2, r3}
            int r0 = java.util.Objects.hash(r0)
            return r0
    }
}
