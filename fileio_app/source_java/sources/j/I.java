package j;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class I implements java.lang.Cloneable {

    /* renamed from: d  reason: collision with root package name */
    public /* synthetic */ int[] f4248d;

    /* renamed from: e  reason: collision with root package name */
    public /* synthetic */ java.lang.Object[] f4249e;

    /* renamed from: f  reason: collision with root package name */
    public /* synthetic */ int f4250f;

    public I() {
            r4 = this;
            r4.<init>()
            r0 = 4
            r1 = r0
        L5:
            r2 = 32
            r3 = 40
            if (r1 >= r2) goto L16
            r2 = 1
            int r2 = r2 << r1
            int r2 = r2 + (-12)
            if (r3 > r2) goto L13
            r3 = r2
            goto L16
        L13:
            int r1 = r1 + 1
            goto L5
        L16:
            int r3 = r3 / r0
            int[] r0 = new int[r3]
            r4.f4248d = r0
            java.lang.Object[] r0 = new java.lang.Object[r3]
            r4.f4249e = r0
            return
    }

    public final j.I a() {
            r2 = this;
            java.lang.Object r0 = super.clone()
            java.lang.String r1 = "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>"
            D1.i.c(r0, r1)
            j.I r0 = (j.I) r0
            int[] r1 = r2.f4248d
            java.lang.Object r1 = r1.clone()
            int[] r1 = (int[]) r1
            r0.f4248d = r1
            java.lang.Object[] r1 = r2.f4249e
            java.lang.Object r1 = r1.clone()
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            r0.f4249e = r1
            return r0
    }

    public final java.lang.Object b(int r3) {
            r2 = this;
            int[] r0 = r2.f4248d
            int r1 = r2.f4250f
            int r3 = k.AbstractC0389a.a(r0, r1, r3)
            if (r3 < 0) goto L12
            java.lang.Object[] r0 = r2.f4249e
            r3 = r0[r3]
            java.lang.Object r0 = j.n.f4280c
            if (r3 != r0) goto L13
        L12:
            r3 = 0
        L13:
            return r3
    }

    public final void c(int r7, java.lang.Object r8) {
            r6 = this;
            int[] r0 = r6.f4248d
            int r1 = r6.f4250f
            int r0 = k.AbstractC0389a.a(r0, r1, r7)
            if (r0 < 0) goto Lf
            java.lang.Object[] r7 = r6.f4249e
            r7[r0] = r8
            goto L76
        Lf:
            int r0 = ~r0
            int r1 = r6.f4250f
            if (r0 >= r1) goto L23
            java.lang.Object[] r2 = r6.f4249e
            r3 = r2[r0]
            java.lang.Object r4 = j.n.f4280c
            if (r3 != r4) goto L23
            int[] r1 = r6.f4248d
            r1[r0] = r7
            r2[r0] = r8
            goto L76
        L23:
            int[] r2 = r6.f4248d
            int r2 = r2.length
            r3 = 1
            if (r1 < r2) goto L55
            int r1 = r1 + r3
            r2 = 4
            int r1 = r1 * r2
            r4 = r2
        L2d:
            r5 = 32
            if (r4 >= r5) goto L3c
            int r5 = r3 << r4
            int r5 = r5 + (-12)
            if (r1 > r5) goto L39
            r1 = r5
            goto L3c
        L39:
            int r4 = r4 + 1
            goto L2d
        L3c:
            int r1 = r1 / r2
            int[] r2 = r6.f4248d
            int[] r2 = java.util.Arrays.copyOf(r2, r1)
            java.lang.String r4 = "copyOf(this, newSize)"
            D1.i.d(r2, r4)
            r6.f4248d = r2
            java.lang.Object[] r2 = r6.f4249e
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r2, r1)
            D1.i.d(r1, r4)
            r6.f4249e = r1
        L55:
            int r1 = r6.f4250f
            int r2 = r1 - r0
            if (r2 == 0) goto L69
            int[] r2 = r6.f4248d
            int r4 = r0 + 1
            s1.k.s0(r2, r2, r4, r0, r1)
            java.lang.Object[] r1 = r6.f4249e
            int r2 = r6.f4250f
            s1.k.t0(r1, r1, r4, r0, r2)
        L69:
            int[] r1 = r6.f4248d
            r1[r0] = r7
            java.lang.Object[] r7 = r6.f4249e
            r7[r0] = r8
            int r7 = r6.f4250f
            int r7 = r7 + r3
            r6.f4250f = r7
        L76:
            return
    }

    public final /* bridge */ /* synthetic */ java.lang.Object clone() {
            r1 = this;
            j.I r0 = r1.a()
            return r0
    }

    public final java.lang.String toString() {
            r4 = this;
            int r0 = r4.f4250f
            if (r0 > 0) goto L7
            java.lang.String r0 = "{}"
            goto L4b
        L7:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r0 = r0 * 28
            r1.<init>(r0)
            r0 = 123(0x7b, float:1.72E-43)
            r1.append(r0)
            int r0 = r4.f4250f
            r2 = 0
        L16:
            if (r2 >= r0) goto L3d
            if (r2 <= 0) goto L1f
            java.lang.String r3 = ", "
            r1.append(r3)
        L1f:
            int[] r3 = r4.f4248d
            r3 = r3[r2]
            r1.append(r3)
            r3 = 61
            r1.append(r3)
            java.lang.Object[] r3 = r4.f4249e
            r3 = r3[r2]
            if (r3 == r4) goto L35
            r1.append(r3)
            goto L3a
        L35:
            java.lang.String r3 = "(this Map)"
            r1.append(r3)
        L3a:
            int r2 = r2 + 1
            goto L16
        L3d:
            r0 = 125(0x7d, float:1.75E-43)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.String r1 = "buffer.toString()"
            D1.i.d(r0, r1)
        L4b:
            return r0
    }
}
