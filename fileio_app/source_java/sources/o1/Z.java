package o1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class Z extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f5403h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ android.content.Context f5404i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ q1.C0779f f5405j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ android.net.Uri f5406k;

    public Z(android.content.Context r1, q1.C0779f r2, android.net.Uri r3, v1.d r4) {
            r0 = this;
            r0.f5404i = r1
            r0.f5405j = r2
            r0.f5406k = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r4, v1.d r5) {
            r3 = this;
            o1.Z r4 = new o1.Z
            q1.f r0 = r3.f5405j
            android.net.Uri r1 = r3.f5406k
            android.content.Context r2 = r3.f5404i
            r4.<init>(r2, r0, r1, r5)
            return r4
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r11) {
            r10 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r10.f5403h
            r2 = 1
            android.content.Context r3 = r10.f5404i
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            Y.d.o0(r11)
            goto L2d
        Lf:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L17:
            Y.d.o0(r11)
            T1.c r11 = M1.D.f1956b
            o1.Y r1 = new o1.Y
            android.net.Uri r4 = r10.f5406k
            r5 = 0
            r1.<init>(r3, r4, r5)
            r10.f5403h = r2
            java.lang.Object r11 = M1.AbstractC0157x.w(r11, r1, r10)
            if (r11 != r0) goto L2d
            return r0
        L2d:
            java.lang.String r11 = (java.lang.String) r11
            r1.m r0 = r1.C0871m.f7018a
            if (r11 != 0) goto L3d
            java.lang.String r11 = "Could not read the selected file."
            android.widget.Toast r11 = android.widget.Toast.makeText(r3, r11, r2)
            r11.show()
            return r0
        L3d:
            p1.p r11 = p1.AbstractC0702b.d(r11)     // Catch: java.lang.Throwable -> L68
            q1.f r1 = r10.f5405j     // Catch: java.lang.Throwable -> L68
            java.util.ArrayList r4 = r11.f6023a     // Catch: java.lang.Throwable -> L68
            r1.i(r4)     // Catch: java.lang.Throwable -> L68
            t1.b r1 = new t1.b     // Catch: java.lang.Throwable -> L68
            r4 = 10
            r1.<init>(r4)     // Catch: java.lang.Throwable -> L68
            int r4 = r11.f6024b     // Catch: java.lang.Throwable -> L68
            if (r4 <= 0) goto L6a
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L68
            r5.<init>()     // Catch: java.lang.Throwable -> L68
            r5.append(r4)     // Catch: java.lang.Throwable -> L68
            java.lang.String r4 = " invalid/duplicate skipped"
            r5.append(r4)     // Catch: java.lang.Throwable -> L68
            java.lang.String r4 = r5.toString()     // Catch: java.lang.Throwable -> L68
            r1.add(r4)     // Catch: java.lang.Throwable -> L68
            goto L6a
        L68:
            r11 = move-exception
            goto La9
        L6a:
            int r11 = r11.f6025c     // Catch: java.lang.Throwable -> L68
            if (r11 <= 0) goto L82
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L68
            r4.<init>()     // Catch: java.lang.Throwable -> L68
            r4.append(r11)     // Catch: java.lang.Throwable -> L68
            java.lang.String r11 = " over 40-account limit ignored"
            r4.append(r11)     // Catch: java.lang.Throwable -> L68
            java.lang.String r11 = r4.toString()     // Catch: java.lang.Throwable -> L68
            r1.add(r11)     // Catch: java.lang.Throwable -> L68
        L82:
            r1.f()     // Catch: java.lang.Throwable -> L68
            r1.f7305f = r2     // Catch: java.lang.Throwable -> L68
            int r11 = r1.f7304e     // Catch: java.lang.Throwable -> L68
            if (r11 <= 0) goto L8d
        L8b:
            r4 = r1
            goto L90
        L8d:
            t1.b r1 = t1.C0916b.f7302g     // Catch: java.lang.Throwable -> L68
            goto L8b
        L90:
            boolean r11 = r4.isEmpty()     // Catch: java.lang.Throwable -> L68
            if (r11 != 0) goto Lc0
            java.lang.String r5 = " · "
            r9 = 62
            r6 = 0
            r7 = 0
            r8 = 0
            java.lang.String r11 = s1.l.U(r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L68
            android.widget.Toast r11 = android.widget.Toast.makeText(r3, r11, r2)     // Catch: java.lang.Throwable -> L68
            r11.show()     // Catch: java.lang.Throwable -> L68
            goto Lc0
        La9:
            java.lang.String r11 = r11.getMessage()
            java.lang.String r1 = "Invalid accounts file"
            if (r11 == 0) goto Lb9
            boolean r4 = L1.g.v0(r11)
            if (r4 == 0) goto Lb8
            r11 = r1
        Lb8:
            r1 = r11
        Lb9:
            android.widget.Toast r11 = android.widget.Toast.makeText(r3, r1, r2)
            r11.show()
        Lc0:
            return r0
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            o1.Z r1 = (o1.Z) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
