package H;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class D extends a.AbstractC0220a {

    /* renamed from: i  reason: collision with root package name */
    public H.C[] f1664i;

    /* renamed from: j  reason: collision with root package name */
    public int f1665j;

    /* renamed from: k  reason: collision with root package name */
    public int[] f1666k;

    /* renamed from: l  reason: collision with root package name */
    public int f1667l;

    /* renamed from: m  reason: collision with root package name */
    public java.lang.Object[] f1668m;

    /* renamed from: n  reason: collision with root package name */
    public int f1669n;

    /* renamed from: o  reason: collision with root package name */
    public int f1670o;

    /* renamed from: p  reason: collision with root package name */
    public int f1671p;

    public D() {
            r2 = this;
            r2.<init>()
            r0 = 16
            H.C[] r1 = new H.C[r0]
            r2.f1664i = r1
            int[] r1 = new int[r0]
            r2.f1666k = r1
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r2.f1668m = r0
            return
    }

    public static final int P(H.D r0, int r1) {
            r0.getClass()
            if (r1 != 0) goto L7
            r0 = 0
            goto Lc
        L7:
            int r0 = 32 - r1
            r1 = -1
            int r0 = r1 >>> r0
        Lc:
            return r0
    }

    public final void Q() {
            r3 = this;
            r0 = 0
            r3.f1665j = r0
            r3.f1667l = r0
            java.lang.Object[] r1 = r3.f1668m
            int r2 = r3.f1669n
            s1.k.x0(r1, r0, r2)
            r3.f1669n = r0
            return
    }

    public final void R(F0.n r6, G.H0 r7, G.C0120t r8) {
            r5 = this;
            boolean r0 = r5.T()
            if (r0 == 0) goto L42
            A.p r0 = new A.p
            r0.<init>(r5)
        Lb:
            java.lang.Object r1 = r0.f179e
            H.D r1 = (H.D) r1
            H.C[] r2 = r1.f1664i
            int r3 = r0.f176b
            r2 = r2[r3]
            D1.i.b(r2)
            r2.a(r0, r6, r7, r8)
            int r2 = r0.f176b
            int r3 = r1.f1665j
            if (r2 < r3) goto L22
            goto L42
        L22:
            H.C[] r3 = r1.f1664i
            r2 = r3[r2]
            D1.i.b(r2)
            int r3 = r0.f177c
            int r4 = r2.f1662a
            int r3 = r3 + r4
            r0.f177c = r3
            int r3 = r0.f178d
            int r2 = r2.f1663b
            int r3 = r3 + r2
            r0.f178d = r3
            int r2 = r0.f176b
            int r2 = r2 + 1
            r0.f176b = r2
            int r1 = r1.f1665j
            if (r2 >= r1) goto L42
            goto Lb
        L42:
            r5.Q()
            return
    }

    public final boolean S() {
            r1 = this;
            int r0 = r1.f1665j
            if (r0 != 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    public final boolean T() {
            r1 = this;
            int r0 = r1.f1665j
            if (r0 == 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    public final H.C U() {
            r2 = this;
            H.C[] r0 = r2.f1664i
            int r1 = r2.f1665j
            int r1 = r1 + (-1)
            r0 = r0[r1]
            D1.i.b(r0)
            return r0
    }

    public final void V(H.C r5) {
            r4 = this;
            int r0 = r5.f1662a
            int r1 = r5.f1663b
            if (r0 != 0) goto Lc
            if (r1 != 0) goto Lc
            r4.W(r5)
            return
        Lc:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Cannot push "
            r2.<init>(r3)
            r2.append(r5)
            java.lang.String r5 = " without arguments because it expects "
            r2.append(r5)
            r2.append(r0)
            java.lang.String r5 = " ints and "
            r2.append(r5)
            r2.append(r1)
            java.lang.String r5 = " objects."
            r2.append(r5)
            java.lang.String r5 = r2.toString()
            G.C0089d.R(r5)
            r5 = 0
            throw r5
    }

    public final void W(H.C r7) {
            r6 = this;
            r0 = 0
            r6.f1670o = r0
            r6.f1671p = r0
            int r0 = r6.f1665j
            H.C[] r1 = r6.f1664i
            int r2 = r1.length
            r3 = 1024(0x400, float:1.435E-42)
            java.lang.String r4 = "copyOf(this, newSize)"
            if (r0 != r2) goto L21
            if (r0 <= r3) goto L14
            r2 = r3
            goto L15
        L14:
            r2 = r0
        L15:
            int r0 = r0 + r2
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r1, r0)
            D1.i.d(r0, r4)
            H.C[] r0 = (H.C[]) r0
            r6.f1664i = r0
        L21:
            int r0 = r6.f1667l
            int r1 = r7.f1662a
            int r0 = r0 + r1
            int[] r1 = r6.f1666k
            int r2 = r1.length
            if (r0 <= r2) goto L3e
            if (r2 <= r3) goto L2f
            r5 = r3
            goto L30
        L2f:
            r5 = r2
        L30:
            int r2 = r2 + r5
            if (r2 >= r0) goto L34
            goto L35
        L34:
            r0 = r2
        L35:
            int[] r0 = java.util.Arrays.copyOf(r1, r0)
            D1.i.d(r0, r4)
            r6.f1666k = r0
        L3e:
            int r0 = r6.f1669n
            int r1 = r7.f1663b
            int r0 = r0 + r1
            java.lang.Object[] r2 = r6.f1668m
            int r5 = r2.length
            if (r0 <= r5) goto L5a
            if (r5 <= r3) goto L4b
            goto L4c
        L4b:
            r3 = r5
        L4c:
            int r5 = r5 + r3
            if (r5 >= r0) goto L50
            goto L51
        L50:
            r0 = r5
        L51:
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r2, r0)
            D1.i.d(r0, r4)
            r6.f1668m = r0
        L5a:
            H.C[] r0 = r6.f1664i
            int r2 = r6.f1665j
            int r3 = r2 + 1
            r6.f1665j = r3
            r0[r2] = r7
            int r0 = r6.f1667l
            int r7 = r7.f1662a
            int r0 = r0 + r7
            r6.f1667l = r0
            int r7 = r6.f1669n
            int r7 = r7 + r1
            r6.f1669n = r7
            return
    }
}
