package m;
/* renamed from: m.e  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class AbstractC0455e {

    /* renamed from: a  reason: collision with root package name */
    public static final m.C0461k f4802a = null;

    /* renamed from: b  reason: collision with root package name */
    public static final m.C0462l f4803b = null;

    /* renamed from: c  reason: collision with root package name */
    public static final m.C0463m f4804c = null;

    /* renamed from: d  reason: collision with root package name */
    public static final m.C0464n f4805d = null;

    /* renamed from: e  reason: collision with root package name */
    public static final m.C0461k f4806e = null;

    /* renamed from: f  reason: collision with root package name */
    public static final m.C0462l f4807f = null;

    /* renamed from: g  reason: collision with root package name */
    public static final m.C0463m f4808g = null;

    /* renamed from: h  reason: collision with root package name */
    public static final m.C0464n f4809h = null;

    static {
            m.k r0 = new m.k
            r1 = 2139095040(0x7f800000, float:Infinity)
            r0.<init>(r1)
            m.AbstractC0455e.f4802a = r0
            m.l r0 = new m.l
            r0.<init>(r1, r1)
            m.AbstractC0455e.f4803b = r0
            m.m r0 = new m.m
            r0.<init>(r1, r1, r1)
            m.AbstractC0455e.f4804c = r0
            m.n r0 = new m.n
            r0.<init>(r1, r1, r1, r1)
            m.AbstractC0455e.f4805d = r0
            m.k r0 = new m.k
            r1 = -8388608(0xffffffffff800000, float:-Infinity)
            r0.<init>(r1)
            m.AbstractC0455e.f4806e = r0
            m.l r0 = new m.l
            r0.<init>(r1, r1)
            m.AbstractC0455e.f4807f = r0
            m.m r0 = new m.m
            r0.<init>(r1, r1, r1)
            m.AbstractC0455e.f4808g = r0
            m.n r0 = new m.n
            r0.<init>(r1, r1, r1, r1)
            m.AbstractC0455e.f4809h = r0
            return
    }

    public static m.C0454d a() {
            m.d r0 = new m.d
            r1 = 0
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            y.s r2 = m.n0.f4862a
            r3 = 1008981770(0x3c23d70a, float:0.01)
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            r4 = 8
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public static final java.lang.Object b(m.C0460j r26, m.InterfaceC0456f r27, long r28, kotlin.jvm.functions.Function1 r30, v1.d r31) {
            r9 = r26
            r0 = r27
            r1 = r31
            boolean r2 = r1 instanceof m.U
            if (r2 == 0) goto L1a
            r2 = r1
            m.U r2 = (m.U) r2
            int r3 = r2.f4712l
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L1a
            int r3 = r3 - r4
            r2.f4712l = r3
        L18:
            r10 = r2
            goto L20
        L1a:
            m.U r2 = new m.U
            r2.<init>(r1)
            goto L18
        L20:
            java.lang.Object r1 = r10.f4711k
            w1.a r11 = w1.a.f7763d
            int r2 = r10.f4712l
            r0.w0 r12 = r0.C0852w0.f6994d
            r13 = 2
            r14 = 1
            if (r2 == 0) goto L5b
            if (r2 == r14) goto L4c
            if (r2 != r13) goto L44
            D1.t r2 = r10.f4710j
            kotlin.jvm.functions.Function1 r0 = r10.f4709i
            m.f r3 = r10.f4708h
            m.j r4 = r10.f4707g
            Y.d.o0(r1)     // Catch: java.util.concurrent.CancellationException -> L40
            r8 = r0
            r0 = r3
            r5 = r13
            goto L111
        L40:
            r0 = move-exception
            r9 = r4
            goto L188
        L44:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L4c:
            D1.t r2 = r10.f4710j
            kotlin.jvm.functions.Function1 r0 = r10.f4709i
            m.f r3 = r10.f4708h
            m.j r4 = r10.f4707g
            Y.d.o0(r1)     // Catch: java.util.concurrent.CancellationException -> L40
            r8 = r0
            r0 = r3
            goto L111
        L5b:
            Y.d.o0(r1)
            r1 = 0
            java.lang.Object r16 = r0.b(r1)
            m.o r18 = r0.g(r1)
            D1.t r15 = new D1.t
            r15.<init>()
            r1 = -9223372036854775808
            int r1 = (r28 > r1 ? 1 : (r28 == r1 ? 0 : -1))
            v1.i r8 = r10.f7892e
            if (r1 != 0) goto Ldb
            D1.i.b(r8)     // Catch: java.util.concurrent.CancellationException -> Ld9
            float r7 = h(r8)     // Catch: java.util.concurrent.CancellationException -> Ld9
            m.V r6 = new m.V     // Catch: java.util.concurrent.CancellationException -> Ld9
            r1 = r6
            r2 = r15
            r3 = r16
            r4 = r27
            r5 = r18
            r13 = r6
            r6 = r26
            r25 = r8
            r8 = r30
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.util.concurrent.CancellationException -> Ld9
            r10.f4707g = r9     // Catch: java.util.concurrent.CancellationException -> Ld9
            r10.f4708h = r0     // Catch: java.util.concurrent.CancellationException -> Ld9
            r8 = r30
            r10.f4709i = r8     // Catch: java.util.concurrent.CancellationException -> Ld9
            r10.f4710j = r15     // Catch: java.util.concurrent.CancellationException -> Ld9
            r10.f4712l = r14     // Catch: java.util.concurrent.CancellationException -> Ld9
            boolean r1 = r27.a()     // Catch: java.util.concurrent.CancellationException -> Ld9
            if (r1 == 0) goto Lbf
            v1.i r1 = r10.l()     // Catch: java.util.concurrent.CancellationException -> Ld9
            v1.g r1 = r1.j(r12)     // Catch: java.util.concurrent.CancellationException -> Ld9
            if (r1 != 0) goto Lb9
            v1.i r1 = r10.l()     // Catch: java.util.concurrent.CancellationException -> Ld9
            G.X r1 = G.C0089d.E(r1)     // Catch: java.util.concurrent.CancellationException -> Ld9
            java.lang.Object r1 = r1.v(r13, r10)     // Catch: java.util.concurrent.CancellationException -> Ld9
            goto Ld0
        Lb9:
            java.lang.ClassCastException r0 = new java.lang.ClassCastException     // Catch: java.util.concurrent.CancellationException -> Ld9
            r0.<init>()     // Catch: java.util.concurrent.CancellationException -> Ld9
            throw r0     // Catch: java.util.concurrent.CancellationException -> Ld9
        Lbf:
            G.Y r1 = new G.Y     // Catch: java.util.concurrent.CancellationException -> Ld9
            r2 = 2
            r1.<init>(r2, r13)     // Catch: java.util.concurrent.CancellationException -> Ld9
            D1.i.b(r25)     // Catch: java.util.concurrent.CancellationException -> Ld9
            G.X r2 = G.C0089d.E(r25)     // Catch: java.util.concurrent.CancellationException -> Ld9
            java.lang.Object r1 = r2.v(r1, r10)     // Catch: java.util.concurrent.CancellationException -> Ld9
        Ld0:
            if (r1 != r11) goto Ld3
            return r11
        Ld3:
            r4 = r9
            r2 = r15
            goto L111
        Ld6:
            r2 = r15
            goto L188
        Ld9:
            r0 = move-exception
            goto Ld6
        Ldb:
            r25 = r8
            r8 = r30
            m.h r13 = new m.h     // Catch: java.util.concurrent.CancellationException -> L185
            y.s r17 = r27.d()     // Catch: java.util.concurrent.CancellationException -> L185
            java.lang.Object r21 = r27.e()     // Catch: java.util.concurrent.CancellationException -> L185
            A.I r1 = new A.I     // Catch: java.util.concurrent.CancellationException -> L185
            r2 = 2
            r1.<init>(r9, r2)     // Catch: java.util.concurrent.CancellationException -> L185
            r14 = r15
            r15 = r13
            r19 = r28
            r22 = r28
            r24 = r1
            r15.<init>(r16, r17, r18, r19, r21, r22, r24)     // Catch: java.util.concurrent.CancellationException -> L182
            D1.i.b(r25)     // Catch: java.util.concurrent.CancellationException -> L182
            float r4 = h(r25)     // Catch: java.util.concurrent.CancellationException -> L182
            r1 = r13
            r2 = r28
            r5 = r27
            r6 = r26
            r7 = r30
            g(r1, r2, r4, r5, r6, r7)     // Catch: java.util.concurrent.CancellationException -> L182
            r14.f943d = r13     // Catch: java.util.concurrent.CancellationException -> L182
            r4 = r9
            r2 = r14
        L111:
            v1.i r1 = r10.f7892e     // Catch: java.util.concurrent.CancellationException -> L40
            java.lang.Object r3 = r2.f943d     // Catch: java.util.concurrent.CancellationException -> L40
            D1.i.b(r3)     // Catch: java.util.concurrent.CancellationException -> L40
            m.h r3 = (m.C0458h) r3     // Catch: java.util.concurrent.CancellationException -> L40
            G.j0 r3 = r3.f4825i     // Catch: java.util.concurrent.CancellationException -> L40
            java.lang.Object r3 = r3.getValue()     // Catch: java.util.concurrent.CancellationException -> L40
            java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch: java.util.concurrent.CancellationException -> L40
            boolean r3 = r3.booleanValue()     // Catch: java.util.concurrent.CancellationException -> L40
            if (r3 == 0) goto L17f
            D1.i.b(r1)     // Catch: java.util.concurrent.CancellationException -> L40
            float r17 = h(r1)     // Catch: java.util.concurrent.CancellationException -> L40
            m.W r3 = new m.W     // Catch: java.util.concurrent.CancellationException -> L40
            r15 = r3
            r16 = r2
            r18 = r0
            r19 = r4
            r20 = r8
            r15.<init>(r16, r17, r18, r19, r20)     // Catch: java.util.concurrent.CancellationException -> L40
            r10.f4707g = r4     // Catch: java.util.concurrent.CancellationException -> L40
            r10.f4708h = r0     // Catch: java.util.concurrent.CancellationException -> L40
            r10.f4709i = r8     // Catch: java.util.concurrent.CancellationException -> L40
            r10.f4710j = r2     // Catch: java.util.concurrent.CancellationException -> L40
            r5 = 2
            r10.f4712l = r5     // Catch: java.util.concurrent.CancellationException -> L40
            boolean r6 = r0.a()     // Catch: java.util.concurrent.CancellationException -> L40
            if (r6 == 0) goto L16b
            v1.i r1 = r10.l()     // Catch: java.util.concurrent.CancellationException -> L40
            v1.g r1 = r1.j(r12)     // Catch: java.util.concurrent.CancellationException -> L40
            if (r1 != 0) goto L165
            v1.i r1 = r10.l()     // Catch: java.util.concurrent.CancellationException -> L40
            G.X r1 = G.C0089d.E(r1)     // Catch: java.util.concurrent.CancellationException -> L40
            java.lang.Object r1 = r1.v(r3, r10)     // Catch: java.util.concurrent.CancellationException -> L40
            goto L17c
        L165:
            java.lang.ClassCastException r0 = new java.lang.ClassCastException     // Catch: java.util.concurrent.CancellationException -> L40
            r0.<init>()     // Catch: java.util.concurrent.CancellationException -> L40
            throw r0     // Catch: java.util.concurrent.CancellationException -> L40
        L16b:
            G.Y r6 = new G.Y     // Catch: java.util.concurrent.CancellationException -> L40
            r7 = 2
            r6.<init>(r7, r3)     // Catch: java.util.concurrent.CancellationException -> L40
            D1.i.b(r1)     // Catch: java.util.concurrent.CancellationException -> L40
            G.X r1 = G.C0089d.E(r1)     // Catch: java.util.concurrent.CancellationException -> L40
            java.lang.Object r1 = r1.v(r6, r10)     // Catch: java.util.concurrent.CancellationException -> L40
        L17c:
            if (r1 != r11) goto L111
            return r11
        L17f:
            r1.m r0 = r1.C0871m.f7018a
            return r0
        L182:
            r0 = move-exception
        L183:
            r2 = r14
            goto L188
        L185:
            r0 = move-exception
            r14 = r15
            goto L183
        L188:
            java.lang.Object r1 = r2.f943d
            m.h r1 = (m.C0458h) r1
            if (r1 != 0) goto L18f
            goto L196
        L18f:
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            G.j0 r1 = r1.f4825i
            r1.setValue(r3)
        L196:
            java.lang.Object r1 = r2.f943d
            m.h r1 = (m.C0458h) r1
            if (r1 == 0) goto L1a7
            long r1 = r1.f4823g
            long r3 = r9.f4841g
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L1a7
            r1 = 0
            r9.f4843i = r1
        L1a7:
            throw r0
    }

    public static final m.D c(m.G r10, float r11, m.C r12, G.C0113p r13) {
            r0 = 0
            java.lang.Float r2 = java.lang.Float.valueOf(r0)
            java.lang.Float r3 = java.lang.Float.valueOf(r11)
            y.s r4 = m.n0.f4862a
            r8 = 33208(0x81b8, float:4.6534E-41)
            r9 = 0
            java.lang.String r6 = "FloatAnimation"
            r1 = r10
            r5 = r12
            r7 = r13
            m.D r10 = e(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r10
    }

    public static java.lang.Object d(m.C0460j r11, java.lang.Float r12, m.Q r13, x1.i r14) {
            m.X r4 = m.X.f4725f
            G.j0 r0 = r11.f4839e
            java.lang.Object r8 = r0.getValue()
            m.o r10 = r11.f4840f
            m.Y r1 = new m.Y
            y.s r7 = r11.f4838d
            r5 = r1
            r6 = r13
            r9 = r12
            r5.<init>(r6, r7, r8, r9, r10)
            long r2 = r11.f4841g
            r0 = r11
            r5 = r14
            java.lang.Object r11 = b(r0, r1, r2, r4, r5)
            w1.a r12 = w1.a.f7763d
            if (r11 != r12) goto L21
            goto L23
        L21:
            r1.m r11 = r1.C0871m.f7018a
        L23:
            return r11
    }

    public static final m.D e(m.G r6, java.lang.Number r7, java.lang.Number r8, y.s r9, m.C r10, java.lang.String r11, G.C0113p r12, int r13, int r14) {
            java.lang.Object r11 = r12.K()
            G.W r14 = G.C0105l.f1474a
            if (r11 != r14) goto L16
            m.D r11 = new m.D
            r0 = r11
            r1 = r6
            r2 = r7
            r3 = r8
            r4 = r9
            r5 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            r12.e0(r11)
        L16:
            m.D r11 = (m.D) r11
            r9 = r13 & 112(0x70, float:1.57E-43)
            r9 = r9 ^ 48
            r0 = 32
            r1 = 1
            r2 = 0
            if (r9 <= r0) goto L28
            boolean r9 = r12.h(r7)
            if (r9 != 0) goto L2c
        L28:
            r9 = r13 & 48
            if (r9 != r0) goto L2e
        L2c:
            r9 = r1
            goto L2f
        L2e:
            r9 = r2
        L2f:
            r0 = r13 & 896(0x380, float:1.256E-42)
            r0 = r0 ^ 384(0x180, float:5.38E-43)
            r3 = 256(0x100, float:3.59E-43)
            if (r0 <= r3) goto L3d
            boolean r0 = r12.h(r8)
            if (r0 != 0) goto L41
        L3d:
            r0 = r13 & 384(0x180, float:5.38E-43)
            if (r0 != r3) goto L43
        L41:
            r0 = r1
            goto L44
        L43:
            r0 = r2
        L44:
            r9 = r9 | r0
            r0 = 57344(0xe000, float:8.0356E-41)
            r0 = r0 & r13
            r0 = r0 ^ 24576(0x6000, float:3.4438E-41)
            r3 = 16384(0x4000, float:2.2959E-41)
            if (r0 <= r3) goto L55
            boolean r0 = r12.h(r10)
            if (r0 != 0) goto L5b
        L55:
            r13 = r13 & 24576(0x6000, float:3.4438E-41)
            if (r13 != r3) goto L5a
            goto L5b
        L5a:
            r1 = r2
        L5b:
            r9 = r9 | r1
            java.lang.Object r13 = r12.K()
            if (r9 != 0) goto L64
            if (r13 != r14) goto L72
        L64:
            O0.c r13 = new O0.c
            r5 = 1
            r0 = r13
            r1 = r7
            r2 = r11
            r3 = r8
            r4 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            r12.e0(r13)
        L72:
            kotlin.jvm.functions.Function0 r13 = (kotlin.jvm.functions.Function0) r13
            G.C0089d.g(r13, r12)
            boolean r7 = r12.h(r6)
            java.lang.Object r8 = r12.K()
            if (r7 != 0) goto L83
            if (r8 != r14) goto L8d
        L83:
            A.y r8 = new A.y
            r7 = 14
            r8.<init>(r6, r7, r11)
            r12.e0(r8)
        L8d:
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            G.C0089d.d(r11, r8, r12)
            return r11
    }

    public static final m.AbstractC0465o f(m.AbstractC0465o r4) {
            m.o r0 = r4.c()
            int r1 = r0.b()
            r2 = 0
        L9:
            if (r2 >= r1) goto L15
            float r3 = r4.a(r2)
            r0.e(r3, r2)
            int r2 = r2 + 1
            goto L9
        L15:
            return r0
    }

    public static final void g(m.C0458h r2, long r3, float r5, m.InterfaceC0456f r6, m.C0460j r7, kotlin.jvm.functions.Function1 r8) {
            r0 = 0
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 != 0) goto La
            long r0 = r6.c()
            goto L11
        La:
            long r0 = r2.f4819c
            long r0 = r3 - r0
            float r0 = (float) r0
            float r0 = r0 / r5
            long r0 = (long) r0
        L11:
            r2.f4823g = r3
            java.lang.Object r3 = r6.b(r0)
            G.j0 r4 = r2.f4821e
            r4.setValue(r3)
            m.o r3 = r6.g(r0)
            r2.f4822f = r3
            boolean r3 = r6.f(r0)
            if (r3 == 0) goto L33
            long r3 = r2.f4823g
            r2.f4824h = r3
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            G.j0 r4 = r2.f4825i
            r4.setValue(r3)
        L33:
            m(r2, r7)
            r8.invoke(r2)
            return
    }

    public static final float h(v1.i r1) {
            S.b r0 = S.b.f2848s
            v1.g r1 = r1.j(r0)
            S.r r1 = (S.r) r1
            if (r1 == 0) goto Lf
            float r1 = r1.q()
            goto L11
        Lf:
            r1 = 1065353216(0x3f800000, float:1.0)
        L11:
            r0 = 0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L17
            return r1
        L17:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "negative scale factor"
            r1.<init>(r0)
            throw r1
    }

    public static m.C i(m.InterfaceC0471v r4) {
            r0 = 0
            long r0 = (long) r0
            m.C r2 = new m.C
            r3 = 1
            r2.<init>(r4, r3, r0)
            return r2
    }

    public static final m.G j(G.C0113p r2) {
            java.lang.Object r0 = r2.K()
            G.W r1 = G.C0105l.f1474a
            if (r0 != r1) goto L10
            m.G r0 = new m.G
            r0.<init>()
            r2.e0(r0)
        L10:
            m.G r0 = (m.G) r0
            r1 = 0
            r0.a(r1, r2)
            return r0
    }

    public static m.Q k(float r1, java.lang.Object r2, int r3) {
            r0 = r3 & 2
            if (r0 == 0) goto L7
            r1 = 1153138688(0x44bb8000, float:1500.0)
        L7:
            r3 = r3 & 4
            if (r3 == 0) goto Lc
            r2 = 0
        Lc:
            m.Q r3 = new m.Q
            r0 = 1065353216(0x3f800000, float:1.0)
            r3.<init>(r0, r1, r2)
            return r3
    }

    public static m.m0 l(int r1, int r2, m.InterfaceC0472w r3, int r4) {
            r0 = r4 & 2
            if (r0 == 0) goto L5
            r2 = 0
        L5:
            r4 = r4 & 4
            if (r4 == 0) goto Lb
            m.s r3 = m.AbstractC0473x.f4930a
        Lb:
            m.m0 r4 = new m.m0
            r4.<init>(r1, r2, r3)
            return r4
    }

    public static final void m(m.C0458h r5, m.C0460j r6) {
            G.j0 r0 = r5.f4821e
            java.lang.Object r0 = r0.getValue()
            G.j0 r1 = r6.f4839e
            r1.setValue(r0)
            m.o r0 = r6.f4840f
            m.o r1 = r5.f4822f
            int r2 = r0.b()
            r3 = 0
        L14:
            if (r3 >= r2) goto L20
            float r4 = r1.a(r3)
            r0.e(r4, r3)
            int r3 = r3 + 1
            goto L14
        L20:
            long r0 = r5.f4824h
            r6.f4842h = r0
            long r0 = r5.f4823g
            r6.f4841g = r0
            G.j0 r5 = r5.f4825i
            java.lang.Object r5 = r5.getValue()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            r6.f4843i = r5
            return
    }
}
