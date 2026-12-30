package H;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class h extends H.C {

    /* renamed from: c  reason: collision with root package name */
    public static final H.h f1691c = null;

    static {
            H.h r0 = new H.h
            r1 = 2
            r2 = 1
            r3 = 0
            r0.<init>(r3, r1, r2)
            H.h.f1691c = r0
            return
    }

    @Override // H.C
    public final void a(A.C0019p r1, F0.n r2, G.H0 r3, G.C0120t r4) {
            r0 = this;
            r2 = 0
            java.lang.Object r2 = r1.d(r2)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r3 = 1
            java.lang.Object r1 = r1.d(r3)
            G.q r1 = (G.InterfaceC0115q) r1
            r2.invoke(r1)
            return
    }

    @Override // H.C
    public final java.lang.String c(int r2) {
            r1 = this;
            r0 = 0
            boolean r0 = a.AbstractC0220a.x(r2, r0)
            if (r0 == 0) goto La
            java.lang.String r2 = "anchor"
            goto L18
        La:
            r0 = 1
            boolean r0 = a.AbstractC0220a.x(r2, r0)
            if (r0 == 0) goto L14
            java.lang.String r2 = "composition"
            goto L18
        L14:
            java.lang.String r2 = super.c(r2)
        L18:
            return r2
    }
}
