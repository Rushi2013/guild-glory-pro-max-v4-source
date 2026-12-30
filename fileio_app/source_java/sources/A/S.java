package A;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class S extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f56e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f57f;

    public /* synthetic */ S(int r1, java.util.ArrayList r2) {
            r0 = this;
            r0.f56e = r1
            r0.f57f = r2
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r6) {
            r5 = this;
            int r0 = r5.f56e
            switch(r0) {
                case 0: goto L73;
                case 1: goto L58;
                case 2: goto L3b;
                case 3: goto L20;
                default: goto L5;
            }
        L5:
            o0.L r6 = (o0.AbstractC0536L) r6
            java.util.ArrayList r0 = r5.f57f
            int r1 = r0.size()
            r2 = 0
            r3 = r2
        Lf:
            if (r3 >= r1) goto L1d
            java.lang.Object r4 = r0.get(r3)
            o0.M r4 = (o0.AbstractC0537M) r4
            o0.AbstractC0536L.g(r6, r4, r2, r2)
            int r3 = r3 + 1
            goto Lf
        L1d:
            r1.m r6 = r1.C0871m.f7018a
            return r6
        L20:
            o0.L r6 = (o0.AbstractC0536L) r6
            java.util.ArrayList r0 = r5.f57f
            int r1 = r0.size()
            r2 = 0
            r3 = r2
        L2a:
            if (r3 >= r1) goto L38
            java.lang.Object r4 = r0.get(r3)
            o0.M r4 = (o0.AbstractC0537M) r4
            o0.AbstractC0536L.d(r6, r4, r2, r2)
            int r3 = r3 + 1
            goto L2a
        L38:
            r1.m r6 = r1.C0871m.f7018a
            return r6
        L3b:
            o0.L r6 = (o0.AbstractC0536L) r6
            java.util.ArrayList r0 = r5.f57f
            int r1 = s1.m.G(r0)
            if (r1 < 0) goto L55
            r2 = 0
            r3 = r2
        L47:
            java.lang.Object r4 = r0.get(r3)
            o0.M r4 = (o0.AbstractC0537M) r4
            o0.AbstractC0536L.f(r6, r4, r2, r2)
            if (r3 == r1) goto L55
            int r3 = r3 + 1
            goto L47
        L55:
            r1.m r6 = r1.C0871m.f7018a
            return r6
        L58:
            o0.L r6 = (o0.AbstractC0536L) r6
            java.util.ArrayList r0 = r5.f57f
            int r1 = r0.size()
            r2 = 0
            r3 = r2
        L62:
            if (r3 >= r1) goto L70
            java.lang.Object r4 = r0.get(r3)
            o0.M r4 = (o0.AbstractC0537M) r4
            o0.AbstractC0536L.f(r6, r4, r2, r2)
            int r3 = r3 + 1
            goto L62
        L70:
            r1.m r6 = r1.C0871m.f7018a
            return r6
        L73:
            o0.L r6 = (o0.AbstractC0536L) r6
            java.util.ArrayList r0 = r5.f57f
            int r1 = r0.size()
            r2 = 0
            r3 = r2
        L7d:
            if (r3 >= r1) goto L8b
            java.lang.Object r4 = r0.get(r3)
            o0.M r4 = (o0.AbstractC0537M) r4
            o0.AbstractC0536L.d(r6, r4, r2, r2)
            int r3 = r3 + 1
            goto L7d
        L8b:
            r1.m r6 = r1.C0871m.f7018a
            return r6
    }
}
