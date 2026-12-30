package D;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class f0 extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f691e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ int f692f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f693g;

    public /* synthetic */ f0(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f691e = r2
            r0.f693g = r3
            r0.f692f = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    public f0(int r2, java.util.Collection r3) {
            r1 = this;
            r0 = 1
            r1.f691e = r0
            r1.f692f = r2
            r1.f693g = r3
            r2 = 1
            r1.<init>(r2)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r12) {
            r11 = this;
            int r0 = r11.f691e
            switch(r0) {
                case 0: goto L74;
                case 1: goto L63;
                case 2: goto L48;
                default: goto L5;
            }
        L5:
            t.y r12 = (t.y) r12
            java.lang.Object r0 = r11.f693g
            s.u r0 = (s.u) r0
            s.a r0 = r0.f7130a
            Q.i r1 = Q.t.c()
            if (r1 == 0) goto L18
            kotlin.jvm.functions.Function1 r2 = r1.f()
            goto L19
        L18:
            r2 = 0
        L19:
            Q.i r3 = Q.t.d(r1)
            Q.t.f(r1, r3, r2)
            r1 = 0
        L21:
            int r2 = r0.f7021a
            if (r1 >= r2) goto L45
            int r2 = r11.f692f
            int r5 = r2 + r1
            r12.getClass()
            long r6 = t.AbstractC0894B.f7188a
            t.A r2 = r12.f7289b
            F0.n r4 = r2.f7187c
            if (r4 != 0) goto L35
            goto L42
        L35:
            java.util.ArrayList r9 = r12.f7288a
            t.J r10 = new t.J
            t.K r8 = r2.f7186b
            r3 = r10
            r3.<init>(r4, r5, r6, r8)
            r9.add(r10)
        L42:
            int r1 = r1 + 1
            goto L21
        L45:
            r1.m r12 = r1.C0871m.f7018a
            return r12
        L48:
            X.t r12 = (X.t) r12
            int r0 = r11.f692f
            java.lang.Boolean r12 = X.d.C(r12, r0)
            java.lang.Object r0 = r11.f693g
            D1.t r0 = (D1.t) r0
            r0.f943d = r12
            if (r12 == 0) goto L5d
            boolean r12 = r12.booleanValue()
            goto L5e
        L5d:
            r12 = 0
        L5e:
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r12)
            return r12
        L63:
            java.util.List r12 = (java.util.List) r12
            int r0 = r11.f692f
            java.lang.Object r1 = r11.f693g
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r12 = r12.addAll(r0, r1)
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r12)
            return r12
        L74:
            o0.L r12 = (o0.AbstractC0536L) r12
            int r0 = r11.f692f
            int r0 = -r0
            java.lang.Object r1 = r11.f693g
            o0.M r1 = (o0.AbstractC0537M) r1
            r2 = 0
            o0.AbstractC0536L.d(r12, r1, r2, r0)
            r1.m r12 = r1.C0871m.f7018a
            return r12
    }
}
