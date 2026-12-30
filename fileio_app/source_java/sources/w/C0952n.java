package w;
/* renamed from: w.n  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0952n implements o0.InterfaceC0529E {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ w.Q f7597a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function1 f7598b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ F0.y f7599c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ D.N f7600d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ L0.b f7601e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ int f7602f;

    public C0952n(w.Q r1, kotlin.jvm.functions.Function1 r2, F0.y r3, D.N r4, L0.b r5, int r6) {
            r0 = this;
            r0.<init>()
            r0.f7597a = r1
            r0.f7598b = r2
            r0.f7599c = r3
            r0.f7600d = r4
            r0.f7601e = r5
            r0.f7602f = r6
            return
    }

    @Override // o0.InterfaceC0529E
    public final o0.InterfaceC0530F c(o0.InterfaceC0531G r32, java.util.List r33, long r34) {
            r31 = this;
            r1 = r31
            r14 = r34
            w.Q r0 = r1.f7597a
            Q.i r2 = Q.t.c()
            r16 = 0
            if (r2 == 0) goto L13
            kotlin.jvm.functions.Function1 r3 = r2.f()
            goto L15
        L13:
            r3 = r16
        L15:
            Q.i r4 = Q.t.d(r2)
            w.p0 r12 = r0.d()     // Catch: java.lang.Throwable -> L294
            Q.t.f(r2, r4, r3)
            if (r12 == 0) goto L26
            z0.D r2 = r12.f7642a
            r13 = r2
            goto L28
        L26:
            r13 = r16
        L28:
            w.Y r2 = r0.f7404a
            L0.k r10 = r32.getLayoutDirection()
            int r3 = r2.f7473f
            boolean r4 = r2.f7472e
            int r5 = r2.f7470c
            if (r13 == 0) goto L10e
            z0.m r7 = r13.f8096b
            A0.t r6 = r7.f8153a
            boolean r6 = r6.b()
            if (r6 == 0) goto L42
            goto L10e
        L42:
            z0.C r6 = r13.f8095a
            z0.f r8 = r6.f8085a
            z0.f r9 = r2.f7468a
            boolean r8 = D1.i.a(r8, r9)
            if (r8 == 0) goto L10e
            z0.G r8 = r6.f8086b
            z0.G r9 = r2.f7469b
            boolean r8 = r8.c(r9)
            if (r8 == 0) goto L10e
            java.util.List r8 = r6.f8087c
            java.util.List r9 = r2.f7476i
            boolean r8 = D1.i.a(r8, r9)
            if (r8 == 0) goto L10e
            int r8 = r6.f8088d
            if (r8 != r5) goto L10e
            boolean r8 = r6.f8089e
            if (r8 != r4) goto L10e
            int r8 = r6.f8090f
            boolean r8 = i0.c.p(r8, r3)
            if (r8 == 0) goto L10e
            L0.b r8 = r6.f8091g
            L0.b r9 = r2.f7474g
            boolean r8 = D1.i.a(r8, r9)
            if (r8 == 0) goto L10e
            L0.k r8 = r6.f8092h
            if (r8 != r10) goto L10e
            E0.e r8 = r6.f8093i
            E0.e r9 = r2.f7475h
            boolean r8 = D1.i.a(r8, r9)
            if (r8 != 0) goto L8c
            goto L10e
        L8c:
            int r8 = L0.a.j(r34)
            r18 = r12
            long r11 = r6.f8094j
            int r9 = L0.a.j(r11)
            if (r8 == r9) goto L9c
            goto L107
        L9c:
            r9 = 2
            if (r4 != 0) goto La6
            boolean r8 = i0.c.p(r3, r9)
            if (r8 != 0) goto La6
            goto Lba
        La6:
            int r8 = L0.a.h(r34)
            int r9 = L0.a.h(r11)
            if (r8 != r9) goto L107
            int r8 = L0.a.g(r34)
            int r9 = L0.a.g(r11)
            if (r8 != r9) goto L107
        Lba:
            z0.C r12 = new z0.C
            int r8 = r6.f8090f
            L0.b r9 = r6.f8091g
            z0.f r3 = r6.f8085a
            z0.G r4 = r2.f7469b
            java.util.List r5 = r6.f8087c
            int r10 = r6.f8088d
            boolean r11 = r6.f8089e
            L0.k r2 = r6.f8092h
            E0.e r6 = r6.f8093i
            r20 = r2
            r2 = r12
            r21 = r6
            r6 = r10
            r10 = r7
            r7 = r11
            r11 = 0
            r17 = 2
            r1 = r10
            r10 = r20
            r19 = r0
            r0 = r17
            r11 = r21
            r0 = r12
            r23 = r13
            r22 = r18
            r12 = r34
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            float r2 = r1.f8156d
            int r2 = w.N.k(r2)
            float r3 = r1.f8157e
            int r3 = w.N.k(r3)
            long r2 = i0.c.c(r2, r3)
            long r2 = F1.a.v(r14, r2)
            z0.D r4 = new z0.D
            r4.<init>(r0, r1, r2)
            goto L1d5
        L107:
            r19 = r0
            r23 = r13
            r22 = r18
            goto L114
        L10e:
            r19 = r0
            r22 = r12
            r23 = r13
        L114:
            r2.a(r10)
            int r0 = L0.a.j(r34)
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r4 != 0) goto L127
            r6 = 2
            boolean r7 = i0.c.p(r3, r6)
            if (r7 == 0) goto L132
        L127:
            boolean r6 = L0.a.d(r34)
            if (r6 == 0) goto L132
            int r6 = L0.a.h(r34)
            goto L133
        L132:
            r6 = r1
        L133:
            if (r4 != 0) goto L13f
            r4 = 2
            boolean r7 = i0.c.p(r3, r4)
            if (r7 == 0) goto L13f
            r28 = 1
            goto L141
        L13f:
            r28 = r5
        L141:
            java.lang.String r4 = "layoutIntrinsics must be called first"
            if (r0 != r6) goto L146
            goto L156
        L146:
            A0.t r5 = r2.f7477j
            if (r5 == 0) goto L28c
            float r5 = r5.c()
            int r5 = w.N.k(r5)
            int r6 = a.AbstractC0220a.u(r5, r0, r6)
        L156:
            z0.m r0 = new z0.m
            A0.t r5 = r2.f7477j
            if (r5 == 0) goto L284
            int r4 = L0.a.g(r34)
            r7 = 262142(0x3fffe, float:3.67339E-40)
            r12 = 0
            int r8 = java.lang.Math.min(r12, r7)
            if (r6 != r1) goto L16c
            r6 = r1
            goto L170
        L16c:
            int r6 = java.lang.Math.min(r6, r7)
        L170:
            if (r6 != r1) goto L174
            r7 = r8
            goto L175
        L174:
            r7 = r6
        L175:
            int r7 = F1.a.i(r7)
            if (r4 != r1) goto L17c
            goto L180
        L17c:
            int r1 = java.lang.Math.min(r7, r4)
        L180:
            int r4 = java.lang.Math.min(r7, r12)
            long r26 = F1.a.a(r8, r6, r4, r1)
            r1 = 2
            boolean r29 = i0.c.p(r3, r1)
            r24 = r0
            r25 = r5
            r24.<init>(r25, r26, r28, r29)
            float r1 = r0.f8156d
            int r1 = w.N.k(r1)
            float r3 = r0.f8157e
            int r3 = w.N.k(r3)
            long r3 = i0.c.c(r1, r3)
            long r8 = F1.a.v(r14, r3)
            z0.D r1 = new z0.D
            z0.C r13 = new z0.C
            int r11 = r2.f7473f
            L0.b r7 = r2.f7474g
            z0.f r3 = r2.f7468a
            z0.G r4 = r2.f7469b
            java.util.List r5 = r2.f7476i
            int r6 = r2.f7470c
            boolean r12 = r2.f7472e
            E0.e r2 = r2.f7475h
            r18 = r2
            r2 = r13
            r20 = r7
            r7 = r12
            r14 = r8
            r8 = r11
            r9 = r20
            r11 = r18
            r30 = r13
            r12 = r34
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r2 = r30
            r1.<init>(r2, r0, r14)
            r4 = r1
        L1d5:
            r0 = 32
            long r1 = r4.f8097c
            long r5 = r1 >> r0
            int r0 = (int) r5
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r5
            int r1 = (int) r1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            int r0 = r0.intValue()
            int r1 = r1.intValue()
            r2 = r23
            boolean r2 = D1.i.a(r2, r4)
            if (r2 != 0) goto L222
            w.p0 r2 = new w.p0
            r3 = r22
            if (r3 == 0) goto L204
            o0.p r3 = r3.f7644c
            goto L206
        L204:
            r3 = r16
        L206:
            r2.<init>(r4, r3)
            r3 = r19
            G.j0 r5 = r3.f7412i
            r5.setValue(r2)
            r2 = 0
            r3.f7419p = r2
            r5 = r31
            kotlin.jvm.functions.Function1 r6 = r5.f7598b
            r6.invoke(r4)
            F0.y r6 = r5.f7599c
            D.N r7 = r5.f7600d
            w.N.q(r3, r6, r7)
            goto L227
        L222:
            r5 = r31
            r3 = r19
            r2 = 0
        L227:
            int r6 = r5.f7602f
            r7 = 1
            if (r6 != r7) goto L237
            z0.m r6 = r4.f8096b
            float r2 = r6.b(r2)
            int r8 = w.N.k(r2)
            goto L238
        L237:
            r8 = r2
        L238:
            L0.b r2 = r5.f7601e
            float r2 = r2.d0(r8)
            L0.e r6 = new L0.e
            r6.<init>(r2)
            G.j0 r2 = r3.f7410g
            r2.setValue(r6)
            o0.l r2 = o0.AbstractC0551c.f5263a
            float r3 = r4.f8098d
            int r3 = java.lang.Math.round(r3)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r1.g r6 = new r1.g
            r6.<init>(r2, r3)
            o0.l r2 = o0.AbstractC0551c.f5264b
            float r3 = r4.f8099e
            int r3 = java.lang.Math.round(r3)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r1.g r4 = new r1.g
            r4.<init>(r2, r3)
            r1.g[] r2 = new r1.C0865g[]{r6, r4}
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r4 = 2
            int r4 = s1.w.L(r4)
            r3.<init>(r4)
            s1.w.M(r3, r2)
            w.e r2 = w.C0943e.f7504g
            r4 = r32
            o0.F r0 = r4.s(r0, r1, r3, r2)
            return r0
        L284:
            r5 = r31
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r4)
            throw r0
        L28c:
            r5 = r31
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r4)
            throw r0
        L294:
            r0 = move-exception
            r5 = r1
            r1 = r0
            Q.t.f(r2, r4, r3)
            throw r1
    }

    @Override // o0.InterfaceC0529E
    public final int h(o0.InterfaceC0561m r1, java.util.List r2, int r3) {
            r0 = this;
            w.Q r2 = r0.f7597a
            w.Y r3 = r2.f7404a
            L0.k r1 = r1.getLayoutDirection()
            r3.a(r1)
            w.Y r1 = r2.f7404a
            A0.t r1 = r1.f7477j
            if (r1 == 0) goto L1a
            float r1 = r1.c()
            int r1 = w.N.k(r1)
            return r1
        L1a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "layoutIntrinsics must be called first"
            r1.<init>(r2)
            throw r1
    }
}
