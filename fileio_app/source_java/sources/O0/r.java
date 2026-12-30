package O0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class r extends D1.j implements kotlin.jvm.functions.Function2 {

    /* renamed from: f  reason: collision with root package name */
    public static final O0.r f2354f = null;

    /* renamed from: g  reason: collision with root package name */
    public static final O0.r f2355g = null;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f2356e;

    static {
            O0.r r0 = new O0.r
            r1 = 2
            r2 = 0
            r0.<init>(r1, r2)
            O0.r.f2354f = r0
            O0.r r0 = new O0.r
            r1 = 2
            r2 = 1
            r0.<init>(r1, r2)
            O0.r.f2355g = r0
            return
    }

    public /* synthetic */ r(int r1, int r2) {
            r0 = this;
            r0.f2356e = r2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            int r0 = r1.f2356e
            switch(r0) {
                case 0: goto L1f;
                default: goto L5;
            }
        L5:
            G.p r2 = (G.C0113p) r2
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            r3 = r3 & 3
            r0 = 2
            if (r3 != r0) goto L1c
            boolean r3 = r2.B()
            if (r3 != 0) goto L19
            goto L1c
        L19:
            r2.P()
        L1c:
            r1.m r2 = r1.C0871m.f7018a
            return r2
        L1f:
            G.p r2 = (G.C0113p) r2
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            r3 = r3 & 3
            r0 = 2
            if (r3 != r0) goto L36
            boolean r3 = r2.B()
            if (r3 != 0) goto L33
            goto L36
        L33:
            r2.P()
        L36:
            r1.m r2 = r1.C0871m.f7018a
            return r2
    }
}
