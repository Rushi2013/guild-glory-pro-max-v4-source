package x1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class b implements v1.d {

    /* renamed from: d  reason: collision with root package name */
    public static final x1.b f7891d = null;

    static {
            x1.b r0 = new x1.b
            r0.<init>()
            x1.b.f7891d = r0
            return
    }

    @Override // v1.d
    public final v1.i l() {
            r2 = this;
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "This continuation is already complete"
            r0.<init>(r1)
            throw r0
    }

    @Override // v1.d
    public final void r(java.lang.Object r2) {
            r1 = this;
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r0 = "This continuation is already complete"
            r2.<init>(r0)
            throw r2
    }

    public final java.lang.String toString() {
            r1 = this;
            java.lang.String r0 = "This continuation is already complete"
            return r0
    }
}
