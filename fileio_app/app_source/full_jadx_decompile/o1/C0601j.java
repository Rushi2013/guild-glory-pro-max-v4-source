package o1;
/* renamed from: o1.j  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final /* synthetic */ class C0601j implements kotlin.jvm.functions.Function0 {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f5458d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5459e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5460f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5461g;

    public /* synthetic */ C0601j(android.content.Context r2, q1.C0782i r3, q1.C0779f r4) {
            r1 = this;
            r0 = 2
            r1.f5458d = r0
            r1.<init>()
            r1.f5459e = r2
            r1.f5460f = r3
            r1.f5461g = r4
            return
    }

    public /* synthetic */ C0601j(java.lang.Object r1, android.content.Context r2, java.lang.Object r3, int r4) {
            r0 = this;
            r0.f5458d = r4
            r0.f5460f = r1
            r0.f5459e = r2
            r0.f5461g = r3
            r0.<init>()
            return
    }

    public /* synthetic */ C0601j(q1.C0779f r2, java.lang.String r3, G.InterfaceC0088c0 r4) {
            r1 = this;
            r0 = 3
            r1.f5458d = r0
            r1.<init>()
            r1.f5461g = r2
            r1.f5460f = r3
            r1.f5459e = r4
            return
    }

    @Override // kotlin.jvm.functions.Function0
    public final java.lang.Object invoke() {
            r26 = this;
            r0 = r26
            int r1 = r0.f5458d
            switch(r1) {
                case 0: goto L116;
                case 1: goto Lcf;
                case 2: goto L85;
                default: goto L7;
            }
        L7:
            boolean r1 = p1.AbstractC0718r.g()
            java.lang.Object r2 = r0.f5461g
            q1.f r2 = (q1.C0779f) r2
            if (r1 == 0) goto L76
            boolean r1 = p1.AbstractC0718r.j()
            if (r1 == 0) goto L76
            java.lang.Object r1 = r0.f5460f
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r3 = "value"
            D1.i.e(r1, r3)
            boolean r3 = p1.AbstractC0718r.j()
            if (r3 == 0) goto L79
            boolean r3 = p1.AbstractC0718r.g()
            if (r3 != 0) goto L2d
            goto L79
        L2d:
            java.util.Locale r3 = java.util.Locale.ROOT
            java.lang.String r1 = r1.toUpperCase(r3)
            java.lang.String r3 = "toUpperCase(...)"
            D1.i.d(r1, r3)
            java.util.List r3 = q1.AbstractC0780g.f6377a
            boolean r3 = r3.contains(r1)
            if (r3 == 0) goto L41
            goto L42
        L41:
            r1 = 0
        L42:
            if (r1 != 0) goto L46
            java.lang.String r1 = "IND"
        L46:
            r21 = r1
            q1.i r3 = r2.h()
            r22 = 0
            r25 = 1966079(0x1dffff, float:2.755063E-39)
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r23 = 0
            r24 = 0
            q1.i r1 = q1.C0782i.a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            r2.l(r1)
            r2.j()
            goto L79
        L76:
            r2.g()
        L79:
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            java.lang.Object r2 = r0.f5459e
            G.c0 r2 = (G.InterfaceC0088c0) r2
            r2.setValue(r1)
            r1.m r1 = r1.C0871m.f7018a
            return r1
        L85:
            boolean r1 = p1.AbstractC0718r.g()
            if (r1 == 0) goto Lc5
            boolean r1 = p1.AbstractC0718r.j()
            if (r1 == 0) goto Lc5
            boolean r1 = p1.AbstractC0711k.v()
            if (r1 == 0) goto Lc5
            java.lang.Object r1 = r0.f5459e
            android.content.Context r1 = (android.content.Context) r1
            java.lang.String r2 = "clipboard"
            java.lang.Object r2 = r1.getSystemService(r2)
            boolean r3 = r2 instanceof android.content.ClipboardManager
            if (r3 == 0) goto La8
            android.content.ClipboardManager r2 = (android.content.ClipboardManager) r2
            goto La9
        La8:
            r2 = 0
        La9:
            if (r2 == 0) goto Lba
            java.lang.Object r3 = r0.f5460f
            q1.i r3 = (q1.C0782i) r3
            java.lang.String r3 = r3.f6410l
            java.lang.String r4 = "Engine Log"
            android.content.ClipData r3 = android.content.ClipData.newPlainText(r4, r3)
            r2.setPrimaryClip(r3)
        Lba:
            java.lang.String r2 = "Engine log copied"
            r3 = 0
            android.widget.Toast r1 = android.widget.Toast.makeText(r1, r2, r3)
            r1.show()
            goto Lcc
        Lc5:
            java.lang.Object r1 = r0.f5461g
            q1.f r1 = (q1.C0779f) r1
            r1.g()
        Lcc:
            r1.m r1 = r1.C0871m.f7018a
            return r1
        Lcf:
            java.lang.Object r1 = r0.f5460f
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r2 = r0.f5459e
            android.content.Context r2 = (android.content.Context) r2
            r3 = 0
            if (r1 == 0) goto L100
            boolean r4 = L1.g.v0(r1)
            if (r4 == 0) goto Le1
            goto L100
        Le1:
            android.content.Intent r4 = new android.content.Intent     // Catch: java.lang.Throwable -> Lf6
            java.lang.String r5 = "android.intent.action.VIEW"
            android.net.Uri r1 = android.net.Uri.parse(r1)     // Catch: java.lang.Throwable -> Lf6
            r4.<init>(r5, r1)     // Catch: java.lang.Throwable -> Lf6
            r1 = 268435456(0x10000000, float:2.524355E-29)
            android.content.Intent r1 = r4.addFlags(r1)     // Catch: java.lang.Throwable -> Lf6
            r2.startActivity(r1)     // Catch: java.lang.Throwable -> Lf6
            goto L113
        Lf6:
            java.lang.String r1 = "Could not open link"
            android.widget.Toast r1 = android.widget.Toast.makeText(r2, r1, r3)
            r1.show()
            goto L113
        L100:
            java.lang.Object r1 = r0.f5461g
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            if (r1 == 0) goto L10a
            r1.invoke()
            goto L113
        L10a:
            java.lang.String r1 = "Service is temporarily unavailable."
            android.widget.Toast r1 = android.widget.Toast.makeText(r2, r1, r3)
            r1.show()
        L113:
            r1.m r1 = r1.C0871m.f7018a
            return r1
        L116:
            java.lang.Object r1 = r0.f5460f
            c.i r1 = (c.C0287i) r1
            boolean r2 = p1.AbstractC0718r.g()
            if (r2 == 0) goto L149
            boolean r2 = p1.AbstractC0718r.j()
            if (r2 == 0) goto L149
            boolean r2 = p1.AbstractC0711k.v()
            if (r2 == 0) goto L149
            java.lang.String r2 = "application/json"
            java.lang.String r3 = "text/plain"
            java.lang.String r4 = "*/*"
            java.lang.String[] r2 = new java.lang.String[]{r2, r3, r4}     // Catch: java.lang.Throwable -> L13a
            r1.a(r2)     // Catch: java.lang.Throwable -> L13a
            goto L150
        L13a:
            r1 = 1
            java.lang.Object r2 = r0.f5459e
            android.content.Context r2 = (android.content.Context) r2
            java.lang.String r3 = "No file picker available."
            android.widget.Toast r1 = android.widget.Toast.makeText(r2, r3, r1)
            r1.show()
            goto L150
        L149:
            java.lang.Object r1 = r0.f5461g
            q1.f r1 = (q1.C0779f) r1
            r1.g()
        L150:
            r1.m r1 = r1.C0871m.f7018a
            return r1
    }
}
