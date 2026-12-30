package j;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class x {

    /* renamed from: a  reason: collision with root package name */
    public java.lang.Object[] f4329a;

    /* renamed from: b  reason: collision with root package name */
    public int f4330b;

    public /* synthetic */ x() {
            r1 = this;
            r0 = 16
            r1.<init>(r0)
            return
    }

    public x(int r1) {
            r0 = this;
            r0.<init>()
            if (r1 != 0) goto L8
            java.lang.Object[] r1 = j.n.f4279b
            goto La
        L8:
            java.lang.Object[] r1 = new java.lang.Object[r1]
        La:
            r0.f4329a = r1
            return
    }

    public final void a(java.lang.Object r4) {
            r3 = this;
            int r0 = r3.f4330b
            int r0 = r0 + 1
            java.lang.Object[] r1 = r3.f4329a
            int r2 = r1.length
            if (r2 >= r0) goto L1d
            int r2 = r1.length
            int r2 = r2 * 3
            int r2 = r2 / 2
            int r0 = java.lang.Math.max(r0, r2)
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r1, r0)
            java.lang.String r1 = "copyOf(this, newSize)"
            D1.i.d(r0, r1)
            r3.f4329a = r0
        L1d:
            java.lang.Object[] r0 = r3.f4329a
            int r1 = r3.f4330b
            r0[r1] = r4
            int r1 = r1 + 1
            r3.f4330b = r1
            return
    }

    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            boolean r0 = r7 instanceof j.x
            r1 = 0
            if (r0 == 0) goto L2e
            j.x r7 = (j.x) r7
            int r0 = r7.f4330b
            int r2 = r6.f4330b
            if (r0 == r2) goto Le
            goto L2e
        Le:
            java.lang.Object[] r0 = r6.f4329a
            java.lang.Object[] r7 = r7.f4329a
            I1.d r2 = a.AbstractC0220a.O(r1, r2)
            int r3 = r2.f1770d
            int r2 = r2.f1771e
            if (r3 > r2) goto L2c
        L1c:
            r4 = r0[r3]
            r5 = r7[r3]
            boolean r4 = D1.i.a(r4, r5)
            if (r4 != 0) goto L27
            return r1
        L27:
            if (r3 == r2) goto L2c
            int r3 = r3 + 1
            goto L1c
        L2c:
            r7 = 1
            return r7
        L2e:
            return r1
    }

    public final int hashCode() {
            r6 = this;
            java.lang.Object[] r0 = r6.f4329a
            int r1 = r6.f4330b
            r2 = 0
            r3 = r2
            r4 = r3
        L7:
            if (r3 >= r1) goto L19
            r5 = r0[r3]
            if (r5 == 0) goto L12
            int r5 = r5.hashCode()
            goto L13
        L12:
            r5 = r2
        L13:
            int r5 = r5 * 31
            int r4 = r4 + r5
            int r3 = r3 + 1
            goto L7
        L19:
            return r4
    }

    public final java.lang.String toString() {
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "["
            r0.append(r1)
            java.lang.Object[] r1 = r6.f4329a
            int r2 = r6.f4330b
            r3 = 0
        Lf:
            if (r3 >= r2) goto L32
            r4 = r1[r3]
            r5 = -1
            if (r3 != r5) goto L1c
            java.lang.String r1 = "..."
            r0.append(r1)
            goto L37
        L1c:
            if (r3 == 0) goto L23
            java.lang.String r5 = ", "
            r0.append(r5)
        L23:
            if (r4 != r6) goto L28
            java.lang.String r4 = "(this)"
            goto L2c
        L28:
            java.lang.String r4 = java.lang.String.valueOf(r4)
        L2c:
            r0.append(r4)
            int r3 = r3 + 1
            goto Lf
        L32:
            java.lang.String r1 = "]"
            r0.append(r1)
        L37:
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "StringBuilder().apply(builderAction).toString()"
            D1.i.d(r0, r1)
            return r0
    }
}
