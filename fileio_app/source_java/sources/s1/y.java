package s1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class y extends s1.e implements java.util.RandomAccess {

    /* renamed from: d  reason: collision with root package name */
    public final java.lang.Object[] f7175d;

    /* renamed from: e  reason: collision with root package name */
    public final int f7176e;

    /* renamed from: f  reason: collision with root package name */
    public int f7177f;

    /* renamed from: g  reason: collision with root package name */
    public int f7178g;

    public y(int r3, java.lang.Object[] r4) {
            r2 = this;
            r2.<init>()
            r2.f7175d = r4
            if (r3 < 0) goto L2a
            int r0 = r4.length
            if (r3 > r0) goto L10
            int r4 = r4.length
            r2.f7176e = r4
            r2.f7178g = r3
            return
        L10:
            java.lang.String r0 = "ring buffer filled size: "
            java.lang.String r1 = " cannot be larger than the buffer size: "
            java.lang.StringBuilder r3 = A.AbstractC0016m.h(r0, r3, r1)
            int r4 = r4.length
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
        L2a:
            java.lang.String r4 = "ring buffer filled size should not be negative but it is "
            java.lang.String r3 = A.AbstractC0016m.d(r4, r3)
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
    }

    @Override // s1.a
    public final int a() {
            r1 = this;
            int r0 = r1.f7178g
            return r0
    }

    public final void b() {
            r5 = this;
            int r0 = r5.f7178g
            r1 = 5
            if (r1 > r0) goto L23
            int r0 = r5.f7177f
            int r2 = r0 + 5
            int r3 = r5.f7176e
            int r2 = r2 % r3
            java.lang.Object[] r4 = r5.f7175d
            if (r0 <= r2) goto L18
            s1.k.x0(r4, r0, r3)
            r0 = 0
            s1.k.x0(r4, r0, r2)
            goto L1b
        L18:
            s1.k.x0(r4, r0, r2)
        L1b:
            r5.f7177f = r2
            int r0 = r5.f7178g
            int r0 = r0 - r1
            r5.f7178g = r0
            return
        L23:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "n shouldn't be greater than the buffer size: n = 5, size = "
            r0.<init>(r1)
            int r1 = r5.f7178g
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
    }

    @Override // java.util.List
    public final java.lang.Object get(int r5) {
            r4 = this;
            int r0 = r4.a()
            if (r5 < 0) goto L13
            if (r5 >= r0) goto L13
            int r0 = r4.f7177f
            int r0 = r0 + r5
            int r5 = r4.f7176e
            int r0 = r0 % r5
            java.lang.Object[] r5 = r4.f7175d
            r5 = r5[r0]
            return r5
        L13:
            java.lang.IndexOutOfBoundsException r1 = new java.lang.IndexOutOfBoundsException
            java.lang.String r2 = "index: "
            java.lang.String r3 = ", size: "
            java.lang.String r5 = A.AbstractC0016m.e(r2, r5, r3, r0)
            r1.<init>(r5)
            throw r1
    }

    @Override // s1.e, java.util.Collection, java.lang.Iterable, java.util.List
    public final java.util.Iterator iterator() {
            r1 = this;
            s1.x r0 = new s1.x
            r0.<init>(r1)
            return r0
    }

    @Override // s1.a, java.util.Collection
    public final java.lang.Object[] toArray() {
            r1 = this;
            int r0 = r1.a()
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.Object[] r0 = r1.toArray(r0)
            return r0
    }

    @Override // s1.a, java.util.Collection
    public final java.lang.Object[] toArray(java.lang.Object[] r7) {
            r6 = this;
            java.lang.String r0 = "array"
            D1.i.e(r7, r0)
            int r0 = r7.length
            int r1 = r6.f7178g
            if (r0 >= r1) goto L13
            java.lang.Object[] r7 = java.util.Arrays.copyOf(r7, r1)
            java.lang.String r0 = "copyOf(...)"
            D1.i.d(r7, r0)
        L13:
            int r0 = r6.f7178g
            int r1 = r6.f7177f
            r2 = 0
            r3 = r2
        L19:
            java.lang.Object[] r4 = r6.f7175d
            if (r3 >= r0) goto L2a
            int r5 = r6.f7176e
            if (r1 >= r5) goto L2a
            r4 = r4[r1]
            r7[r3] = r4
            int r3 = r3 + 1
            int r1 = r1 + 1
            goto L19
        L2a:
            if (r3 >= r0) goto L35
            r1 = r4[r2]
            r7[r3] = r1
            int r3 = r3 + 1
            int r2 = r2 + 1
            goto L2a
        L35:
            Y.f.C(r0, r7)
            return r7
    }
}
