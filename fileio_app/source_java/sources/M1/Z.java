package M1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class Z extends M1.C0140f {

    /* renamed from: l  reason: collision with root package name */
    public final M1.C0145k f1982l;

    public Z(v1.d r2, M1.C0145k r3) {
            r1 = this;
            r0 = 1
            r1.<init>(r0, r2)
            r1.f1982l = r3
            return
    }

    @Override // M1.C0140f
    public final java.lang.String A() {
            r1 = this;
            java.lang.String r0 = "AwaitContinuation"
            return r0
    }

    @Override // M1.C0140f
    public final java.lang.Throwable o(M1.d0 r3) {
            r2 = this;
            M1.k r0 = r2.f1982l
            java.lang.Object r0 = r0.Q()
            boolean r1 = r0 instanceof M1.b0
            if (r1 == 0) goto L14
            r1 = r0
            M1.b0 r1 = (M1.b0) r1
            java.lang.Throwable r1 = r1.c()
            if (r1 == 0) goto L14
            return r1
        L14:
            boolean r1 = r0 instanceof M1.C0147m
            if (r1 == 0) goto L1d
            M1.m r0 = (M1.C0147m) r0
            java.lang.Throwable r3 = r0.f2019a
            return r3
        L1d:
            java.util.concurrent.CancellationException r3 = r3.e()
            return r3
    }
}
