package o1;
/* renamed from: o1.h  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final /* synthetic */ class C0599h implements kotlin.jvm.functions.Function0 {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f5448d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ G.InterfaceC0088c0 f5449e;

    public /* synthetic */ C0599h(G.InterfaceC0088c0 r1, int r2) {
            r0 = this;
            r0.f5448d = r2
            r0.f5449e = r1
            r0.<init>()
            return
    }

    @Override // kotlin.jvm.functions.Function0
    public final java.lang.Object invoke() {
            r2 = this;
            int r0 = r2.f5448d
            switch(r0) {
                case 0: goto L81;
                case 1: goto L74;
                case 2: goto L6a;
                case 3: goto L52;
                case 4: goto L3a;
                case 5: goto L1c;
                case 6: goto Lf;
                default: goto L5;
            }
        L5:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            G.c0 r1 = r2.f5449e
            r1.setValue(r0)
            r1.m r0 = r1.C0871m.f7018a
            return r0
        Lf:
            G.c0 r0 = r2.f5449e
            r1 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.setValue(r1)
            r1.m r0 = r1.C0871m.f7018a
            return r0
        L1c:
            boolean r0 = p1.AbstractC0718r.j()
            if (r0 == 0) goto L37
            G.c0 r0 = r2.f5449e
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            r1 = r1 ^ 1
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.setValue(r1)
        L37:
            r1.m r0 = r1.C0871m.f7018a
            return r0
        L3a:
            G.c0 r0 = r2.f5449e
            java.lang.Object r1 = r0.getValue()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            int r1 = r1 + 1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.setValue(r1)
            r1.m r0 = r1.C0871m.f7018a
            return r0
        L52:
            G.c0 r0 = r2.f5449e
            java.lang.Object r1 = r0.getValue()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            int r1 = r1 + 1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.setValue(r1)
            r1.m r0 = r1.C0871m.f7018a
            return r0
        L6a:
            G.c0 r0 = r2.f5449e
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.setValue(r1)
            r1.m r0 = r1.C0871m.f7018a
            return r0
        L74:
            G.c0 r0 = r2.f5449e
            r1 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.setValue(r1)
            r1.m r0 = r1.C0871m.f7018a
            return r0
        L81:
            G.c0 r0 = r2.f5449e
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.setValue(r1)
            r1.m r0 = r1.C0871m.f7018a
            return r0
    }
}
