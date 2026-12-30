package q0;
/* renamed from: q0.H  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0747H extends D1.j implements kotlin.jvm.functions.Function0 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ q0.K f6133e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ q0.f0 f6134f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ long f6135g;

    public C0747H(q0.K r1, q0.f0 r2, long r3) {
            r0 = this;
            r0.f6133e = r1
            r0.f6134f = r2
            r0.f6135g = r3
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function0
    public final java.lang.Object invoke() {
            r5 = this;
            q0.K r0 = r5.f6133e
            q0.D r1 = r0.f6179a
            boolean r1 = q0.AbstractC0754f.p(r1)
            r2 = 0
            if (r1 == 0) goto L16
            q0.Z r1 = r0.a()
            q0.Z r1 = r1.f6266q
            if (r1 == 0) goto L26
            o0.B r2 = r1.f6209l
            goto L26
        L16:
            q0.Z r1 = r0.a()
            q0.Z r1 = r1.f6266q
            if (r1 == 0) goto L26
            q0.O r1 = r1.G0()
            if (r1 == 0) goto L26
            o0.B r2 = r1.f6209l
        L26:
            if (r2 != 0) goto L30
            q0.f0 r1 = r5.f6134f
            r0.w r1 = (r0.C0851w) r1
            o0.L r2 = r1.getPlacementScope()
        L30:
            q0.Z r0 = r0.a()
            q0.O r0 = r0.G0()
            D1.i.b(r0)
            long r3 = r5.f6135g
            o0.AbstractC0536L.e(r2, r0, r3)
            r1.m r0 = r1.C0871m.f7018a
            return r0
    }
}
