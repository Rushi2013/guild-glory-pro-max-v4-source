package M1;
/* renamed from: M1.c  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0137c extends M1.AbstractC0135a {

    /* renamed from: g  reason: collision with root package name */
    public final java.lang.Thread f1993g;

    /* renamed from: h  reason: collision with root package name */
    public final M1.L f1994h;

    public C0137c(v1.i r2, java.lang.Thread r3, M1.L r4) {
            r1 = this;
            r0 = 1
            r1.<init>(r2, r0)
            r1.f1993g = r3
            r1.f1994h = r4
            return
    }

    @Override // M1.d0
    public final void B(java.lang.Object r2) {
            r1 = this;
            java.lang.Thread r2 = java.lang.Thread.currentThread()
            java.lang.Thread r0 = r1.f1993g
            boolean r2 = D1.i.a(r2, r0)
            if (r2 != 0) goto Lf
            java.util.concurrent.locks.LockSupport.unpark(r0)
        Lf:
            return
    }
}
