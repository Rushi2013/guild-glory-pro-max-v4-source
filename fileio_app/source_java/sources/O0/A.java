package O0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class A extends D1.j implements kotlin.jvm.functions.Function0 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ D1.s f2274e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ O0.B f2275f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ L0.i f2276g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ long f2277h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ long f2278i;

    public A(D1.s r1, O0.B r2, L0.i r3, long r4, long r6) {
            r0 = this;
            r0.f2274e = r1
            r0.f2275f = r2
            r0.f2276g = r3
            r0.f2277h = r4
            r0.f2278i = r6
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function0
    public final java.lang.Object invoke() {
            r8 = this;
            O0.B r0 = r8.f2275f
            O0.E r1 = r0.getPositionProvider()
            L0.k r5 = r0.getParentLayoutDirection()
            long r3 = r8.f2277h
            long r6 = r8.f2278i
            L0.i r2 = r8.f2276g
            long r0 = r1.a(r2, r3, r5, r6)
            D1.s r2 = r8.f2274e
            r2.f942d = r0
            r1.m r0 = r1.C0871m.f7018a
            return r0
    }
}
