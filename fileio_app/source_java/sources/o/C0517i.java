package o;
/* renamed from: o.i  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0517i extends D1.j implements kotlin.jvm.functions.Function3 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f5187e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ boolean f5188f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5189g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5190h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5191i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5192j;

    public C0517i(D.N r2, boolean r3, F0.y r4, A.b0 r5, w.Q r6) {
            r1 = this;
            r0 = 1
            r1.f5187e = r0
            r1.f5189g = r2
            r1.f5188f = r3
            r1.f5190h = r4
            r1.f5191i = r5
            r1.f5192j = r6
            r2 = 3
            r1.<init>(r2)
            return
    }

    public C0517i(w.C0948j r2, boolean r3, S.q r4, kotlin.jvm.functions.Function3 r5, kotlin.jvm.functions.Function0 r6) {
            r1 = this;
            r0 = 0
            r1.f5187e = r0
            r1.f5189g = r2
            r1.f5188f = r3
            r1.f5190h = r4
            r1.f5191i = r5
            D1.j r6 = (D1.j) r6
            r1.f5192j = r6
            r2 = 3
            r1.<init>(r2)
            return
    }

    @Override // kotlin.jvm.functions.Function3
    public final java.lang.Object invoke(java.lang.Object r10, java.lang.Object r11, java.lang.Object r12) {
            r9 = this;
            java.lang.Object r0 = r9.f5192j
            java.lang.Object r1 = r9.f5191i
            java.lang.Object r2 = r9.f5190h
            r3 = 0
            java.lang.Object r4 = r9.f5189g
            int r5 = r9.f5187e
            switch(r5) {
                case 0: goto L91;
                default: goto Le;
            }
        Le:
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
            java.lang.Number r11 = (java.lang.Number) r11
            int r11 = r11.intValue()
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            D.N r4 = (D.N) r4
            if (r12 == 0) goto L25
            goto L28
        L25:
            r4.b(r10)
        L28:
            if (r12 == 0) goto L2b
            goto L2e
        L2b:
            r4.b(r11)
        L2e:
            boolean r4 = r9.f5188f
            if (r4 != 0) goto L33
            goto L8c
        L33:
            F0.y r2 = (F0.y) r2
            int r4 = z0.C1002F.f8106c
            r4 = 32
            long r5 = r2.f1290b
            long r7 = r5 >> r4
            int r4 = (int) r7
            if (r10 != r4) goto L4b
            r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r5 & r7
            int r4 = (int) r4
            if (r11 != r4) goto L4b
            goto L8c
        L4b:
            int r4 = java.lang.Math.min(r10, r11)
            A.b0 r1 = (A.b0) r1
            w.G r5 = w.EnumC0936G.f7374d
            if (r4 < 0) goto L86
            int r4 = java.lang.Math.max(r10, r11)
            z0.f r2 = r2.f1289a
            java.lang.String r6 = r2.f8132a
            int r6 = r6.length()
            if (r4 > r6) goto L86
            r4 = 1
            if (r12 != 0) goto L6d
            if (r10 != r11) goto L69
            goto L6d
        L69:
            r1.f(r4)
            goto L73
        L6d:
            r1.p(r3)
            r1.n(r5)
        L73:
            w.Q r0 = (w.Q) r0
            F0.y r12 = new F0.y
            long r10 = Y.f.e(r10, r11)
            r1 = 0
            r12.<init>(r2, r10, r1)
            w.r r10 = r0.f7423t
            r10.invoke(r12)
            r3 = r4
            goto L8c
        L86:
            r1.p(r3)
            r1.n(r5)
        L8c:
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r3)
            return r10
        L91:
            o.c r10 = (o.C0511c) r10
            r6 = r11
            G.p r6 = (G.C0113p) r6
            java.lang.Number r12 = (java.lang.Number) r12
            int r11 = r12.intValue()
            r12 = r11 & 6
            if (r12 != 0) goto Laa
            boolean r12 = r6.f(r10)
            if (r12 == 0) goto La8
            r12 = 4
            goto La9
        La8:
            r12 = 2
        La9:
            r11 = r11 | r12
        Laa:
            r12 = r11 & 19
            r5 = 18
            if (r12 != r5) goto Lbb
            boolean r12 = r6.B()
            if (r12 != 0) goto Lb7
            goto Lbb
        Lb7:
            r6.P()
            goto Le2
        Lbb:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r3)
            w.j r4 = (w.C0948j) r4
            java.lang.Object r12 = r4.invoke(r6, r12)
            java.lang.String r12 = (java.lang.String) r12
            boolean r3 = L1.g.v0(r12)
            if (r3 != 0) goto Le5
            int r11 = r11 << 6
            r7 = r11 & 896(0x380, float:1.256E-42)
            r5 = r0
            D1.j r5 = (D1.j) r5
            boolean r11 = r9.f5188f
            r3 = r2
            S.q r3 = (S.q) r3
            r4 = r1
            kotlin.jvm.functions.Function3 r4 = (kotlin.jvm.functions.Function3) r4
            r0 = r12
            r1 = r11
            r2 = r10
            o.AbstractC0524p.b(r0, r1, r2, r3, r4, r5, r6, r7)
        Le2:
            r1.m r10 = r1.C0871m.f7018a
            return r10
        Le5:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "Label must not be blank"
            r10.<init>(r11)
            throw r10
    }
}
