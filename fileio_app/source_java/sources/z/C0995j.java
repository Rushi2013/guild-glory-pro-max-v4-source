package z;
/* renamed from: z.j  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0995j extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f8066e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ z.C0996k f8067f;

    public /* synthetic */ C0995j(z.C0996k r1, int r2) {
            r0 = this;
            r0.f8066e = r2
            r0.f8067f = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r32) {
            r31 = this;
            r0 = r31
            int r1 = r0.f8066e
            switch(r1) {
                case 0: goto Lab;
                case 1: goto L26;
                default: goto L7;
            }
        L7:
            r1 = r32
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            z.k r2 = r0.f8067f
            z.i r3 = r2.B
            if (r3 != 0) goto L18
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            goto L25
        L18:
            r3.f8064c = r1
            q0.AbstractC0754f.o(r2)
            q0.AbstractC0754f.n(r2)
            q0.AbstractC0754f.m(r2)
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
        L25:
            return r1
        L26:
            r1 = r32
            z0.f r1 = (z0.C1011f) r1
            java.lang.String r3 = r1.f8132a
            z.k r1 = r0.f8067f
            z.i r2 = r1.B
            if (r2 == 0) goto L79
            java.lang.String r4 = r2.f8063b
            boolean r4 = D1.i.a(r3, r4)
            if (r4 == 0) goto L3b
            goto L9f
        L3b:
            r2.f8063b = r3
            z.e r2 = r2.f8065d
            r4 = 0
            if (r2 == 0) goto L9f
            z0.G r5 = r1.f8070r
            E0.e r6 = r1.f8071s
            int r7 = r1.f8072t
            boolean r8 = r1.f8073u
            int r9 = r1.f8074v
            int r10 = r1.f8075w
            r2.f8023a = r3
            r2.f8024b = r5
            r2.f8025c = r6
            r2.f8026d = r7
            r2.f8027e = r8
            r2.f8028f = r9
            r2.f8029g = r10
            r2.f8032j = r4
            r2.f8036n = r4
            r2.f8037o = r4
            r3 = -1
            r2.f8039q = r3
            r2.f8040r = r3
            r3 = 0
            long r4 = F1.a.B(r3, r3, r3, r3)
            r2.f8038p = r4
            long r4 = i0.c.c(r3, r3)
            r2.f8034l = r4
            r2.f8033k = r3
            r1.m r4 = r1.C0871m.f7018a
            goto L9f
        L79:
            z.i r10 = new z.i
            java.lang.String r2 = r1.f8069q
            r10.<init>(r2, r3)
            z.e r11 = new z.e
            z0.G r4 = r1.f8070r
            E0.e r5 = r1.f8071s
            int r6 = r1.f8072t
            boolean r7 = r1.f8073u
            int r8 = r1.f8074v
            int r9 = r1.f8075w
            r2 = r11
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            z.e r2 = r1.w0()
            L0.b r2 = r2.f8031i
            r11.c(r2)
            r10.f8065d = r11
            r1.B = r10
        L9f:
            q0.AbstractC0754f.o(r1)
            q0.AbstractC0754f.n(r1)
            q0.AbstractC0754f.m(r1)
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            return r1
        Lab:
            r1 = r32
            java.util.List r1 = (java.util.List) r1
            z.k r2 = r0.f8067f
            z.e r3 = r2.w0()
            z0.G r4 = r2.f8070r
            A.Z r2 = r2.f8076x
            if (r2 == 0) goto Lc0
            long r5 = r2.u()
            goto Lc2
        Lc0:
            long r5 = Z.C0218t.f3288g
        Lc2:
            r16 = 0
            r18 = 16777214(0xfffffe, float:2.3509884E-38)
            r7 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r14 = 0
            r15 = 0
            z0.G r2 = z0.C1003G.e(r4, r5, r7, r9, r10, r11, r12, r14, r15, r16, r18)
            L0.k r4 = r3.f8037o
            r5 = 0
            if (r4 != 0) goto Ldc
        Ld9:
            r10 = r5
            goto L14a
        Ldc:
            L0.b r6 = r3.f8031i
            if (r6 != 0) goto Le1
            goto Ld9
        Le1:
            z0.f r7 = new z0.f
            java.lang.String r8 = r3.f8023a
            r9 = 6
            r7.<init>(r8, r5, r9)
            z0.a r8 = r3.f8032j
            if (r8 != 0) goto Lee
            goto Ld9
        Lee:
            z0.q r8 = r3.f8036n
            if (r8 != 0) goto Lf3
            goto Ld9
        Lf3:
            long r9 = r3.f8038p
            r13 = 0
            r14 = 0
            r11 = 0
            r12 = 0
            r15 = 10
            long r8 = L0.a.a(r9, r11, r12, r13, r14, r15)
            z0.D r10 = new z0.D
            z0.C r11 = new z0.C
            s1.t r12 = s1.t.f7169d
            int r13 = r3.f8028f
            boolean r14 = r3.f8027e
            int r15 = r3.f8026d
            E0.e r5 = r3.f8025c
            r19 = r11
            r20 = r7
            r21 = r2
            r22 = r12
            r23 = r13
            r24 = r14
            r25 = r15
            r26 = r6
            r27 = r4
            r28 = r5
            r29 = r8
            r19.<init>(r20, r21, r22, r23, r24, r25, r26, r27, r28, r29)
            z0.m r4 = new z0.m
            A0.t r17 = new A0.t
            r19 = r17
            r23 = r6
            r24 = r5
            r19.<init>(r20, r21, r22, r23, r24)
            int r2 = r3.f8028f
            int r5 = r3.f8026d
            r6 = 2
            boolean r21 = i0.c.p(r5, r6)
            r16 = r4
            r18 = r8
            r20 = r2
            r16.<init>(r17, r18, r20, r21)
            long r2 = r3.f8034l
            r10.<init>(r11, r4, r2)
        L14a:
            if (r10 == 0) goto L151
            r1.add(r10)
            r5 = r10
            goto L152
        L151:
            r5 = 0
        L152:
            if (r5 == 0) goto L156
            r1 = 1
            goto L157
        L156:
            r1 = 0
        L157:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            return r1
    }
}
