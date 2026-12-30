package o1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class j0 implements kotlin.jvm.functions.Function3 {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ q1.C0782i f5462d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ q1.C0779f f5463e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ G.InterfaceC0088c0 f5464f;

    public j0(q1.C0782i r1, q1.C0779f r2, G.InterfaceC0088c0 r3) {
            r0 = this;
            r0.<init>()
            r0.f5462d = r1
            r0.f5463e = r2
            r0.f5464f = r3
            return
    }

    @Override // kotlin.jvm.functions.Function3
    public final java.lang.Object invoke(java.lang.Object r12, java.lang.Object r13, java.lang.Object r14) {
            r11 = this;
            r.u r12 = (r.C0804u) r12
            G.p r13 = (G.C0113p) r13
            java.lang.Number r14 = (java.lang.Number) r14
            int r14 = r14.intValue()
            java.lang.String r0 = "$this$DropdownMenu"
            D1.i.e(r12, r0)
            r12 = r14 & 17
            r14 = 16
            if (r12 != r14) goto L20
            boolean r12 = r13.B()
            if (r12 != 0) goto L1c
            goto L20
        L1c:
            r13.P()
            goto L80
        L20:
            java.util.List r12 = q1.AbstractC0780g.f6377a
            java.util.Iterator r12 = r12.iterator()
        L26:
            boolean r14 = r12.hasNext()
            if (r14 == 0) goto L80
            java.lang.Object r14 = r12.next()
            java.lang.String r14 = (java.lang.String) r14
            q1.i r0 = r11.f5462d
            java.lang.String r0 = r0.f6416r
            boolean r0 = D1.i.a(r14, r0)
            o1.F r1 = new o1.F
            r2 = 1
            r1.<init>(r2, r14, r0)
            r0 = 1906715939(0x71a62d23, float:1.6457305E30)
            O.o r0 = O.t.b(r0, r1, r13)
            r1 = 29607676(0x1c3c6fc, float:7.1917216E-38)
            r13.U(r1)
            q1.f r1 = r11.f5463e
            boolean r2 = r13.h(r1)
            boolean r3 = r13.f(r14)
            r2 = r2 | r3
            java.lang.Object r3 = r13.K()
            if (r2 != 0) goto L62
            G.W r2 = G.C0105l.f1474a
            if (r3 != r2) goto L6c
        L62:
            o1.j r3 = new o1.j
            G.c0 r2 = r11.f5464f
            r3.<init>(r1, r14, r2)
            r13.e0(r3)
        L6c:
            r1 = r3
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            r14 = 0
            r13.p(r14)
            r6 = 0
            r10 = 6
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r7 = 0
            r8 = 0
            r9 = r13
            D.AbstractC0068s.b(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            goto L26
        L80:
            r1.m r12 = r1.C0871m.f7018a
            return r12
    }
}
