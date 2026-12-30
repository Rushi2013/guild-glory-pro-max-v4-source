package i1;
/* renamed from: i1.a  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0368a implements java.lang.AutoCloseable, M1.InterfaceC0156w {

    /* renamed from: d  reason: collision with root package name */
    public final v1.i f4215d;

    public C0368a(v1.i r2) {
            r1 = this;
            java.lang.String r0 = "coroutineContext"
            D1.i.e(r2, r0)
            r1.<init>()
            r1.f4215d = r2
            return
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
            r2 = this;
            M1.t r0 = M1.C0153t.f2034e
            v1.i r1 = r2.f4215d
            v1.g r0 = r1.j(r0)
            M1.U r0 = (M1.U) r0
            if (r0 == 0) goto L10
            r1 = 0
            r0.a(r1)
        L10:
            return
    }

    @Override // M1.InterfaceC0156w
    public final v1.i n() {
            r1 = this;
            v1.i r0 = r1.f4215d
            return r0
    }
}
