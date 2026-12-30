package r;
/* renamed from: r.v  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0805v implements p0.InterfaceC0685c {

    /* renamed from: a  reason: collision with root package name */
    public final kotlin.jvm.functions.Function1 f6541a;

    /* renamed from: b  reason: collision with root package name */
    public r.T f6542b;

    public C0805v(kotlin.jvm.functions.Function1 r1) {
            r0 = this;
            r0.<init>()
            r0.f6541a = r1
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof r.C0805v
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            r.v r4 = (r.C0805v) r4
            kotlin.jvm.functions.Function1 r4 = r4.f6541a
            kotlin.jvm.functions.Function1 r1 = r3.f6541a
            if (r4 != r1) goto L13
            goto L14
        L13:
            r0 = r2
        L14:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            kotlin.jvm.functions.Function1 r0 = r1.f6541a
            int r0 = r0.hashCode()
            return r0
    }

    @Override // p0.InterfaceC0685c
    public final void j(p0.InterfaceC0689g r2) {
            r1 = this;
            p0.h r0 = r.W.f6488a
            java.lang.Object r2 = r2.i(r0)
            r.T r2 = (r.T) r2
            r.T r0 = r1.f6542b
            boolean r0 = D1.i.a(r2, r0)
            if (r0 != 0) goto L17
            r1.f6542b = r2
            kotlin.jvm.functions.Function1 r0 = r1.f6541a
            r0.invoke(r2)
        L17:
            return
    }
}
