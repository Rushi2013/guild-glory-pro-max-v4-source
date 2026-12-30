package O0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class k extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f2339e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ O0.B f2340f;

    public /* synthetic */ k(O0.B r1, int r2) {
            r0 = this;
            r0.f2339e = r2
            r0.f2340f = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r4) {
            r3 = this;
            int r0 = r3.f2339e
            switch(r0) {
                case 0: goto L45;
                case 1: goto L31;
                default: goto L5;
            }
        L5:
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            O0.B r0 = r3.f2340f
            android.os.Handler r1 = r0.getHandler()
            if (r1 == 0) goto L14
            android.os.Looper r1 = r1.getLooper()
            goto L15
        L14:
            r1 = 0
        L15:
            android.os.Looper r2 = android.os.Looper.myLooper()
            if (r1 != r2) goto L1f
            r4.invoke()
            goto L2e
        L1f:
            android.os.Handler r0 = r0.getHandler()
            if (r0 == 0) goto L2e
            O0.z r1 = new O0.z
            r2 = 0
            r1.<init>(r4, r2)
            r0.post(r1)
        L2e:
            r1.m r4 = r1.C0871m.f7018a
            return r4
        L31:
            L0.j r4 = (L0.j) r4
            long r0 = r4.f1916a
            L0.j r4 = new L0.j
            r4.<init>(r0)
            O0.B r0 = r3.f2340f
            r0.m1setPopupContentSizefhxjrPA(r4)
            r0.l()
            r1.m r4 = r1.C0871m.f7018a
            return r4
        L45:
            o0.p r4 = (o0.InterfaceC0564p) r4
            o0.p r4 = r4.x()
            D1.i.b(r4)
            O0.B r0 = r3.f2340f
            r0.k(r4)
            r1.m r4 = r1.C0871m.f7018a
            return r4
    }
}
