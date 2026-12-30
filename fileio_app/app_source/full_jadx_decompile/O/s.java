package O;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class s {

    /* renamed from: a  reason: collision with root package name */
    public final int f2270a;

    /* renamed from: b  reason: collision with root package name */
    public final long[] f2271b;

    /* renamed from: c  reason: collision with root package name */
    public final java.lang.Object[] f2272c;

    public s(int r1, long[] r2, java.lang.Object[] r3) {
            r0 = this;
            r0.<init>()
            r0.f2270a = r1
            r0.f2271b = r2
            r0.f2272c = r3
            return
    }

    public final int a(long r9) {
            r8 = this;
            int r0 = r8.f2270a
            int r0 = r0 + (-1)
            r1 = -1
            if (r0 == r1) goto L35
            long[] r2 = r8.f2271b
            r3 = 0
            if (r0 == 0) goto L28
        Lc:
            if (r3 > r0) goto L24
            int r1 = r3 + r0
            int r1 = r1 >>> 1
            r4 = r2[r1]
            long r4 = r4 - r9
            r6 = 0
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 >= 0) goto L1e
            int r3 = r1 + 1
            goto Lc
        L1e:
            if (r4 <= 0) goto L23
            int r0 = r1 + (-1)
            goto Lc
        L23:
            return r1
        L24:
            int r3 = r3 + 1
            int r9 = -r3
            return r9
        L28:
            r4 = r2[r3]
            int r0 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r0 != 0) goto L30
            r1 = r3
            goto L35
        L30:
            int r9 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r9 <= 0) goto L35
            r1 = -2
        L35:
            return r1
    }

    public final O.s b(long r15, java.lang.Object r17) {
            r14 = this;
            r0 = r14
            java.lang.Object[] r1 = r0.f2272c
            int r2 = r1.length
            r3 = 0
            r4 = r3
            r5 = r4
        L7:
            if (r4 >= r2) goto L12
            r6 = r1[r4]
            if (r6 == 0) goto Lf
            int r5 = r5 + 1
        Lf:
            int r4 = r4 + 1
            goto L7
        L12:
            int r2 = r5 + 1
            long[] r4 = new long[r2]
            java.lang.Object[] r6 = new java.lang.Object[r2]
            r7 = 1
            if (r2 <= r7) goto L56
            r7 = r3
        L1c:
            long[] r8 = r0.f2271b
            int r9 = r0.f2270a
            if (r3 >= r2) goto L3e
            if (r7 >= r9) goto L3e
            r10 = r8[r7]
            r12 = r1[r7]
            int r13 = (r10 > r15 ? 1 : (r10 == r15 ? 0 : -1))
            if (r13 <= 0) goto L33
            r4[r3] = r15
            r6[r3] = r17
            int r3 = r3 + 1
            goto L3e
        L33:
            if (r12 == 0) goto L3b
            r4[r3] = r10
            r6[r3] = r12
            int r3 = r3 + 1
        L3b:
            int r7 = r7 + 1
            goto L1c
        L3e:
            if (r7 != r9) goto L45
            r4[r5] = r15
            r6[r5] = r17
            goto L5a
        L45:
            if (r3 >= r2) goto L5a
            r9 = r8[r7]
            r5 = r1[r7]
            if (r5 == 0) goto L53
            r4[r3] = r9
            r6[r3] = r5
            int r3 = r3 + 1
        L53:
            int r7 = r7 + 1
            goto L45
        L56:
            r4[r3] = r15
            r6[r3] = r17
        L5a:
            O.s r1 = new O.s
            r1.<init>(r2, r4, r6)
            return r1
    }
}
