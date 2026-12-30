package E;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class d implements O0.E {

    /* renamed from: a  reason: collision with root package name */
    public final long f952a;

    /* renamed from: b  reason: collision with root package name */
    public final L0.b f953b;

    /* renamed from: c  reason: collision with root package name */
    public final int f954c;

    /* renamed from: d  reason: collision with root package name */
    public final kotlin.jvm.functions.Function2 f955d;

    /* renamed from: e  reason: collision with root package name */
    public final E.a f956e;

    /* renamed from: f  reason: collision with root package name */
    public final E.a f957f;

    /* renamed from: g  reason: collision with root package name */
    public final E.j f958g;

    /* renamed from: h  reason: collision with root package name */
    public final E.j f959h;

    /* renamed from: i  reason: collision with root package name */
    public final E.b f960i;

    /* renamed from: j  reason: collision with root package name */
    public final E.b f961j;

    /* renamed from: k  reason: collision with root package name */
    public final E.b f962k;

    /* renamed from: l  reason: collision with root package name */
    public final E.k f963l;

    /* renamed from: m  reason: collision with root package name */
    public final E.k f964m;

    public d(long r4, L0.b r6, D.C0067q r7) {
            r3 = this;
            float r0 = D.Z.f630a
            int r0 = r6.k(r0)
            r3.<init>()
            r3.f952a = r4
            r3.f953b = r6
            r3.f954c = r0
            r3.f955d = r7
            r7 = 32
            long r1 = r4 >> r7
            int r7 = (int) r1
            float r7 = java.lang.Float.intBitsToFloat(r7)
            int r7 = r6.k(r7)
            E.a r1 = new E.a
            S.g r2 = S.b.f2845p
            r1.<init>(r2, r2, r7)
            r3.f956e = r1
            E.a r1 = new E.a
            S.g r2 = S.b.f2847r
            r1.<init>(r2, r2, r7)
            r3.f957f = r1
            E.j r7 = new E.j
            S.e r1 = S.a.f2830c
            r7.<init>(r1)
            r3.f958g = r7
            E.j r7 = new E.j
            S.e r1 = S.a.f2831d
            r7.<init>(r1)
            r3.f959h = r7
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r1
            int r4 = (int) r4
            float r4 = java.lang.Float.intBitsToFloat(r4)
            int r4 = r6.k(r4)
            E.b r5 = new E.b
            S.h r6 = S.b.f2842m
            S.h r7 = S.b.f2844o
            r5.<init>(r6, r7, r4)
            r3.f960i = r5
            E.b r5 = new E.b
            r5.<init>(r7, r6, r4)
            r3.f961j = r5
            E.b r5 = new E.b
            S.h r1 = S.b.f2843n
            r5.<init>(r1, r6, r4)
            r3.f962k = r5
            E.k r4 = new E.k
            r4.<init>(r6, r0)
            r3.f963l = r4
            E.k r4 = new E.k
            r4.<init>(r7, r0)
            r3.f964m = r4
            return
    }

    @Override // O0.E
    public final long a(L0.i r19, long r20, L0.k r22, long r23) {
            r18 = this;
            r0 = r18
            r7 = r19
            r8 = r20
            r10 = 3
            r11 = 0
            r12 = 1
            r13 = 2
            int r1 = r7.f1914c
            int r14 = r7.f1912a
            int r1 = r1 - r14
            int r1 = r1 / r13
            int r1 = r1 + r14
            int r2 = r19.a()
            int r2 = r2 / r13
            int r15 = r7.f1913b
            int r2 = r2 + r15
            long r1 = a.AbstractC0220a.d(r1, r2)
            r16 = 32
            long r1 = r1 >> r16
            int r1 = (int) r1
            long r2 = r8 >> r16
            int r6 = (int) r2
            int r2 = r6 / 2
            if (r1 >= r2) goto L2c
            E.j r1 = r0.f958g
            goto L2e
        L2c:
            E.j r1 = r0.f959h
        L2e:
            E.a r2 = r0.f956e
            E.a r3 = r0.f957f
            E.f[] r4 = new E.f[r10]
            r4[r11] = r2
            r4[r12] = r3
            r4[r13] = r1
            java.util.List r5 = s1.m.H(r4)
            int r3 = r5.size()
            r4 = r11
        L43:
            if (r4 >= r3) goto L76
            java.lang.Object r1 = r5.get(r4)
            E.f r1 = (E.f) r1
            long r10 = r23 >> r16
            int r10 = (int) r10
            r2 = r19
            r11 = r3
            r13 = r4
            r3 = r20
            r17 = r5
            r5 = r10
            r12 = r6
            r6 = r22
            int r1 = r1.a(r2, r3, r5, r6)
            int r2 = s1.m.G(r17)
            if (r13 == r2) goto L77
            if (r1 < 0) goto L6a
            int r10 = r10 + r1
            if (r10 > r12) goto L6a
            goto L77
        L6a:
            r1 = 1
            int r4 = r13 + 1
            r3 = r11
            r6 = r12
            r5 = r17
            r10 = 3
            r11 = 0
            r13 = 2
            r12 = r1
            goto L43
        L76:
            r1 = 0
        L77:
            int r2 = r7.f1914c
            int r2 = r2 - r14
            r3 = 2
            int r2 = r2 / r3
            int r2 = r2 + r14
            int r4 = r19.a()
            int r4 = r4 / r3
            int r4 = r4 + r15
            long r4 = a.AbstractC0220a.d(r2, r4)
            r10 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r10
            int r2 = (int) r4
            long r4 = r8 & r10
            int r4 = (int) r4
            int r5 = r4 / 2
            if (r2 >= r5) goto L98
            E.k r2 = r0.f963l
            goto L9a
        L98:
            E.k r2 = r0.f964m
        L9a:
            E.b r3 = r0.f960i
            E.b r5 = r0.f961j
            E.b r6 = r0.f962k
            r12 = 4
            E.g[] r12 = new E.g[r12]
            r13 = 0
            r12[r13] = r3
            r3 = 1
            r12[r3] = r5
            r3 = 2
            r12[r3] = r6
            r3 = 3
            r12[r3] = r2
            java.util.List r2 = s1.m.H(r12)
            int r3 = r2.size()
            r5 = r13
        Lb8:
            if (r5 >= r3) goto Ldb
            java.lang.Object r6 = r2.get(r5)
            E.g r6 = (E.g) r6
            long r14 = r23 & r10
            int r12 = (int) r14
            int r6 = r6.a(r7, r8, r12)
            int r14 = s1.m.G(r2)
            if (r5 == r14) goto Lda
            int r14 = r0.f954c
            if (r6 < r14) goto Ld7
            int r12 = r12 + r6
            int r14 = r4 - r14
            if (r12 > r14) goto Ld7
            goto Lda
        Ld7:
            r12 = 1
            int r5 = r5 + r12
            goto Lb8
        Lda:
            r13 = r6
        Ldb:
            long r1 = a.AbstractC0220a.d(r1, r13)
            L0.i r3 = new L0.i
            long r4 = r1 >> r16
            int r4 = (int) r4
            long r5 = r1 & r10
            int r5 = (int) r5
            long r8 = r23 >> r16
            int r6 = (int) r8
            int r6 = r6 + r4
            long r8 = r23 & r10
            int r8 = (int) r8
            int r8 = r8 + r5
            r3.<init>(r4, r5, r6, r8)
            kotlin.jvm.functions.Function2 r4 = r0.f955d
            r4.invoke(r7, r3)
            return r1
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof E.d
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            E.d r8 = (E.d) r8
            long r3 = r8.f952a
            long r5 = r7.f952a
            int r1 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r1 != 0) goto L32
            L0.b r1 = r7.f953b
            L0.b r3 = r8.f953b
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L1f
            return r2
        L1f:
            int r1 = r7.f954c
            int r3 = r8.f954c
            if (r1 == r3) goto L26
            return r2
        L26:
            kotlin.jvm.functions.Function2 r1 = r7.f955d
            kotlin.jvm.functions.Function2 r8 = r8.f955d
            boolean r8 = D1.i.a(r1, r8)
            if (r8 != 0) goto L31
            return r2
        L31:
            return r0
        L32:
            return r2
    }

    public final int hashCode() {
            r3 = this;
            long r0 = r3.f952a
            int r0 = java.lang.Long.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            L0.b r2 = r3.f953b
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            int r0 = r3.f954c
            int r0 = m.AbstractC0457g.a(r0, r2, r1)
            kotlin.jvm.functions.Function2 r1 = r3.f955d
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DropdownMenuPositionProvider(contentOffset="
            r0.<init>(r1)
            long r1 = r3.f952a
            java.lang.String r1 = L0.f.a(r1)
            r0.append(r1)
            java.lang.String r1 = ", density="
            r0.append(r1)
            L0.b r1 = r3.f953b
            r0.append(r1)
            java.lang.String r1 = ", verticalMargin="
            r0.append(r1)
            int r1 = r3.f954c
            r0.append(r1)
            java.lang.String r1 = ", onPositionCalculated="
            r0.append(r1)
            kotlin.jvm.functions.Function2 r1 = r3.f955d
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
