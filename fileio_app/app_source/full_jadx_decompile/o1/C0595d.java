package o1;
/* renamed from: o1.d  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final /* synthetic */ class C0595d implements kotlin.jvm.functions.Function1 {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f5425d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ q1.C0779f f5426e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5427f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ android.content.Context f5428g;

    public /* synthetic */ C0595d(R1.d r2, android.content.Context r3, q1.C0779f r4) {
            r1 = this;
            r0 = 2
            r1.f5425d = r0
            r1.<init>()
            r1.f5427f = r2
            r1.f5428g = r3
            r1.f5426e = r4
            return
    }

    public /* synthetic */ C0595d(q1.C0779f r1, java.io.File r2, android.content.Context r3, int r4) {
            r0 = this;
            r0.f5425d = r4
            r0.f5426e = r1
            r0.f5427f = r2
            r0.f5428g = r3
            r0.<init>()
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r5) {
            r4 = this;
            int r0 = r4.f5425d
            switch(r0) {
                case 0: goto L41;
                case 1: goto L20;
                default: goto L5;
            }
        L5:
            android.net.Uri r5 = (android.net.Uri) r5
            if (r5 != 0) goto La
            goto L1d
        La:
            o1.Z r0 = new o1.Z
            q1.f r1 = r4.f5426e
            android.content.Context r2 = r4.f5428g
            r3 = 0
            r0.<init>(r2, r1, r5, r3)
            java.lang.Object r5 = r4.f5427f
            R1.d r5 = (R1.d) r5
            r1 = 0
            r2 = 3
            M1.AbstractC0157x.p(r5, r3, r1, r0, r2)
        L1d:
            r1.m r5 = r1.C0871m.f7018a
            return r5
        L20:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L32
            q1.f r5 = r4.f5426e
            java.lang.Object r0 = r4.f5427f
            java.io.File r0 = (java.io.File) r0
            r5.f(r0)
            goto L3e
        L32:
            java.lang.String r5 = "Storage permission is required to export."
            r0 = 1
            android.content.Context r1 = r4.f5428g
            android.widget.Toast r5 = android.widget.Toast.makeText(r1, r5, r0)
            r5.show()
        L3e:
            r1.m r5 = r1.C0871m.f7018a
            return r5
        L41:
            e.b r5 = (e.C0307b) r5
            java.lang.String r0 = "it"
            D1.i.e(r5, r0)
            int r5 = android.os.Build.VERSION.SDK_INT
            r0 = 30
            if (r5 < r0) goto L5e
            boolean r5 = Y0.P.f()
            if (r5 == 0) goto L5e
            q1.f r5 = r4.f5426e
            java.lang.Object r0 = r4.f5427f
            java.io.File r0 = (java.io.File) r0
            r5.f(r0)
            goto L6a
        L5e:
            r5 = 1
            android.content.Context r0 = r4.f5428g
            java.lang.String r1 = "Storage permission is required to export."
            android.widget.Toast r5 = android.widget.Toast.makeText(r0, r1, r5)
            r5.show()
        L6a:
            r1.m r5 = r1.C0871m.f7018a
            return r5
    }
}
