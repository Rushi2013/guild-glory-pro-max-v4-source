package D;
/* renamed from: D.i  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0059i extends D1.j implements kotlin.jvm.functions.Function2 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f706e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function2 f707f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ O.o f708g;

    public /* synthetic */ C0059i(kotlin.jvm.functions.Function2 r1, O.o r2, int r3) {
            r0 = this;
            r0.f706e = r3
            r0.f707f = r1
            r0.f708g = r2
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r7, java.lang.Object r8) {
            r6 = this;
            r1.m r0 = r1.C0871m.f7018a
            r1 = 0
            kotlin.jvm.functions.Function2 r2 = r6.f707f
            O.o r3 = r6.f708g
            r4 = 2
            int r5 = r6.f706e
            switch(r5) {
                case 0: goto L38;
                default: goto Ld;
            }
        Ld:
            G.p r7 = (G.C0113p) r7
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            r8 = r8 & 3
            if (r8 != r4) goto L24
            boolean r8 = r7.B()
            if (r8 != 0) goto L20
            goto L24
        L20:
            r7.P()
            goto L37
        L24:
            float r8 = D.AbstractC0064n.f765a
            D.i r8 = new D.i
            r8.<init>(r2, r3, r1)
            r1 = 1887135077(0x707b6565, float:3.1121326E29)
            O.o r8 = O.t.b(r1, r8, r7)
            r1 = 438(0x1b6, float:6.14E-43)
            D.AbstractC0064n.b(r8, r7, r1)
        L37:
            return r0
        L38:
            G.p r7 = (G.C0113p) r7
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            r8 = r8 & 3
            if (r8 != r4) goto L4f
            boolean r8 = r7.B()
            if (r8 != 0) goto L4b
            goto L4f
        L4b:
            r7.P()
            goto L69
        L4f:
            r8 = 1497073862(0x593b88c6, float:3.2991378E15)
            r7.U(r8)
            if (r2 != 0) goto L58
            goto L5f
        L58:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r1)
            r2.invoke(r7, r8)
        L5f:
            r7.p(r1)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r1)
            r3.invoke(r7, r8)
        L69:
            return r0
    }
}
