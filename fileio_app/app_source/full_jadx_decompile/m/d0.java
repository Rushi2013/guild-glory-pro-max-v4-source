package m;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class d0 implements G.S0 {

    /* renamed from: d  reason: collision with root package name */
    public final y.s f4789d;

    /* renamed from: e  reason: collision with root package name */
    public final G.C0102j0 f4790e;

    /* renamed from: f  reason: collision with root package name */
    public final G.C0102j0 f4791f;

    /* renamed from: g  reason: collision with root package name */
    public final G.C0102j0 f4792g;

    /* renamed from: h  reason: collision with root package name */
    public final G.C0102j0 f4793h;

    /* renamed from: i  reason: collision with root package name */
    public final G.C0094f0 f4794i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f4795j;

    /* renamed from: k  reason: collision with root package name */
    public final G.C0102j0 f4796k;

    /* renamed from: l  reason: collision with root package name */
    public m.AbstractC0465o f4797l;

    /* renamed from: m  reason: collision with root package name */
    public final G.C0098h0 f4798m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f4799n;

    /* renamed from: o  reason: collision with root package name */
    public final m.Q f4800o;

    /* renamed from: p  reason: collision with root package name */
    public final /* synthetic */ m.h0 f4801p;

    public d0(m.h0 r11, java.lang.Object r12, m.AbstractC0465o r13, y.s r14) {
            r10 = this;
            r10.<init>()
            r10.f4801p = r11
            r10.f4789d = r14
            G.W r11 = G.W.f1429i
            G.j0 r0 = G.C0089d.J(r12, r11)
            r10.f4790e = r0
            r1 = 0
            r2 = 0
            r3 = 7
            m.Q r3 = m.AbstractC0455e.k(r1, r2, r3)
            G.j0 r3 = G.C0089d.J(r3, r11)
            r10.f4791f = r3
            m.Y r3 = new m.Y
            m.y r5 = r10.b()
            java.lang.Object r8 = r0.getValue()
            r4 = r3
            r6 = r14
            r7 = r12
            r9 = r13
            r4.<init>(r5, r6, r7, r8, r9)
            G.j0 r0 = G.C0089d.J(r3, r11)
            r10.f4792g = r0
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            G.j0 r0 = G.C0089d.J(r0, r11)
            r10.f4793h = r0
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            G.f0 r0 = G.C0089d.H(r0)
            r10.f4794i = r0
            G.j0 r11 = G.C0089d.J(r12, r11)
            r10.f4796k = r11
            r10.f4797l = r13
            m.Y r11 = r10.a()
            long r3 = r11.c()
            int r11 = G.AbstractC0085b.f1437b
            G.h0 r11 = new G.h0
            r11.<init>(r3)
            r10.f4798m = r11
            java.lang.Object r11 = m.v0.f4929a
            java.lang.Object r11 = r11.get(r14)
            java.lang.Float r11 = (java.lang.Float) r11
            if (r11 == 0) goto L8b
            float r11 = r11.floatValue()
            java.lang.Object r13 = r14.f7949e
            kotlin.jvm.functions.Function1 r13 = (kotlin.jvm.functions.Function1) r13
            java.lang.Object r12 = r13.invoke(r12)
            m.o r12 = (m.AbstractC0465o) r12
            int r13 = r12.b()
            r14 = 0
        L79:
            if (r14 >= r13) goto L81
            r12.e(r11, r14)
            int r14 = r14 + 1
            goto L79
        L81:
            y.s r11 = r10.f4789d
            java.lang.Object r11 = r11.f7950f
            kotlin.jvm.functions.Function1 r11 = (kotlin.jvm.functions.Function1) r11
            java.lang.Object r2 = r11.invoke(r12)
        L8b:
            r11 = 3
            m.Q r11 = m.AbstractC0455e.k(r1, r2, r11)
            r10.f4800o = r11
            return
    }

    public final m.Y a() {
            r1 = this;
            G.j0 r0 = r1.f4792g
            java.lang.Object r0 = r0.getValue()
            m.Y r0 = (m.Y) r0
            return r0
    }

    public final m.InterfaceC0474y b() {
            r1 = this;
            G.j0 r0 = r1.f4791f
            java.lang.Object r0 = r0.getValue()
            m.y r0 = (m.InterfaceC0474y) r0
            return r0
    }

    public final void c() {
            r4 = this;
            G.f0 r0 = r4.f4794i
            float r0 = r0.g()
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L44
            r0 = 1
            r4.f4799n = r0
            m.Y r0 = r4.a()
            java.lang.Object r0 = r0.f4748c
            m.Y r1 = r4.a()
            java.lang.Object r1 = r1.f4749d
            boolean r0 = D1.i.a(r0, r1)
            G.j0 r1 = r4.f4796k
            if (r0 == 0) goto L2d
            m.Y r0 = r4.a()
            java.lang.Object r0 = r0.f4748c
            r1.setValue(r0)
            goto L44
        L2d:
            m.Y r0 = r4.a()
            r2 = 0
            java.lang.Object r0 = r0.b(r2)
            r1.setValue(r0)
            m.Y r0 = r4.a()
            m.o r0 = r0.g(r2)
            r4.f4797l = r0
        L44:
            return
    }

    public final void e(java.lang.Object r18, boolean r19) {
            r17 = this;
            r0 = r17
            G.j0 r1 = r0.f4790e
            java.lang.Object r2 = r1.getValue()
            r3 = 0
            boolean r2 = D1.i.a(r3, r2)
            G.h0 r3 = r0.f4798m
            G.j0 r4 = r0.f4792g
            if (r2 == 0) goto L39
            m.Y r1 = new m.Y
            m.o r2 = r0.f4797l
            m.o r10 = r2.c()
            m.Q r6 = r0.f4800o
            y.s r7 = r0.f4789d
            r5 = r1
            r8 = r18
            r9 = r18
            r5.<init>(r6, r7, r8, r9, r10)
            r4.setValue(r1)
            r1 = 1
            r0.f4795j = r1
            m.Y r1 = r17.a()
            long r1 = r1.c()
            r3.g(r1)
            return
        L39:
            if (r19 == 0) goto L4f
            boolean r2 = r0.f4799n
            if (r2 != 0) goto L4f
            m.y r2 = r17.b()
            boolean r2 = r2 instanceof m.Q
            if (r2 == 0) goto L4c
            m.y r2 = r17.b()
            goto L53
        L4c:
            m.Q r2 = r0.f4800o
            goto L53
        L4f:
            m.y r2 = r17.b()
        L53:
            m.h0 r5 = r0.f4801p
            long r6 = r5.e()
            r8 = 0
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 > 0) goto L61
            r12 = r2
            goto L6b
        L61:
            long r6 = r5.e()
            m.S r10 = new m.S
            r10.<init>(r2, r6)
            r12 = r10
        L6b:
            m.Y r2 = new m.Y
            java.lang.Object r15 = r1.getValue()
            m.o r1 = r0.f4797l
            y.s r13 = r0.f4789d
            r11 = r2
            r14 = r18
            r16 = r1
            r11.<init>(r12, r13, r14, r15, r16)
            r4.setValue(r2)
            m.Y r1 = r17.a()
            long r1 = r1.c()
            r3.g(r1)
            r1 = 0
            r0.f4795j = r1
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            G.j0 r3 = r5.f4833h
            r3.setValue(r2)
            boolean r2 = r5.g()
            if (r2 == 0) goto Lc4
            Q.s r2 = r5.f4834i
            int r4 = r2.size()
        La1:
            if (r1 >= r4) goto Lbf
            java.lang.Object r5 = r2.get(r1)
            m.d0 r5 = (m.d0) r5
            G.h0 r6 = r5.f4798m
            G.K0 r7 = r6.f1463e
            Q.z r6 = Q.p.t(r7, r6)
            G.K0 r6 = (G.K0) r6
            long r6 = r6.f1378c
            long r8 = java.lang.Math.max(r8, r6)
            r5.c()
            int r1 = r1 + 1
            goto La1
        Lbf:
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r3.setValue(r1)
        Lc4:
            return
    }

    public final void f(java.lang.Object r2, java.lang.Object r3, m.InterfaceC0474y r4) {
            r1 = this;
            G.j0 r0 = r1.f4790e
            r0.setValue(r3)
            G.j0 r0 = r1.f4791f
            r0.setValue(r4)
            m.Y r4 = r1.a()
            java.lang.Object r4 = r4.f4749d
            boolean r4 = D1.i.a(r4, r2)
            if (r4 == 0) goto L23
            m.Y r4 = r1.a()
            java.lang.Object r4 = r4.f4748c
            boolean r3 = D1.i.a(r4, r3)
            if (r3 == 0) goto L23
            return
        L23:
            r3 = 0
            r1.e(r2, r3)
            return
    }

    public final void g(java.lang.Object r8, m.InterfaceC0474y r9) {
            r7 = this;
            boolean r0 = r7.f4795j
            if (r0 == 0) goto Lc
            r0 = 0
            boolean r0 = D1.i.a(r8, r0)
            if (r0 == 0) goto Lc
            return
        Lc:
            G.j0 r0 = r7.f4790e
            java.lang.Object r1 = r0.getValue()
            boolean r1 = D1.i.a(r1, r8)
            G.f0 r2 = r7.f4794i
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r1 == 0) goto L25
            float r1 = r2.g()
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L25
            return
        L25:
            r0.setValue(r8)
            G.j0 r0 = r7.f4791f
            r0.setValue(r9)
            float r9 = r2.g()
            r0 = -1069547520(0xffffffffc0400000, float:-3.0)
            int r9 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            G.j0 r1 = r7.f4796k
            if (r9 != 0) goto L3b
            r9 = r8
            goto L3f
        L3b:
            java.lang.Object r9 = r1.getValue()
        L3f:
            G.j0 r4 = r7.f4793h
            java.lang.Object r5 = r4.getValue()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            r6 = 1
            r5 = r5 ^ r6
            r7.e(r9, r5)
            float r9 = r2.g()
            int r9 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            r5 = 0
            if (r9 != 0) goto L5a
            goto L5b
        L5a:
            r6 = r5
        L5b:
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r6)
            r4.setValue(r9)
            float r9 = r2.g()
            r4 = 0
            int r9 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r9 < 0) goto L86
            m.Y r8 = r7.a()
            long r8 = r8.c()
            m.Y r0 = r7.a()
            float r8 = (float) r8
            float r9 = r2.g()
            float r9 = r9 * r8
            long r8 = (long) r9
            java.lang.Object r8 = r0.b(r8)
            r1.setValue(r8)
            goto L91
        L86:
            float r9 = r2.g()
            int r9 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r9 != 0) goto L91
            r1.setValue(r8)
        L91:
            r7.f4795j = r5
            r2.h(r3)
            return
    }

    @Override // G.S0
    public final java.lang.Object getValue() {
            r1 = this;
            G.j0 r0 = r1.f4796k
            java.lang.Object r0 = r0.getValue()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "current value: "
            r0.<init>(r1)
            G.j0 r1 = r2.f4796k
            java.lang.Object r1 = r1.getValue()
            r0.append(r1)
            java.lang.String r1 = ", target: "
            r0.append(r1)
            G.j0 r1 = r2.f4790e
            java.lang.Object r1 = r1.getValue()
            r0.append(r1)
            java.lang.String r1 = ", spec: "
            r0.append(r1)
            m.y r1 = r2.b()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
