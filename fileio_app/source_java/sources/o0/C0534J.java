package o0;
/* renamed from: o0.J  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0534J extends S.p implements q0.InterfaceC0769v {

    /* renamed from: q  reason: collision with root package name */
    public kotlin.jvm.functions.Function1 f5235q;

    /* renamed from: r  reason: collision with root package name */
    public long f5236r;

    @Override // S.p
    public final boolean l0() {
            r1 = this;
            r0 = 1
            return r0
    }

    @Override // q0.InterfaceC0769v
    public final void z(long r3) {
            r2 = this;
            long r0 = r2.f5236r
            boolean r0 = L0.j.a(r0, r3)
            if (r0 != 0) goto L14
            kotlin.jvm.functions.Function1 r0 = r2.f5235q
            L0.j r1 = new L0.j
            r1.<init>(r3)
            r0.invoke(r1)
            r2.f5236r = r3
        L14:
            return
    }
}
