package C;
/* renamed from: C.d  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0041d extends C.y {

    /* renamed from: A  reason: collision with root package name */
    public final j.z f359A;

    public C0041d(q.C0735i r1, boolean r2, float r3, A.Z r4, D.J r5) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5)
            j.z r1 = new j.z
            r1.<init>()
            r0.f359A = r1
            return
    }

    @Override // S.p
    public final void p0() {
            r1 = this;
            j.z r0 = r1.f359A
            r0.a()
            return
    }

    @Override // C.y
    public final void w0(q.C0737k r19, long r20, float r22) {
            r18 = this;
            r0 = r18
            r1 = r19
            j.z r2 = r0.f359A
            java.lang.Object[] r3 = r2.f4336b
            java.lang.Object[] r4 = r2.f4337c
            long[] r5 = r2.f4335a
            int r6 = r5.length
            int r6 = r6 + (-2)
            if (r6 < 0) goto L77
            r8 = 0
        L12:
            r9 = r5[r8]
            long r11 = ~r9
            r13 = 7
            long r11 = r11 << r13
            long r11 = r11 & r9
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r11 = r11 & r13
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 == 0) goto L72
            int r11 = r8 - r6
            int r11 = ~r11
            int r11 = r11 >>> 31
            r12 = 8
            int r11 = 8 - r11
            r13 = 0
        L2c:
            if (r13 >= r11) goto L6f
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r9
            r16 = 128(0x80, double:6.3E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L69
            int r14 = r8 << 3
            int r14 = r14 + r13
            r15 = r3[r14]
            r14 = r4[r14]
            C.p r14 = (C.p) r14
            q.k r15 = (q.C0737k) r15
            java.lang.Boolean r15 = java.lang.Boolean.TRUE
            G.j0 r7 = r14.f398k
            r7.setValue(r15)
            r1.m r7 = r1.C0871m.f7018a
        L4b:
            M1.k r15 = r14.f396i
            java.lang.Object r12 = r15.Q()
            java.lang.Object r12 = r15.d0(r12, r7)
            R1.u r15 = M1.AbstractC0157x.f2039d
            if (r12 != r15) goto L5a
            goto L63
        L5a:
            R1.u r15 = M1.AbstractC0157x.f2040e
            if (r12 != r15) goto L5f
            goto L63
        L5f:
            R1.u r15 = M1.AbstractC0157x.f2041f
            if (r12 == r15) goto L66
        L63:
            r7 = 8
            goto L6a
        L66:
            r12 = 8
            goto L4b
        L69:
            r7 = r12
        L6a:
            long r9 = r9 >> r7
            int r13 = r13 + 1
            r12 = r7
            goto L2c
        L6f:
            r7 = r12
            if (r11 != r7) goto L77
        L72:
            if (r8 == r6) goto L77
            int r8 = r8 + 1
            goto L12
        L77:
            r3 = 0
            boolean r4 = r0.f421r
            if (r4 == 0) goto L84
            long r5 = r1.f6084a
            Y.c r7 = new Y.c
            r7.<init>(r5)
            goto L85
        L84:
            r7 = r3
        L85:
            C.p r5 = new C.p
            r6 = r22
            r5.<init>(r7, r6, r4)
            r2.i(r1, r5)
            M1.w r2 = r18.k0()
            C.c r4 = new C.c
            r4.<init>(r5, r0, r1, r3)
            r1 = 3
            r5 = 0
            M1.AbstractC0157x.p(r2, r3, r5, r4, r1)
            q0.AbstractC0754f.m(r18)
            return
    }

    @Override // C.y
    public final void x0(q0.C0745F r36) {
            r35 = this;
            r1 = r35
            D.J r2 = r1.f424u
            java.lang.Object r2 = r2.invoke()
            C.h r2 = (C.C0045h) r2
            r3 = 0
            float r2 = r2.f371d
            int r3 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r3 != 0) goto L13
            goto L20a
        L13:
            j.z r3 = r1.f359A
            java.lang.Object[] r4 = r3.f4336b
            java.lang.Object[] r5 = r3.f4337c
            long[] r3 = r3.f4335a
            int r6 = r3.length
            int r6 = r6 + (-2)
            if (r6 < 0) goto L20a
            r8 = 0
        L21:
            r9 = r3[r8]
            long r11 = ~r9
            r13 = 7
            long r11 = r11 << r13
            long r11 = r11 & r9
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r11 = r11 & r13
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 == 0) goto L1f2
            int r11 = r8 - r6
            int r11 = ~r11
            int r11 = r11 >>> 31
            r12 = 8
            int r11 = 8 - r11
            r13 = 0
        L3b:
            if (r13 >= r11) goto L1e1
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r9
            r16 = 128(0x80, double:6.3E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L1c2
            int r14 = r8 << 3
            int r14 = r14 + r13
            r15 = r4[r14]
            r14 = r5[r14]
            C.p r14 = (C.p) r14
            q.k r15 = (q.C0737k) r15
            A.Z r15 = r1.f423t
            r17 = r8
            long r7 = r15.u()
            long r7 = Z.C0218t.b(r2, r7)
            java.lang.Float r15 = r14.f391d
            r12 = r36
            b0.b r0 = r12.f6130d
            if (r15 != 0) goto L81
            long r18 = r0.g()
            float r15 = C.q.f399a
            float r15 = Y.i.d(r18)
            float r1 = Y.i.b(r18)
            float r1 = java.lang.Math.max(r15, r1)
            r15 = 1050253722(0x3e99999a, float:0.3)
            float r1 = r1 * r15
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            r14.f391d = r1
        L81:
            Y.c r1 = r14.f388a
            r15 = r2
            if (r1 != 0) goto L94
            long r1 = r0.v()
            r25 = r3
            Y.c r3 = new Y.c
            r3.<init>(r1)
            r14.f388a = r3
            goto L96
        L94:
            r25 = r3
        L96:
            Y.c r1 = r14.f392e
            if (r1 != 0) goto Lb9
            long r1 = r0.g()
            float r1 = Y.i.d(r1)
            r2 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 / r2
            long r18 = r0.g()
            float r3 = Y.i.b(r18)
            float r3 = r3 / r2
            long r1 = Y.d.z(r1, r3)
            Y.c r3 = new Y.c
            r3.<init>(r1)
            r14.f392e = r3
        Lb9:
            G.j0 r1 = r14.f398k
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto Ld8
            G.j0 r1 = r14.f397j
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto Ld8
            r1 = 1065353216(0x3f800000, float:1.0)
            goto Le4
        Ld8:
            m.d r1 = r14.f393f
            java.lang.Object r1 = r1.d()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
        Le4:
            java.lang.Float r2 = r14.f391d
            D1.i.b(r2)
            float r2 = r2.floatValue()
            m.d r3 = r14.f394g
            java.lang.Object r3 = r3.d()
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            r26 = r4
            r27 = r5
            r4 = 1
            float r5 = (float) r4
            float r4 = r5 - r3
            float r4 = r4 * r2
            float r2 = r14.f389b
            float r3 = r3 * r2
            float r21 = r3 + r4
            Y.c r2 = r14.f388a
            D1.i.b(r2)
            long r2 = r2.f3093a
            float r2 = Y.c.d(r2)
            Y.c r3 = r14.f392e
            D1.i.b(r3)
            long r3 = r3.f3093a
            float r3 = Y.c.d(r3)
            m.d r4 = r14.f395h
            java.lang.Object r18 = r4.d()
            java.lang.Number r18 = (java.lang.Number) r18
            float r18 = r18.floatValue()
            float r19 = r5 - r18
            float r19 = r19 * r2
            float r18 = r18 * r3
            float r2 = r18 + r19
            Y.c r3 = r14.f388a
            D1.i.b(r3)
            r28 = r11
            long r11 = r3.f3093a
            float r3 = Y.c.e(r11)
            Y.c r11 = r14.f392e
            D1.i.b(r11)
            long r11 = r11.f3093a
            float r11 = Y.c.e(r11)
            java.lang.Object r4 = r4.d()
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            float r5 = r5 - r4
            float r5 = r5 * r3
            float r4 = r4 * r11
            float r4 = r4 + r5
            long r22 = Y.d.z(r2, r4)
            float r2 = Z.C0218t.d(r7)
            float r2 = r2 * r1
            long r19 = Z.C0218t.b(r2, r7)
            boolean r1 = r14.f390c
            if (r1 == 0) goto L1b8
            long r1 = r0.g()
            float r32 = Y.i.d(r1)
            long r1 = r0.g()
            float r33 = Y.i.b(r1)
            F0.n r1 = r0.f3754e
            long r2 = r1.p()
            Z.p r0 = r1.h()
            r0.h()
            java.lang.Object r0 = r1.f1269b     // Catch: java.lang.Throwable -> L1ac
            A.Z r0 = (A.Z) r0     // Catch: java.lang.Throwable -> L1ac
            java.lang.Object r0 = r0.f81e     // Catch: java.lang.Throwable -> L1ac
            F0.n r0 = (F0.n) r0     // Catch: java.lang.Throwable -> L1ac
            Z.p r29 = r0.h()     // Catch: java.lang.Throwable -> L1ac
            r31 = 0
            r34 = 1
            r30 = 0
            r29.p(r30, r31, r32, r33, r34)     // Catch: java.lang.Throwable -> L1ac
            r24 = 120(0x78, float:1.68E-43)
            r18 = r36
            b0.InterfaceC0275d.Y(r18, r19, r21, r22, r24)     // Catch: java.lang.Throwable -> L1ac
            Z.p r0 = r1.h()
            r0.b()
            r1.A(r2)
            goto L1bf
        L1ac:
            r0 = move-exception
            Z.p r4 = r1.h()
            r4.b()
            r1.A(r2)
            throw r0
        L1b8:
            r24 = 120(0x78, float:1.68E-43)
            r18 = r36
            b0.InterfaceC0275d.Y(r18, r19, r21, r22, r24)
        L1bf:
            r0 = 8
            goto L1ce
        L1c2:
            r15 = r2
            r25 = r3
            r26 = r4
            r27 = r5
            r17 = r8
            r28 = r11
            r0 = r12
        L1ce:
            long r9 = r9 >> r0
            r1 = 1
            int r13 = r13 + r1
            r1 = r35
            r12 = r0
            r2 = r15
            r8 = r17
            r3 = r25
            r4 = r26
            r5 = r27
            r11 = r28
            goto L3b
        L1e1:
            r15 = r2
            r25 = r3
            r26 = r4
            r27 = r5
            r17 = r8
            r0 = r12
            r1 = 1
            r12 = r11
            if (r12 != r0) goto L20a
            r7 = r17
            goto L1fb
        L1f2:
            r15 = r2
            r25 = r3
            r26 = r4
            r27 = r5
            r1 = 1
            r7 = r8
        L1fb:
            if (r7 == r6) goto L20a
            int r8 = r7 + 1
            r1 = r35
            r2 = r15
            r3 = r25
            r4 = r26
            r5 = r27
            goto L21
        L20a:
            return
    }

    @Override // C.y
    public final void z0(q.C0737k r4) {
            r3 = this;
            j.z r0 = r3.f359A
            java.lang.Object r4 = r0.e(r4)
            C.p r4 = (C.p) r4
            if (r4 == 0) goto L2b
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            G.j0 r1 = r4.f398k
            r1.setValue(r0)
            r1.m r0 = r1.C0871m.f7018a
        L13:
            M1.k r1 = r4.f396i
            java.lang.Object r2 = r1.Q()
            java.lang.Object r1 = r1.d0(r2, r0)
            R1.u r2 = M1.AbstractC0157x.f2039d
            if (r1 != r2) goto L22
            goto L2b
        L22:
            R1.u r2 = M1.AbstractC0157x.f2040e
            if (r1 != r2) goto L27
            goto L2b
        L27:
            R1.u r2 = M1.AbstractC0157x.f2041f
            if (r1 == r2) goto L13
        L2b:
            return
    }
}
