package C;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class F {

    /* renamed from: a  reason: collision with root package name */
    public boolean f331a;

    /* renamed from: b  reason: collision with root package name */
    public java.lang.Object f332b;

    /* renamed from: c  reason: collision with root package name */
    public java.lang.Object f333c;

    /* renamed from: d  reason: collision with root package name */
    public java.lang.Object f334d;

    /* renamed from: e  reason: collision with root package name */
    public java.lang.Object f335e;

    public F(kotlin.jvm.functions.Function0 r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.f331a = r2
            D1.j r1 = (D1.j) r1
            r0.f332b = r1
            m.d r1 = m.AbstractC0455e.a()
            r0.f333c = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.f334d = r1
            return
    }

    public void a(q0.C0745F r12, float r13, long r14) {
            r11 = this;
            java.lang.Object r0 = r11.f333c
            m.d r0 = (m.C0454d) r0
            java.lang.Object r0 = r0.d()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            r1 = 0
            int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r1 <= 0) goto L75
            long r3 = Z.C0218t.b(r0, r14)
            boolean r14 = r11.f331a
            if (r14 == 0) goto L6c
            b0.b r14 = r12.f6130d
            long r0 = r14.g()
            float r8 = Y.i.d(r0)
            long r0 = r14.g()
            float r9 = Y.i.b(r0)
            F0.n r14 = r14.f3754e
            long r0 = r14.p()
            Z.p r15 = r14.h()
            r15.h()
            java.lang.Object r15 = r14.f1269b     // Catch: java.lang.Throwable -> L60
            A.Z r15 = (A.Z) r15     // Catch: java.lang.Throwable -> L60
            java.lang.Object r15 = r15.f81e     // Catch: java.lang.Throwable -> L60
            F0.n r15 = (F0.n) r15     // Catch: java.lang.Throwable -> L60
            Z.p r5 = r15.h()     // Catch: java.lang.Throwable -> L60
            r6 = 0
            r7 = 0
            r10 = 1
            r5.p(r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L60
            r8 = 124(0x7c, float:1.74E-43)
            r6 = 0
            r2 = r12
            r5 = r13
            b0.InterfaceC0275d.Y(r2, r3, r5, r6, r8)     // Catch: java.lang.Throwable -> L60
            Z.p r12 = r14.h()
            r12.b()
            r14.A(r0)
            goto L75
        L60:
            r12 = move-exception
            Z.p r13 = r14.h()
            r13.b()
            r14.A(r0)
            throw r12
        L6c:
            r8 = 124(0x7c, float:1.74E-43)
            r6 = 0
            r2 = r12
            r5 = r13
            b0.InterfaceC0275d.Y(r2, r3, r5, r6, r8)
        L75:
            return
    }

    public void b(q.InterfaceC0734h r8, M1.InterfaceC0156w r9) {
            r7 = this;
            boolean r0 = r8 instanceof q.C0732f
            java.lang.Object r1 = r7.f334d
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            if (r0 == 0) goto Lc
            r1.add(r8)
            goto L4f
        Lc:
            boolean r2 = r8 instanceof q.C0733g
            if (r2 == 0) goto L19
            r2 = r8
            q.g r2 = (q.C0733g) r2
            q.f r2 = r2.f6081a
            r1.remove(r2)
            goto L4f
        L19:
            boolean r2 = r8 instanceof q.C0730d
            if (r2 == 0) goto L21
            r1.add(r8)
            goto L4f
        L21:
            boolean r2 = r8 instanceof q.C0731e
            if (r2 == 0) goto L2e
            r2 = r8
            q.e r2 = (q.C0731e) r2
            q.d r2 = r2.f6080a
            r1.remove(r2)
            goto L4f
        L2e:
            boolean r2 = r8 instanceof q.C0728b
            if (r2 == 0) goto L36
            r1.add(r8)
            goto L4f
        L36:
            boolean r2 = r8 instanceof q.C0729c
            if (r2 == 0) goto L43
            r2 = r8
            q.c r2 = (q.C0729c) r2
            q.b r2 = r2.f6079a
            r1.remove(r2)
            goto L4f
        L43:
            boolean r2 = r8 instanceof q.C0727a
            if (r2 == 0) goto Ld6
            r2 = r8
            q.a r2 = (q.C0727a) r2
            q.b r2 = r2.f6078a
            r1.remove(r2)
        L4f:
            java.lang.Object r1 = s1.l.W(r1)
            q.h r1 = (q.InterfaceC0734h) r1
            java.lang.Object r2 = r7.f335e
            q.h r2 = (q.InterfaceC0734h) r2
            boolean r2 = D1.i.a(r2, r1)
            if (r2 != 0) goto Ld6
            r2 = 3
            r3 = 0
            r4 = 0
            if (r1 == 0) goto Lad
            java.lang.Object r5 = r7.f332b
            D1.j r5 = (D1.j) r5
            java.lang.Object r5 = r5.invoke()
            C.h r5 = (C.C0045h) r5
            if (r0 == 0) goto L73
            float r8 = r5.f370c
            goto L82
        L73:
            boolean r0 = r8 instanceof q.C0730d
            if (r0 == 0) goto L7a
            float r8 = r5.f369b
            goto L82
        L7a:
            boolean r8 = r8 instanceof q.C0728b
            if (r8 == 0) goto L81
            float r8 = r5.f368a
            goto L82
        L81:
            r8 = 0
        L82:
            m.m0 r0 = C.w.f416a
            boolean r0 = r1 instanceof q.C0732f
            m.m0 r5 = C.w.f416a
            if (r0 == 0) goto L8b
            goto La4
        L8b:
            boolean r0 = r1 instanceof q.C0730d
            r6 = 45
            if (r0 == 0) goto L99
            m.m0 r5 = new m.m0
            A.s r0 = m.AbstractC0473x.f4932c
            r5.<init>(r6, r4, r0)
            goto La4
        L99:
            boolean r0 = r1 instanceof q.C0728b
            if (r0 == 0) goto La4
            m.m0 r5 = new m.m0
            A.s r0 = m.AbstractC0473x.f4932c
            r5.<init>(r6, r4, r0)
        La4:
            C.D r0 = new C.D
            r0.<init>(r7, r8, r5, r3)
            M1.AbstractC0157x.p(r9, r3, r4, r0, r2)
            goto Ld4
        Lad:
            java.lang.Object r8 = r7.f335e
            q.h r8 = (q.InterfaceC0734h) r8
            m.m0 r0 = C.w.f416a
            boolean r0 = r8 instanceof q.C0732f
            m.m0 r5 = C.w.f416a
            if (r0 == 0) goto Lba
            goto Lcc
        Lba:
            boolean r0 = r8 instanceof q.C0730d
            if (r0 == 0) goto Lbf
            goto Lcc
        Lbf:
            boolean r8 = r8 instanceof q.C0728b
            if (r8 == 0) goto Lcc
            m.m0 r5 = new m.m0
            A.s r8 = m.AbstractC0473x.f4932c
            r0 = 150(0x96, float:2.1E-43)
            r5.<init>(r0, r4, r8)
        Lcc:
            C.E r8 = new C.E
            r8.<init>(r7, r5, r3)
            M1.AbstractC0157x.p(r9, r3, r4, r8, r2)
        Ld4:
            r7.f335e = r1
        Ld6:
            return
    }

    public int c(y.s r19, r0.C0851w r20, boolean r21) {
            r18 = this;
            r1 = r18
            java.lang.Object r0 = r1.f335e
            q0.r r0 = (q0.r) r0
            boolean r2 = r1.f331a
            r3 = 0
            if (r2 == 0) goto Lc
            return r3
        Lc:
            r2 = 1
            r1.f331a = r2     // Catch: java.lang.Throwable -> L3a
            java.lang.Object r4 = r1.f334d     // Catch: java.lang.Throwable -> L3a
            A.Z r4 = (A.Z) r4     // Catch: java.lang.Throwable -> L3a
            r5 = r19
            r6 = r20
            y.s r4 = r4.w(r5, r6)     // Catch: java.lang.Throwable -> L3a
            java.lang.Object r5 = r4.f7949e
            j.m r5 = (j.m) r5
            int r6 = r5.c()     // Catch: java.lang.Throwable -> L3a
            r7 = r3
        L24:
            if (r7 >= r6) goto L3d
            java.lang.Object r8 = r5.d(r7)     // Catch: java.lang.Throwable -> L3a
            k0.s r8 = (k0.s) r8     // Catch: java.lang.Throwable -> L3a
            boolean r9 = r8.f4462d     // Catch: java.lang.Throwable -> L3a
            if (r9 != 0) goto L38
            boolean r8 = r8.f4466h     // Catch: java.lang.Throwable -> L3a
            if (r8 == 0) goto L35
            goto L38
        L35:
            int r7 = r7 + 1
            goto L24
        L38:
            r6 = r3
            goto L3e
        L3a:
            r0 = move-exception
            goto Lb9
        L3d:
            r6 = r2
        L3e:
            int r7 = r5.c()     // Catch: java.lang.Throwable -> L3a
            r8 = r3
        L43:
            java.lang.Object r9 = r1.f333c
            F0.n r9 = (F0.n) r9
            if (r8 >= r7) goto L83
            java.lang.Object r10 = r5.d(r8)     // Catch: java.lang.Throwable -> L3a
            k0.s r10 = (k0.s) r10     // Catch: java.lang.Throwable -> L3a
            if (r6 != 0) goto L57
            boolean r11 = k0.q.a(r10)     // Catch: java.lang.Throwable -> L3a
            if (r11 == 0) goto L80
        L57:
            int r11 = r10.f4467i     // Catch: java.lang.Throwable -> L3a
            boolean r16 = k0.q.e(r11, r2)     // Catch: java.lang.Throwable -> L3a
            java.lang.Object r11 = r1.f332b     // Catch: java.lang.Throwable -> L3a
            r12 = r11
            q0.D r12 = (q0.C0743D) r12     // Catch: java.lang.Throwable -> L3a
            long r13 = r10.f4461c     // Catch: java.lang.Throwable -> L3a
            java.lang.Object r11 = r1.f335e     // Catch: java.lang.Throwable -> L3a
            r15 = r11
            q0.r r15 = (q0.r) r15     // Catch: java.lang.Throwable -> L3a
            r17 = 1
            r12.w(r13, r15, r16, r17)     // Catch: java.lang.Throwable -> L3a
            boolean r11 = r0.isEmpty()     // Catch: java.lang.Throwable -> L3a
            if (r11 != 0) goto L80
            long r11 = r10.f4459a     // Catch: java.lang.Throwable -> L3a
            boolean r10 = k0.q.a(r10)     // Catch: java.lang.Throwable -> L3a
            r9.a(r11, r0, r10)     // Catch: java.lang.Throwable -> L3a
            r0.clear()     // Catch: java.lang.Throwable -> L3a
        L80:
            int r8 = r8 + 1
            goto L43
        L83:
            java.lang.Object r0 = r9.f1268a     // Catch: java.lang.Throwable -> L3a
            k0.h r0 = (k0.C0400h) r0     // Catch: java.lang.Throwable -> L3a
            r0.d()     // Catch: java.lang.Throwable -> L3a
            r0 = r21
            boolean r0 = r9.c(r4, r0)     // Catch: java.lang.Throwable -> L3a
            int r4 = r5.c()     // Catch: java.lang.Throwable -> L3a
            r6 = r3
        L95:
            if (r6 >= r4) goto Lb4
            java.lang.Object r7 = r5.d(r6)     // Catch: java.lang.Throwable -> L3a
            k0.s r7 = (k0.s) r7     // Catch: java.lang.Throwable -> L3a
            long r8 = k0.q.h(r7, r2)     // Catch: java.lang.Throwable -> L3a
            r10 = 0
            boolean r8 = Y.c.b(r8, r10)     // Catch: java.lang.Throwable -> L3a
            if (r8 != 0) goto Lb1
            boolean r7 = r7.b()     // Catch: java.lang.Throwable -> L3a
            if (r7 == 0) goto Lb1
            r2 = 2
            goto Lb5
        Lb1:
            int r6 = r6 + 1
            goto L95
        Lb4:
            r2 = r3
        Lb5:
            r0 = r0 | r2
            r1.f331a = r3
            return r0
        Lb9:
            r1.f331a = r3
            throw r0
    }

    public void d() {
            r6 = this;
            boolean r0 = r6.f331a
            if (r0 != 0) goto L42
            java.lang.Object r0 = r6.f334d
            A.Z r0 = (A.Z) r0
            java.lang.Object r0 = r0.f81e
            j.m r0 = (j.m) r0
            int r1 = r0.f4277g
            java.lang.Object[] r2 = r0.f4276f
            r3 = 0
            r4 = r3
        L12:
            if (r4 >= r1) goto L1a
            r5 = 0
            r2[r4] = r5
            int r4 = r4 + 1
            goto L12
        L1a:
            r0.f4277g = r3
            r0.f4274d = r3
            java.lang.Object r0 = r6.f333c
            F0.n r0 = (F0.n) r0
            java.lang.Object r1 = r0.f1268a
            k0.h r1 = (k0.C0400h) r1
            I.d r1 = r1.f4442a
            int r2 = r1.f1755f
            if (r2 <= 0) goto L39
            java.lang.Object[] r1 = r1.f1753d
        L2e:
            r4 = r1[r3]
            k0.g r4 = (k0.C0399g) r4
            r4.f()
            int r3 = r3 + 1
            if (r3 < r2) goto L2e
        L39:
            java.lang.Object r0 = r0.f1268a
            k0.h r0 = (k0.C0400h) r0
            I.d r0 = r0.f4442a
            r0.g()
        L42:
            return
    }

    public void e(int r4, int r5) {
            r3 = this;
            float r0 = (float) r4
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 < 0) goto L35
            java.lang.Object r0 = r3.f332b
            G.g0 r0 = (G.C0096g0) r0
            r0.h(r4)
            java.lang.Object r0 = r3.f335e
            t.v r0 = (t.v) r0
            int r1 = r0.f7280e
            if (r4 == r1) goto L2d
            r0.f7280e = r4
            int r4 = r4 / 30
            int r4 = r4 * 30
            int r1 = r4 + (-100)
            r2 = 0
            int r1 = java.lang.Math.max(r1, r2)
            int r4 = r4 + 130
            I1.d r4 = a.AbstractC0220a.O(r1, r4)
            G.j0 r0 = r0.f7279d
            r0.setValue(r4)
        L2d:
            java.lang.Object r4 = r3.f333c
            G.g0 r4 = (G.C0096g0) r4
            r4.h(r5)
            return
        L35:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "Index should be non-negative ("
            r5.<init>(r0)
            r5.append(r4)
            r4 = 41
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r4 = r4.toString()
            r5.<init>(r4)
            throw r5
    }
}
