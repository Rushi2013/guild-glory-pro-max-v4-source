package M1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class e0 extends M1.k0 {

    /* renamed from: g  reason: collision with root package name */
    public final v1.d f2002g;

    public e0(v1.i r2, kotlin.jvm.functions.Function2 r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            v1.d r2 = Y.h.l(r3, r1, r1)
            r1.f2002g = r2
            return
    }

    @Override // M1.d0
    public final void Z() {
            r3 = this;
            v1.d r0 = r3.f2002g
            v1.d r0 = Y.h.w(r0)     // Catch: java.lang.Throwable -> Ld
            r1.m r1 = r1.C0871m.f7018a     // Catch: java.lang.Throwable -> Ld
            r2 = 0
            R1.a.h(r0, r1, r2)     // Catch: java.lang.Throwable -> Ld
            return
        Ld:
            r0 = move-exception
            r1.i r1 = Y.d.O(r0)
            r3.r(r1)
            throw r0
    }
}
