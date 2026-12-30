package androidx.lifecycle;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class H implements androidx.lifecycle.InterfaceC0258s, java.io.Closeable {

    /* renamed from: d  reason: collision with root package name */
    public final java.lang.String f3624d;

    /* renamed from: e  reason: collision with root package name */
    public final androidx.lifecycle.G f3625e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f3626f;

    public H(java.lang.String r1, androidx.lifecycle.G r2) {
            r0 = this;
            r0.<init>()
            r0.f3624d = r1
            r0.f3625e = r2
            return
    }

    @Override // androidx.lifecycle.InterfaceC0258s
    public final void b(androidx.lifecycle.InterfaceC0260u r2, androidx.lifecycle.EnumC0254n r3) {
            r1 = this;
            androidx.lifecycle.n r0 = androidx.lifecycle.EnumC0254n.ON_DESTROY
            if (r3 != r0) goto Le
            r3 = 0
            r1.f3626f = r3
            androidx.lifecycle.p r2 = r2.getLifecycle()
            r2.b(r1)
        Le:
            return
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
            r0 = this;
            return
    }

    public final void e(androidx.lifecycle.AbstractC0256p r2, k1.C0411e r3) {
            r1 = this;
            java.lang.String r0 = "registry"
            D1.i.e(r3, r0)
            java.lang.String r0 = "lifecycle"
            D1.i.e(r2, r0)
            boolean r0 = r1.f3626f
            if (r0 != 0) goto L1e
            r0 = 1
            r1.f3626f = r0
            r2.a(r1)
            androidx.lifecycle.G r2 = r1.f3625e
            java.lang.String r0 = r1.f3624d
            k1.d r2 = r2.f3623e
            r3.c(r0, r2)
            return
        L1e:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "Already attached to lifecycleOwner"
            r2.<init>(r3)
            throw r2
    }
}
