package r0;
/* renamed from: r0.q0  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0841q0 extends D1.j implements kotlin.jvm.functions.Function0 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f6869e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ boolean f6870f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f6871g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f6872h;

    public C0841q0(w.Q r2, X.p r3, boolean r4) {
            r1 = this;
            r0 = 1
            r1.f6869e = r0
            r1.f6871g = r2
            r1.f6872h = r3
            r1.f6870f = r4
            r2 = 0
            r1.<init>(r2)
            return
    }

    public C0841q0(boolean r2, k1.C0411e r3, java.lang.String r4) {
            r1 = this;
            r0 = 0
            r1.f6869e = r0
            r1.f6870f = r2
            r1.f6871g = r3
            r1.f6872h = r4
            r2 = 0
            r1.<init>(r2)
            return
    }

    @Override // kotlin.jvm.functions.Function0
    public final java.lang.Object invoke() {
            r3 = this;
            int r0 = r3.f6869e
            switch(r0) {
                case 0: goto L29;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r3.f6871g
            w.Q r0 = (w.Q) r0
            boolean r1 = r0.b()
            if (r1 != 0) goto L19
            X.i r0 = X.i.f3056i
            java.lang.Object r1 = r3.f6872h
            X.p r1 = (X.p) r1
            r1.a(r0)
            goto L26
        L19:
            boolean r1 = r3.f6870f
            if (r1 != 0) goto L26
            r0.S0 r0 = r0.f7406c
            if (r0 == 0) goto L26
            r0.n0 r0 = (r0.C0835n0) r0
            r0.b()
        L26:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        L29:
            boolean r0 = r3.f6870f
            if (r0 == 0) goto L42
            java.lang.Object r0 = r3.f6871g
            k1.e r0 = (k1.C0411e) r0
            r0.getClass()
            java.lang.Object r1 = r3.f6872h
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r2 = "key"
            D1.i.e(r1, r2)
            i.f r0 = r0.f4501a
            r0.b(r1)
        L42:
            r1.m r0 = r1.C0871m.f7018a
            return r0
    }
}
