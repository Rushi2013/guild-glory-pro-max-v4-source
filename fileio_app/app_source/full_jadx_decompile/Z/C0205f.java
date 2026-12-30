package Z;
/* renamed from: Z.f  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0205f implements Z.A {

    /* renamed from: d  reason: collision with root package name */
    public static boolean f3261d = true;

    /* renamed from: a  reason: collision with root package name */
    public final r0.C0851w f3262a;

    /* renamed from: b  reason: collision with root package name */
    public final java.lang.Object f3263b;

    /* renamed from: c  reason: collision with root package name */
    public d0.C0302b f3264c;

    public C0205f(r0.C0851w r1) {
            r0 = this;
            r0.<init>()
            r0.f3262a = r1
            java.lang.Object r1 = new java.lang.Object
            r1.<init>()
            r0.f3263b = r1
            return
    }

    @Override // Z.A
    public final void a(c0.C0289b r3) {
            r2 = this;
            java.lang.Object r0 = r2.f3263b
            monitor-enter(r0)
            boolean r1 = r3.f3801r     // Catch: java.lang.Throwable -> Lf
            if (r1 != 0) goto Ld
            r1 = 1
            r3.f3801r = r1     // Catch: java.lang.Throwable -> Lf
            r3.b()     // Catch: java.lang.Throwable -> Lf
        Ld:
            monitor-exit(r0)
            return
        Lf:
            r3 = move-exception
            monitor-exit(r0)
            throw r3
    }

    @Override // Z.A
    public final c0.C0289b b() {
            r5 = this;
            java.lang.Object r0 = r5.f3263b
            monitor-enter(r0)
            r0.w r1 = r5.f3262a     // Catch: java.lang.Throwable -> L16
            int r2 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L16
            r3 = 29
            if (r2 < r3) goto Le
            Z.AbstractC0204e.a(r1)     // Catch: java.lang.Throwable -> L16
        Le:
            if (r2 < r3) goto L18
            c0.g r1 = new c0.g     // Catch: java.lang.Throwable -> L16
            r1.<init>()     // Catch: java.lang.Throwable -> L16
            goto L48
        L16:
            r1 = move-exception
            goto L4f
        L18:
            boolean r1 = Z.C0205f.f3261d     // Catch: java.lang.Throwable -> L16
            if (r1 == 0) goto L3d
            c0.e r1 = new c0.e     // Catch: java.lang.Throwable -> L2e
            r0.w r2 = r5.f3262a     // Catch: java.lang.Throwable -> L2e
            Z.q r3 = new Z.q     // Catch: java.lang.Throwable -> L2e
            r3.<init>()     // Catch: java.lang.Throwable -> L2e
            b0.b r4 = new b0.b     // Catch: java.lang.Throwable -> L2e
            r4.<init>()     // Catch: java.lang.Throwable -> L2e
            r1.<init>(r2, r3, r4)     // Catch: java.lang.Throwable -> L2e
            goto L48
        L2e:
            r1 = 0
            Z.C0205f.f3261d = r1     // Catch: java.lang.Throwable -> L16
            c0.i r1 = new c0.i     // Catch: java.lang.Throwable -> L16
            r0.w r2 = r5.f3262a     // Catch: java.lang.Throwable -> L16
            d0.a r2 = r5.c(r2)     // Catch: java.lang.Throwable -> L16
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L16
            goto L48
        L3d:
            c0.i r1 = new c0.i     // Catch: java.lang.Throwable -> L16
            r0.w r2 = r5.f3262a     // Catch: java.lang.Throwable -> L16
            d0.a r2 = r5.c(r2)     // Catch: java.lang.Throwable -> L16
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L16
        L48:
            c0.b r2 = new c0.b     // Catch: java.lang.Throwable -> L16
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L16
            monitor-exit(r0)
            return r2
        L4f:
            monitor-exit(r0)
            throw r1
    }

    public final d0.AbstractC0301a c(r0.C0851w r4) {
            r3 = this;
            d0.b r0 = r3.f3264c
            if (r0 != 0) goto L23
            android.content.Context r0 = r4.getContext()
            d0.b r1 = new d0.b
            r1.<init>(r0)
            r0 = 0
            r1.setClipChildren(r0)
            r1.setClipToPadding(r0)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r2 = 2131034159(0x7f05002f, float:1.7678828E38)
            r1.setTag(r2, r0)
            r0 = -1
            r4.addView(r1, r0)
            r3.f3264c = r1
            r0 = r1
        L23:
            return r0
    }
}
