package j;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class q {

    /* renamed from: a  reason: collision with root package name */
    public int[] f4293a;

    /* renamed from: b  reason: collision with root package name */
    public int f4294b;

    public /* synthetic */ q() {
            r1 = this;
            r0 = 16
            r1.<init>(r0)
            return
    }

    public q(int r1) {
            r0 = this;
            r0.<init>()
            if (r1 != 0) goto L8
            int[] r1 = j.k.f4272a
            goto La
        L8:
            int[] r1 = new int[r1]
        La:
            r0.f4293a = r1
            return
    }

    public final void a(int r3) {
            r2 = this;
            int r0 = r2.f4294b
            int r0 = r0 + 1
            r2.b(r0)
            int[] r0 = r2.f4293a
            int r1 = r2.f4294b
            r0[r1] = r3
            int r1 = r1 + 1
            r2.f4294b = r1
            return
    }

    public final void b(int r3) {
            r2 = this;
            int[] r0 = r2.f4293a
            int r1 = r0.length
            if (r1 >= r3) goto L19
            int r1 = r0.length
            int r1 = r1 * 3
            int r1 = r1 / 2
            int r3 = java.lang.Math.max(r3, r1)
            int[] r3 = java.util.Arrays.copyOf(r0, r3)
            java.lang.String r0 = "copyOf(this, newSize)"
            D1.i.d(r3, r0)
            r2.f4293a = r3
        L19:
            return
    }

    public final int c(int r4) {
            r3 = this;
            if (r4 < 0) goto Lb
            int r0 = r3.f4294b
            if (r4 >= r0) goto Lb
            int[] r0 = r3.f4293a
            r4 = r0[r4]
            return r4
        Lb:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.String r1 = "Index "
            java.lang.String r2 = " must be in 0.."
            java.lang.StringBuilder r4 = A.AbstractC0016m.h(r1, r4, r2)
            int r1 = r3.f4294b
            int r1 = r1 + (-1)
            r4.append(r1)
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
    }

    public final int d(int r5) {
            r4 = this;
            if (r5 < 0) goto L1a
            int r0 = r4.f4294b
            if (r5 >= r0) goto L1a
            int[] r1 = r4.f4293a
            r2 = r1[r5]
            int r3 = r0 + (-1)
            if (r5 == r3) goto L13
            int r3 = r5 + 1
            s1.k.s0(r1, r1, r5, r3, r0)
        L13:
            int r5 = r4.f4294b
            int r5 = r5 + (-1)
            r4.f4294b = r5
            return r2
        L1a:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.String r1 = "Index "
            java.lang.String r2 = " must be in 0.."
            java.lang.StringBuilder r5 = A.AbstractC0016m.h(r1, r5, r2)
            int r1 = r4.f4294b
            int r1 = r1 + (-1)
            r5.append(r1)
            java.lang.String r5 = r5.toString()
            r0.<init>(r5)
            throw r0
    }

    public final void e(int r3, int r4) {
            r2 = this;
            if (r3 < 0) goto Ld
            int r0 = r2.f4294b
            if (r3 >= r0) goto Ld
            int[] r0 = r2.f4293a
            r1 = r0[r3]
            r0[r3] = r4
            return
        Ld:
            java.lang.IndexOutOfBoundsException r4 = new java.lang.IndexOutOfBoundsException
            java.lang.String r0 = "set index "
            java.lang.String r1 = " must be between 0 .. "
            java.lang.StringBuilder r3 = A.AbstractC0016m.h(r0, r3, r1)
            int r0 = r2.f4294b
            int r0 = r0 + (-1)
            r3.append(r0)
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
    }

    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            boolean r0 = r7 instanceof j.q
            r1 = 0
            if (r0 == 0) goto L2a
            j.q r7 = (j.q) r7
            int r0 = r7.f4294b
            int r2 = r6.f4294b
            if (r0 == r2) goto Le
            goto L2a
        Le:
            int[] r0 = r6.f4293a
            int[] r7 = r7.f4293a
            I1.d r2 = a.AbstractC0220a.O(r1, r2)
            int r3 = r2.f1770d
            int r2 = r2.f1771e
            if (r3 > r2) goto L28
        L1c:
            r4 = r0[r3]
            r5 = r7[r3]
            if (r4 == r5) goto L23
            return r1
        L23:
            if (r3 == r2) goto L28
            int r3 = r3 + 1
            goto L1c
        L28:
            r7 = 1
            return r7
        L2a:
            return r1
    }

    public final int hashCode() {
            r5 = this;
            int[] r0 = r5.f4293a
            int r1 = r5.f4294b
            r2 = 0
            r3 = r2
        L6:
            if (r2 >= r1) goto L14
            r4 = r0[r2]
            int r4 = java.lang.Integer.hashCode(r4)
            int r4 = r4 * 31
            int r3 = r3 + r4
            int r2 = r2 + 1
            goto L6
        L14:
            return r3
    }

    public final java.lang.String toString() {
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "["
            r0.append(r1)
            int[] r1 = r6.f4293a
            int r2 = r6.f4294b
            r3 = 0
        Lf:
            if (r3 >= r2) goto L29
            r4 = r1[r3]
            r5 = -1
            if (r3 != r5) goto L1c
            java.lang.String r1 = "..."
            r0.append(r1)
            goto L2e
        L1c:
            if (r3 == 0) goto L23
            java.lang.String r5 = ", "
            r0.append(r5)
        L23:
            r0.append(r4)
            int r3 = r3 + 1
            goto Lf
        L29:
            java.lang.String r1 = "]"
            r0.append(r1)
        L2e:
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "StringBuilder().apply(builderAction).toString()"
            D1.i.d(r0, r1)
            return r0
    }
}
