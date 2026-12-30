package i0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class e extends S.p implements i0.d {

    /* renamed from: q  reason: collision with root package name */
    public kotlin.jvm.functions.Function1 f4213q;

    /* renamed from: r  reason: collision with root package name */
    public D1.j f4214r;

    @Override // i0.d
    public final boolean n(android.view.KeyEvent r3) {
            r2 = this;
            D1.j r0 = r2.f4214r
            if (r0 == 0) goto L14
            i0.b r1 = new i0.b
            r1.<init>(r3)
            java.lang.Object r3 = r0.invoke(r1)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            goto L15
        L14:
            r3 = 0
        L15:
            return r3
    }

    @Override // i0.d
    public final boolean r(android.view.KeyEvent r3) {
            r2 = this;
            kotlin.jvm.functions.Function1 r0 = r2.f4213q
            if (r0 == 0) goto L14
            i0.b r1 = new i0.b
            r1.<init>(r3)
            java.lang.Object r3 = r0.invoke(r1)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            goto L15
        L14:
            r3 = 0
        L15:
            return r3
    }
}
