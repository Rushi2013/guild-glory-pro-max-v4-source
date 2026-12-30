package r0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class m1 extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public O1.a f6846h;

    /* renamed from: i  reason: collision with root package name */
    public int f6847i;

    /* renamed from: j  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f6848j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ android.content.ContentResolver f6849k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ android.net.Uri f6850l;

    /* renamed from: m  reason: collision with root package name */
    public final /* synthetic */ r0.n1 f6851m;

    /* renamed from: n  reason: collision with root package name */
    public final /* synthetic */ O1.b f6852n;

    /* renamed from: o  reason: collision with root package name */
    public final /* synthetic */ android.content.Context f6853o;

    public m1(android.content.ContentResolver r1, android.net.Uri r2, r0.n1 r3, O1.b r4, android.content.Context r5, v1.d r6) {
            r0 = this;
            r0.f6849k = r1
            r0.f6850l = r2
            r0.f6851m = r3
            r0.f6852n = r4
            r0.f6853o = r5
            r1 = 2
            r0.<init>(r1, r6)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r9, v1.d r10) {
            r8 = this;
            r0.m1 r7 = new r0.m1
            O1.b r4 = r8.f6852n
            r0.n1 r3 = r8.f6851m
            android.content.ContentResolver r1 = r8.f6849k
            android.net.Uri r2 = r8.f6850l
            android.content.Context r5 = r8.f6853o
            r0 = r7
            r6 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f6848j = r9
            return r7
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r11) {
            r10 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r10.f6847i
            r0.n1 r2 = r10.f6851m
            r3 = 2
            r4 = 1
            android.content.ContentResolver r5 = r10.f6849k
            if (r1 == 0) goto L30
            if (r1 == r4) goto L26
            if (r1 != r3) goto L1e
            O1.a r1 = r10.f6846h
            java.lang.Object r6 = r10.f6848j
            P1.f r6 = (P1.InterfaceC0171f) r6
            Y.d.o0(r11)     // Catch: java.lang.Throwable -> L1c
        L19:
            r11 = r6
            r6 = r1
            goto L44
        L1c:
            r11 = move-exception
            goto L86
        L1e:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L26:
            O1.a r1 = r10.f6846h
            java.lang.Object r6 = r10.f6848j
            P1.f r6 = (P1.InterfaceC0171f) r6
            Y.d.o0(r11)     // Catch: java.lang.Throwable -> L1c
            goto L55
        L30:
            Y.d.o0(r11)
            java.lang.Object r11 = r10.f6848j
            P1.f r11 = (P1.InterfaceC0171f) r11
            android.net.Uri r1 = r10.f6850l
            r6 = 0
            r5.registerContentObserver(r1, r6, r2)
            O1.b r1 = r10.f6852n     // Catch: java.lang.Throwable -> L1c
            O1.a r6 = new O1.a     // Catch: java.lang.Throwable -> L1c
            r6.<init>(r1)     // Catch: java.lang.Throwable -> L1c
        L44:
            r10.f6848j = r11     // Catch: java.lang.Throwable -> L1c
            r10.f6846h = r6     // Catch: java.lang.Throwable -> L1c
            r10.f6847i = r4     // Catch: java.lang.Throwable -> L1c
            java.lang.Object r1 = r6.b(r10)     // Catch: java.lang.Throwable -> L1c
            if (r1 != r0) goto L51
            return r0
        L51:
            r9 = r6
            r6 = r11
            r11 = r1
            r1 = r9
        L55:
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch: java.lang.Throwable -> L1c
            boolean r11 = r11.booleanValue()     // Catch: java.lang.Throwable -> L1c
            if (r11 == 0) goto L80
            r1.c()     // Catch: java.lang.Throwable -> L1c
            android.content.Context r11 = r10.f6853o     // Catch: java.lang.Throwable -> L1c
            android.content.ContentResolver r11 = r11.getContentResolver()     // Catch: java.lang.Throwable -> L1c
            java.lang.String r7 = "animator_duration_scale"
            r8 = 1065353216(0x3f800000, float:1.0)
            float r11 = android.provider.Settings.Global.getFloat(r11, r7, r8)     // Catch: java.lang.Throwable -> L1c
            java.lang.Float r7 = new java.lang.Float     // Catch: java.lang.Throwable -> L1c
            r7.<init>(r11)     // Catch: java.lang.Throwable -> L1c
            r10.f6848j = r6     // Catch: java.lang.Throwable -> L1c
            r10.f6846h = r1     // Catch: java.lang.Throwable -> L1c
            r10.f6847i = r3     // Catch: java.lang.Throwable -> L1c
            java.lang.Object r11 = r6.a(r7, r10)     // Catch: java.lang.Throwable -> L1c
            if (r11 != r0) goto L19
            return r0
        L80:
            r5.unregisterContentObserver(r2)
            r1.m r11 = r1.C0871m.f7018a
            return r11
        L86:
            r5.unregisterContentObserver(r2)
            throw r11
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            P1.f r1 = (P1.InterfaceC0171f) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            r0.m1 r1 = (r0.m1) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
