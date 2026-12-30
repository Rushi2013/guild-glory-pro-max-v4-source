package l;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class y extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ boolean f4616e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function0 f4617f;

    public y(kotlin.jvm.functions.Function0 r1, boolean r2) {
            r0 = this;
            r0.f4616e = r2
            r0.f4617f = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            Z.L r2 = (Z.L) r2
            boolean r0 = r1.f4616e
            if (r0 != 0) goto L16
            kotlin.jvm.functions.Function0 r0 = r1.f4617f
            java.lang.Object r0 = r0.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L16
            r0 = 1
            goto L17
        L16:
            r0 = 0
        L17:
            r2.d(r0)
            r1.m r2 = r1.C0871m.f7018a
            return r2
    }
}
