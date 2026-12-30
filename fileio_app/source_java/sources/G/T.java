package G;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class T implements G.A0 {

    /* renamed from: d  reason: collision with root package name */
    public final kotlin.jvm.functions.Function2 f1419d;

    /* renamed from: e  reason: collision with root package name */
    public final R1.d f1420e;

    /* renamed from: f  reason: collision with root package name */
    public M1.k0 f1421f;

    public T(v1.i r1, kotlin.jvm.functions.Function2 r2) {
            r0 = this;
            r0.<init>()
            r0.f1419d = r2
            R1.d r1 = M1.AbstractC0157x.a(r1)
            r0.f1420e = r1
            return
    }

    @Override // G.A0
    public final void a() {
            r2 = this;
            M1.k0 r0 = r2.f1421f
            if (r0 == 0) goto Lc
            G.V r1 = new G.V
            r1.<init>()
            r0.F(r1)
        Lc:
            r0 = 0
            r2.f1421f = r0
            return
    }

    @Override // G.A0
    public final void b() {
            r5 = this;
            M1.k0 r0 = r5.f1421f
            r1 = 0
            if (r0 == 0) goto L12
            java.util.concurrent.CancellationException r2 = new java.util.concurrent.CancellationException
            java.lang.String r3 = "Old job was still running!"
            r2.<init>(r3)
            r2.initCause(r1)
            r0.a(r2)
        L12:
            kotlin.jvm.functions.Function2 r0 = r5.f1419d
            r2 = 0
            R1.d r3 = r5.f1420e
            r4 = 3
            M1.k0 r0 = M1.AbstractC0157x.p(r3, r1, r2, r0, r4)
            r5.f1421f = r0
            return
    }

    @Override // G.A0
    public final void c() {
            r2 = this;
            M1.k0 r0 = r2.f1421f
            if (r0 == 0) goto Lc
            G.V r1 = new G.V
            r1.<init>()
            r0.F(r1)
        Lc:
            r0 = 0
            r2.f1421f = r0
            return
    }
}
