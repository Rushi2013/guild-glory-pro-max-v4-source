package M1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class H extends M1.I {

    /* renamed from: f  reason: collision with root package name */
    public final M1.C0140f f1960f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ M1.K f1961g;

    public H(M1.K r1, long r2, M1.C0140f r4) {
            r0 = this;
            r0.f1961g = r1
            r0.<init>()
            r0.f1962d = r2
            r1 = -1
            r0.f1963e = r1
            r0.f1960f = r4
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            M1.f r0 = r2.f1960f
            M1.K r1 = r2.f1961g
            r0.E(r1)
            return
    }

    @Override // M1.I
    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = super.toString()
            r0.append(r1)
            M1.f r1 = r2.f1960f
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
