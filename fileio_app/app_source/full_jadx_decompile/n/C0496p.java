package n;
/* renamed from: n.p  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0496p extends S.p implements q0.InterfaceC0763o, q0.b0 {

    /* renamed from: q  reason: collision with root package name */
    public long f5083q;

    /* renamed from: r  reason: collision with root package name */
    public Z.J f5084r;

    /* renamed from: s  reason: collision with root package name */
    public float f5085s;

    /* renamed from: t  reason: collision with root package name */
    public Z.O f5086t;

    /* renamed from: u  reason: collision with root package name */
    public long f5087u;

    /* renamed from: v  reason: collision with root package name */
    public L0.k f5088v;

    /* renamed from: w  reason: collision with root package name */
    public Z.H f5089w;

    /* renamed from: x  reason: collision with root package name */
    public Z.O f5090x;

    @Override // q0.InterfaceC0763o
    public final void e(q0.C0745F r28) {
            r27 = this;
            r0 = r27
            r12 = r28
            Z.O r1 = r0.f5086t
            E0.a r2 = Z.J.f3203a
            if (r1 != r2) goto L58
            long r1 = r0.f5083q
            long r3 = Z.C0218t.f3288g
            boolean r1 = Z.C0218t.c(r1, r3)
            if (r1 != 0) goto L1f
            long r2 = r0.f5083q
            r4 = 0
            r6 = 126(0x7e, float:1.77E-43)
            r1 = r28
            b0.InterfaceC0275d.K(r1, r2, r4, r6)
        L1f:
            Z.J r2 = r0.f5084r
            if (r2 == 0) goto L211
            float r1 = r0.f5085s
            r3 = 0
            r4 = 118(0x76, float:1.65E-43)
            r5 = 0
            r7 = 0
            r9 = r4 & 4
            if (r9 == 0) goto L3a
            b0.b r5 = r12.f6130d
            long r5 = r5.g()
            long r5 = b0.InterfaceC0275d.i0(r5, r7)
        L3a:
            r9 = r4 & 8
            if (r9 == 0) goto L40
            r1 = 1065353216(0x3f800000, float:1.0)
        L40:
            r9 = r1
            r1 = r4 & 16
            if (r1 == 0) goto L49
            b0.f r1 = b0.C0277f.f3758b
            r10 = r1
            goto L4a
        L49:
            r10 = r3
        L4a:
            r11 = 3
            r13 = 0
            r1 = r28
            r3 = r7
            r7 = r9
            r8 = r10
            r9 = r13
            r10 = r11
            r1.e(r2, r3, r5, r7, r8, r9, r10)
            goto L211
        L58:
            D1.t r1 = new D1.t
            r1.<init>()
            b0.b r2 = r12.f6130d
            long r3 = r2.g()
            long r5 = r0.f5087u
            boolean r3 = Y.i.a(r3, r5)
            if (r3 == 0) goto L85
            L0.k r3 = r28.getLayoutDirection()
            L0.k r4 = r0.f5088v
            if (r3 != r4) goto L85
            Z.O r3 = r0.f5090x
            Z.O r4 = r0.f5086t
            boolean r3 = D1.i.a(r3, r4)
            if (r3 == 0) goto L85
            Z.H r3 = r0.f5089w
            D1.i.b(r3)
            r1.f943d = r3
            goto L8e
        L85:
            n.o r3 = new n.o
            r4 = 0
            r3.<init>(r1, r0, r12, r4)
            q0.AbstractC0754f.q(r0, r3)
        L8e:
            java.lang.Object r3 = r1.f943d
            Z.H r3 = (Z.H) r3
            r0.f5089w = r3
            long r3 = r2.g()
            r0.f5087u = r3
            L0.k r3 = r28.getLayoutDirection()
            r0.f5088v = r3
            Z.O r3 = r0.f5086t
            r0.f5090x = r3
            java.lang.Object r1 = r1.f943d
            D1.i.b(r1)
            r13 = r1
            Z.H r13 = (Z.H) r13
            long r3 = r0.f5083q
            long r5 = Z.C0218t.f3288g
            boolean r1 = Z.C0218t.c(r3, r5)
            b0.f r14 = b0.C0277f.f3758b
            if (r1 != 0) goto L164
            long r3 = r0.f5083q
            boolean r1 = r13 instanceof Z.F
            r10 = 0
            r8 = 1065353216(0x3f800000, float:1.0)
            r11 = 3
            if (r1 == 0) goto Le6
            r1 = r13
            Z.F r1 = (Z.F) r1
            Y.e r1 = r1.f3200a
            float r2 = r1.f3098b
            float r5 = r1.f3097a
            long r5 = Y.d.z(r5, r2)
            float r2 = r1.c()
            float r1 = r1.b()
            long r15 = Y.d.E(r2, r1)
            r1 = r28
            r2 = r3
            r4 = r5
            r6 = r15
            r9 = r14
            r1.X(r2, r4, r6, r8, r9, r10, r11)
            goto L164
        Le6:
            boolean r1 = r13 instanceof Z.G
            if (r1 == 0) goto L152
            r1 = r13
            Z.G r1 = (Z.G) r1
            Z.i r5 = r1.f3202b
            if (r5 == 0) goto Lfc
            r1 = r28
            r2 = r5
        Lf4:
            r5 = r8
            r6 = r14
            r7 = r10
            r8 = r11
            r1.d(r2, r3, r5, r6, r7, r8)
            goto L164
        Lfc:
            Y.g r1 = r1.f3201a
            long r5 = r1.f3110h
            float r5 = Y.a.b(r5)
            float r6 = r1.f3104b
            float r7 = r1.f3103a
            long r6 = Y.d.z(r7, r6)
            float r9 = r1.b()
            float r1 = r1.a()
            long r15 = Y.d.E(r9, r1)
            long r17 = a.AbstractC0220a.a(r5, r5)
            b0.a r1 = r2.f3753d
            Z.p r1 = r1.f3751c
            float r20 = Y.c.d(r6)
            float r21 = Y.c.e(r6)
            float r5 = Y.c.d(r6)
            float r9 = Y.i.d(r15)
            float r22 = r9 + r5
            float r5 = Y.c.e(r6)
            float r6 = Y.i.b(r15)
            float r23 = r6 + r5
            float r24 = Y.a.b(r17)
            float r25 = Y.a.c(r17)
            r5 = r14
            r6 = r8
            r7 = r10
            r8 = r11
            Z.g r26 = b0.C0273b.a(r2, r3, r5, r6, r7, r8)
            r19 = r1
            r19.a(r20, r21, r22, r23, r24, r25, r26)
            goto L164
        L152:
            boolean r1 = r13 instanceof Z.E
            if (r1 == 0) goto L15e
            r1 = r13
            Z.E r1 = (Z.E) r1
            Z.i r2 = r1.f3199a
            r1 = r28
            goto Lf4
        L15e:
            M1.o r1 = new M1.o
            r1.<init>()
            throw r1
        L164:
            Z.J r4 = r0.f5084r
            if (r4 == 0) goto L211
            float r7 = r0.f5085s
            boolean r1 = r13 instanceof Z.F
            r9 = 0
            r10 = 3
            if (r1 == 0) goto L193
            Z.F r13 = (Z.F) r13
            Y.e r1 = r13.f3200a
            float r2 = r1.f3098b
            float r3 = r1.f3097a
            long r5 = Y.d.z(r3, r2)
            float r2 = r1.c()
            float r1 = r1.b()
            long r15 = Y.d.E(r2, r1)
            r1 = r28
            r2 = r4
            r3 = r5
            r5 = r15
            r8 = r14
            r1.e(r2, r3, r5, r7, r8, r9, r10)
            goto L211
        L193:
            boolean r1 = r13 instanceof Z.G
            if (r1 == 0) goto L202
            Z.G r13 = (Z.G) r13
            Z.i r2 = r13.f3202b
            if (r2 == 0) goto L1a8
        L19d:
            r1 = r28
            r3 = r4
            r4 = r7
            r5 = r14
            r6 = r9
            r7 = r10
            r1.j(r2, r3, r4, r5, r6, r7)
            goto L211
        L1a8:
            Y.g r1 = r13.f3201a
            long r2 = r1.f3110h
            float r2 = Y.a.b(r2)
            float r3 = r1.f3104b
            float r5 = r1.f3103a
            long r5 = Y.d.z(r5, r3)
            float r3 = r1.b()
            float r1 = r1.a()
            long r15 = Y.d.E(r3, r1)
            long r1 = a.AbstractC0220a.a(r2, r2)
            b0.b r3 = r12.f6130d
            b0.a r8 = r3.f3753d
            Z.p r11 = r8.f3751c
            float r18 = Y.c.d(r5)
            float r19 = Y.c.e(r5)
            float r8 = Y.c.d(r5)
            float r13 = Y.i.d(r15)
            float r20 = r13 + r8
            float r5 = Y.c.e(r5)
            float r6 = Y.i.b(r15)
            float r21 = r6 + r5
            float r22 = Y.a.b(r1)
            float r23 = Y.a.c(r1)
            r1 = 1
            r5 = r14
            r6 = r7
            r7 = r9
            r8 = r10
            r9 = r1
            Z.g r24 = r3.c(r4, r5, r6, r7, r8, r9)
            r17 = r11
            r17.a(r18, r19, r20, r21, r22, r23, r24)
            goto L211
        L202:
            boolean r1 = r13 instanceof Z.E
            if (r1 == 0) goto L20b
            Z.E r13 = (Z.E) r13
            Z.i r2 = r13.f3199a
            goto L19d
        L20b:
            M1.o r1 = new M1.o
            r1.<init>()
            throw r1
        L211:
            r28.a()
            return
    }

    @Override // q0.b0
    public final void g0() {
            r2 = this;
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r2.f5087u = r0
            r0 = 0
            r2.f5088v = r0
            r2.f5089w = r0
            r2.f5090x = r0
            q0.AbstractC0754f.m(r2)
            return
    }
}
