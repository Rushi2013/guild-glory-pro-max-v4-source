package O;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class j extends D1.j implements kotlin.jvm.functions.Function2 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f2211e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ int f2212f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2213g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2214h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2215i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2216j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2217k;

    public /* synthetic */ j(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, java.lang.Object r4, java.lang.Object r5, int r6, int r7) {
            r0 = this;
            r0.f2211e = r7
            r0.f2213g = r1
            r0.f2214h = r2
            r0.f2215i = r3
            r0.f2216j = r4
            r0.f2217k = r5
            r0.f2212f = r6
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r9, java.lang.Object r10) {
            r8 = this;
            int r0 = r8.f2211e
            switch(r0) {
                case 0: goto L34;
                default: goto L5;
            }
        L5:
            r6 = r9
            G.p r6 = (G.C0113p) r6
            java.lang.Number r10 = (java.lang.Number) r10
            r10.intValue()
            int r9 = r8.f2212f
            r9 = r9 | 1
            int r7 = G.C0089d.T(r9)
            java.lang.Object r9 = r8.f2217k
            r5 = r9
            A.y r5 = (A.C0027y) r5
            java.lang.Object r9 = r8.f2214h
            r2 = r9
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            java.lang.Object r9 = r8.f2215i
            r3 = r9
            S.q r3 = (S.q) r3
            java.lang.Object r9 = r8.f2213g
            r1 = r9
            o.h r1 = (o.C0516h) r1
            java.lang.Object r9 = r8.f2216j
            r4 = r9
            o.c r4 = (o.C0511c) r4
            o.AbstractC0524p.d(r1, r2, r3, r4, r5, r6, r7)
            r1.m r9 = r1.C0871m.f7018a
            return r9
        L34:
            r5 = r9
            G.p r5 = (G.C0113p) r5
            java.lang.Number r10 = (java.lang.Number) r10
            r10.intValue()
            int r9 = r8.f2212f
            int r9 = G.C0089d.T(r9)
            r6 = r9 | 1
            java.lang.Object r3 = r8.f2216j
            java.lang.Object r4 = r8.f2217k
            java.lang.Object r9 = r8.f2213g
            r0 = r9
            O.o r0 = (O.o) r0
            java.lang.Object r1 = r8.f2214h
            java.lang.Object r2 = r8.f2215i
            r0.d(r1, r2, r3, r4, r5, r6)
            r1.m r9 = r1.C0871m.f7018a
            return r9
    }
}
