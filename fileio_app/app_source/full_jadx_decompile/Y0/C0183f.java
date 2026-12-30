package Y0;
/* renamed from: Y0.f  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final /* synthetic */ class C0183f implements androidx.lifecycle.InterfaceC0258s {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f3161d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f3162e;

    public /* synthetic */ C0183f(int r1, java.lang.Object r2) {
            r0 = this;
            r0.f3161d = r1
            r0.f3162e = r2
            r0.<init>()
            return
    }

    @Override // androidx.lifecycle.InterfaceC0258s
    public final void b(androidx.lifecycle.InterfaceC0260u r2, androidx.lifecycle.EnumC0254n r3) {
            r1 = this;
            int r2 = r1.f3161d
            switch(r2) {
                case 0: goto L33;
                case 1: goto L1a;
                default: goto L5;
            }
        L5:
            androidx.lifecycle.n r2 = androidx.lifecycle.EnumC0254n.ON_START
            if (r3 == r2) goto Ld
            androidx.lifecycle.n r2 = androidx.lifecycle.EnumC0254n.ON_RESUME
            if (r3 != r2) goto L19
        Ld:
            java.lang.Object r2 = r1.f3162e
            q1.f r2 = (q1.C0779f) r2
            com.guild.glory.updated.dbs3.engine.TargetEngineBridge r3 = r2.f6372d
            r3.requestHonorRefresh()
            r2.k()
        L19:
            return
        L1a:
            java.lang.Object r2 = r1.f3162e
            k1.e r2 = (k1.C0411e) r2
            java.lang.String r0 = "this$0"
            D1.i.e(r2, r0)
            androidx.lifecycle.n r0 = androidx.lifecycle.EnumC0254n.ON_START
            if (r3 != r0) goto L2b
            r3 = 1
            r2.f4506f = r3
            goto L32
        L2b:
            androidx.lifecycle.n r0 = androidx.lifecycle.EnumC0254n.ON_STOP
            if (r3 != r0) goto L32
            r3 = 0
            r2.f4506f = r3
        L32:
            return
        L33:
            androidx.lifecycle.n r2 = androidx.lifecycle.EnumC0254n.ON_DESTROY
            java.lang.Object r0 = r1.f3162e
            Y0.h r0 = (Y0.C0185h) r0
            if (r3 != r2) goto L3f
            r0.a()
            goto L42
        L3f:
            r0.getClass()
        L42:
            return
    }
}
