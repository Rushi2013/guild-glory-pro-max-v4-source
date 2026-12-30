package p;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class R0 extends x1.h implements kotlin.jvm.functions.Function2 {

    /* renamed from: f  reason: collision with root package name */
    public java.lang.Object f5674f;

    /* renamed from: g  reason: collision with root package name */
    public java.lang.Object f5675g;

    /* renamed from: h  reason: collision with root package name */
    public D1.t f5676h;

    /* renamed from: i  reason: collision with root package name */
    public long f5677i;

    /* renamed from: j  reason: collision with root package name */
    public int f5678j;

    /* renamed from: k  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f5679k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ M1.InterfaceC0156w f5680l;

    /* renamed from: m  reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function3 f5681m;

    /* renamed from: n  reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function1 f5682n;

    /* renamed from: o  reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function1 f5683o;

    /* renamed from: p  reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function1 f5684p;

    /* renamed from: q  reason: collision with root package name */
    public final /* synthetic */ p.Q f5685q;

    public R0(M1.InterfaceC0156w r1, kotlin.jvm.functions.Function3 r2, kotlin.jvm.functions.Function1 r3, kotlin.jvm.functions.Function1 r4, kotlin.jvm.functions.Function1 r5, p.Q r6, v1.d r7) {
            r0 = this;
            r0.f5680l = r1
            r0.f5681m = r2
            r0.f5682n = r3
            r0.f5683o = r4
            r0.f5684p = r5
            r0.f5685q = r6
            r0.<init>(r7)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r10, v1.d r11) {
            r9 = this;
            p.R0 r8 = new p.R0
            kotlin.jvm.functions.Function1 r5 = r9.f5684p
            p.Q r6 = r9.f5685q
            M1.w r1 = r9.f5680l
            kotlin.jvm.functions.Function3 r2 = r9.f5681m
            kotlin.jvm.functions.Function1 r3 = r9.f5682n
            kotlin.jvm.functions.Function1 r4 = r9.f5683o
            r0 = r8
            r7 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.f5679k = r10
            return r8
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r21) {
            r20 = this;
            r0 = r20
            w1.a r1 = w1.a.f7763d
            int r2 = r0.f5678j
            p.Q r10 = r0.f5685q
            r11 = 0
            M1.w r12 = r0.f5680l
            r13 = 0
            r14 = 3
            kotlin.jvm.functions.Function3 r3 = r0.f5681m
            kotlin.jvm.functions.Function1 r15 = r0.f5684p
            kotlin.jvm.functions.Function1 r9 = r0.f5682n
            switch(r2) {
                case 0: goto L8a;
                case 1: goto L7f;
                case 2: goto L61;
                case 3: goto L52;
                case 4: goto L3c;
                case 5: goto L26;
                case 6: goto L1e;
                default: goto L16;
            }
        L16:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L1e:
            Y.d.o0(r21)
            r17 = r12
            r2 = r13
            goto L209
        L26:
            java.lang.Object r2 = r0.f5675g
            k0.s r2 = (k0.s) r2
            java.lang.Object r3 = r0.f5674f
            D1.t r3 = (D1.t) r3
            java.lang.Object r4 = r0.f5679k
            k0.A r4 = (k0.C0390A) r4
            Y.d.o0(r21)     // Catch: k0.C0403k -> L37
            goto L215
        L37:
            r17 = r12
            r12 = r9
            goto L1dc
        L3c:
            long r4 = r0.f5677i
            java.lang.Object r2 = r0.f5674f
            D1.t r2 = (D1.t) r2
            java.lang.Object r6 = r0.f5679k
            k0.A r6 = (k0.C0390A) r6
            Y.d.o0(r21)
            r11 = r2
            r7 = r4
            r14 = r6
            r16 = r15
            r2 = r21
            goto L177
        L52:
            long r4 = r0.f5677i
            java.lang.Object r2 = r0.f5674f
            D1.t r2 = (D1.t) r2
            java.lang.Object r6 = r0.f5679k
            k0.A r6 = (k0.C0390A) r6
            Y.d.o0(r21)
            goto L12a
        L61:
            long r4 = r0.f5677i
            D1.t r2 = r0.f5676h
            java.lang.Object r6 = r0.f5675g
            D1.t r6 = (D1.t) r6
            java.lang.Object r7 = r0.f5674f
            k0.s r7 = (k0.s) r7
            java.lang.Object r8 = r0.f5679k
            k0.A r8 = (k0.C0390A) r8
            Y.d.o0(r21)     // Catch: k0.C0403k -> L7b
            r11 = r8
            r8 = r7
            r7 = r6
            r6 = r21
            goto Le8
        L7b:
            r2 = r6
        L7c:
            r6 = r8
            goto L10b
        L7f:
            java.lang.Object r2 = r0.f5679k
            k0.A r2 = (k0.C0390A) r2
            Y.d.o0(r21)
            r4 = r21
        L88:
            r8 = r2
            goto L9d
        L8a:
            Y.d.o0(r21)
            java.lang.Object r2 = r0.f5679k
            k0.A r2 = (k0.C0390A) r2
            r0.f5679k = r2
            r4 = 1
            r0.f5678j = r4
            java.lang.Object r4 = p.U0.c(r2, r0, r14)
            if (r4 != r1) goto L88
            return r1
        L9d:
            r7 = r4
            k0.s r7 = (k0.s) r7
            r7.a()
            p.G0 r2 = new p.G0
            r2.<init>(r10, r13)
            M1.AbstractC0157x.p(r12, r13, r11, r2, r14)
            p.v0 r2 = p.U0.f5703a
            if (r3 == r2) goto Lb7
            p.H0 r2 = new p.H0
            r2.<init>(r3, r10, r7, r13)
            M1.AbstractC0157x.p(r12, r13, r11, r2, r14)
        Lb7:
            if (r9 == 0) goto Lc2
            r0.W0 r2 = r8.d()
            long r4 = r2.f()
            goto Lc7
        Lc2:
            r4 = 4611686018427387903(0x3fffffffffffffff, double:1.9999999999999998)
        Lc7:
            D1.t r2 = new D1.t
            r2.<init>()
            p.I0 r6 = new p.I0     // Catch: k0.C0403k -> L7c
            r6.<init>(r13)     // Catch: k0.C0403k -> L7c
            r0.f5679k = r8     // Catch: k0.C0403k -> L7c
            r0.f5674f = r7     // Catch: k0.C0403k -> L7c
            r0.f5675g = r2     // Catch: k0.C0403k -> L7c
            r0.f5676h = r2     // Catch: k0.C0403k -> L7c
            r0.f5677i = r4     // Catch: k0.C0403k -> L7c
            r11 = 2
            r0.f5678j = r11     // Catch: k0.C0403k -> L7c
            java.lang.Object r6 = r8.e(r4, r6, r0)     // Catch: k0.C0403k -> L7c
            if (r6 != r1) goto Le5
            return r1
        Le5:
            r11 = r8
            r8 = r7
            r7 = r2
        Le8:
            r2.f943d = r6     // Catch: k0.C0403k -> Lf8
            java.lang.Object r2 = r7.f943d     // Catch: k0.C0403k -> Lf8
            if (r2 != 0) goto Lfc
            p.J0 r2 = new p.J0     // Catch: k0.C0403k -> Lf8
            r2.<init>(r10, r13)     // Catch: k0.C0403k -> Lf8
            r6 = 0
            M1.AbstractC0157x.p(r12, r13, r6, r2, r14)     // Catch: k0.C0403k -> Lf8
            goto L135
        Lf8:
            r2 = r7
            r7 = r8
            r6 = r11
            goto L10b
        Lfc:
            k0.s r2 = (k0.s) r2     // Catch: k0.C0403k -> Lf8
            r2.a()     // Catch: k0.C0403k -> Lf8
            p.K0 r2 = new p.K0     // Catch: k0.C0403k -> Lf8
            r2.<init>(r10, r13)     // Catch: k0.C0403k -> Lf8
            r6 = 0
            M1.AbstractC0157x.p(r12, r13, r6, r2, r14)     // Catch: k0.C0403k -> Lf8
            goto L135
        L10b:
            if (r9 == 0) goto L117
            long r7 = r7.f4461c
            Y.c r11 = new Y.c
            r11.<init>(r7)
            r9.invoke(r11)
        L117:
            r0.f5679k = r6
            r0.f5674f = r2
            r0.f5675g = r13
            r0.f5676h = r13
            r0.f5677i = r4
            r0.f5678j = r14
            java.lang.Object r7 = p.U0.a(r6, r0)
            if (r7 != r1) goto L12a
            return r1
        L12a:
            p.L0 r7 = new p.L0
            r7.<init>(r10, r13)
            r8 = 0
            M1.AbstractC0157x.p(r12, r13, r8, r7, r14)
            r7 = r2
            r11 = r6
        L135:
            java.lang.Object r2 = r7.f943d
            if (r2 == 0) goto L215
            kotlin.jvm.functions.Function1 r6 = r0.f5683o
            if (r6 != 0) goto L14d
            if (r15 == 0) goto L215
            k0.s r2 = (k0.s) r2
            Y.c r1 = new Y.c
            long r2 = r2.f4461c
            r1.<init>(r2)
            r15.invoke(r1)
            goto L215
        L14d:
            k0.s r2 = (k0.s) r2
            r0.f5679k = r11
            r0.f5674f = r7
            r0.f5675g = r13
            r0.f5676h = r13
            r0.f5677i = r4
            r6 = 4
            r0.f5678j = r6
            p.v0 r6 = p.U0.f5703a
            r0.W0 r6 = r11.d()
            r16 = r15
            long r14 = r6.e()
            p.x0 r6 = new p.x0
            r6.<init>(r2, r13)
            java.lang.Object r2 = r11.f(r14, r6, r0)
            if (r2 != r1) goto L174
            return r1
        L174:
            r14 = r11
            r11 = r7
            r7 = r4
        L177:
            k0.s r2 = (k0.s) r2
            if (r2 != 0) goto L18f
            if (r16 == 0) goto L215
            java.lang.Object r1 = r11.f943d
            k0.s r1 = (k0.s) r1
            long r1 = r1.f4461c
            Y.c r3 = new Y.c
            r3.<init>(r1)
            r15 = r16
            r15.invoke(r3)
            goto L215
        L18f:
            r15 = r16
            p.M0 r4 = new p.M0
            r4.<init>(r10, r13)
            r5 = 0
            r6 = 3
            M1.AbstractC0157x.p(r12, r13, r5, r4, r6)
            p.v0 r4 = p.U0.f5703a
            if (r3 == r4) goto L1a7
            p.N0 r4 = new p.N0
            r4.<init>(r3, r10, r2, r13)
            M1.AbstractC0157x.p(r12, r13, r5, r4, r6)
        L1a7:
            p.Q0 r6 = new p.Q0     // Catch: k0.C0403k -> L1d8
            M1.w r4 = r0.f5680l     // Catch: k0.C0403k -> L1d8
            kotlin.jvm.functions.Function1 r5 = r0.f5683o     // Catch: k0.C0403k -> L1d8
            kotlin.jvm.functions.Function1 r3 = r0.f5684p     // Catch: k0.C0403k -> L1d8
            r16 = 0
            r17 = r3
            r3 = r6
            r13 = r6
            r6 = r17
            r18 = r7
            r7 = r11
            r8 = r10
            r17 = r12
            r12 = r9
            r9 = r16
            r3.<init>(r4, r5, r6, r7, r8, r9)     // Catch: k0.C0403k -> L1d5
            r0.f5679k = r14     // Catch: k0.C0403k -> L1d5
            r0.f5674f = r11     // Catch: k0.C0403k -> L1d5
            r0.f5675g = r2     // Catch: k0.C0403k -> L1d5
            r3 = 5
            r0.f5678j = r3     // Catch: k0.C0403k -> L1d5
            r4 = r18
            java.lang.Object r2 = r14.e(r4, r13, r0)     // Catch: k0.C0403k -> L1d5
            if (r2 != r1) goto L215
            return r1
        L1d5:
            r3 = r11
            r4 = r14
            goto L1dc
        L1d8:
            r17 = r12
            r12 = r9
            goto L1d5
        L1dc:
            if (r15 == 0) goto L1ec
            java.lang.Object r3 = r3.f943d
            k0.s r3 = (k0.s) r3
            long r5 = r3.f4461c
            Y.c r3 = new Y.c
            r3.<init>(r5)
            r15.invoke(r3)
        L1ec:
            if (r12 == 0) goto L1f8
            long r2 = r2.f4461c
            Y.c r5 = new Y.c
            r5.<init>(r2)
            r12.invoke(r5)
        L1f8:
            r2 = 0
            r0.f5679k = r2
            r0.f5674f = r2
            r0.f5675g = r2
            r3 = 6
            r0.f5678j = r3
            java.lang.Object r3 = p.U0.a(r4, r0)
            if (r3 != r1) goto L209
            return r1
        L209:
            p.F0 r1 = new p.F0
            r1.<init>(r10, r2)
            r4 = r17
            r3 = 0
            r5 = 3
            M1.AbstractC0157x.p(r4, r2, r3, r1, r5)
        L215:
            r1.m r1 = r1.C0871m.f7018a
            return r1
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            k0.A r1 = (k0.C0390A) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            p.R0 r1 = (p.R0) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
