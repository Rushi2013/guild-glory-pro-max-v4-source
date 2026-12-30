package X;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class a extends S.p implements X.c {

    /* renamed from: q  reason: collision with root package name */
    public kotlin.jvm.functions.Function1 f3039q;

    /* renamed from: r  reason: collision with root package name */
    public X.s f3040r;

    @Override // X.c
    public final void L(X.s r2) {
            r1 = this;
            X.s r0 = r1.f3040r
            boolean r0 = D1.i.a(r0, r2)
            if (r0 != 0) goto Lf
            r1.f3040r = r2
            kotlin.jvm.functions.Function1 r0 = r1.f3039q
            r0.invoke(r2)
        Lf:
            return
    }
}
