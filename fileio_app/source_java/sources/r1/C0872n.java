package r1;
/* renamed from: r1.n  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0872n implements r1.InterfaceC0862d, java.io.Serializable {

    /* renamed from: d  reason: collision with root package name */
    public D1.j f7019d;

    /* renamed from: e  reason: collision with root package name */
    public java.lang.Object f7020e;

    @Override // r1.InterfaceC0862d
    public final java.lang.Object getValue() {
            r2 = this;
            java.lang.Object r0 = r2.f7020e
            r1.l r1 = r1.C0870l.f7017a
            if (r0 != r1) goto L14
            D1.j r0 = r2.f7019d
            D1.i.b(r0)
            java.lang.Object r0 = r0.invoke()
            r2.f7020e = r0
            r0 = 0
            r2.f7019d = r0
        L14:
            java.lang.Object r0 = r2.f7020e
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.Object r0 = r2.f7020e
            r1.l r1 = r1.C0870l.f7017a
            if (r0 == r1) goto Lf
            java.lang.Object r0 = r2.getValue()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            goto L11
        Lf:
            java.lang.String r0 = "Lazy value not initialized yet."
        L11:
            return r0
    }
}
