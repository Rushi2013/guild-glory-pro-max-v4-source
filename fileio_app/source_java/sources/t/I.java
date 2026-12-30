package t;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class I implements P.k, P.c {

    /* renamed from: a  reason: collision with root package name */
    public final P.l f7208a;

    /* renamed from: b  reason: collision with root package name */
    public final G.C0102j0 f7209b;

    /* renamed from: c  reason: collision with root package name */
    public final java.util.LinkedHashSet f7210c;

    public I(P.k r3, java.util.Map r4) {
            r2 = this;
            t.G r0 = new t.G
            r1 = 0
            r0.<init>(r3, r1)
            G.T0 r3 = P.m.f2464a
            P.l r3 = new P.l
            r3.<init>(r4, r0)
            r2.<init>()
            r2.f7208a = r3
            G.W r3 = G.W.f1429i
            r4 = 0
            G.j0 r3 = G.C0089d.J(r4, r3)
            r2.f7209b = r3
            java.util.LinkedHashSet r3 = new java.util.LinkedHashSet
            r3.<init>()
            r2.f7210c = r3
            return
    }

    @Override // P.c
    public final void a(java.lang.Object r2) {
            r1 = this;
            G.j0 r0 = r1.f7209b
            java.lang.Object r0 = r0.getValue()
            P.c r0 = (P.c) r0
            if (r0 == 0) goto Le
            r0.a(r2)
            return
        Le:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "null wrappedHolder"
            r2.<init>(r0)
            throw r2
    }

    @Override // P.k
    public final boolean b(java.lang.Object r2) {
            r1 = this;
            P.l r0 = r1.f7208a
            boolean r2 = r0.b(r2)
            return r2
    }

    @Override // P.k
    public final F0.n c(java.lang.String r2, A.K r3) {
            r1 = this;
            P.l r0 = r1.f7208a
            F0.n r2 = r0.c(r2, r3)
            return r2
    }

    @Override // P.k
    public final java.lang.Object d(java.lang.String r2) {
            r1 = this;
            P.l r0 = r1.f7208a
            java.lang.Object r2 = r0.d(r2)
            return r2
    }

    @Override // P.c
    public final void e(java.lang.Object r8, O.o r9, G.C0113p r10, int r11) {
            r7 = this;
            r0 = -697180401(0xffffffffd671df0f, float:-6.6485083E13)
            r10.W(r0)
            r0 = r11 & 6
            if (r0 != 0) goto L15
            boolean r0 = r10.h(r8)
            if (r0 == 0) goto L12
            r0 = 4
            goto L13
        L12:
            r0 = 2
        L13:
            r0 = r0 | r11
            goto L16
        L15:
            r0 = r11
        L16:
            r1 = r11 & 48
            if (r1 != 0) goto L26
            boolean r1 = r10.h(r9)
            if (r1 == 0) goto L23
            r1 = 32
            goto L25
        L23:
            r1 = 16
        L25:
            r0 = r0 | r1
        L26:
            r1 = r11 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L36
            boolean r1 = r10.h(r7)
            if (r1 == 0) goto L33
            r1 = 256(0x100, float:3.59E-43)
            goto L35
        L33:
            r1 = 128(0x80, float:1.8E-43)
        L35:
            r0 = r0 | r1
        L36:
            r1 = r0 & 147(0x93, float:2.06E-43)
            r2 = 146(0x92, float:2.05E-43)
            if (r1 != r2) goto L47
            boolean r1 = r10.B()
            if (r1 != 0) goto L43
            goto L47
        L43:
            r10.P()
            goto L77
        L47:
            G.j0 r1 = r7.f7209b
            java.lang.Object r1 = r1.getValue()
            P.c r1 = (P.c) r1
            if (r1 == 0) goto L8c
            r0 = r0 & 126(0x7e, float:1.77E-43)
            r1.e(r8, r9, r10, r0)
            boolean r0 = r10.h(r7)
            boolean r1 = r10.h(r8)
            r0 = r0 | r1
            java.lang.Object r1 = r10.K()
            if (r0 != 0) goto L69
            G.W r0 = G.C0105l.f1474a
            if (r1 != r0) goto L72
        L69:
            r0.c0 r1 = new r0.c0
            r0 = 3
            r1.<init>(r7, r0, r8)
            r10.e0(r1)
        L72:
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            G.C0089d.d(r8, r1, r10)
        L77:
            G.s0 r10 = r10.t()
            if (r10 == 0) goto L8b
            A.a r6 = new A.a
            r5 = 8
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            r10.f1552d = r6
        L8b:
            return
        L8c:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "null wrappedHolder"
            r8.<init>(r9)
            throw r8
    }
}
