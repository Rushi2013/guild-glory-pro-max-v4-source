package k0;
/* renamed from: k0.g  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0399g extends k0.C0400h {

    /* renamed from: b  reason: collision with root package name */
    public final S.p f4434b;

    /* renamed from: c  reason: collision with root package name */
    public final L.m f4435c;

    /* renamed from: d  reason: collision with root package name */
    public final j.m f4436d;

    /* renamed from: e  reason: collision with root package name */
    public q0.Z f4437e;

    /* renamed from: f  reason: collision with root package name */
    public k0.C0401i f4438f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f4439g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f4440h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f4441i;

    public C0399g(S.p r3) {
            r2 = this;
            r0 = 0
            r2.<init>(r0)
            r2.f4434b = r3
            L.m r3 = new L.m
            r0 = 2
            r3.<init>(r0)
            long[] r1 = new long[r0]
            r3.f1890c = r1
            r2.f4435c = r3
            j.m r3 = new j.m
            r3.<init>(r0)
            r2.f4436d = r3
            r3 = 1
            r2.f4440h = r3
            r2.f4441i = r3
            return
    }

    @Override // k0.C0400h
    public final boolean a(j.m r42, o0.InterfaceC0564p r43, y.s r44, boolean r45) {
            r41 = this;
            r0 = r41
            r1 = r42
            r2 = r43
            r3 = r44
            boolean r4 = super.a(r42, r43, r44, r45)
            S.p r5 = r0.f4434b
            boolean r6 = r5.f2873p
            r7 = 1
            if (r6 != 0) goto L14
            return r7
        L14:
            r8 = 0
        L15:
            if (r5 == 0) goto L5f
            boolean r10 = r5 instanceof q0.k0
            r11 = 16
            if (r10 == 0) goto L26
            q0.k0 r5 = (q0.k0) r5
            q0.Z r5 = q0.AbstractC0754f.r(r5, r11)
            r0.f4437e = r5
            goto L5a
        L26:
            int r10 = r5.f2863f
            r10 = r10 & r11
            if (r10 == 0) goto L5a
            boolean r10 = r5 instanceof q0.AbstractC0761m
            if (r10 == 0) goto L5a
            r10 = r5
            q0.m r10 = (q0.AbstractC0761m) r10
            S.p r10 = r10.f6326r
            r9 = 0
        L35:
            if (r10 == 0) goto L57
            int r12 = r10.f2863f
            r12 = r12 & r11
            if (r12 == 0) goto L54
            int r9 = r9 + 1
            if (r9 != r7) goto L42
            r5 = r10
            goto L54
        L42:
            if (r8 != 0) goto L4b
            I.d r8 = new I.d
            S.p[] r12 = new S.p[r11]
            r8.<init>(r12)
        L4b:
            if (r5 == 0) goto L51
            r8.b(r5)
            r5 = 0
        L51:
            r8.b(r10)
        L54:
            S.p r10 = r10.f2866i
            goto L35
        L57:
            if (r9 != r7) goto L5a
            goto L15
        L5a:
            S.p r5 = q0.AbstractC0754f.f(r8)
            goto L15
        L5f:
            int r5 = r42.c()
            r8 = 0
        L64:
            j.m r10 = r0.f4436d
            L.m r11 = r0.f4435c
            if (r8 >= r5) goto L158
            long r12 = r1.a(r8)
            java.lang.Object r14 = r1.d(r8)
            k0.s r14 = (k0.s) r14
            boolean r11 = r11.b(r12)
            if (r11 == 0) goto L148
            long r6 = r14.f4465g
            boolean r11 = Y.c.f(r6)
            if (r11 == 0) goto L148
            r16 = r10
            long r9 = r14.f4461c
            boolean r11 = Y.c.f(r9)
            if (r11 == 0) goto L148
            java.util.ArrayList r11 = new java.util.ArrayList
            java.util.ArrayList r15 = r14.f4469k
            s1.t r17 = s1.t.f7169d
            if (r15 != 0) goto L96
            r15 = r17
        L96:
            int r15 = r15.size()
            r11.<init>(r15)
            java.util.ArrayList r15 = r14.f4469k
            r37 = r5
            if (r15 != 0) goto La5
            r15 = r17
        La5:
            int r5 = r15.size()
            r38 = r4
            r4 = 0
        Lac:
            if (r4 >= r5) goto Lf6
            java.lang.Object r17 = r15.get(r4)
            r18 = r5
            r5 = r17
            k0.d r5 = (k0.C0396d) r5
            r39 = r12
            long r12 = r5.f4425b
            boolean r17 = Y.c.f(r12)
            if (r17 == 0) goto Le3
            r17 = r15
            k0.d r15 = new k0.d
            q0.Z r3 = r0.f4437e
            D1.i.b(r3)
            long r22 = r3.Q0(r2, r12)
            long r12 = r5.f4424a
            r3 = r8
            r26 = r9
            long r8 = r5.f4426c
            r19 = r15
            r20 = r12
            r24 = r8
            r19.<init>(r20, r22, r24)
            r11.add(r15)
            goto Le8
        Le3:
            r3 = r8
            r26 = r9
            r17 = r15
        Le8:
            int r4 = r4 + 1
            r8 = r3
            r15 = r17
            r5 = r18
            r9 = r26
            r12 = r39
            r3 = r44
            goto Lac
        Lf6:
            r3 = r8
            r26 = r9
            r39 = r12
            q0.Z r4 = r0.f4437e
            D1.i.b(r4)
            long r28 = r4.Q0(r2, r6)
            q0.Z r4 = r0.f4437e
            D1.i.b(r4)
            r5 = r26
            long r22 = r4.Q0(r2, r5)
            k0.s r4 = new k0.s
            r17 = r4
            long r5 = r14.f4468j
            r33 = r5
            long r5 = r14.f4470l
            r35 = r5
            long r5 = r14.f4459a
            r18 = r5
            long r5 = r14.f4460b
            r20 = r5
            boolean r5 = r14.f4462d
            r24 = r5
            float r5 = r14.f4463e
            r25 = r5
            long r5 = r14.f4464f
            r26 = r5
            boolean r5 = r14.f4466h
            r30 = r5
            int r5 = r14.f4467i
            r31 = r5
            r32 = r11
            r17.<init>(r18, r20, r22, r24, r25, r26, r28, r30, r31, r32, r33, r35)
            k0.c r5 = r14.f4471m
            r4.f4471m = r5
            r5 = r16
            r6 = r39
            r5.b(r6, r4)
            goto L14d
        L148:
            r38 = r4
            r37 = r5
            r3 = r8
        L14d:
            int r8 = r3 + 1
            r3 = r44
            r5 = r37
            r4 = r38
            r7 = 1
            goto L64
        L158:
            r38 = r4
            r5 = r10
            int r2 = r5.c()
            if (r2 != 0) goto L16b
            r2 = 0
            r11.f1889b = r2
            I.d r1 = r0.f4442a
            r1.g()
            r2 = 1
            return r2
        L16b:
            r2 = 1
            int r3 = r11.f1889b
            int r3 = r3 - r2
        L16f:
            r2 = -1
            if (r2 >= r3) goto L1b9
            java.lang.Object r2 = r11.f1890c
            long[] r2 = (long[]) r2
            r6 = r2[r3]
            boolean r2 = r1.f4274d
            if (r2 == 0) goto L1a7
            int r2 = r1.f4277g
            long[] r4 = r1.f4275e
            java.lang.Object[] r8 = r1.f4276f
            r9 = 0
            r10 = 0
        L184:
            if (r10 >= r2) goto L1a0
            r12 = r8[r10]
            java.lang.Object r13 = j.n.f4278a
            if (r12 == r13) goto L19c
            if (r10 == r9) goto L198
            r13 = r4[r10]
            r4[r9] = r13
            r8[r9] = r12
            r12 = 0
            r8[r10] = r12
            goto L199
        L198:
            r12 = 0
        L199:
            int r9 = r9 + 1
            goto L19d
        L19c:
            r12 = 0
        L19d:
            int r10 = r10 + 1
            goto L184
        L1a0:
            r10 = 0
            r12 = 0
            r1.f4274d = r10
            r1.f4277g = r9
            goto L1a8
        L1a7:
            r12 = 0
        L1a8:
            long[] r2 = r1.f4275e
            int r4 = r1.f4277g
            int r2 = k.AbstractC0389a.b(r2, r4, r6)
            if (r2 < 0) goto L1b3
            goto L1b6
        L1b3:
            r11.c(r3)
        L1b6:
            int r3 = r3 + (-1)
            goto L16f
        L1b9:
            r12 = 0
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = r5.c()
            r1.<init>(r2)
            int r2 = r5.c()
            r3 = 0
        L1c8:
            if (r3 >= r2) goto L1d4
            java.lang.Object r4 = r5.d(r3)
            r1.add(r4)
            int r3 = r3 + 1
            goto L1c8
        L1d4:
            k0.i r2 = new k0.i
            r3 = r44
            r2.<init>(r1, r3)
            int r4 = r1.size()
            r5 = 0
        L1e0:
            if (r5 >= r4) goto L1f5
            java.lang.Object r6 = r1.get(r5)
            r7 = r6
            k0.s r7 = (k0.s) r7
            long r7 = r7.f4459a
            boolean r7 = r3.m(r7)
            if (r7 == 0) goto L1f2
            goto L1f6
        L1f2:
            int r5 = r5 + 1
            goto L1e0
        L1f5:
            r6 = r12
        L1f6:
            k0.s r6 = (k0.s) r6
            r1 = 3
            if (r6 == 0) goto L26a
            boolean r3 = r6.f4462d
            if (r45 != 0) goto L204
            r4 = 0
            r0.f4440h = r4
        L202:
            r6 = 1
            goto L21e
        L204:
            r4 = 0
            boolean r5 = r0.f4440h
            if (r5 != 0) goto L202
            if (r3 != 0) goto L20f
            boolean r5 = r6.f4466h
            if (r5 == 0) goto L202
        L20f:
            q0.Z r5 = r0.f4437e
            D1.i.b(r5)
            long r7 = r5.f5241f
            boolean r5 = k0.q.f(r6, r7)
            r6 = 1
            r5 = r5 ^ r6
            r0.f4440h = r5
        L21e:
            boolean r5 = r0.f4440h
            boolean r7 = r0.f4439g
            r8 = 5
            r9 = 4
            if (r5 == r7) goto L246
            int r5 = r2.f4445c
            boolean r5 = k0.q.d(r5, r1)
            if (r5 != 0) goto L23e
            int r5 = r2.f4445c
            boolean r5 = k0.q.d(r5, r9)
            if (r5 != 0) goto L23e
            int r5 = r2.f4445c
            boolean r5 = k0.q.d(r5, r8)
            if (r5 == 0) goto L246
        L23e:
            boolean r3 = r0.f4440h
            if (r3 == 0) goto L243
            r8 = r9
        L243:
            r2.f4445c = r8
            goto L26c
        L246:
            int r5 = r2.f4445c
            boolean r5 = k0.q.d(r5, r9)
            if (r5 == 0) goto L259
            boolean r5 = r0.f4439g
            if (r5 == 0) goto L259
            boolean r5 = r0.f4441i
            if (r5 != 0) goto L259
            r2.f4445c = r1
            goto L26c
        L259:
            int r5 = r2.f4445c
            boolean r5 = k0.q.d(r5, r8)
            if (r5 == 0) goto L26c
            boolean r5 = r0.f4440h
            if (r5 == 0) goto L26c
            if (r3 == 0) goto L26c
            r2.f4445c = r1
            goto L26c
        L26a:
            r4 = 0
            r6 = 1
        L26c:
            if (r38 != 0) goto L2ac
            int r3 = r2.f4445c
            boolean r1 = k0.q.d(r3, r1)
            if (r1 == 0) goto L2ac
            k0.i r1 = r0.f4438f
            if (r1 == 0) goto L2ac
            java.lang.Object r1 = r1.f4443a
            int r3 = r1.size()
            java.lang.Object r5 = r2.f4443a
            int r7 = r5.size()
            if (r3 == r7) goto L289
            goto L2ac
        L289:
            int r3 = r5.size()
            r7 = r4
        L28e:
            if (r7 >= r3) goto L2aa
            java.lang.Object r8 = r1.get(r7)
            k0.s r8 = (k0.s) r8
            java.lang.Object r9 = r5.get(r7)
            k0.s r9 = (k0.s) r9
            long r10 = r8.f4461c
            long r8 = r9.f4461c
            boolean r8 = Y.c.b(r10, r8)
            if (r8 != 0) goto L2a7
            goto L2ac
        L2a7:
            int r7 = r7 + 1
            goto L28e
        L2aa:
            r7 = r4
            goto L2ad
        L2ac:
            r7 = r6
        L2ad:
            r0.f4438f = r2
            return r7
    }

    @Override // k0.C0400h
    public final void c(y.s r14) {
            r13 = this;
            super.c(r14)
            k0.i r0 = r13.f4438f
            if (r0 != 0) goto L8
            return
        L8:
            boolean r1 = r13.f4440h
            r13.f4439g = r1
            java.lang.Object r1 = r0.f4443a
            int r2 = r1.size()
            r3 = 0
            r4 = r3
        L14:
            if (r4 >= r2) goto L49
            java.lang.Object r5 = r1.get(r4)
            k0.s r5 = (k0.s) r5
            boolean r6 = r5.f4462d
            long r7 = r5.f4459a
            boolean r5 = r14.m(r7)
            boolean r9 = r13.f4440h
            if (r6 != 0) goto L2a
            if (r5 == 0) goto L2e
        L2a:
            if (r6 != 0) goto L46
            if (r9 != 0) goto L46
        L2e:
            L.m r5 = r13.f4435c
            int r6 = r5.f1889b
            r9 = r3
        L33:
            if (r9 >= r6) goto L46
            java.lang.Object r10 = r5.f1890c
            long[] r10 = (long[]) r10
            r11 = r10[r9]
            int r10 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r10 != 0) goto L43
            r5.c(r9)
            goto L46
        L43:
            int r9 = r9 + 1
            goto L33
        L46:
            int r4 = r4 + 1
            goto L14
        L49:
            r13.f4440h = r3
            int r14 = r0.f4445c
            r0 = 5
            boolean r14 = k0.q.d(r14, r0)
            r13.f4441i = r14
            return
    }

    public final void f() {
            r9 = this;
            I.d r0 = r9.f4442a
            int r1 = r0.f1755f
            r2 = 1
            r3 = 0
            if (r1 <= 0) goto L15
            java.lang.Object[] r0 = r0.f1753d
            r4 = r3
        Lb:
            r5 = r0[r4]
            k0.g r5 = (k0.C0399g) r5
            r5.f()
            int r4 = r4 + r2
            if (r4 < r1) goto Lb
        L15:
            r0 = 0
            S.p r1 = r9.f4434b
            r4 = r0
        L19:
            if (r1 == 0) goto L60
            boolean r5 = r1 instanceof q0.k0
            if (r5 == 0) goto L25
            q0.k0 r1 = (q0.k0) r1
            r1.N()
            goto L5b
        L25:
            int r5 = r1.f2863f
            r6 = 16
            r5 = r5 & r6
            if (r5 == 0) goto L5b
            boolean r5 = r1 instanceof q0.AbstractC0761m
            if (r5 == 0) goto L5b
            r5 = r1
            q0.m r5 = (q0.AbstractC0761m) r5
            S.p r5 = r5.f6326r
            r7 = r3
        L36:
            if (r5 == 0) goto L58
            int r8 = r5.f2863f
            r8 = r8 & r6
            if (r8 == 0) goto L55
            int r7 = r7 + 1
            if (r7 != r2) goto L43
            r1 = r5
            goto L55
        L43:
            if (r4 != 0) goto L4c
            I.d r4 = new I.d
            S.p[] r8 = new S.p[r6]
            r4.<init>(r8)
        L4c:
            if (r1 == 0) goto L52
            r4.b(r1)
            r1 = r0
        L52:
            r4.b(r5)
        L55:
            S.p r5 = r5.f2866i
            goto L36
        L58:
            if (r7 != r2) goto L5b
            goto L19
        L5b:
            S.p r1 = q0.AbstractC0754f.f(r4)
            goto L19
        L60:
            return
    }

    public final boolean g(y.s r15) {
            r14 = this;
            j.m r0 = r14.f4436d
            int r1 = r0.c()
            r2 = 0
            r3 = 1
            if (r1 != 0) goto Lc
            r1 = r3
            goto Ld
        Lc:
            r1 = r2
        Ld:
            r4 = 0
            if (r1 == 0) goto L13
        L10:
            r3 = r2
            goto L88
        L13:
            S.p r1 = r14.f4434b
            boolean r5 = r1.f2873p
            if (r5 != 0) goto L1a
            goto L10
        L1a:
            k0.i r5 = r14.f4438f
            D1.i.b(r5)
            q0.Z r6 = r14.f4437e
            D1.i.b(r6)
            long r6 = r6.f5241f
            r8 = r1
            r9 = r4
        L28:
            if (r8 == 0) goto L71
            boolean r10 = r8 instanceof q0.k0
            if (r10 == 0) goto L36
            q0.k0 r8 = (q0.k0) r8
            k0.j r10 = k0.EnumC0402j.f4448f
            r8.W(r5, r10, r6)
            goto L6c
        L36:
            int r10 = r8.f2863f
            r11 = 16
            r10 = r10 & r11
            if (r10 == 0) goto L6c
            boolean r10 = r8 instanceof q0.AbstractC0761m
            if (r10 == 0) goto L6c
            r10 = r8
            q0.m r10 = (q0.AbstractC0761m) r10
            S.p r10 = r10.f6326r
            r12 = r2
        L47:
            if (r10 == 0) goto L69
            int r13 = r10.f2863f
            r13 = r13 & r11
            if (r13 == 0) goto L66
            int r12 = r12 + 1
            if (r12 != r3) goto L54
            r8 = r10
            goto L66
        L54:
            if (r9 != 0) goto L5d
            I.d r9 = new I.d
            S.p[] r13 = new S.p[r11]
            r9.<init>(r13)
        L5d:
            if (r8 == 0) goto L63
            r9.b(r8)
            r8 = r4
        L63:
            r9.b(r10)
        L66:
            S.p r10 = r10.f2866i
            goto L47
        L69:
            if (r12 != r3) goto L6c
            goto L28
        L6c:
            S.p r8 = q0.AbstractC0754f.f(r9)
            goto L28
        L71:
            boolean r1 = r1.f2873p
            if (r1 == 0) goto L88
            I.d r1 = r14.f4442a
            int r5 = r1.f1755f
            if (r5 <= 0) goto L88
            java.lang.Object[] r1 = r1.f1753d
            r6 = r2
        L7e:
            r7 = r1[r6]
            k0.g r7 = (k0.C0399g) r7
            r7.g(r15)
            int r6 = r6 + r3
            if (r6 < r5) goto L7e
        L88:
            r14.c(r15)
            int r15 = r0.f4277g
            java.lang.Object[] r1 = r0.f4276f
            r5 = r2
        L90:
            if (r5 >= r15) goto L97
            r1[r5] = r4
            int r5 = r5 + 1
            goto L90
        L97:
            r0.f4277g = r2
            r0.f4274d = r2
            r14.f4437e = r4
            return r3
    }

    public final boolean h(y.s r14, boolean r15) {
            r13 = this;
            j.m r0 = r13.f4436d
            int r0 = r0.c()
            r1 = 0
            r2 = 1
            if (r0 != 0) goto Lc
            r0 = r2
            goto Ld
        Lc:
            r0 = r1
        Ld:
            if (r0 == 0) goto L11
            goto Lda
        L11:
            S.p r0 = r13.f4434b
            boolean r3 = r0.f2873p
            if (r3 != 0) goto L19
            goto Lda
        L19:
            k0.i r3 = r13.f4438f
            D1.i.b(r3)
            q0.Z r4 = r13.f4437e
            D1.i.b(r4)
            long r4 = r4.f5241f
            r6 = 0
            r7 = r0
            r8 = r6
        L28:
            r9 = 16
            if (r7 == 0) goto L71
            boolean r10 = r7 instanceof q0.k0
            if (r10 == 0) goto L38
            q0.k0 r7 = (q0.k0) r7
            k0.j r9 = k0.EnumC0402j.f4446d
            r7.W(r3, r9, r4)
            goto L6c
        L38:
            int r10 = r7.f2863f
            r10 = r10 & r9
            if (r10 == 0) goto L6c
            boolean r10 = r7 instanceof q0.AbstractC0761m
            if (r10 == 0) goto L6c
            r10 = r7
            q0.m r10 = (q0.AbstractC0761m) r10
            S.p r10 = r10.f6326r
            r11 = r1
        L47:
            if (r10 == 0) goto L69
            int r12 = r10.f2863f
            r12 = r12 & r9
            if (r12 == 0) goto L66
            int r11 = r11 + 1
            if (r11 != r2) goto L54
            r7 = r10
            goto L66
        L54:
            if (r8 != 0) goto L5d
            I.d r8 = new I.d
            S.p[] r12 = new S.p[r9]
            r8.<init>(r12)
        L5d:
            if (r7 == 0) goto L63
            r8.b(r7)
            r7 = r6
        L63:
            r8.b(r10)
        L66:
            S.p r10 = r10.f2866i
            goto L47
        L69:
            if (r11 != r2) goto L6c
            goto L28
        L6c:
            S.p r7 = q0.AbstractC0754f.f(r8)
            goto L28
        L71:
            boolean r7 = r0.f2873p
            if (r7 == 0) goto L8d
            I.d r7 = r13.f4442a
            int r8 = r7.f1755f
            if (r8 <= 0) goto L8d
            java.lang.Object[] r7 = r7.f1753d
            r10 = r1
        L7e:
            r11 = r7[r10]
            k0.g r11 = (k0.C0399g) r11
            q0.Z r12 = r13.f4437e
            D1.i.b(r12)
            r11.h(r14, r15)
            int r10 = r10 + r2
            if (r10 < r8) goto L7e
        L8d:
            boolean r14 = r0.f2873p
            if (r14 == 0) goto Ld9
            r14 = r6
        L92:
            if (r0 == 0) goto Ld9
            boolean r15 = r0 instanceof q0.k0
            if (r15 == 0) goto La0
            q0.k0 r0 = (q0.k0) r0
            k0.j r15 = k0.EnumC0402j.f4447e
            r0.W(r3, r15, r4)
            goto Ld4
        La0:
            int r15 = r0.f2863f
            r15 = r15 & r9
            if (r15 == 0) goto Ld4
            boolean r15 = r0 instanceof q0.AbstractC0761m
            if (r15 == 0) goto Ld4
            r15 = r0
            q0.m r15 = (q0.AbstractC0761m) r15
            S.p r15 = r15.f6326r
            r7 = r1
        Laf:
            if (r15 == 0) goto Ld1
            int r8 = r15.f2863f
            r8 = r8 & r9
            if (r8 == 0) goto Lce
            int r7 = r7 + 1
            if (r7 != r2) goto Lbc
            r0 = r15
            goto Lce
        Lbc:
            if (r14 != 0) goto Lc5
            I.d r14 = new I.d
            S.p[] r8 = new S.p[r9]
            r14.<init>(r8)
        Lc5:
            if (r0 == 0) goto Lcb
            r14.b(r0)
            r0 = r6
        Lcb:
            r14.b(r15)
        Lce:
            S.p r15 = r15.f2866i
            goto Laf
        Ld1:
            if (r7 != r2) goto Ld4
            goto L92
        Ld4:
            S.p r0 = q0.AbstractC0754f.f(r14)
            goto L92
        Ld9:
            r1 = r2
        Lda:
            return r1
    }

    public final void i(long r9, j.x r11) {
            r8 = this;
            L.m r0 = r8.f4435c
            boolean r1 = r0.b(r9)
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L53
            java.lang.Object[] r1 = r11.f4329a
            int r4 = r11.f4330b
            r5 = r2
        Lf:
            if (r5 >= r4) goto L1d
            r6 = r1[r5]
            boolean r6 = r8.equals(r6)
            if (r6 == 0) goto L1a
            goto L1e
        L1a:
            int r5 = r5 + 1
            goto Lf
        L1d:
            r5 = -1
        L1e:
            if (r5 < 0) goto L22
            r1 = r3
            goto L23
        L22:
            r1 = r2
        L23:
            if (r1 != 0) goto L53
            int r1 = r0.f1889b
            r4 = r2
        L28:
            if (r4 >= r1) goto L3b
            java.lang.Object r5 = r0.f1890c
            long[] r5 = (long[]) r5
            r6 = r5[r4]
            int r5 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r5 != 0) goto L38
            r0.c(r4)
            goto L3b
        L38:
            int r4 = r4 + 1
            goto L28
        L3b:
            j.m r0 = r8.f4436d
            long[] r1 = r0.f4275e
            int r4 = r0.f4277g
            int r1 = k.AbstractC0389a.b(r1, r4, r9)
            if (r1 < 0) goto L53
            java.lang.Object[] r4 = r0.f4276f
            r5 = r4[r1]
            java.lang.Object r6 = j.n.f4278a
            if (r5 == r6) goto L53
            r4[r1] = r6
            r0.f4274d = r3
        L53:
            I.d r0 = r8.f4442a
            int r1 = r0.f1755f
            if (r1 <= 0) goto L65
            java.lang.Object[] r0 = r0.f1753d
        L5b:
            r4 = r0[r2]
            k0.g r4 = (k0.C0399g) r4
            r4.i(r9, r11)
            int r2 = r2 + r3
            if (r2 < r1) goto L5b
        L65:
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Node(pointerInputFilter="
            r0.<init>(r1)
            S.p r1 = r2.f4434b
            r0.append(r1)
            java.lang.String r1 = ", children="
            r0.append(r1)
            I.d r1 = r2.f4442a
            r0.append(r1)
            java.lang.String r1 = ", pointerIds="
            r0.append(r1)
            L.m r1 = r2.f4435c
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
