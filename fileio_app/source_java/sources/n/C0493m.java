package n;
/* renamed from: n.m  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0493m implements n.c0 {

    /* renamed from: d  reason: collision with root package name */
    public Y.c f5058d;

    /* renamed from: e  reason: collision with root package name */
    public final n.C0505z f5059e;

    /* renamed from: f  reason: collision with root package name */
    public final G.C0102j0 f5060f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f5061g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f5062h;

    /* renamed from: i  reason: collision with root package name */
    public long f5063i;

    /* renamed from: j  reason: collision with root package name */
    public k0.r f5064j;

    /* renamed from: k  reason: collision with root package name */
    public final S.q f5065k;

    public C0493m(android.content.Context r5, n.a0 r6) {
            r4 = this;
            r4.<init>()
            n.z r0 = new n.z
            long r1 = r6.f5009a
            int r1 = Z.J.B(r1)
            r0.<init>(r5, r1)
            r4.f5059e = r0
            r1.m r5 = r1.C0871m.f7018a
            G.W r1 = G.W.f1426f
            G.j0 r1 = G.C0089d.J(r5, r1)
            r4.f5060f = r1
            r1 = 1
            r4.f5061g = r1
            r1 = 0
            r4.f5063i = r1
            S.n r1 = S.n.f2860a
            n.l r2 = new n.l
            r3 = 0
            r2.<init>(r4, r3)
            S.q r5 = k0.w.a(r1, r5, r2)
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 31
            if (r1 < r2) goto L39
            n.y r6 = new n.y
            r6.<init>(r4, r0)
            goto L3f
        L39:
            n.y r1 = new n.y
            r1.<init>(r4, r0, r6)
            r6 = r1
        L3f:
            S.q r5 = r5.i(r6)
            r4.f5065k = r5
            return
    }

    @Override // n.c0
    public final S.q a() {
            r1 = this;
            S.q r0 = r1.f5065k
            return r0
    }

    public final void b() {
            r5 = this;
            n.z r0 = r5.f5059e
            android.widget.EdgeEffect r1 = r0.f5138d
            r2 = 0
            if (r1 == 0) goto Lf
            r1.onRelease()
            boolean r1 = r1.isFinished()
            goto L10
        Lf:
            r1 = r2
        L10:
            android.widget.EdgeEffect r3 = r0.f5139e
            r4 = 1
            if (r3 == 0) goto L24
            r3.onRelease()
            boolean r3 = r3.isFinished()
            if (r3 != 0) goto L23
            if (r1 == 0) goto L21
            goto L23
        L21:
            r1 = r2
            goto L24
        L23:
            r1 = r4
        L24:
            android.widget.EdgeEffect r3 = r0.f5140f
            if (r3 == 0) goto L37
            r3.onRelease()
            boolean r3 = r3.isFinished()
            if (r3 != 0) goto L36
            if (r1 == 0) goto L34
            goto L36
        L34:
            r1 = r2
            goto L37
        L36:
            r1 = r4
        L37:
            android.widget.EdgeEffect r0 = r0.f5141g
            if (r0 == 0) goto L48
            r0.onRelease()
            boolean r0 = r0.isFinished()
            if (r0 != 0) goto L46
            if (r1 == 0) goto L47
        L46:
            r2 = r4
        L47:
            r1 = r2
        L48:
            if (r1 == 0) goto L4d
            r5.g()
        L4d:
            return
    }

    @Override // n.c0
    public final java.lang.Object c(long r18, p.C0669s0 r20, v1.d r21) {
            r17 = this;
            r0 = r17
            r1 = r18
            r3 = r20
            r4 = r21
            boolean r5 = r4 instanceof n.C0490j
            if (r5 == 0) goto L1b
            r5 = r4
            n.j r5 = (n.C0490j) r5
            int r6 = r5.f5045k
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            r8 = r6 & r7
            if (r8 == 0) goto L1b
            int r6 = r6 - r7
            r5.f5045k = r6
            goto L22
        L1b:
            n.j r5 = new n.j
            x1.c r4 = (x1.c) r4
            r5.<init>(r0, r4)
        L22:
            java.lang.Object r4 = r5.f5043i
            w1.a r6 = w1.a.f7763d
            int r7 = r5.f5045k
            r1.m r8 = r1.C0871m.f7018a
            r11 = 2
            r12 = 1
            r13 = 31
            r14 = 0
            if (r7 == 0) goto L4a
            if (r7 == r12) goto L46
            if (r7 != r11) goto L3e
            long r1 = r5.f5042h
            n.m r3 = r5.f5041g
            Y.d.o0(r4)
            goto L165
        L3e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L46:
            Y.d.o0(r4)
            goto L6a
        L4a:
            Y.d.o0(r4)
            long r9 = r0.f5063i
            boolean r4 = Y.i.e(r9)
            if (r4 == 0) goto L6b
            r5.f5045k = r12
            r20.getClass()
            p.s0 r4 = new p.s0
            p.u0 r3 = r3.f5861k
            r4.<init>(r3, r5)
            r4.f5860j = r1
            java.lang.Object r1 = r4.d(r8)
            if (r1 != r6) goto L6a
            return r6
        L6a:
            return r8
        L6b:
            float r4 = L0.o.b(r18)
            int r4 = (r4 > r14 ? 1 : (r4 == r14 ? 0 : -1))
            n.z r7 = r0.f5059e
            if (r4 <= 0) goto L9f
            android.widget.EdgeEffect r4 = r7.f5140f
            boolean r4 = n.C0505z.g(r4)
            if (r4 == 0) goto L9f
            android.widget.EdgeEffect r4 = r7.c()
            float r9 = L0.o.b(r18)
            int r9 = F1.a.a0(r9)
            int r10 = android.os.Build.VERSION.SDK_INT
            if (r10 < r13) goto L91
            r4.onAbsorb(r9)
            goto L9a
        L91:
            boolean r10 = r4.isFinished()
            if (r10 == 0) goto L9a
            r4.onAbsorb(r9)
        L9a:
            float r4 = L0.o.b(r18)
            goto Ld3
        L9f:
            float r4 = L0.o.b(r18)
            int r4 = (r4 > r14 ? 1 : (r4 == r14 ? 0 : -1))
            if (r4 >= 0) goto Ld2
            android.widget.EdgeEffect r4 = r7.f5141g
            boolean r4 = n.C0505z.g(r4)
            if (r4 == 0) goto Ld2
            android.widget.EdgeEffect r4 = r7.d()
            float r9 = L0.o.b(r18)
            int r9 = F1.a.a0(r9)
            int r9 = -r9
            int r10 = android.os.Build.VERSION.SDK_INT
            if (r10 < r13) goto Lc4
            r4.onAbsorb(r9)
            goto Lcd
        Lc4:
            boolean r10 = r4.isFinished()
            if (r10 == 0) goto Lcd
            r4.onAbsorb(r9)
        Lcd:
            float r4 = L0.o.b(r18)
            goto Ld3
        Ld2:
            r4 = r14
        Ld3:
            float r9 = L0.o.c(r18)
            int r9 = (r9 > r14 ? 1 : (r9 == r14 ? 0 : -1))
            if (r9 <= 0) goto L105
            android.widget.EdgeEffect r9 = r7.f5138d
            boolean r9 = n.C0505z.g(r9)
            if (r9 == 0) goto L105
            android.widget.EdgeEffect r7 = r7.e()
            float r9 = L0.o.c(r18)
            int r9 = F1.a.a0(r9)
            int r10 = android.os.Build.VERSION.SDK_INT
            if (r10 < r13) goto Lf7
            r7.onAbsorb(r9)
            goto L100
        Lf7:
            boolean r10 = r7.isFinished()
            if (r10 == 0) goto L100
            r7.onAbsorb(r9)
        L100:
            float r7 = L0.o.c(r18)
            goto L139
        L105:
            float r9 = L0.o.c(r18)
            int r9 = (r9 > r14 ? 1 : (r9 == r14 ? 0 : -1))
            if (r9 >= 0) goto L138
            android.widget.EdgeEffect r9 = r7.f5139e
            boolean r9 = n.C0505z.g(r9)
            if (r9 == 0) goto L138
            android.widget.EdgeEffect r7 = r7.b()
            float r9 = L0.o.c(r18)
            int r9 = F1.a.a0(r9)
            int r9 = -r9
            int r10 = android.os.Build.VERSION.SDK_INT
            if (r10 < r13) goto L12a
            r7.onAbsorb(r9)
            goto L133
        L12a:
            boolean r10 = r7.isFinished()
            if (r10 == 0) goto L133
            r7.onAbsorb(r9)
        L133:
            float r7 = L0.o.c(r18)
            goto L139
        L138:
            r7 = r14
        L139:
            long r9 = a.AbstractC0220a.f(r4, r7)
            r15 = 0
            int r4 = (r9 > r15 ? 1 : (r9 == r15 ? 0 : -1))
            if (r4 != 0) goto L144
            goto L147
        L144:
            r17.g()
        L147:
            long r1 = L0.o.d(r1, r9)
            r5.f5041g = r0
            r5.f5042h = r1
            r5.f5045k = r11
            r20.getClass()
            p.s0 r4 = new p.s0
            p.u0 r3 = r3.f5861k
            r4.<init>(r3, r5)
            r4.f5860j = r1
            java.lang.Object r4 = r4.d(r8)
            if (r4 != r6) goto L164
            return r6
        L164:
            r3 = r0
        L165:
            L0.o r4 = (L0.o) r4
            long r4 = r4.f1925a
            long r1 = L0.o.d(r1, r4)
            r4 = 0
            r3.f5062h = r4
            float r4 = L0.o.b(r1)
            int r4 = (r4 > r14 ? 1 : (r4 == r14 ? 0 : -1))
            n.z r5 = r3.f5059e
            if (r4 <= 0) goto L198
            android.widget.EdgeEffect r4 = r5.c()
            float r6 = L0.o.b(r1)
            int r6 = F1.a.a0(r6)
            int r7 = android.os.Build.VERSION.SDK_INT
            if (r7 < r13) goto L18e
            r4.onAbsorb(r6)
            goto L1be
        L18e:
            boolean r7 = r4.isFinished()
            if (r7 == 0) goto L1be
            r4.onAbsorb(r6)
            goto L1be
        L198:
            float r4 = L0.o.b(r1)
            int r4 = (r4 > r14 ? 1 : (r4 == r14 ? 0 : -1))
            if (r4 >= 0) goto L1be
            android.widget.EdgeEffect r4 = r5.d()
            float r6 = L0.o.b(r1)
            int r6 = F1.a.a0(r6)
            int r6 = -r6
            int r7 = android.os.Build.VERSION.SDK_INT
            if (r7 < r13) goto L1b5
            r4.onAbsorb(r6)
            goto L1be
        L1b5:
            boolean r7 = r4.isFinished()
            if (r7 == 0) goto L1be
            r4.onAbsorb(r6)
        L1be:
            float r4 = L0.o.c(r1)
            int r4 = (r4 > r14 ? 1 : (r4 == r14 ? 0 : -1))
            if (r4 <= 0) goto L1e6
            android.widget.EdgeEffect r4 = r5.e()
            float r5 = L0.o.c(r1)
            int r5 = F1.a.a0(r5)
            int r6 = android.os.Build.VERSION.SDK_INT
            if (r6 < r13) goto L1da
            r4.onAbsorb(r5)
            goto L1e3
        L1da:
            boolean r6 = r4.isFinished()
            if (r6 == 0) goto L1e3
            r4.onAbsorb(r5)
        L1e3:
            r4 = 0
            goto L20d
        L1e6:
            float r4 = L0.o.c(r1)
            int r4 = (r4 > r14 ? 1 : (r4 == r14 ? 0 : -1))
            if (r4 >= 0) goto L1e3
            android.widget.EdgeEffect r4 = r5.b()
            float r5 = L0.o.c(r1)
            int r5 = F1.a.a0(r5)
            int r5 = -r5
            int r6 = android.os.Build.VERSION.SDK_INT
            if (r6 < r13) goto L203
            r4.onAbsorb(r5)
            goto L1e3
        L203:
            boolean r6 = r4.isFinished()
            if (r6 == 0) goto L1e3
            r4.onAbsorb(r5)
            goto L1e3
        L20d:
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 != 0) goto L212
            goto L215
        L212:
            r3.g()
        L215:
            r3.b()
            return r8
    }

    public final long d() {
            r5 = this;
            Y.c r0 = r5.f5058d
            if (r0 == 0) goto L7
            long r0 = r0.f3093a
            goto Ld
        L7:
            long r0 = r5.f5063i
            long r0 = Y.d.T(r0)
        Ld:
            float r2 = Y.c.d(r0)
            long r3 = r5.f5063i
            float r3 = Y.i.d(r3)
            float r2 = r2 / r3
            float r0 = Y.c.e(r0)
            long r3 = r5.f5063i
            float r1 = Y.i.b(r3)
            float r0 = r0 / r1
            long r0 = Y.d.z(r2, r0)
            return r0
    }

    @Override // n.c0
    public final boolean e() {
            r7 = this;
            n.z r0 = r7.f5059e
            android.widget.EdgeEffect r1 = r0.f5138d
            r2 = 1
            n.n r3 = n.C0494n.f5067a
            r4 = 31
            r5 = 0
            if (r1 == 0) goto L1c
            int r6 = android.os.Build.VERSION.SDK_INT
            if (r6 < r4) goto L15
            float r1 = r3.b(r1)
            goto L16
        L15:
            r1 = r5
        L16:
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r1 != 0) goto L1b
            goto L1c
        L1b:
            return r2
        L1c:
            android.widget.EdgeEffect r1 = r0.f5139e
            if (r1 == 0) goto L30
            int r6 = android.os.Build.VERSION.SDK_INT
            if (r6 < r4) goto L29
            float r1 = r3.b(r1)
            goto L2a
        L29:
            r1 = r5
        L2a:
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r1 != 0) goto L2f
            goto L30
        L2f:
            return r2
        L30:
            android.widget.EdgeEffect r1 = r0.f5140f
            if (r1 == 0) goto L44
            int r6 = android.os.Build.VERSION.SDK_INT
            if (r6 < r4) goto L3d
            float r1 = r3.b(r1)
            goto L3e
        L3d:
            r1 = r5
        L3e:
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r1 != 0) goto L43
            goto L44
        L43:
            return r2
        L44:
            android.widget.EdgeEffect r0 = r0.f5141g
            if (r0 == 0) goto L58
            int r1 = android.os.Build.VERSION.SDK_INT
            if (r1 < r4) goto L51
            float r0 = r3.b(r0)
            goto L52
        L51:
            r0 = r5
        L52:
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 != 0) goto L57
            goto L58
        L57:
            return r2
        L58:
            r0 = 0
            return r0
    }

    @Override // n.c0
    public final long f(long r18, int r20, A.h0 r21) {
            r17 = this;
            r0 = r17
            r1 = r18
            r3 = r21
            long r4 = r0.f5063i
            boolean r4 = Y.i.e(r4)
            if (r4 == 0) goto L25
            r21.getClass()
            java.lang.Object r3 = r3.f153f
            p.u0 r3 = (p.C0673u0) r3
            p.U r4 = r3.f5875h
            int r5 = r3.f5874g
            long r1 = p.C0673u0.a(r3, r4, r1, r5)
            Y.c r3 = new Y.c
            r3.<init>(r1)
            long r1 = r3.f3093a
            return r1
        L25:
            boolean r4 = r0.f5062h
            r5 = 0
            r7 = 1
            n.z r8 = r0.f5059e
            if (r4 != 0) goto L5c
            android.widget.EdgeEffect r4 = r8.f5140f
            boolean r4 = n.C0505z.g(r4)
            if (r4 == 0) goto L39
            r0.i(r5)
        L39:
            android.widget.EdgeEffect r4 = r8.f5141g
            boolean r4 = n.C0505z.g(r4)
            if (r4 == 0) goto L44
            r0.j(r5)
        L44:
            android.widget.EdgeEffect r4 = r8.f5138d
            boolean r4 = n.C0505z.g(r4)
            if (r4 == 0) goto L4f
            r0.k(r5)
        L4f:
            android.widget.EdgeEffect r4 = r8.f5139e
            boolean r4 = n.C0505z.g(r4)
            if (r4 == 0) goto L5a
            r0.h(r5)
        L5a:
            r0.f5062h = r7
        L5c:
            float r4 = Y.c.e(r18)
            r9 = 0
            int r4 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r4 != 0) goto L67
        L65:
            r4 = r9
            goto L9e
        L67:
            android.widget.EdgeEffect r4 = r8.f5138d
            boolean r4 = n.C0505z.g(r4)
            if (r4 == 0) goto L83
            float r4 = r17.k(r18)
            android.widget.EdgeEffect r10 = r8.f5138d
            boolean r10 = n.C0505z.g(r10)
            if (r10 != 0) goto L9e
            android.widget.EdgeEffect r10 = r8.e()
            r10.onRelease()
            goto L9e
        L83:
            android.widget.EdgeEffect r4 = r8.f5139e
            boolean r4 = n.C0505z.g(r4)
            if (r4 == 0) goto L65
            float r4 = r17.h(r18)
            android.widget.EdgeEffect r10 = r8.f5139e
            boolean r10 = n.C0505z.g(r10)
            if (r10 != 0) goto L9e
            android.widget.EdgeEffect r10 = r8.b()
            r10.onRelease()
        L9e:
            float r10 = Y.c.d(r18)
            int r10 = (r10 > r9 ? 1 : (r10 == r9 ? 0 : -1))
            if (r10 != 0) goto La8
        La6:
            r10 = r9
            goto Ldf
        La8:
            android.widget.EdgeEffect r10 = r8.f5140f
            boolean r10 = n.C0505z.g(r10)
            if (r10 == 0) goto Lc4
            float r10 = r17.i(r18)
            android.widget.EdgeEffect r11 = r8.f5140f
            boolean r11 = n.C0505z.g(r11)
            if (r11 != 0) goto Ldf
            android.widget.EdgeEffect r11 = r8.c()
            r11.onRelease()
            goto Ldf
        Lc4:
            android.widget.EdgeEffect r10 = r8.f5141g
            boolean r10 = n.C0505z.g(r10)
            if (r10 == 0) goto La6
            float r10 = r17.j(r18)
            android.widget.EdgeEffect r11 = r8.f5141g
            boolean r11 = n.C0505z.g(r11)
            if (r11 != 0) goto Ldf
            android.widget.EdgeEffect r11 = r8.d()
            r11.onRelease()
        Ldf:
            long r10 = Y.d.z(r10, r4)
            boolean r4 = Y.c.b(r10, r5)
            if (r4 != 0) goto Lec
            r17.g()
        Lec:
            long r4 = Y.c.g(r1, r10)
            r21.getClass()
            java.lang.Object r3 = r3.f153f
            p.u0 r3 = (p.C0673u0) r3
            p.U r6 = r3.f5875h
            int r12 = r3.f5874g
            long r12 = p.C0673u0.a(r3, r6, r4, r12)
            Y.c r3 = new Y.c
            r3.<init>(r12)
            long r12 = r3.f3093a
            long r3 = Y.c.g(r4, r12)
            r5 = 0
            r6 = r20
            if (r6 != r7) goto L14d
            float r6 = Y.c.d(r3)
            r14 = 1056964608(0x3f000000, float:0.5)
            int r6 = (r6 > r14 ? 1 : (r6 == r14 ? 0 : -1))
            r15 = -1090519040(0xffffffffbf000000, float:-0.5)
            if (r6 <= 0) goto L120
            r0.i(r3)
        L11e:
            r6 = r7
            goto L12d
        L120:
            float r6 = Y.c.d(r3)
            int r6 = (r6 > r15 ? 1 : (r6 == r15 ? 0 : -1))
            if (r6 >= 0) goto L12c
            r0.j(r3)
            goto L11e
        L12c:
            r6 = r5
        L12d:
            float r16 = Y.c.e(r3)
            int r14 = (r16 > r14 ? 1 : (r16 == r14 ? 0 : -1))
            if (r14 <= 0) goto L13a
            r0.k(r3)
        L138:
            r3 = r7
            goto L147
        L13a:
            float r14 = Y.c.e(r3)
            int r14 = (r14 > r15 ? 1 : (r14 == r15 ? 0 : -1))
            if (r14 >= 0) goto L146
            r0.h(r3)
            goto L138
        L146:
            r3 = r5
        L147:
            if (r6 != 0) goto L14b
            if (r3 == 0) goto L14d
        L14b:
            r3 = r7
            goto L14e
        L14d:
            r3 = r5
        L14e:
            android.widget.EdgeEffect r4 = r8.f5140f
            boolean r4 = n.C0505z.f(r4)
            if (r4 == 0) goto L18a
            float r4 = Y.c.d(r18)
            int r4 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r4 >= 0) goto L18a
            android.widget.EdgeEffect r4 = r8.c()
            float r6 = Y.c.d(r18)
            boolean r14 = r4 instanceof n.I
            if (r14 == 0) goto L17f
            n.I r4 = (n.I) r4
            float r14 = r4.f4954b
            float r14 = r14 + r6
            r4.f4954b = r14
            float r6 = java.lang.Math.abs(r14)
            float r14 = r4.f4953a
            int r6 = (r6 > r14 ? 1 : (r6 == r14 ? 0 : -1))
            if (r6 <= 0) goto L182
            r4.onRelease()
            goto L182
        L17f:
            r4.onRelease()
        L182:
            android.widget.EdgeEffect r4 = r8.f5140f
            boolean r4 = n.C0505z.f(r4)
            r4 = r4 ^ r7
            goto L18b
        L18a:
            r4 = r5
        L18b:
            android.widget.EdgeEffect r6 = r8.f5141g
            boolean r6 = n.C0505z.f(r6)
            if (r6 == 0) goto L1cd
            float r6 = Y.c.d(r18)
            int r6 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r6 <= 0) goto L1cd
            android.widget.EdgeEffect r6 = r8.d()
            float r14 = Y.c.d(r18)
            boolean r15 = r6 instanceof n.I
            if (r15 == 0) goto L1bc
            n.I r6 = (n.I) r6
            float r15 = r6.f4954b
            float r15 = r15 + r14
            r6.f4954b = r15
            float r14 = java.lang.Math.abs(r15)
            float r15 = r6.f4953a
            int r14 = (r14 > r15 ? 1 : (r14 == r15 ? 0 : -1))
            if (r14 <= 0) goto L1bf
            r6.onRelease()
            goto L1bf
        L1bc:
            r6.onRelease()
        L1bf:
            if (r4 != 0) goto L1cc
            android.widget.EdgeEffect r4 = r8.f5141g
            boolean r4 = n.C0505z.f(r4)
            if (r4 != 0) goto L1ca
            goto L1cc
        L1ca:
            r4 = r5
            goto L1cd
        L1cc:
            r4 = r7
        L1cd:
            android.widget.EdgeEffect r6 = r8.f5138d
            boolean r6 = n.C0505z.f(r6)
            if (r6 == 0) goto L20f
            float r6 = Y.c.e(r18)
            int r6 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r6 >= 0) goto L20f
            android.widget.EdgeEffect r6 = r8.e()
            float r14 = Y.c.e(r18)
            boolean r15 = r6 instanceof n.I
            if (r15 == 0) goto L1fe
            n.I r6 = (n.I) r6
            float r15 = r6.f4954b
            float r15 = r15 + r14
            r6.f4954b = r15
            float r14 = java.lang.Math.abs(r15)
            float r15 = r6.f4953a
            int r14 = (r14 > r15 ? 1 : (r14 == r15 ? 0 : -1))
            if (r14 <= 0) goto L201
            r6.onRelease()
            goto L201
        L1fe:
            r6.onRelease()
        L201:
            if (r4 != 0) goto L20e
            android.widget.EdgeEffect r4 = r8.f5138d
            boolean r4 = n.C0505z.f(r4)
            if (r4 != 0) goto L20c
            goto L20e
        L20c:
            r4 = r5
            goto L20f
        L20e:
            r4 = r7
        L20f:
            android.widget.EdgeEffect r6 = r8.f5139e
            boolean r6 = n.C0505z.f(r6)
            if (r6 == 0) goto L251
            float r6 = Y.c.e(r18)
            int r6 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r6 <= 0) goto L251
            android.widget.EdgeEffect r6 = r8.b()
            float r1 = Y.c.e(r18)
            boolean r2 = r6 instanceof n.I
            if (r2 == 0) goto L240
            n.I r6 = (n.I) r6
            float r2 = r6.f4954b
            float r2 = r2 + r1
            r6.f4954b = r2
            float r1 = java.lang.Math.abs(r2)
            float r2 = r6.f4953a
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 <= 0) goto L243
            r6.onRelease()
            goto L243
        L240:
            r6.onRelease()
        L243:
            if (r4 != 0) goto L250
            android.widget.EdgeEffect r1 = r8.f5139e
            boolean r1 = n.C0505z.f(r1)
            if (r1 != 0) goto L24e
            goto L250
        L24e:
            r4 = r5
            goto L251
        L250:
            r4 = r7
        L251:
            if (r4 != 0) goto L257
            if (r3 == 0) goto L256
            goto L257
        L256:
            r7 = r5
        L257:
            if (r7 == 0) goto L25c
            r17.g()
        L25c:
            long r1 = Y.c.h(r10, r12)
            return r1
    }

    public final void g() {
            r2 = this;
            boolean r0 = r2.f5061g
            if (r0 == 0) goto Lb
            r1.m r0 = r1.C0871m.f7018a
            G.j0 r1 = r2.f5060f
            r1.setValue(r0)
        Lb:
            return
    }

    public final float h(long r9) {
            r8 = this;
            long r0 = r8.d()
            float r0 = Y.c.d(r0)
            float r1 = Y.c.e(r9)
            long r2 = r8.f5063i
            float r2 = Y.i.b(r2)
            float r1 = r1 / r2
            n.z r2 = r8.f5059e
            android.widget.EdgeEffect r2 = r2.b()
            float r1 = -r1
            r3 = 1
            float r3 = (float) r3
            float r3 = r3 - r0
            int r0 = android.os.Build.VERSION.SDK_INT
            n.n r4 = n.C0494n.f5067a
            r5 = 31
            if (r0 < r5) goto L2a
            float r1 = r4.c(r2, r1, r3)
            goto L2d
        L2a:
            r2.onPull(r1, r3)
        L2d:
            float r1 = -r1
            long r6 = r8.f5063i
            float r3 = Y.i.b(r6)
            float r3 = r3 * r1
            r1 = 0
            if (r0 < r5) goto L3d
            float r0 = r4.b(r2)
            goto L3e
        L3d:
            r0 = r1
        L3e:
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L43
            goto L47
        L43:
            float r3 = Y.c.e(r9)
        L47:
            return r3
    }

    public final float i(long r9) {
            r8 = this;
            long r0 = r8.d()
            float r0 = Y.c.e(r0)
            float r1 = Y.c.d(r9)
            long r2 = r8.f5063i
            float r2 = Y.i.d(r2)
            float r1 = r1 / r2
            n.z r2 = r8.f5059e
            android.widget.EdgeEffect r2 = r2.c()
            r3 = 1
            float r3 = (float) r3
            float r3 = r3 - r0
            int r0 = android.os.Build.VERSION.SDK_INT
            n.n r4 = n.C0494n.f5067a
            r5 = 31
            if (r0 < r5) goto L29
            float r1 = r4.c(r2, r1, r3)
            goto L2c
        L29:
            r2.onPull(r1, r3)
        L2c:
            long r6 = r8.f5063i
            float r3 = Y.i.d(r6)
            float r3 = r3 * r1
            r1 = 0
            if (r0 < r5) goto L3b
            float r0 = r4.b(r2)
            goto L3c
        L3b:
            r0 = r1
        L3c:
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L41
            goto L45
        L41:
            float r3 = Y.c.d(r9)
        L45:
            return r3
    }

    public final float j(long r9) {
            r8 = this;
            long r0 = r8.d()
            float r0 = Y.c.e(r0)
            float r1 = Y.c.d(r9)
            long r2 = r8.f5063i
            float r2 = Y.i.d(r2)
            float r1 = r1 / r2
            n.z r2 = r8.f5059e
            android.widget.EdgeEffect r2 = r2.d()
            float r1 = -r1
            int r3 = android.os.Build.VERSION.SDK_INT
            n.n r4 = n.C0494n.f5067a
            r5 = 31
            if (r3 < r5) goto L27
            float r1 = r4.c(r2, r1, r0)
            goto L2a
        L27:
            r2.onPull(r1, r0)
        L2a:
            float r0 = -r1
            long r6 = r8.f5063i
            float r1 = Y.i.d(r6)
            float r1 = r1 * r0
            r0 = 0
            if (r3 < r5) goto L3a
            float r2 = r4.b(r2)
            goto L3b
        L3a:
            r2 = r0
        L3b:
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 != 0) goto L40
            goto L44
        L40:
            float r1 = Y.c.d(r9)
        L44:
            return r1
    }

    public final float k(long r9) {
            r8 = this;
            long r0 = r8.d()
            float r0 = Y.c.d(r0)
            float r1 = Y.c.e(r9)
            long r2 = r8.f5063i
            float r2 = Y.i.b(r2)
            float r1 = r1 / r2
            n.z r2 = r8.f5059e
            android.widget.EdgeEffect r2 = r2.e()
            int r3 = android.os.Build.VERSION.SDK_INT
            n.n r4 = n.C0494n.f5067a
            r5 = 31
            if (r3 < r5) goto L26
            float r1 = r4.c(r2, r1, r0)
            goto L29
        L26:
            r2.onPull(r1, r0)
        L29:
            long r6 = r8.f5063i
            float r0 = Y.i.b(r6)
            float r0 = r0 * r1
            r1 = 0
            if (r3 < r5) goto L38
            float r2 = r4.b(r2)
            goto L39
        L38:
            r2 = r1
        L39:
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r1 != 0) goto L3e
            goto L42
        L3e:
            float r0 = Y.c.e(r9)
        L42:
            return r0
    }

    public final void l(long r11) {
            r10 = this;
            long r0 = r10.f5063i
            r2 = 0
            boolean r0 = Y.i.a(r0, r2)
            long r1 = r10.f5063i
            boolean r1 = Y.i.a(r11, r1)
            r10.f5063i = r11
            if (r1 != 0) goto L98
            float r2 = Y.i.d(r11)
            int r2 = F1.a.a0(r2)
            float r11 = Y.i.b(r11)
            int r11 = F1.a.a0(r11)
            long r11 = i0.c.c(r2, r11)
            n.z r2 = r10.f5059e
            r2.f5137c = r11
            android.widget.EdgeEffect r3 = r2.f5138d
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r6 = 32
            if (r3 == 0) goto L3e
            long r7 = r11 >> r6
            int r7 = (int) r7
            long r8 = r11 & r4
            int r8 = (int) r8
            r3.setSize(r7, r8)
        L3e:
            android.widget.EdgeEffect r3 = r2.f5139e
            if (r3 == 0) goto L4b
            long r7 = r11 >> r6
            int r7 = (int) r7
            long r8 = r11 & r4
            int r8 = (int) r8
            r3.setSize(r7, r8)
        L4b:
            android.widget.EdgeEffect r3 = r2.f5140f
            if (r3 == 0) goto L58
            long r7 = r11 & r4
            int r7 = (int) r7
            long r8 = r11 >> r6
            int r8 = (int) r8
            r3.setSize(r7, r8)
        L58:
            android.widget.EdgeEffect r3 = r2.f5141g
            if (r3 == 0) goto L65
            long r7 = r11 & r4
            int r7 = (int) r7
            long r8 = r11 >> r6
            int r8 = (int) r8
            r3.setSize(r7, r8)
        L65:
            android.widget.EdgeEffect r3 = r2.f5142h
            if (r3 == 0) goto L72
            long r7 = r11 >> r6
            int r7 = (int) r7
            long r8 = r11 & r4
            int r8 = (int) r8
            r3.setSize(r7, r8)
        L72:
            android.widget.EdgeEffect r3 = r2.f5143i
            if (r3 == 0) goto L7f
            long r7 = r11 >> r6
            int r7 = (int) r7
            long r8 = r11 & r4
            int r8 = (int) r8
            r3.setSize(r7, r8)
        L7f:
            android.widget.EdgeEffect r3 = r2.f5144j
            if (r3 == 0) goto L8c
            long r7 = r11 & r4
            int r7 = (int) r7
            long r8 = r11 >> r6
            int r8 = (int) r8
            r3.setSize(r7, r8)
        L8c:
            android.widget.EdgeEffect r2 = r2.f5145k
            if (r2 == 0) goto L98
            long r3 = r11 & r4
            int r3 = (int) r3
            long r11 = r11 >> r6
            int r11 = (int) r11
            r2.setSize(r3, r11)
        L98:
            if (r0 != 0) goto La2
            if (r1 != 0) goto La2
            r10.g()
            r10.b()
        La2:
            return
    }
}
