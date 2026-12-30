package m;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class h0 {

    /* renamed from: a  reason: collision with root package name */
    public final m.L f4826a;

    /* renamed from: b  reason: collision with root package name */
    public final m.h0 f4827b;

    /* renamed from: c  reason: collision with root package name */
    public final java.lang.String f4828c;

    /* renamed from: d  reason: collision with root package name */
    public final G.C0102j0 f4829d;

    /* renamed from: e  reason: collision with root package name */
    public final G.C0102j0 f4830e;

    /* renamed from: f  reason: collision with root package name */
    public final G.C0098h0 f4831f;

    /* renamed from: g  reason: collision with root package name */
    public final G.C0098h0 f4832g;

    /* renamed from: h  reason: collision with root package name */
    public final G.C0102j0 f4833h;

    /* renamed from: i  reason: collision with root package name */
    public final Q.s f4834i;

    /* renamed from: j  reason: collision with root package name */
    public final Q.s f4835j;

    /* renamed from: k  reason: collision with root package name */
    public final G.C0102j0 f4836k;

    public h0(m.L r3, m.h0 r4, java.lang.String r5) {
            r2 = this;
            r2.<init>()
            r2.f4826a = r3
            r2.f4827b = r4
            r2.f4828c = r5
            java.lang.Object r3 = r2.c()
            G.W r4 = G.W.f1429i
            G.j0 r3 = G.C0089d.J(r3, r4)
            r2.f4829d = r3
            m.c0 r3 = new m.c0
            java.lang.Object r5 = r2.c()
            java.lang.Object r0 = r2.c()
            r3.<init>(r5, r0)
            G.j0 r3 = G.C0089d.J(r3, r4)
            r2.f4830e = r3
            int r3 = G.AbstractC0085b.f1437b
            G.h0 r3 = new G.h0
            r0 = 0
            r3.<init>(r0)
            r2.f4831f = r3
            G.h0 r3 = new G.h0
            r0 = -9223372036854775808
            r3.<init>(r0)
            r2.f4832g = r3
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            G.j0 r5 = G.C0089d.J(r3, r4)
            r2.f4833h = r5
            Q.s r5 = new Q.s
            r5.<init>()
            r2.f4834i = r5
            Q.s r5 = new Q.s
            r5.<init>()
            r2.f4835j = r5
            G.j0 r3 = G.C0089d.J(r3, r4)
            r2.f4836k = r3
            l.o r3 = new l.o
            r4 = 1
            r3.<init>(r2, r4)
            G.C0089d.B(r3)
            return
    }

    public final void a(java.lang.Object r10, G.C0113p r11, int r12) {
            r9 = this;
            r0 = -1493585151(0xffffffffa6f9b301, float:-1.7326365E-15)
            r11.W(r0)
            r0 = r12 & 6
            if (r0 != 0) goto L1e
            r0 = r12 & 8
            if (r0 != 0) goto L13
            boolean r0 = r11.f(r10)
            goto L17
        L13:
            boolean r0 = r11.h(r10)
        L17:
            if (r0 == 0) goto L1b
            r0 = 4
            goto L1c
        L1b:
            r0 = 2
        L1c:
            r0 = r0 | r12
            goto L1f
        L1e:
            r0 = r12
        L1f:
            r1 = r12 & 48
            r2 = 32
            if (r1 != 0) goto L30
            boolean r1 = r11.f(r9)
            if (r1 == 0) goto L2d
            r1 = r2
            goto L2f
        L2d:
            r1 = 16
        L2f:
            r0 = r0 | r1
        L30:
            r1 = r0 & 19
            r3 = 18
            if (r1 != r3) goto L42
            boolean r1 = r11.B()
            if (r1 != 0) goto L3d
            goto L42
        L3d:
            r11.P()
            goto Ldf
        L42:
            boolean r1 = r9.g()
            r3 = 0
            if (r1 != 0) goto Ld6
            r1 = 1822507602(0x6ca14252, float:1.559602E27)
            r11.U(r1)
            r9.l(r10)
            java.lang.Object r1 = r9.c()
            boolean r1 = D1.i.a(r10, r1)
            r4 = 1
            if (r1 == 0) goto L8d
            G.h0 r1 = r9.f4832g
            G.K0 r5 = r1.f1463e
            Q.z r1 = Q.p.t(r5, r1)
            G.K0 r1 = (G.K0) r1
            long r5 = r1.f1378c
            r7 = -9223372036854775808
            int r1 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r1 == 0) goto L71
            r1 = r4
            goto L72
        L71:
            r1 = r3
        L72:
            if (r1 != 0) goto L8d
            G.j0 r1 = r9.f4833h
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L83
            goto L8d
        L83:
            r0 = 1823982427(0x6cb7c35b, float:1.7772477E27)
            r11.U(r0)
            r11.p(r3)
            goto Ld2
        L8d:
            r1 = 1822738893(0x6ca4c9cd, float:1.5937345E27)
            r11.U(r1)
            java.lang.Object r1 = r11.K()
            G.W r5 = G.C0105l.f1474a
            if (r1 != r5) goto La8
            R1.d r1 = G.C0089d.x(r11)
            G.y r6 = new G.y
            r6.<init>(r1)
            r11.e0(r6)
            r1 = r6
        La8:
            G.y r1 = (G.C0129y) r1
            R1.d r1 = r1.f1614d
            boolean r6 = r11.h(r1)
            r0 = r0 & 112(0x70, float:1.57E-43)
            if (r0 != r2) goto Lb5
            goto Lb6
        Lb5:
            r4 = r3
        Lb6:
            r0 = r6 | r4
            java.lang.Object r2 = r11.K()
            if (r0 != 0) goto Lc0
            if (r2 != r5) goto Lca
        Lc0:
            A.y r2 = new A.y
            r0 = 15
            r2.<init>(r1, r0, r9)
            r11.e0(r2)
        Lca:
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            G.C0089d.c(r1, r9, r2, r11)
            r11.p(r3)
        Ld2:
            r11.p(r3)
            goto Ldf
        Ld6:
            r0 = 1823992347(0x6cb7ea1b, float:1.7787117E27)
            r11.U(r0)
            r11.p(r3)
        Ldf:
            G.s0 r11 = r11.t()
            if (r11 == 0) goto Led
            D.A0 r0 = new D.A0
            r1 = 4
            r0.<init>(r12, r1, r9, r10)
            r11.f1552d = r0
        Led:
            return
    }

    public final long b() {
            r8 = this;
            Q.s r0 = r8.f4834i
            int r1 = r0.size()
            r2 = 0
            r4 = 0
            r5 = r4
        La:
            if (r5 >= r1) goto L25
            java.lang.Object r6 = r0.get(r5)
            m.d0 r6 = (m.d0) r6
            G.h0 r6 = r6.f4798m
            G.K0 r7 = r6.f1463e
            Q.z r6 = Q.p.t(r7, r6)
            G.K0 r6 = (G.K0) r6
            long r6 = r6.f1378c
            long r2 = java.lang.Math.max(r2, r6)
            int r5 = r5 + 1
            goto La
        L25:
            Q.s r0 = r8.f4835j
            int r1 = r0.size()
        L2b:
            if (r4 >= r1) goto L3e
            java.lang.Object r5 = r0.get(r4)
            m.h0 r5 = (m.h0) r5
            long r5 = r5.b()
            long r2 = java.lang.Math.max(r2, r5)
            int r4 = r4 + 1
            goto L2b
        L3e:
            return r2
    }

    public final java.lang.Object c() {
            r1 = this;
            m.L r0 = r1.f4826a
            G.j0 r0 = r0.f4679b
            java.lang.Object r0 = r0.getValue()
            return r0
    }

    public final boolean d() {
            r5 = this;
            Q.s r0 = r5.f4834i
            int r1 = r0.size()
            r2 = 0
            r3 = r2
        L8:
            if (r3 >= r1) goto L16
            java.lang.Object r4 = r0.get(r3)
            m.d0 r4 = (m.d0) r4
            r4.getClass()
            int r3 = r3 + 1
            goto L8
        L16:
            Q.s r0 = r5.f4835j
            int r1 = r0.size()
            r3 = r2
        L1d:
            if (r3 >= r1) goto L30
            java.lang.Object r4 = r0.get(r3)
            m.h0 r4 = (m.h0) r4
            boolean r4 = r4.d()
            if (r4 == 0) goto L2d
            r2 = 1
            goto L30
        L2d:
            int r3 = r3 + 1
            goto L1d
        L30:
            return r2
    }

    public final long e() {
            r2 = this;
            m.h0 r0 = r2.f4827b
            if (r0 == 0) goto L9
            long r0 = r0.e()
            goto L15
        L9:
            G.h0 r0 = r2.f4831f
            G.K0 r1 = r0.f1463e
            Q.z r0 = Q.p.t(r1, r0)
            G.K0 r0 = (G.K0) r0
            long r0 = r0.f1378c
        L15:
            return r0
    }

    public final m.b0 f() {
            r1 = this;
            G.j0 r0 = r1.f4830e
            java.lang.Object r0 = r0.getValue()
            m.b0 r0 = (m.b0) r0
            return r0
    }

    public final boolean g() {
            r1 = this;
            G.j0 r0 = r1.f4836k
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final void h(long r12, boolean r14) {
            r11 = this;
            G.h0 r0 = r11.f4832g
            G.K0 r1 = r0.f1463e
            Q.z r1 = Q.p.t(r1, r0)
            G.K0 r1 = (G.K0) r1
            long r1 = r1.f1378c
            r3 = -9223372036854775808
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            m.L r2 = r11.f4826a
            if (r1 != 0) goto L1f
            r0.g(r12)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            G.j0 r1 = r2.f4678a
            r1.setValue(r0)
            goto L32
        L1f:
            G.j0 r0 = r2.f4678a
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L32
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r0.setValue(r1)
        L32:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            G.j0 r1 = r11.f4833h
            r1.setValue(r0)
            Q.s r0 = r11.f4834i
            int r1 = r0.size()
            r2 = 1
            r3 = 0
            r4 = r3
        L42:
            if (r4 >= r1) goto L9c
            java.lang.Object r5 = r0.get(r4)
            m.d0 r5 = (m.d0) r5
            G.j0 r6 = r5.f4793h
            java.lang.Object r6 = r6.getValue()
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            G.j0 r7 = r5.f4793h
            if (r6 != 0) goto L8c
            if (r14 == 0) goto L65
            m.Y r6 = r5.a()
            long r8 = r6.c()
            goto L66
        L65:
            r8 = r12
        L66:
            m.Y r6 = r5.a()
            java.lang.Object r6 = r6.b(r8)
            G.j0 r10 = r5.f4796k
            r10.setValue(r6)
            m.Y r6 = r5.a()
            m.o r6 = r6.g(r8)
            r5.f4797l = r6
            m.Y r5 = r5.a()
            boolean r5 = r5.f(r8)
            if (r5 == 0) goto L8c
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            r7.setValue(r5)
        L8c:
            java.lang.Object r5 = r7.getValue()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 != 0) goto L99
            r2 = r3
        L99:
            int r4 = r4 + 1
            goto L42
        L9c:
            Q.s r0 = r11.f4835j
            int r1 = r0.size()
            r4 = r3
        La3:
            if (r4 >= r1) goto Ld2
            java.lang.Object r5 = r0.get(r4)
            m.h0 r5 = (m.h0) r5
            G.j0 r6 = r5.f4829d
            java.lang.Object r6 = r6.getValue()
            java.lang.Object r7 = r5.c()
            boolean r6 = D1.i.a(r6, r7)
            if (r6 != 0) goto Lbe
            r5.h(r12, r14)
        Lbe:
            G.j0 r6 = r5.f4829d
            java.lang.Object r6 = r6.getValue()
            java.lang.Object r5 = r5.c()
            boolean r5 = D1.i.a(r6, r5)
            if (r5 != 0) goto Lcf
            r2 = r3
        Lcf:
            int r4 = r4 + 1
            goto La3
        Ld2:
            if (r2 == 0) goto Ld7
            r11.i()
        Ld7:
            return
    }

    public final void i() {
            r4 = this;
            G.h0 r0 = r4.f4832g
            r1 = -9223372036854775808
            r0.g(r1)
            m.L r0 = r4.f4826a
            G.j0 r1 = r4.f4829d
            java.lang.Object r1 = r1.getValue()
            G.j0 r2 = r0.f4679b
            r2.setValue(r1)
            m.h0 r1 = r4.f4827b
            if (r1 != 0) goto L1f
            G.h0 r1 = r4.f4831f
            r2 = 0
            r1.g(r2)
        L1f:
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            G.j0 r0 = r0.f4678a
            r0.setValue(r1)
            Q.s r0 = r4.f4835j
            int r1 = r0.size()
            r2 = 0
        L2d:
            if (r2 >= r1) goto L3b
            java.lang.Object r3 = r0.get(r2)
            m.h0 r3 = (m.h0) r3
            r3.i()
            int r2 = r2 + 1
            goto L2d
        L3b:
            return
    }

    public final void j() {
            r6 = this;
            Q.s r0 = r6.f4834i
            int r1 = r0.size()
            r2 = 0
            r3 = r2
        L8:
            if (r3 >= r1) goto L1a
            java.lang.Object r4 = r0.get(r3)
            m.d0 r4 = (m.d0) r4
            G.f0 r4 = r4.f4794i
            r5 = -1073741824(0xffffffffc0000000, float:-2.0)
            r4.h(r5)
            int r3 = r3 + 1
            goto L8
        L1a:
            Q.s r0 = r6.f4835j
            int r1 = r0.size()
        L20:
            if (r2 >= r1) goto L2e
            java.lang.Object r3 = r0.get(r2)
            m.h0 r3 = (m.h0) r3
            r3.j()
            int r2 = r2 + 1
            goto L20
        L2e:
            return
    }

    public final void k(java.lang.Object r6, java.lang.Object r7) {
            r5 = this;
            G.h0 r0 = r5.f4832g
            r1 = -9223372036854775808
            r0.g(r1)
            m.L r0 = r5.f4826a
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            G.j0 r2 = r0.f4678a
            r2.setValue(r1)
            boolean r1 = r5.g()
            G.j0 r2 = r5.f4829d
            if (r1 == 0) goto L2c
            java.lang.Object r1 = r5.c()
            boolean r1 = D1.i.a(r1, r6)
            if (r1 == 0) goto L2c
            java.lang.Object r1 = r2.getValue()
            boolean r1 = D1.i.a(r1, r7)
            if (r1 != 0) goto L4f
        L2c:
            java.lang.Object r1 = r5.c()
            boolean r1 = D1.i.a(r1, r6)
            if (r1 != 0) goto L3b
            G.j0 r0 = r0.f4679b
            r0.setValue(r6)
        L3b:
            r2.setValue(r7)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            G.j0 r1 = r5.f4836k
            r1.setValue(r0)
            m.c0 r0 = new m.c0
            r0.<init>(r6, r7)
            G.j0 r6 = r5.f4830e
            r6.setValue(r0)
        L4f:
            Q.s r6 = r5.f4835j
            int r7 = r6.size()
            r0 = 0
            r1 = r0
        L57:
            if (r1 >= r7) goto L7a
            java.lang.Object r2 = r6.get(r1)
            m.h0 r2 = (m.h0) r2
            java.lang.String r3 = "null cannot be cast to non-null type androidx.compose.animation.core.Transition<kotlin.Any>"
            D1.i.c(r2, r3)
            boolean r3 = r2.g()
            if (r3 == 0) goto L77
            java.lang.Object r3 = r2.c()
            G.j0 r4 = r2.f4829d
            java.lang.Object r4 = r4.getValue()
            r2.k(r3, r4)
        L77:
            int r1 = r1 + 1
            goto L57
        L7a:
            Q.s r6 = r5.f4834i
            int r7 = r6.size()
        L80:
            if (r0 >= r7) goto L8e
            java.lang.Object r1 = r6.get(r0)
            m.d0 r1 = (m.d0) r1
            r1.c()
            int r0 = r0 + 1
            goto L80
        L8e:
            return
    }

    public final void l(java.lang.Object r5) {
            r4 = this;
            G.j0 r0 = r4.f4829d
            java.lang.Object r1 = r0.getValue()
            boolean r1 = D1.i.a(r1, r5)
            if (r1 != 0) goto L53
            m.c0 r1 = new m.c0
            java.lang.Object r2 = r0.getValue()
            r1.<init>(r2, r5)
            G.j0 r2 = r4.f4830e
            r2.setValue(r1)
            java.lang.Object r1 = r4.c()
            java.lang.Object r2 = r0.getValue()
            boolean r1 = D1.i.a(r1, r2)
            if (r1 != 0) goto L33
            java.lang.Object r1 = r0.getValue()
            m.L r2 = r4.f4826a
            G.j0 r2 = r2.f4679b
            r2.setValue(r1)
        L33:
            r0.setValue(r5)
            G.h0 r5 = r4.f4832g
            G.K0 r0 = r5.f1463e
            Q.z r5 = Q.p.t(r0, r5)
            G.K0 r5 = (G.K0) r5
            long r0 = r5.f1378c
            r2 = -9223372036854775808
            int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r5 == 0) goto L49
            goto L50
        L49:
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            G.j0 r0 = r4.f4833h
            r0.setValue(r5)
        L50:
            r4.j()
        L53:
            return
    }

    public final java.lang.String toString() {
            r6 = this;
            Q.s r0 = r6.f4834i
            int r1 = r0.size()
            java.lang.String r2 = "Transition animation values: "
            r3 = 0
        L9:
            if (r3 >= r1) goto L28
            java.lang.Object r4 = r0.get(r3)
            m.d0 r4 = (m.d0) r4
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r2)
            r5.append(r4)
            java.lang.String r2 = ", "
            r5.append(r2)
            java.lang.String r2 = r5.toString()
            int r3 = r3 + 1
            goto L9
        L28:
            return r2
    }
}
