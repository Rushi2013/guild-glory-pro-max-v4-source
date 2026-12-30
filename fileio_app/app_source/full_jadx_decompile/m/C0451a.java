package m;
/* renamed from: m.a  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0451a extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f4759e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f4760f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f4761g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f4762h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f4763i;

    public /* synthetic */ C0451a(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, java.lang.Object r4, int r5) {
            r0 = this;
            r0.f4759e = r5
            r0.f4760f = r1
            r0.f4761g = r2
            r0.f4762h = r3
            r0.f4763i = r4
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r14) {
            r13 = this;
            int r0 = r13.f4759e
            switch(r0) {
                case 0: goto L1a6;
                case 1: goto Lcc;
                case 2: goto L68;
                case 3: goto L48;
                default: goto L5;
            }
        L5:
            G.I r14 = (G.I) r14
            java.lang.Object r14 = r13.f4760f
            w.Q r14 = (w.Q) r14
            boolean r0 = r14.b()
            if (r0 == 0) goto L42
            D1.t r0 = new D1.t
            r0.<init>()
            P.h r1 = new P.h
            y.s r2 = r14.f7407d
            w.r r3 = r14.f7423t
            r4 = 14
            r1.<init>(r2, r3, r0, r4)
            java.lang.Object r2 = r13.f4761g
            F0.z r2 = (F0.z) r2
            F0.t r3 = r2.f1292a
            java.lang.Object r4 = r13.f4762h
            F0.y r4 = (F0.y) r4
            java.lang.Object r5 = r13.f4763i
            F0.m r5 = (F0.m) r5
            w.r r6 = r14.f7424u
            r3.d(r4, r5, r1, r6)
            F0.E r1 = new F0.E
            r1.<init>(r2, r3)
            java.util.concurrent.atomic.AtomicReference r2 = r2.f1293b
            r2.set(r1)
            r0.f943d = r1
            r14.f7408e = r1
        L42:
            w.m r14 = new w.m
            r14.<init>()
            return r14
        L48:
            G.I r14 = (G.I) r14
            F0.n r14 = new F0.n
            java.lang.Object r0 = r13.f4761g
            t.r r0 = (t.r) r0
            java.lang.Object r1 = r13.f4762h
            o0.V r1 = (o0.C0545V) r1
            java.lang.Object r2 = r13.f4763i
            t.L r2 = (t.L) r2
            r14.<init>(r0, r1, r2)
            java.lang.Object r0 = r13.f4760f
            t.A r0 = (t.C0893A) r0
            r0.f7187c = r14
            O0.a r14 = new O0.a
            r1 = 6
            r14.<init>(r1, r0)
            return r14
        L68:
            m.h r14 = (m.C0458h) r14
            G.j0 r0 = r14.f4821e
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            java.lang.Object r1 = r13.f4760f
            D1.q r1 = (D1.q) r1
            float r2 = r1.f940d
            float r0 = r0 - r2
            java.lang.Object r2 = r13.f4761g
            p.p0 r2 = (p.C0664p0) r2
            float r2 = r2.a(r0)
            G.j0 r3 = r14.f4821e
            java.lang.Object r3 = r3.getValue()
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            r1.f940d = r3
            y.s r1 = r14.f4817a
            java.lang.Object r1 = r1.f7950f
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            m.o r3 = r14.f4822f
            java.lang.Object r1 = r1.invoke(r3)
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            java.lang.Object r3 = r13.f4762h
            D1.q r3 = (D1.q) r3
            r3.f940d = r1
            float r0 = r0 - r2
            float r0 = java.lang.Math.abs(r0)
            r1 = 1056964608(0x3f000000, float:0.5)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto Lc2
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            G.j0 r1 = r14.f4825i
            r1.setValue(r0)
            D1.j r14 = r14.f4820d
            r14.invoke()
        Lc2:
            java.lang.Object r14 = r13.f4763i
            p.m r14 = (p.C0657m) r14
            r14.getClass()
            r1.m r14 = r1.C0871m.f7018a
            return r14
        Lcc:
            java.lang.Number r14 = (java.lang.Number) r14
            long r0 = r14.longValue()
            java.lang.Object r14 = r13.f4760f
            G.c0 r14 = (G.InterfaceC0088c0) r14
            java.lang.Object r14 = r14.getValue()
            G.S0 r14 = (G.S0) r14
            if (r14 == 0) goto Le9
            java.lang.Object r14 = r14.getValue()
            java.lang.Number r14 = (java.lang.Number) r14
            long r2 = r14.longValue()
            goto Lea
        Le9:
            r2 = r0
        Lea:
            java.lang.Object r14 = r13.f4761g
            m.G r14 = (m.G) r14
            long r4 = r14.f4667c
            r6 = -9223372036854775808
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            I.d r5 = r14.f4665a
            r6 = 1
            java.lang.Object r7 = r13.f4763i
            M1.w r7 = (M1.InterfaceC0156w) r7
            r8 = 0
            java.lang.Object r9 = r13.f4762h
            D1.q r9 = (D1.q) r9
            if (r4 == 0) goto L111
            float r4 = r9.f940d
            v1.i r10 = r7.n()
            float r10 = m.AbstractC0455e.h(r10)
            int r4 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r4 != 0) goto L111
            goto L12e
        L111:
            r14.f4667c = r0
            int r0 = r5.f1755f
            if (r0 <= 0) goto L124
            java.lang.Object[] r1 = r5.f1753d
            r4 = r8
        L11a:
            r10 = r1[r4]
            m.D r10 = (m.D) r10
            r10.f4656j = r6
            int r4 = r4 + 1
            if (r4 < r0) goto L11a
        L124:
            v1.i r0 = r7.n()
            float r0 = m.AbstractC0455e.h(r0)
            r9.f940d = r0
        L12e:
            float r0 = r9.f940d
            r1 = 0
            int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r1 != 0) goto L14f
            int r14 = r5.f1755f
            if (r14 <= 0) goto L1a3
            java.lang.Object[] r0 = r5.f1753d
        L13b:
            r1 = r0[r8]
            m.D r1 = (m.D) r1
            m.Y r2 = r1.f4654h
            java.lang.Object r2 = r2.f4748c
            G.j0 r3 = r1.f4653g
            r3.setValue(r2)
            r1.f4656j = r6
            int r8 = r8 + 1
            if (r8 < r14) goto L13b
            goto L1a3
        L14f:
            long r9 = r14.f4667c
            long r2 = r2 - r9
            float r1 = (float) r2
            float r1 = r1 / r0
            long r0 = (long) r1
            int r2 = r5.f1755f
            if (r2 <= 0) goto L197
            java.lang.Object[] r3 = r5.f1753d
            r5 = r6
            r4 = r8
        L15d:
            r7 = r3[r4]
            m.D r7 = (m.D) r7
            boolean r9 = r7.f4655i
            if (r9 != 0) goto L18d
            m.G r9 = r7.f4658l
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
            G.j0 r9 = r9.f4666b
            r9.setValue(r10)
            boolean r9 = r7.f4656j
            if (r9 == 0) goto L176
            r7.f4656j = r8
            r7.f4657k = r0
        L176:
            long r9 = r7.f4657k
            long r9 = r0 - r9
            m.Y r11 = r7.f4654h
            java.lang.Object r11 = r11.b(r9)
            G.j0 r12 = r7.f4653g
            r12.setValue(r11)
            m.Y r11 = r7.f4654h
            boolean r9 = r11.f(r9)
            r7.f4655i = r9
        L18d:
            boolean r7 = r7.f4655i
            if (r7 != 0) goto L192
            r5 = r8
        L192:
            int r4 = r4 + 1
            if (r4 < r2) goto L15d
            goto L198
        L197:
            r5 = r6
        L198:
            r0 = r5 ^ 1
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            G.j0 r14 = r14.f4668d
            r14.setValue(r0)
        L1a3:
            r1.m r14 = r1.C0871m.f7018a
            return r14
        L1a6:
            m.h r14 = (m.C0458h) r14
            java.lang.Object r0 = r13.f4760f
            m.d r0 = (m.C0454d) r0
            m.j r1 = r0.f4781c
            m.AbstractC0455e.m(r14, r1)
            G.j0 r1 = r14.f4821e
            java.lang.Object r2 = r1.getValue()
            java.lang.Object r2 = m.C0454d.a(r0, r2)
            java.lang.Object r1 = r1.getValue()
            boolean r1 = D1.i.a(r2, r1)
            java.lang.Object r3 = r13.f4762h
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            if (r1 != 0) goto L1f2
            m.j r1 = r0.f4781c
            G.j0 r1 = r1.f4839e
            r1.setValue(r2)
            java.lang.Object r1 = r13.f4761g
            m.j r1 = (m.C0460j) r1
            G.j0 r1 = r1.f4839e
            r1.setValue(r2)
            if (r3 == 0) goto L1de
            r3.invoke(r0)
        L1de:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            G.j0 r1 = r14.f4825i
            r1.setValue(r0)
            D1.j r14 = r14.f4820d
            r14.invoke()
            java.lang.Object r14 = r13.f4763i
            D1.p r14 = (D1.p) r14
            r0 = 1
            r14.f939d = r0
            goto L1f7
        L1f2:
            if (r3 == 0) goto L1f7
            r3.invoke(r0)
        L1f7:
            r1.m r14 = r1.C0871m.f7018a
            return r14
    }
}
