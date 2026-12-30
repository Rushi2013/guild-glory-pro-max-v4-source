package j;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public class H {

    /* renamed from: d  reason: collision with root package name */
    public int[] f4245d;

    /* renamed from: e  reason: collision with root package name */
    public java.lang.Object[] f4246e;

    /* renamed from: f  reason: collision with root package name */
    public int f4247f;

    public H(int r1) {
            r0 = this;
            r0.<init>()
            int[] r1 = k.AbstractC0389a.f4400a
            r0.f4245d = r1
            java.lang.Object[] r1 = k.AbstractC0389a.f4402c
            r0.f4246e = r1
            return
    }

    public final int a(java.lang.Object r6) {
            r5 = this;
            int r0 = r5.f4247f
            int r0 = r0 * 2
            java.lang.Object[] r1 = r5.f4246e
            r2 = 1
            if (r6 != 0) goto L15
            r6 = r2
        La:
            if (r6 >= r0) goto L26
            r3 = r1[r6]
            if (r3 != 0) goto L12
            int r6 = r6 >> r2
            return r6
        L12:
            int r6 = r6 + 2
            goto La
        L15:
            r3 = r2
        L16:
            if (r3 >= r0) goto L26
            r4 = r1[r3]
            boolean r4 = r6.equals(r4)
            if (r4 == 0) goto L23
            int r6 = r3 >> 1
            return r6
        L23:
            int r3 = r3 + 2
            goto L16
        L26:
            r6 = -1
            return r6
    }

    public final int b(int r6, java.lang.Object r7) {
            r5 = this;
            int r0 = r5.f4247f
            if (r0 != 0) goto L6
            r6 = -1
            return r6
        L6:
            int[] r1 = r5.f4245d
            int r1 = k.AbstractC0389a.a(r1, r0, r6)
            if (r1 >= 0) goto Lf
            return r1
        Lf:
            java.lang.Object[] r2 = r5.f4246e
            int r3 = r1 << 1
            r2 = r2[r3]
            boolean r2 = D1.i.a(r7, r2)
            if (r2 == 0) goto L1c
            return r1
        L1c:
            int r2 = r1 + 1
        L1e:
            if (r2 >= r0) goto L36
            int[] r3 = r5.f4245d
            r3 = r3[r2]
            if (r3 != r6) goto L36
            java.lang.Object[] r3 = r5.f4246e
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
            int[] r0 = r5.f4245d
            r0 = r0[r1]
            if (r0 != r6) goto L50
            java.lang.Object[] r0 = r5.f4246e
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

    public final int c(java.lang.Object r2) {
            r1 = this;
            if (r2 != 0) goto L7
            int r2 = r1.d()
            goto Lf
        L7:
            int r0 = r2.hashCode()
            int r2 = r1.b(r0, r2)
        Lf:
            return r2
    }

    public final void clear() {
            r1 = this;
            int r0 = r1.f4247f
            if (r0 <= 0) goto Lf
            int[] r0 = k.AbstractC0389a.f4400a
            r1.f4245d = r0
            java.lang.Object[] r0 = k.AbstractC0389a.f4402c
            r1.f4246e = r0
            r0 = 0
            r1.f4247f = r0
        Lf:
            int r0 = r1.f4247f
            if (r0 > 0) goto L14
            return
        L14:
            java.util.ConcurrentModificationException r0 = new java.util.ConcurrentModificationException
            r0.<init>()
            throw r0
    }

    public boolean containsKey(java.lang.Object r1) {
            r0 = this;
            int r1 = r0.c(r1)
            if (r1 < 0) goto L8
            r1 = 1
            goto L9
        L8:
            r1 = 0
        L9:
            return r1
    }

    public boolean containsValue(java.lang.Object r1) {
            r0 = this;
            int r1 = r0.a(r1)
            if (r1 < 0) goto L8
            r1 = 1
            goto L9
        L8:
            r1 = 0
        L9:
            return r1
    }

    public final int d() {
            r5 = this;
            int r0 = r5.f4247f
            if (r0 != 0) goto L6
            r0 = -1
            return r0
        L6:
            int[] r1 = r5.f4245d
            r2 = 0
            int r1 = k.AbstractC0389a.a(r1, r0, r2)
            if (r1 >= 0) goto L10
            return r1
        L10:
            java.lang.Object[] r2 = r5.f4246e
            int r3 = r1 << 1
            r2 = r2[r3]
            if (r2 != 0) goto L19
            return r1
        L19:
            int r2 = r1 + 1
        L1b:
            if (r2 >= r0) goto L2f
            int[] r3 = r5.f4245d
            r3 = r3[r2]
            if (r3 != 0) goto L2f
            java.lang.Object[] r3 = r5.f4246e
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
            int[] r0 = r5.f4245d
            r0 = r0[r1]
            if (r0 != 0) goto L45
            java.lang.Object[] r0 = r5.f4246e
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

    public final java.lang.Object e(int r4) {
            r3 = this;
            r0 = 0
            r1 = 1
            if (r4 < 0) goto L9
            int r2 = r3.f4247f
            if (r4 >= r2) goto L9
            r0 = r1
        L9:
            if (r0 == 0) goto L11
            java.lang.Object[] r0 = r3.f4246e
            int r4 = r4 << r1
            r4 = r0[r4]
            return r4
        L11:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Expected index to be within 0..size()-1, but was "
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            k.AbstractC0389a.c(r4)
            r4 = 0
            throw r4
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            r1 = 0
            boolean r2 = r8 instanceof j.H     // Catch: java.lang.Throwable -> L77
            if (r2 == 0) goto L3a
            int r2 = r7.f4247f     // Catch: java.lang.Throwable -> L77
            r3 = r8
            j.H r3 = (j.H) r3     // Catch: java.lang.Throwable -> L77
            int r3 = r3.f4247f     // Catch: java.lang.Throwable -> L77
            if (r2 == r3) goto L13
            return r1
        L13:
            j.H r8 = (j.H) r8     // Catch: java.lang.Throwable -> L77
            r3 = r1
        L16:
            if (r3 >= r2) goto L39
            java.lang.Object r4 = r7.e(r3)     // Catch: java.lang.Throwable -> L77
            java.lang.Object r5 = r7.h(r3)     // Catch: java.lang.Throwable -> L77
            java.lang.Object r6 = r8.get(r4)     // Catch: java.lang.Throwable -> L77
            if (r5 != 0) goto L2f
            if (r6 != 0) goto L2e
            boolean r4 = r8.containsKey(r4)     // Catch: java.lang.Throwable -> L77
            if (r4 != 0) goto L36
        L2e:
            return r1
        L2f:
            boolean r4 = r5.equals(r6)     // Catch: java.lang.Throwable -> L77
            if (r4 != 0) goto L36
            return r1
        L36:
            int r3 = r3 + 1
            goto L16
        L39:
            return r0
        L3a:
            boolean r2 = r8 instanceof java.util.Map     // Catch: java.lang.Throwable -> L77
            if (r2 == 0) goto L77
            int r2 = r7.f4247f     // Catch: java.lang.Throwable -> L77
            r3 = r8
            java.util.Map r3 = (java.util.Map) r3     // Catch: java.lang.Throwable -> L77
            int r3 = r3.size()     // Catch: java.lang.Throwable -> L77
            if (r2 == r3) goto L4a
            return r1
        L4a:
            int r2 = r7.f4247f     // Catch: java.lang.Throwable -> L77
            r3 = r1
        L4d:
            if (r3 >= r2) goto L76
            java.lang.Object r4 = r7.e(r3)     // Catch: java.lang.Throwable -> L77
            java.lang.Object r5 = r7.h(r3)     // Catch: java.lang.Throwable -> L77
            r6 = r8
            java.util.Map r6 = (java.util.Map) r6     // Catch: java.lang.Throwable -> L77
            java.lang.Object r6 = r6.get(r4)     // Catch: java.lang.Throwable -> L77
            if (r5 != 0) goto L6c
            if (r6 != 0) goto L6b
            r5 = r8
            java.util.Map r5 = (java.util.Map) r5     // Catch: java.lang.Throwable -> L77
            boolean r4 = r5.containsKey(r4)     // Catch: java.lang.Throwable -> L77
            if (r4 != 0) goto L73
        L6b:
            return r1
        L6c:
            boolean r4 = r5.equals(r6)     // Catch: java.lang.Throwable -> L77
            if (r4 != 0) goto L73
            return r1
        L73:
            int r3 = r3 + 1
            goto L4d
        L76:
            return r0
        L77:
            return r1
    }

    public final java.lang.Object f(int r12) {
            r11 = this;
            r0 = 0
            r1 = 1
            if (r12 < 0) goto La
            int r2 = r11.f4247f
            if (r12 >= r2) goto La
            r2 = r1
            goto Lb
        La:
            r2 = r0
        Lb:
            r3 = 0
            if (r2 == 0) goto L97
            java.lang.Object[] r2 = r11.f4246e
            int r4 = r12 << 1
            int r5 = r4 + 1
            r5 = r2[r5]
            int r6 = r11.f4247f
            if (r6 > r1) goto L1e
            r11.clear()
            goto L90
        L1e:
            int r7 = r6 + (-1)
            int[] r8 = r11.f4245d
            int r9 = r8.length
            r10 = 8
            if (r9 <= r10) goto L72
            int r9 = r8.length
            int r9 = r9 / 3
            if (r6 >= r9) goto L72
            if (r6 <= r10) goto L32
            int r3 = r6 >> 1
            int r10 = r6 + r3
        L32:
            int[] r3 = java.util.Arrays.copyOf(r8, r10)
            java.lang.String r9 = "copyOf(this, newSize)"
            D1.i.d(r3, r9)
            r11.f4245d = r3
            java.lang.Object[] r3 = r11.f4246e
            int r10 = r10 << r1
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r10)
            D1.i.d(r3, r9)
            r11.f4246e = r3
            int r3 = r11.f4247f
            if (r6 != r3) goto L6c
            if (r12 <= 0) goto L59
            int[] r3 = r11.f4245d
            s1.k.s0(r8, r3, r0, r0, r12)
            java.lang.Object[] r3 = r11.f4246e
            s1.k.t0(r2, r3, r0, r0, r4)
        L59:
            if (r12 >= r7) goto L8a
            int[] r0 = r11.f4245d
            int r3 = r12 + 1
            s1.k.s0(r8, r0, r12, r3, r6)
            java.lang.Object[] r12 = r11.f4246e
            int r0 = r3 << 1
            int r1 = r6 << 1
            s1.k.t0(r2, r12, r4, r0, r1)
            goto L8a
        L6c:
            java.util.ConcurrentModificationException r12 = new java.util.ConcurrentModificationException
            r12.<init>()
            throw r12
        L72:
            if (r12 >= r7) goto L81
            int r0 = r12 + 1
            s1.k.s0(r8, r8, r12, r0, r6)
            java.lang.Object[] r12 = r11.f4246e
            int r0 = r0 << r1
            int r2 = r6 << 1
            s1.k.t0(r12, r12, r4, r0, r2)
        L81:
            java.lang.Object[] r12 = r11.f4246e
            int r0 = r7 << 1
            r12[r0] = r3
            int r0 = r0 + r1
            r12[r0] = r3
        L8a:
            int r12 = r11.f4247f
            if (r6 != r12) goto L91
            r11.f4247f = r7
        L90:
            return r5
        L91:
            java.util.ConcurrentModificationException r12 = new java.util.ConcurrentModificationException
            r12.<init>()
            throw r12
        L97:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Expected index to be within 0..size()-1, but was "
            r0.<init>(r1)
            r0.append(r12)
            java.lang.String r12 = r0.toString()
            k.AbstractC0389a.c(r12)
            throw r3
    }

    public final java.lang.Object g(int r4, java.lang.Object r5) {
            r3 = this;
            r0 = 0
            r1 = 1
            if (r4 < 0) goto L9
            int r2 = r3.f4247f
            if (r4 >= r2) goto L9
            r0 = r1
        L9:
            if (r0 == 0) goto L14
            int r4 = r4 << r1
            int r4 = r4 + r1
            java.lang.Object[] r0 = r3.f4246e
            r1 = r0[r4]
            r0[r4] = r5
            return r1
        L14:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "Expected index to be within 0..size()-1, but was "
            r5.<init>(r0)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            k.AbstractC0389a.c(r4)
            r4 = 0
            throw r4
    }

    public java.lang.Object get(java.lang.Object r2) {
            r1 = this;
            int r2 = r1.c(r2)
            if (r2 < 0) goto Lf
            java.lang.Object[] r0 = r1.f4246e
            int r2 = r2 << 1
            int r2 = r2 + 1
            r2 = r0[r2]
            goto L10
        Lf:
            r2 = 0
        L10:
            return r2
    }

    public final java.lang.Object getOrDefault(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            int r1 = r0.c(r1)
            if (r1 < 0) goto Le
            java.lang.Object[] r2 = r0.f4246e
            int r1 = r1 << 1
            int r1 = r1 + 1
            r2 = r2[r1]
        Le:
            return r2
    }

    public final java.lang.Object h(int r4) {
            r3 = this;
            r0 = 0
            r1 = 1
            if (r4 < 0) goto L9
            int r2 = r3.f4247f
            if (r4 >= r2) goto L9
            r0 = r1
        L9:
            if (r0 == 0) goto L12
            java.lang.Object[] r0 = r3.f4246e
            int r4 = r4 << r1
            int r4 = r4 + r1
            r4 = r0[r4]
            return r4
        L12:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Expected index to be within 0..size()-1, but was "
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            k.AbstractC0389a.c(r4)
            r4 = 0
            throw r4
    }

    public final int hashCode() {
            r9 = this;
            int[] r0 = r9.f4245d
            java.lang.Object[] r1 = r9.f4246e
            int r2 = r9.f4247f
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

    public final boolean isEmpty() {
            r1 = this;
            int r0 = r1.f4247f
            if (r0 > 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    public final java.lang.Object put(java.lang.Object r8, java.lang.Object r9) {
            r7 = this;
            int r0 = r7.f4247f
            if (r8 == 0) goto L9
            int r1 = r8.hashCode()
            goto La
        L9:
            r1 = 0
        La:
            if (r8 == 0) goto L11
            int r2 = r7.b(r1, r8)
            goto L15
        L11:
            int r2 = r7.d()
        L15:
            if (r2 < 0) goto L22
            int r8 = r2 << 1
            int r8 = r8 + 1
            java.lang.Object[] r0 = r7.f4246e
            r1 = r0[r8]
            r0[r8] = r9
            return r1
        L22:
            int r2 = ~r2
            int[] r3 = r7.f4245d
            int r4 = r3.length
            if (r0 < r4) goto L58
            r4 = 8
            if (r0 < r4) goto L30
            int r4 = r0 >> 1
            int r4 = r4 + r0
            goto L35
        L30:
            r5 = 4
            if (r0 < r5) goto L34
            goto L35
        L34:
            r4 = r5
        L35:
            int[] r3 = java.util.Arrays.copyOf(r3, r4)
            java.lang.String r5 = "copyOf(this, newSize)"
            D1.i.d(r3, r5)
            r7.f4245d = r3
            java.lang.Object[] r3 = r7.f4246e
            int r4 = r4 << 1
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r4)
            D1.i.d(r3, r5)
            r7.f4246e = r3
            int r3 = r7.f4247f
            if (r0 != r3) goto L52
            goto L58
        L52:
            java.util.ConcurrentModificationException r8 = new java.util.ConcurrentModificationException
            r8.<init>()
            throw r8
        L58:
            if (r2 >= r0) goto L6e
            int[] r3 = r7.f4245d
            int r4 = r2 + 1
            s1.k.s0(r3, r3, r4, r2, r0)
            java.lang.Object[] r3 = r7.f4246e
            int r4 = r4 << 1
            int r5 = r2 << 1
            int r6 = r7.f4247f
            int r6 = r6 << 1
            s1.k.t0(r3, r3, r4, r5, r6)
        L6e:
            int r3 = r7.f4247f
            if (r0 != r3) goto L89
            int[] r0 = r7.f4245d
            int r4 = r0.length
            if (r2 >= r4) goto L89
            r0[r2] = r1
            java.lang.Object[] r0 = r7.f4246e
            int r1 = r2 << 1
            r0[r1] = r8
            int r1 = r1 + 1
            r0[r1] = r9
            int r3 = r3 + 1
            r7.f4247f = r3
            r8 = 0
            return r8
        L89:
            java.util.ConcurrentModificationException r8 = new java.util.ConcurrentModificationException
            r8.<init>()
            throw r8
    }

    public final java.lang.Object putIfAbsent(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            java.lang.Object r0 = r1.get(r2)
            if (r0 != 0) goto La
            java.lang.Object r0 = r1.put(r2, r3)
        La:
            return r0
    }

    public java.lang.Object remove(java.lang.Object r1) {
            r0 = this;
            int r1 = r0.c(r1)
            if (r1 < 0) goto Lb
            java.lang.Object r1 = r0.f(r1)
            goto Lc
        Lb:
            r1 = 0
        Lc:
            return r1
    }

    public final boolean remove(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            int r2 = r1.c(r2)
            if (r2 < 0) goto L15
            java.lang.Object r0 = r1.h(r2)
            boolean r3 = D1.i.a(r3, r0)
            if (r3 == 0) goto L15
            r1.f(r2)
            r2 = 1
            return r2
        L15:
            r2 = 0
            return r2
    }

    public final java.lang.Object replace(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            int r1 = r0.c(r1)
            if (r1 < 0) goto Lb
            java.lang.Object r1 = r0.g(r1, r2)
            goto Lc
        Lb:
            r1 = 0
        Lc:
            return r1
    }

    public final boolean replace(java.lang.Object r2, java.lang.Object r3, java.lang.Object r4) {
            r1 = this;
            int r2 = r1.c(r2)
            if (r2 < 0) goto L15
            java.lang.Object r0 = r1.h(r2)
            boolean r3 = D1.i.a(r3, r0)
            if (r3 == 0) goto L15
            r1.g(r2, r4)
            r2 = 1
            return r2
        L15:
            r2 = 0
            return r2
    }

    public final int size() {
            r1 = this;
            int r0 = r1.f4247f
            return r0
    }

    public final java.lang.String toString() {
            r5 = this;
            boolean r0 = r5.isEmpty()
            if (r0 == 0) goto L9
            java.lang.String r0 = "{}"
            return r0
        L9:
            int r0 = r5.f4247f
            int r0 = r0 * 28
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r0)
            r0 = 123(0x7b, float:1.72E-43)
            r1.append(r0)
            int r0 = r5.f4247f
            r2 = 0
        L1a:
            if (r2 >= r0) goto L47
            if (r2 <= 0) goto L23
            java.lang.String r3 = ", "
            r1.append(r3)
        L23:
            java.lang.Object r3 = r5.e(r2)
            java.lang.String r4 = "(this Map)"
            if (r3 == r1) goto L2f
            r1.append(r3)
            goto L32
        L2f:
            r1.append(r4)
        L32:
            r3 = 61
            r1.append(r3)
            java.lang.Object r3 = r5.h(r2)
            if (r3 == r1) goto L41
            r1.append(r3)
            goto L44
        L41:
            r1.append(r4)
        L44:
            int r2 = r2 + 1
            goto L1a
        L47:
            r0 = 125(0x7d, float:1.75E-43)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.String r1 = "StringBuilder(capacity).…builderAction).toString()"
            D1.i.d(r0, r1)
            return r0
    }
}
