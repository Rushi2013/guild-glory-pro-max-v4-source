package P1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class D {

    /* renamed from: a  reason: collision with root package name */
    public final long f2492a;

    /* renamed from: b  reason: collision with root package name */
    public final long f2493b;

    public D(long r5, long r7) {
            r4 = this;
            r4.<init>()
            r4.f2492a = r5
            r4.f2493b = r7
            r0 = 0
            int r2 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            java.lang.String r3 = " ms) cannot be negative"
            if (r2 < 0) goto L2f
            int r5 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r5 < 0) goto L14
            return
        L14:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "replayExpiration("
            r5.<init>(r6)
            r5.append(r7)
            r5.append(r3)
            java.lang.String r5 = r5.toString()
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r5 = r5.toString()
            r6.<init>(r5)
            throw r6
        L2f:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "stopTimeout("
            r7.<init>(r8)
            r7.append(r5)
            r7.append(r3)
            java.lang.String r5 = r7.toString()
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r5 = r5.toString()
            r6.<init>(r5)
            throw r6
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            boolean r0 = r5 instanceof P1.D
            if (r0 == 0) goto L18
            P1.D r5 = (P1.D) r5
            long r0 = r5.f2492a
            long r2 = r4.f2492a
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 != 0) goto L18
            long r0 = r4.f2493b
            long r2 = r5.f2493b
            int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r5 != 0) goto L18
            r5 = 1
            goto L19
        L18:
            r5 = 0
        L19:
            return r5
    }

    public final int hashCode() {
            r3 = this;
            long r0 = r3.f2492a
            int r0 = java.lang.Long.hashCode(r0)
            int r0 = r0 * 31
            long r1 = r3.f2493b
            int r1 = java.lang.Long.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r7 = this;
            t1.b r0 = new t1.b
            r1 = 2
            r0.<init>(r1)
            long r1 = r7.f2492a
            r3 = 0
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            java.lang.String r4 = "ms"
            if (r3 <= 0) goto L24
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r5 = "stopTimeout="
            r3.<init>(r5)
            r3.append(r1)
            r3.append(r4)
            java.lang.String r1 = r3.toString()
            r0.add(r1)
        L24:
            long r1 = r7.f2493b
            r5 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r3 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r3 >= 0) goto L43
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r5 = "replayExpiration="
            r3.<init>(r5)
            r3.append(r1)
            r3.append(r4)
            java.lang.String r1 = r3.toString()
            r0.add(r1)
        L43:
            r0.f()
            r1 = 1
            r0.f7305f = r1
            int r1 = r0.f7304e
            if (r1 <= 0) goto L4f
        L4d:
            r1 = r0
            goto L52
        L4f:
            t1.b r0 = t1.C0916b.f7302g
            goto L4d
        L52:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "SharingStarted.WhileSubscribed("
            r0.<init>(r2)
            r4 = 0
            r5 = 0
            r2 = 0
            r3 = 0
            r6 = 63
            java.lang.String r1 = s1.l.U(r1, r2, r3, r4, r5, r6)
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
