package p;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class T extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f5696h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ D1.q f5697i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ float f5698j;

    public T(D1.q r1, float r2, v1.d r3) {
            r0 = this;
            r0.f5697i = r1
            r0.f5698j = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r4, v1.d r5) {
            r3 = this;
            p.T r0 = new p.T
            D1.q r1 = r3.f5697i
            float r2 = r3.f5698j
            r0.<init>(r1, r2, r5)
            r0.f5696h = r4
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r2) {
            r1 = this;
            Y.d.o0(r2)
            java.lang.Object r2 = r1.f5696h
            p.U r2 = (p.U) r2
            float r0 = r1.f5698j
            float r2 = r2.a(r0)
            D1.q r0 = r1.f5697i
            r0.f940d = r2
            r1.m r2 = r1.C0871m.f7018a
            return r2
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            p.U r1 = (p.U) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            p.T r1 = (p.T) r1
            r1.m r2 = r1.C0871m.f7018a
            r1.d(r2)
            return r2
    }
}
