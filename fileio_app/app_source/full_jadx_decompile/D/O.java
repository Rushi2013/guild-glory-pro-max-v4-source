package D;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class O extends D1.j implements kotlin.jvm.functions.Function2 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f589e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ java.lang.String f590f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ S.q f591g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ long f592h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ int f593i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f594j;

    public /* synthetic */ O(java.lang.Object r1, java.lang.String r2, S.q r3, long r4, int r6, int r7) {
            r0 = this;
            r0.f589e = r7
            r0.f594j = r1
            r0.f590f = r2
            r0.f591g = r3
            r0.f592h = r4
            r0.f593i = r6
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r9, java.lang.Object r10) {
            r8 = this;
            int r0 = r8.f589e
            switch(r0) {
                case 0: goto L26;
                default: goto L5;
            }
        L5:
            r6 = r9
            G.p r6 = (G.C0113p) r6
            java.lang.Number r10 = (java.lang.Number) r10
            r10.intValue()
            int r9 = r8.f593i
            r9 = r9 | 1
            int r7 = G.C0089d.T(r9)
            java.lang.Object r9 = r8.f594j
            r1 = r9
            f0.A r1 = (f0.C0320A) r1
            java.lang.String r2 = r8.f590f
            S.q r3 = r8.f591g
            long r4 = r8.f592h
            D.P.b(r1, r2, r3, r4, r6, r7)
            r1.m r9 = r1.C0871m.f7018a
            return r9
        L26:
            r5 = r9
            G.p r5 = (G.C0113p) r5
            java.lang.Number r10 = (java.lang.Number) r10
            r10.intValue()
            int r9 = r8.f593i
            r9 = r9 | 1
            int r6 = G.C0089d.T(r9)
            java.lang.Object r9 = r8.f594j
            r0 = r9
            f0.e r0 = (f0.C0326e) r0
            java.lang.String r1 = r8.f590f
            S.q r2 = r8.f591g
            long r3 = r8.f592h
            D.P.a(r0, r1, r2, r3, r5, r6)
            r1.m r9 = r1.C0871m.f7018a
            return r9
    }
}
