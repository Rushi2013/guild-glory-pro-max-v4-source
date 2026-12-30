package D;
/* renamed from: D.l  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0062l extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f750e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ java.lang.String f751f;

    public /* synthetic */ C0062l(java.lang.String r1, int r2) {
            r0 = this;
            r0.f750e = r2
            r0.f751f = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r6) {
            r5 = this;
            r1.m r0 = r1.C0871m.f7018a
            java.lang.String r1 = r5.f751f
            int r2 = r5.f750e
            switch(r2) {
                case 0: goto L29;
                case 1: goto L17;
                default: goto L9;
            }
        L9:
            x0.i r6 = (x0.i) r6
            J1.d[] r2 = x0.r.f7886a
            x0.s r2 = x0.p.f7859a
            java.util.List r1 = Y.f.v(r1)
            r6.c(r2, r1)
            return r0
        L17:
            x0.i r6 = (x0.i) r6
            J1.d[] r2 = x0.r.f7886a
            x0.s r2 = x0.p.f7859a
            java.util.List r1 = Y.f.v(r1)
            r6.c(r2, r1)
            r1 = 5
            x0.r.d(r6, r1)
            return r0
        L29:
            x0.i r6 = (x0.i) r6
            J1.d[] r2 = x0.r.f7886a
            x0.s r2 = x0.p.f7862d
            J1.d[] r3 = x0.r.f7886a
            r4 = 2
            r3 = r3[r4]
            r2.a(r6, r1)
            return r0
    }
}
