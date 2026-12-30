package H0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class e extends D1.j implements kotlin.jvm.functions.Function0 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f1729e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ long f1730f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1731g;

    public /* synthetic */ e(java.lang.Object r1, long r2, int r4) {
            r0 = this;
            r0.f1729e = r4
            r0.f1731g = r1
            r0.f1730f = r2
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function0
    public final java.lang.Object invoke() {
            r3 = this;
            int r0 = r3.f1729e
            switch(r0) {
                case 0: goto L1c;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r3.f1731g
            q0.K r0 = (q0.K) r0
            q0.Z r0 = r0.a()
            q0.O r0 = r0.G0()
            D1.i.b(r0)
            long r1 = r3.f1730f
            r0.a(r1)
            r1.m r0 = r1.C0871m.f7018a
            return r0
        L1c:
            java.lang.Object r0 = r3.f1731g
            Z.J r0 = (Z.J) r0
            Z.M r0 = (Z.M) r0
            long r1 = r3.f1730f
            android.graphics.Shader r0 = r0.G(r1)
            return r0
    }
}
