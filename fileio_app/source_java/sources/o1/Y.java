package o1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class Y extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ android.content.Context f5401h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ android.net.Uri f5402i;

    public Y(android.content.Context r1, android.net.Uri r2, v1.d r3) {
            r0 = this;
            r0.f5401h = r1
            r0.f5402i = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r3, v1.d r4) {
            r2 = this;
            o1.Y r3 = new o1.Y
            android.content.Context r0 = r2.f5401h
            android.net.Uri r1 = r2.f5402i
            r3.<init>(r0, r1, r4)
            return r3
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r5) {
            r4 = this;
            Y.d.o0(r5)
            r5 = 0
            android.content.Context r0 = r4.f5401h     // Catch: java.lang.Throwable -> L3b
            android.content.ContentResolver r0 = r0.getContentResolver()     // Catch: java.lang.Throwable -> L3b
            android.net.Uri r1 = r4.f5402i     // Catch: java.lang.Throwable -> L3b
            java.io.InputStream r0 = r0.openInputStream(r1)     // Catch: java.lang.Throwable -> L3b
            if (r0 == 0) goto L3b
            java.io.InputStreamReader r1 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L2c
            java.nio.charset.Charset r2 = L1.a.f1926a     // Catch: java.lang.Throwable -> L2c
            r1.<init>(r0, r2)     // Catch: java.lang.Throwable -> L2c
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L2c
            r3 = 8192(0x2000, float:1.148E-41)
            r2.<init>(r1, r3)     // Catch: java.lang.Throwable -> L2c
            java.lang.String r1 = i0.c.F(r2)     // Catch: java.lang.Throwable -> L2e
            F1.a.t(r2, r5)     // Catch: java.lang.Throwable -> L2c
            F1.a.t(r0, r5)     // Catch: java.lang.Throwable -> L3b
            r5 = r1
            goto L3b
        L2c:
            r1 = move-exception
            goto L35
        L2e:
            r1 = move-exception
            throw r1     // Catch: java.lang.Throwable -> L30
        L30:
            r3 = move-exception
            F1.a.t(r2, r1)     // Catch: java.lang.Throwable -> L2c
            throw r3     // Catch: java.lang.Throwable -> L2c
        L35:
            throw r1     // Catch: java.lang.Throwable -> L36
        L36:
            r2 = move-exception
            F1.a.t(r0, r1)     // Catch: java.lang.Throwable -> L3b
            throw r2     // Catch: java.lang.Throwable -> L3b
        L3b:
            return r5
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            o1.Y r1 = (o1.Y) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
