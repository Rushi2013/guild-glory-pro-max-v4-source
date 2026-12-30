package j;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class m implements java.lang.Cloneable {

    /* renamed from: d  reason: collision with root package name */
    public /* synthetic */ boolean f4274d;

    /* renamed from: e  reason: collision with root package name */
    public /* synthetic */ long[] f4275e;

    /* renamed from: f  reason: collision with root package name */
    public /* synthetic */ java.lang.Object[] f4276f;

    /* renamed from: g  reason: collision with root package name */
    public /* synthetic */ int f4277g;

    public m(int r3) {
            r2 = this;
            r2.<init>()
            if (r3 != 0) goto Le
            long[] r3 = k.AbstractC0389a.f4401b
            r2.f4275e = r3
            java.lang.Object[] r3 = k.AbstractC0389a.f4402c
            r2.f4276f = r3
            goto L2a
        Le:
            int r3 = r3 * 8
            r0 = 4
        L11:
            r1 = 32
            if (r0 >= r1) goto L20
            r1 = 1
            int r1 = r1 << r0
            int r1 = r1 + (-12)
            if (r3 > r1) goto L1d
            r3 = r1
            goto L20
        L1d:
            int r0 = r0 + 1
            goto L11
        L20:
            int r3 = r3 / 8
            long[] r0 = new long[r3]
            r2.f4275e = r0
            java.lang.Object[] r3 = new java.lang.Object[r3]
            r2.f4276f = r3
        L2a:
            return
    }

    public final long a(int r11) {
            r10 = this;
            r0 = 0
            if (r11 < 0) goto L9
            int r1 = r10.f4277g
            if (r11 >= r1) goto L9
            r1 = 1
            goto La
        L9:
            r1 = r0
        La:
            r2 = 0
            if (r1 == 0) goto L39
            boolean r1 = r10.f4274d
            if (r1 == 0) goto L34
            int r1 = r10.f4277g
            long[] r3 = r10.f4275e
            java.lang.Object[] r4 = r10.f4276f
            r5 = r0
            r6 = r5
        L19:
            if (r5 >= r1) goto L30
            r7 = r4[r5]
            java.lang.Object r8 = j.n.f4278a
            if (r7 == r8) goto L2d
            if (r5 == r6) goto L2b
            r8 = r3[r5]
            r3[r6] = r8
            r4[r6] = r7
            r4[r5] = r2
        L2b:
            int r6 = r6 + 1
        L2d:
            int r5 = r5 + 1
            goto L19
        L30:
            r10.f4274d = r0
            r10.f4277g = r6
        L34:
            long[] r0 = r10.f4275e
            r1 = r0[r11]
            return r1
        L39:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Expected index to be within 0..size()-1, but was "
            r0.<init>(r1)
            r0.append(r11)
            java.lang.String r11 = r0.toString()
            k.AbstractC0389a.c(r11)
            throw r2
    }

    public final void b(long r11, java.lang.Object r13) {
            r10 = this;
            long[] r0 = r10.f4275e
            int r1 = r10.f4277g
            int r0 = k.AbstractC0389a.b(r0, r1, r11)
            if (r0 < 0) goto L10
            java.lang.Object[] r11 = r10.f4276f
            r11[r0] = r13
            goto Lae
        L10:
            int r0 = ~r0
            int r1 = r10.f4277g
            java.lang.Object r2 = j.n.f4278a
            if (r0 >= r1) goto L25
            java.lang.Object[] r3 = r10.f4276f
            r4 = r3[r0]
            if (r4 != r2) goto L25
            long[] r1 = r10.f4275e
            r1[r0] = r11
            r3[r0] = r13
            goto Lae
        L25:
            boolean r3 = r10.f4274d
            if (r3 == 0) goto L54
            long[] r3 = r10.f4275e
            int r4 = r3.length
            if (r1 < r4) goto L54
            java.lang.Object[] r0 = r10.f4276f
            r4 = 0
            r5 = r4
            r6 = r5
        L33:
            if (r5 >= r1) goto L49
            r7 = r0[r5]
            if (r7 == r2) goto L46
            if (r5 == r6) goto L44
            r8 = r3[r5]
            r3[r6] = r8
            r0[r6] = r7
            r7 = 0
            r0[r5] = r7
        L44:
            int r6 = r6 + 1
        L46:
            int r5 = r5 + 1
            goto L33
        L49:
            r10.f4274d = r4
            r10.f4277g = r6
            long[] r0 = r10.f4275e
            int r0 = k.AbstractC0389a.b(r0, r6, r11)
            int r0 = ~r0
        L54:
            int r1 = r10.f4277g
            long[] r2 = r10.f4275e
            int r2 = r2.length
            r3 = 1
            if (r1 < r2) goto L89
            int r1 = r1 + r3
            int r1 = r1 * 8
            r2 = 4
        L60:
            r4 = 32
            if (r2 >= r4) goto L6f
            int r4 = r3 << r2
            int r4 = r4 + (-12)
            if (r1 > r4) goto L6c
            r1 = r4
            goto L6f
        L6c:
            int r2 = r2 + 1
            goto L60
        L6f:
            int r1 = r1 / 8
            long[] r2 = r10.f4275e
            long[] r2 = java.util.Arrays.copyOf(r2, r1)
            java.lang.String r4 = "copyOf(this, newSize)"
            D1.i.d(r2, r4)
            r10.f4275e = r2
            java.lang.Object[] r2 = r10.f4276f
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r2, r1)
            D1.i.d(r1, r4)
            r10.f4276f = r1
        L89:
            int r1 = r10.f4277g
            int r1 = r1 - r0
            if (r1 == 0) goto La1
            long[] r2 = r10.f4275e
            int r4 = r0 + 1
            java.lang.String r5 = "<this>"
            D1.i.e(r2, r5)
            java.lang.System.arraycopy(r2, r0, r2, r4, r1)
            java.lang.Object[] r1 = r10.f4276f
            int r2 = r10.f4277g
            s1.k.t0(r1, r1, r4, r0, r2)
        La1:
            long[] r1 = r10.f4275e
            r1[r0] = r11
            java.lang.Object[] r11 = r10.f4276f
            r11[r0] = r13
            int r11 = r10.f4277g
            int r11 = r11 + r3
            r10.f4277g = r11
        Lae:
            return
    }

    public final int c() {
            r9 = this;
            boolean r0 = r9.f4274d
            if (r0 == 0) goto L29
            int r0 = r9.f4277g
            long[] r1 = r9.f4275e
            java.lang.Object[] r2 = r9.f4276f
            r3 = 0
            r4 = r3
            r5 = r4
        Ld:
            if (r4 >= r0) goto L25
            r6 = r2[r4]
            java.lang.Object r7 = j.n.f4278a
            if (r6 == r7) goto L22
            if (r4 == r5) goto L20
            r7 = r1[r4]
            r1[r5] = r7
            r2[r5] = r6
            r6 = 0
            r2[r4] = r6
        L20:
            int r5 = r5 + 1
        L22:
            int r4 = r4 + 1
            goto Ld
        L25:
            r9.f4274d = r3
            r9.f4277g = r5
        L29:
            int r0 = r9.f4277g
            return r0
    }

    public final java.lang.Object clone() {
            r2 = this;
            java.lang.Object r0 = super.clone()
            java.lang.String r1 = "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>"
            D1.i.c(r0, r1)
            j.m r0 = (j.m) r0
            long[] r1 = r2.f4275e
            java.lang.Object r1 = r1.clone()
            long[] r1 = (long[]) r1
            r0.f4275e = r1
            java.lang.Object[] r1 = r2.f4276f
            java.lang.Object r1 = r1.clone()
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            r0.f4276f = r1
            return r0
    }

    public final java.lang.Object d(int r11) {
            r10 = this;
            r0 = 0
            if (r11 < 0) goto L9
            int r1 = r10.f4277g
            if (r11 >= r1) goto L9
            r1 = 1
            goto La
        L9:
            r1 = r0
        La:
            r2 = 0
            if (r1 == 0) goto L39
            boolean r1 = r10.f4274d
            if (r1 == 0) goto L34
            int r1 = r10.f4277g
            long[] r3 = r10.f4275e
            java.lang.Object[] r4 = r10.f4276f
            r5 = r0
            r6 = r5
        L19:
            if (r5 >= r1) goto L30
            r7 = r4[r5]
            java.lang.Object r8 = j.n.f4278a
            if (r7 == r8) goto L2d
            if (r5 == r6) goto L2b
            r8 = r3[r5]
            r3[r6] = r8
            r4[r6] = r7
            r4[r5] = r2
        L2b:
            int r6 = r6 + 1
        L2d:
            int r5 = r5 + 1
            goto L19
        L30:
            r10.f4274d = r0
            r10.f4277g = r6
        L34:
            java.lang.Object[] r0 = r10.f4276f
            r11 = r0[r11]
            return r11
        L39:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Expected index to be within 0..size()-1, but was "
            r0.<init>(r1)
            r0.append(r11)
            java.lang.String r11 = r0.toString()
            k.AbstractC0389a.c(r11)
            throw r2
    }

    public final java.lang.String toString() {
            r5 = this;
            int r0 = r5.c()
            if (r0 > 0) goto L9
            java.lang.String r0 = "{}"
            goto L4f
        L9:
            int r0 = r5.f4277g
            int r0 = r0 * 28
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r0)
            r0 = 123(0x7b, float:1.72E-43)
            r1.append(r0)
            int r0 = r5.f4277g
            r2 = 0
        L1a:
            if (r2 >= r0) goto L41
            if (r2 <= 0) goto L23
            java.lang.String r3 = ", "
            r1.append(r3)
        L23:
            long r3 = r5.a(r2)
            r1.append(r3)
            r3 = 61
            r1.append(r3)
            java.lang.Object r3 = r5.d(r2)
            if (r3 == r1) goto L39
            r1.append(r3)
            goto L3e
        L39:
            java.lang.String r3 = "(this Map)"
            r1.append(r3)
        L3e:
            int r2 = r2 + 1
            goto L1a
        L41:
            r0 = 125(0x7d, float:1.75E-43)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.String r1 = "StringBuilder(capacity).…builderAction).toString()"
            D1.i.d(r0, r1)
        L4f:
            return r0
    }
}
