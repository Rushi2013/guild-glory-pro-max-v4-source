package D;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class M extends D1.j implements kotlin.jvm.functions.Function2 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ S.q f582e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ float f583f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ long f584g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ int f585h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ int f586i;

    public M(S.q r1, float r2, long r3, int r5, int r6) {
            r0 = this;
            r0.f582e = r1
            r0.f583f = r2
            r0.f584g = r3
            r0.f585h = r5
            r0.f586i = r6
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r8, java.lang.Object r9) {
            r7 = this;
            r4 = r8
            G.p r4 = (G.C0113p) r4
            java.lang.Number r9 = (java.lang.Number) r9
            r9.intValue()
            int r8 = r7.f585h
            r8 = r8 | 1
            int r5 = G.C0089d.T(r8)
            S.q r0 = r7.f582e
            int r6 = r7.f586i
            float r1 = r7.f583f
            long r2 = r7.f584g
            D.k0.c(r0, r1, r2, r4, r5, r6)
            r1.m r8 = r1.C0871m.f7018a
            return r8
    }
}
