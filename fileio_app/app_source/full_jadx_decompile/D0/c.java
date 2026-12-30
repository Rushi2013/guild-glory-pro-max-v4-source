package D0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public int[] f916a;

    /* renamed from: b  reason: collision with root package name */
    public java.lang.Object[] f917b;

    /* renamed from: c  reason: collision with root package name */
    public int f918c;

    public final int a(int r6, java.lang.Object r7) {
            r5 = this;
            int r0 = r5.f918c
            if (r0 != 0) goto L6
            r6 = -1
            return r6
        L6:
            int[] r1 = r5.f916a
            int r1 = D0.a.a(r1, r0, r6)
            if (r1 >= 0) goto Lf
            return r1
        Lf:
            java.lang.Object[] r2 = r5.f917b
            int r3 = r1 << 1
            r2 = r2[r3]
            boolean r2 = D1.i.a(r7, r2)
            if (r2 == 0) goto L1c
            return r1
        L1c:
            int r2 = r1 + 1
        L1e:
            if (r2 >= r0) goto L36
            int[] r3 = r5.f916a
            r3 = r3[r2]
            if (r3 != r6) goto L36
            java.lang.Object[] r3 = r5.f917b
            int r4 = r2 << 1
            r3 = r3[r4]
            boolean r3 = D1.i.a(r7, r3)
            if (r3 == 0) goto L33
            return r2
        L33:
            int r2 = r2 + 1
            goto L1e
        L36:
            int r1 = r1 + (-1)
        L38:
            if (r1 < 0) goto L50
            int[] r0 = r5.f916a
            r0 = r0[r1]
            if (r0 != r6) goto L50
            java.lang.Object[] r0 = r5.f917b
            int r3 = r1 << 1
            r0 = r0[r3]
            boolean r0 = D1.i.a(r7, r0)
            if (r0 == 0) goto L4d
            return r1
        L4d:
            int r1 = r1 + (-1)
            goto L38
        L50:
            int r6 = ~r2
            return r6
    }

    public final int b() {
            r5 = this;
            int r0 = r5.f918c
            if (r0 != 0) goto L6
            r0 = -1
            return r0
        L6:
            int[] r1 = r5.f916a
            r2 = 0
            int r1 = D0.a.a(r1, r0, r2)
            if (r1 >= 0) goto L10
            return r1
        L10:
            java.lang.Object[] r2 = r5.f917b
            int r3 = r1 << 1
            r2 = r2[r3]
            if (r2 != 0) goto L19
            return r1
        L19:
            int r2 = r1 + 1
        L1b:
            if (r2 >= r0) goto L2f
            int[] r3 = r5.f916a
            r3 = r3[r2]
            if (r3 != 0) goto L2f
            java.lang.Object[] r3 = r5.f917b
            int r4 = r2 << 1
            r3 = r3[r4]
            if (r3 != 0) goto L2c
            return r2
        L2c:
            int r2 = r2 + 1
            goto L1b
        L2f:
            int r1 = r1 + (-1)
        L31:
            if (r1 < 0) goto L45
            int[] r0 = r5.f916a
            r0 = r0[r1]
            if (r0 != 0) goto L45
            java.lang.Object[] r0 = r5.f917b
            int r3 = r1 << 1
            r0 = r0[r3]
            if (r0 != 0) goto L42
            return r1
        L42:
            int r1 = r1 + (-1)
            goto L31
        L45:
            int r0 = ~r2
            return r0
    }

    public final boolean equals(java.lang.Object r9) {
            r8 = this;
            r0 = 1
            if (r8 != r9) goto L4
            return r0
        L4:
            r1 = 0
            boolean r2 = r9 instanceof D0.c     // Catch: java.lang.Throwable -> L9a
            if (r2 == 0) goto L5b
            D0.c r9 = (D0.c) r9     // Catch: java.lang.Throwable -> L9a
            int r2 = r8.f918c     // Catch: java.lang.Throwable -> L9a
            int r3 = r9.f918c     // Catch: java.lang.Throwable -> L9a
            if (r2 == r3) goto L12
            return r1
        L12:
            r3 = r1
        L13:
            if (r3 >= r2) goto L5a
            java.lang.Object[] r4 = r8.f917b     // Catch: java.lang.Throwable -> L9a
            int r5 = r3 << 1
            r6 = r4[r5]     // Catch: java.lang.Throwable -> L9a
            int r5 = r5 + 1
            r4 = r4[r5]     // Catch: java.lang.Throwable -> L9a
            if (r6 != 0) goto L26
            int r5 = r9.b()     // Catch: java.lang.Throwable -> L9a
            goto L2e
        L26:
            int r5 = r6.hashCode()     // Catch: java.lang.Throwable -> L9a
            int r5 = r9.a(r5, r6)     // Catch: java.lang.Throwable -> L9a
        L2e:
            if (r5 < 0) goto L38
            java.lang.Object[] r7 = r9.f917b     // Catch: java.lang.Throwable -> L9a
            int r5 = r5 << 1
            int r5 = r5 + r0
            r5 = r7[r5]     // Catch: java.lang.Throwable -> L9a
            goto L39
        L38:
            r5 = 0
        L39:
            if (r4 != 0) goto L50
            if (r5 != 0) goto L4f
            if (r6 != 0) goto L44
            int r4 = r9.b()     // Catch: java.lang.Throwable -> L9a
            goto L4c
        L44:
            int r4 = r6.hashCode()     // Catch: java.lang.Throwable -> L9a
            int r4 = r9.a(r4, r6)     // Catch: java.lang.Throwable -> L9a
        L4c:
            if (r4 < 0) goto L4f
            goto L57
        L4f:
            return r1
        L50:
            boolean r4 = r4.equals(r5)     // Catch: java.lang.Throwable -> L9a
            if (r4 != 0) goto L57
            return r1
        L57:
            int r3 = r3 + 1
            goto L13
        L5a:
            return r0
        L5b:
            boolean r2 = r9 instanceof java.util.Map     // Catch: java.lang.Throwable -> L9a
            if (r2 == 0) goto L9a
            int r2 = r8.f918c     // Catch: java.lang.Throwable -> L9a
            r3 = r9
            java.util.Map r3 = (java.util.Map) r3     // Catch: java.lang.Throwable -> L9a
            int r3 = r3.size()     // Catch: java.lang.Throwable -> L9a
            if (r2 == r3) goto L6b
            return r1
        L6b:
            int r2 = r8.f918c     // Catch: java.lang.Throwable -> L9a
            r3 = r1
        L6e:
            if (r3 >= r2) goto L99
            java.lang.Object[] r4 = r8.f917b     // Catch: java.lang.Throwable -> L9a
            int r5 = r3 << 1
            r6 = r4[r5]     // Catch: java.lang.Throwable -> L9a
            int r5 = r5 + 1
            r4 = r4[r5]     // Catch: java.lang.Throwable -> L9a
            r5 = r9
            java.util.Map r5 = (java.util.Map) r5     // Catch: java.lang.Throwable -> L9a
            java.lang.Object r5 = r5.get(r6)     // Catch: java.lang.Throwable -> L9a
            if (r4 != 0) goto L8f
            if (r5 != 0) goto L8e
            r4 = r9
            java.util.Map r4 = (java.util.Map) r4     // Catch: java.lang.Throwable -> L9a
            boolean r4 = r4.containsKey(r6)     // Catch: java.lang.Throwable -> L9a
            if (r4 != 0) goto L96
        L8e:
            return r1
        L8f:
            boolean r4 = r4.equals(r5)     // Catch: java.lang.Throwable -> L9a
            if (r4 != 0) goto L96
            return r1
        L96:
            int r3 = r3 + 1
            goto L6e
        L99:
            return r0
        L9a:
            return r1
    }

    public final int hashCode() {
            r9 = this;
            int[] r0 = r9.f916a
            java.lang.Object[] r1 = r9.f917b
            int r2 = r9.f918c
            r3 = 0
            r4 = 1
            r5 = r3
            r6 = r5
        La:
            if (r5 >= r2) goto L1f
            r7 = r1[r4]
            r8 = r0[r5]
            if (r7 == 0) goto L17
            int r7 = r7.hashCode()
            goto L18
        L17:
            r7 = r3
        L18:
            r7 = r7 ^ r8
            int r6 = r6 + r7
            int r5 = r5 + 1
            int r4 = r4 + 2
            goto La
        L1f:
            return r6
    }

    public final java.lang.String toString() {
            r6 = this;
            int r0 = r6.f918c
            if (r0 > 0) goto L7
            java.lang.String r0 = "{}"
            return r0
        L7:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r0 = r0 * 28
            r1.<init>(r0)
            r0 = 123(0x7b, float:1.72E-43)
            r1.append(r0)
            int r0 = r6.f918c
            r2 = 0
        L16:
            if (r2 >= r0) goto L47
            if (r2 <= 0) goto L1f
            java.lang.String r3 = ", "
            r1.append(r3)
        L1f:
            java.lang.Object[] r3 = r6.f917b
            int r4 = r2 << 1
            r3 = r3[r4]
            java.lang.String r5 = "(this Map)"
            if (r3 == r6) goto L2d
            r1.append(r3)
            goto L30
        L2d:
            r1.append(r5)
        L30:
            r3 = 61
            r1.append(r3)
            java.lang.Object[] r3 = r6.f917b
            int r4 = r4 + 1
            r3 = r3[r4]
            if (r3 == r6) goto L41
            r1.append(r3)
            goto L44
        L41:
            r1.append(r5)
        L44:
            int r2 = r2 + 1
            goto L16
        L47:
            r0 = 125(0x7d, float:1.75E-43)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            return r0
    }
}
