package O0;
/* renamed from: O0.c  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0162c extends D1.j implements kotlin.jvm.functions.Function0 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f2306e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2307f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2308g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2309h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2310i;

    public /* synthetic */ C0162c(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, java.lang.Object r4, int r5) {
            r0 = this;
            r0.f2306e = r5
            r0.f2307f = r1
            r0.f2308g = r2
            r0.f2309h = r3
            r0.f2310i = r4
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function0
    public final java.lang.Object invoke() {
            r9 = this;
            int r0 = r9.f2306e
            switch(r0) {
                case 0: goto L85;
                case 1: goto L41;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r9.f2307f
            w.Q r0 = (w.Q) r0
            boolean r0 = r0.b()
            if (r0 != 0) goto L18
            X.i r0 = X.i.f3056i
            java.lang.Object r1 = r9.f2308g
            X.p r1 = (X.p) r1
            r1.a(r0)
        L18:
            java.lang.Object r0 = r9.f2309h
            F0.m r0 = (F0.m) r0
            r1 = 7
            int r0 = r0.f1265d
            boolean r1 = F0.p.a(r0, r1)
            if (r1 != 0) goto L3e
            r1 = 8
            boolean r0 = F0.p.a(r0, r1)
            if (r0 != 0) goto L3e
            java.lang.Object r0 = r9.f2310i
            y.f r0 = (y.C0981f) r0
            P1.q r0 = r0.i()
            if (r0 == 0) goto L3e
            r1.m r1 = r1.C0871m.f7018a
            P1.v r0 = (P1.v) r0
            r0.q(r1)
        L3e:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        L41:
            java.lang.Object r0 = r9.f2308g
            m.D r0 = (m.D) r0
            java.lang.Number r1 = r0.f4650d
            java.lang.Object r2 = r9.f2307f
            r6 = r2
            java.lang.Number r6 = (java.lang.Number) r6
            boolean r1 = r6.equals(r1)
            java.lang.Object r2 = r9.f2309h
            r7 = r2
            java.lang.Number r7 = (java.lang.Number) r7
            if (r1 == 0) goto L5f
            java.lang.Number r1 = r0.f4651e
            boolean r1 = r7.equals(r1)
            if (r1 != 0) goto L82
        L5f:
            r0.f4650d = r6
            r0.f4651e = r7
            java.lang.Object r1 = r9.f2310i
            r4 = r1
            m.C r4 = (m.C) r4
            m.Y r1 = new m.Y
            y.s r5 = r0.f4652f
            r8 = 0
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8)
            r0.f4654h = r1
            m.G r1 = r0.f4658l
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            G.j0 r1 = r1.f4666b
            r1.setValue(r2)
            r1 = 0
            r0.f4655i = r1
            r1 = 1
            r0.f4656j = r1
        L82:
            r1.m r0 = r1.C0871m.f7018a
            return r0
        L85:
            java.lang.Object r0 = r9.f2307f
            O0.y r0 = (O0.y) r0
            java.lang.Object r1 = r9.f2308g
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            java.lang.Object r2 = r9.f2309h
            O0.w r2 = (O0.w) r2
            java.lang.Object r3 = r9.f2310i
            L0.k r3 = (L0.k) r3
            r0.e(r1, r2, r3)
            r1.m r0 = r1.C0871m.f7018a
            return r0
    }
}
