package r;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class F extends S.p implements q0.i0 {

    /* renamed from: q  reason: collision with root package name */
    public float f6436q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f6437r;

    @Override // q0.i0
    public final java.lang.Object Z(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof r.K
            if (r0 == 0) goto L7
            r.K r2 = (r.K) r2
            goto L8
        L7:
            r2 = 0
        L8:
            if (r2 != 0) goto Lf
            r.K r2 = new r.K
            r2.<init>()
        Lf:
            float r0 = r1.f6436q
            r2.f6448a = r0
            boolean r0 = r1.f6437r
            r2.f6449b = r0
            return r2
    }
}
