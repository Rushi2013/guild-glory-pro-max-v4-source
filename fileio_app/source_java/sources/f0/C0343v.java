package f0;
/* renamed from: f0.v  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0343v extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f4140e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ f0.C0344w f4141f;

    public /* synthetic */ C0343v(f0.C0344w r1, int r2) {
            r0 = this;
            r0.f4140e = r2
            r0.f4141f = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r10) {
            r9 = this;
            int r0 = r9.f4140e
            switch(r0) {
                case 0: goto L43;
                default: goto L5;
            }
        L5:
            b0.d r10 = (b0.InterfaceC0275d) r10
            f0.w r0 = r9.f4141f
            f0.b r1 = r0.f4142b
            float r2 = r0.f4151k
            float r0 = r0.f4152l
            F0.n r3 = r10.S()
            long r4 = r3.p()
            Z.p r6 = r3.h()
            r6.h()
            java.lang.Object r6 = r3.f1269b     // Catch: java.lang.Throwable -> L37
            A.Z r6 = (A.Z) r6     // Catch: java.lang.Throwable -> L37
            r7 = 0
            r6.z(r2, r0, r7)     // Catch: java.lang.Throwable -> L37
            r1.a(r10)     // Catch: java.lang.Throwable -> L37
            Z.p r10 = r3.h()
            r10.b()
            r3.A(r4)
            r1.m r10 = r1.C0871m.f7018a
            return r10
        L37:
            r10 = move-exception
            Z.p r0 = r3.h()
            r0.b()
            r3.A(r4)
            throw r10
        L43:
            f0.u r10 = (f0.AbstractC0342u) r10
            r10 = 1
            f0.w r0 = r9.f4141f
            r0.f4144d = r10
            D1.j r10 = r0.f4146f
            r10.invoke()
            r1.m r10 = r1.C0871m.f7018a
            return r10
    }
}
