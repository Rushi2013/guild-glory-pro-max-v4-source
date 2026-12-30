package o1;
/* renamed from: o1.k  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final /* synthetic */ class C0602k implements kotlin.jvm.functions.Function0 {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f5465d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ android.content.Context f5466e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ q1.C0779f f5467f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5468g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5469h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5470i;

    public /* synthetic */ C0602k(android.content.Context r2, q1.C0779f r3, q1.C0782i r4, G.InterfaceC0088c0 r5, G.InterfaceC0088c0 r6) {
            r1 = this;
            r0 = 1
            r1.f5465d = r0
            r1.<init>()
            r1.f5466e = r2
            r1.f5467f = r3
            r1.f5468g = r4
            r1.f5469h = r5
            r1.f5470i = r6
            return
    }

    public /* synthetic */ C0602k(q1.C0779f r2, java.io.File r3, c.C0287i r4, android.content.Context r5, c.C0287i r6) {
            r1 = this;
            r0 = 0
            r1.f5465d = r0
            r1.<init>()
            r1.f5467f = r2
            r1.f5468g = r3
            r1.f5469h = r4
            r1.f5466e = r5
            r1.f5470i = r6
            return
    }

    @Override // kotlin.jvm.functions.Function0
    public final java.lang.Object invoke() {
            r9 = this;
            int r0 = r9.f5465d
            switch(r0) {
                case 0: goto L79;
                default: goto L5;
            }
        L5:
            boolean r0 = p1.AbstractC0718r.g()
            if (r0 == 0) goto L71
            boolean r0 = p1.AbstractC0718r.j()
            if (r0 == 0) goto L71
            boolean r0 = p1.AbstractC0711k.v()
            if (r0 == 0) goto L71
            java.lang.String r0 = "package:"
            android.content.Context r1 = r9.f5466e
            boolean r2 = android.provider.Settings.canDrawOverlays(r1)
            if (r2 != 0) goto L5a
            r2 = 1
            android.content.Intent r3 = new android.content.Intent     // Catch: java.lang.Throwable -> L50
            java.lang.String r4 = "android.settings.action.MANAGE_OVERLAY_PERMISSION"
            java.lang.String r5 = r1.getPackageName()     // Catch: java.lang.Throwable -> L50
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L50
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L50
            r6.append(r5)     // Catch: java.lang.Throwable -> L50
            java.lang.String r0 = r6.toString()     // Catch: java.lang.Throwable -> L50
            android.net.Uri r0 = android.net.Uri.parse(r0)     // Catch: java.lang.Throwable -> L50
            r3.<init>(r4, r0)     // Catch: java.lang.Throwable -> L50
            r0 = 268435456(0x10000000, float:2.524355E-29)
            android.content.Intent r0 = r3.addFlags(r0)     // Catch: java.lang.Throwable -> L50
            r1.startActivity(r0)     // Catch: java.lang.Throwable -> L50
            java.lang.String r0 = "Allow Display over other apps, then tap Start Engine again."
            android.widget.Toast r0 = android.widget.Toast.makeText(r1, r0, r2)     // Catch: java.lang.Throwable -> L50
            r0.show()     // Catch: java.lang.Throwable -> L50
            goto L76
        L50:
            java.lang.String r0 = "Please enable Display over other apps for Guild Glory."
            android.widget.Toast r0 = android.widget.Toast.makeText(r1, r0, r2)
            r0.show()
            goto L76
        L5a:
            java.lang.Object r0 = r9.f5468g
            q1.i r0 = (q1.C0782i) r0
            java.lang.String r0 = r0.f6417s
            java.lang.Object r1 = r9.f5469h
            G.c0 r1 = (G.InterfaceC0088c0) r1
            r1.setValue(r0)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            java.lang.Object r1 = r9.f5470i
            G.c0 r1 = (G.InterfaceC0088c0) r1
            r1.setValue(r0)
            goto L76
        L71:
            q1.f r0 = r9.f5467f
            r0.g()
        L76:
            r1.m r0 = r1.C0871m.f7018a
            return r0
        L79:
            java.lang.Object r0 = r9.f5469h
            c.i r0 = (c.C0287i) r0
            java.lang.String r1 = "package:"
            boolean r2 = p1.AbstractC0718r.g()
            q1.f r3 = r9.f5467f
            if (r2 == 0) goto L112
            boolean r2 = p1.AbstractC0718r.j()
            if (r2 == 0) goto L112
            boolean r2 = p1.AbstractC0711k.v()
            if (r2 != 0) goto L95
            goto L112
        L95:
            int r2 = android.os.Build.VERSION.SDK_INT
            r4 = 30
            java.lang.Object r5 = r9.f5468g
            java.io.File r5 = (java.io.File) r5
            android.content.Context r6 = r9.f5466e
            if (r2 < r4) goto Lfe
            boolean r2 = Y0.P.f()
            if (r2 == 0) goto Lab
            r3.f(r5)
            goto L115
        Lab:
            r2 = 1
            android.content.Intent r3 = new android.content.Intent     // Catch: java.lang.Throwable -> Lcb
            java.lang.String r4 = "android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION"
            java.lang.String r7 = r6.getPackageName()     // Catch: java.lang.Throwable -> Lcb
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lcb
            r8.<init>(r1)     // Catch: java.lang.Throwable -> Lcb
            r8.append(r7)     // Catch: java.lang.Throwable -> Lcb
            java.lang.String r1 = r8.toString()     // Catch: java.lang.Throwable -> Lcb
            android.net.Uri r1 = android.net.Uri.parse(r1)     // Catch: java.lang.Throwable -> Lcb
            r3.<init>(r4, r1)     // Catch: java.lang.Throwable -> Lcb
            r0.a(r3)     // Catch: java.lang.Throwable -> Lcb
            goto Ld5
        Lcb:
            android.content.Intent r1 = new android.content.Intent     // Catch: java.lang.Throwable -> Lf4
            java.lang.String r3 = "android.settings.MANAGE_ALL_FILES_ACCESS_PERMISSION"
            r1.<init>(r3)     // Catch: java.lang.Throwable -> Lf4
            r0.a(r1)     // Catch: java.lang.Throwable -> Lf4
        Ld5:
            java.lang.String r0 = r5.getAbsolutePath()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Allow All files access, then return to save "
            r1.<init>(r3)
            r1.append(r0)
            java.lang.String r0 = "."
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            android.widget.Toast r0 = android.widget.Toast.makeText(r6, r0, r2)
            r0.show()
            goto L115
        Lf4:
            java.lang.String r0 = "Enable All files access in app settings, then tap Export."
            android.widget.Toast r0 = android.widget.Toast.makeText(r6, r0, r2)
            r0.show()
            goto L115
        Lfe:
            java.lang.String r0 = "android.permission.WRITE_EXTERNAL_STORAGE"
            int r1 = a.AbstractC0220a.o(r6, r0)
            if (r1 != 0) goto L10a
            r3.f(r5)
            goto L115
        L10a:
            java.lang.Object r1 = r9.f5470i
            c.i r1 = (c.C0287i) r1
            r1.a(r0)
            goto L115
        L112:
            r3.g()
        L115:
            r1.m r0 = r1.C0871m.f7018a
            return r0
    }
}
