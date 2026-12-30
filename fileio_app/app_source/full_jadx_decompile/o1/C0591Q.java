package o1;
/* renamed from: o1.Q  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0591Q implements kotlin.jvm.functions.Function2 {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f5366d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5367e;

    public /* synthetic */ C0591Q(int r1, java.lang.Object r2) {
            r0 = this;
            r0.f5366d = r1
            r0.f5367e = r2
            r0.<init>()
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r18, java.lang.Object r19) {
            r17 = this;
            r0 = r17
            r1.m r1 = r1.C0871m.f7018a
            r2 = 0
            G.W r3 = G.C0105l.f1474a
            java.lang.Object r4 = r0.f5367e
            r5 = 2
            int r6 = r0.f5366d
            switch(r6) {
                case 0: goto L5c;
                default: goto Lf;
            }
        Lf:
            r15 = r18
            G.p r15 = (G.C0113p) r15
            r6 = r19
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            r6 = r6 & 3
            if (r6 != r5) goto L2a
            boolean r5 = r15.B()
            if (r5 != 0) goto L26
            goto L2a
        L26:
            r15.P()
            goto L5b
        L2a:
            r5 = 642780439(0x26500d17, float:7.2182237E-16)
            r15.U(r5)
            q1.f r4 = (q1.C0779f) r4
            boolean r5 = r15.h(r4)
            java.lang.Object r6 = r15.K()
            if (r5 != 0) goto L3e
            if (r6 != r3) goto L47
        L3e:
            o1.e r6 = new o1.e
            r3 = 4
            r6.<init>(r4, r3)
            r15.e0(r6)
        L47:
            r7 = r6
            kotlin.jvm.functions.Function0 r7 = (kotlin.jvm.functions.Function0) r7
            r15.p(r2)
            O.o r2 = o1.AbstractC0594c.f5417a
            r12 = 0
            r16 = 805306368(0x30000000, float:4.656613E-10)
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r13 = 0
            r14 = 0
            D.k0.d(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
        L5b:
            return r1
        L5c:
            r6 = r18
            G.p r6 = (G.C0113p) r6
            r7 = r19
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            r7 = r7 & 3
            if (r7 != r5) goto L77
            boolean r7 = r6.B()
            if (r7 != 0) goto L73
            goto L77
        L73:
            r6.P()
            goto La1
        L77:
            G.c0 r4 = (G.InterfaceC0088c0) r4
            java.lang.Object r7 = r4.getValue()
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            r8 = 642472236(0x264b592c, float:7.0550624E-16)
            r6.U(r8)
            java.lang.Object r8 = r6.K()
            if (r8 != r3) goto L97
            o1.f r8 = new o1.f
            r8.<init>(r4, r5)
            r6.e0(r8)
        L97:
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            r6.p(r2)
            r2 = 48
            Y.d.p(r7, r8, r6, r2)
        La1:
            return r1
    }
}
