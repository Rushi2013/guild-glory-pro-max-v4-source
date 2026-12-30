package o1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final /* synthetic */ class S implements kotlin.jvm.functions.Function1 {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f5368d;

    public /* synthetic */ S(int r1) {
            r0 = this;
            r0.f5368d = r1
            r0.<init>()
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r10) {
            r9 = this;
            int r0 = r9.f5368d
            switch(r0) {
                case 0: goto L11;
                case 1: goto Lc;
                default: goto L5;
            }
        L5:
            p1.G r10 = (p1.C0697G) r10
            java.lang.CharSequence r10 = com.guild.glory.updated.dbs3.engine.TargetEngineBridge.b(r10)
            return r10
        Lc:
            Y.c r10 = (Y.c) r10
            r1.m r10 = r1.C0871m.f7018a
            return r10
        L11:
            l.m r10 = (l.C0439m) r10
            java.lang.String r0 = "$this$AnimatedContent"
            D1.i.e(r10, r0)
            r10 = 150(0x96, float:2.1E-43)
            r0 = 0
            r1 = 0
            r2 = 6
            m.m0 r10 = m.AbstractC0455e.l(r10, r0, r1, r2)
            l.D r10 = l.z.a(r10)
            r3 = 110(0x6e, float:1.54E-43)
            m.m0 r0 = m.AbstractC0455e.l(r3, r0, r1, r2)
            l.E r1 = new l.E
            l.L r8 = new l.L
            l.F r3 = new l.F
            r2 = 0
            r3.<init>(r2, r0)
            r4 = 0
            r7 = 62
            r5 = 0
            r6 = 0
            r2 = r8
            r2.<init>(r3, r4, r5, r6, r7)
            r1.<init>(r8)
            l.t r0 = new l.t
            r0.<init>(r10, r1)
            return r0
    }
}
