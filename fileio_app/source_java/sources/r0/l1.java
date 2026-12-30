package r0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class l1 implements androidx.lifecycle.InterfaceC0258s {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ R1.d f6819d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ G.C0106l0 f6820e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ G.z0 f6821f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ D1.t f6822g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ android.view.View f6823h;

    public l1(R1.d r1, G.C0106l0 r2, G.z0 r3, D1.t r4, android.view.View r5) {
            r0 = this;
            r0.<init>()
            r0.f6819d = r1
            r0.f6820e = r2
            r0.f6821f = r3
            r0.f6822g = r4
            r0.f6823h = r5
            return
    }

    @Override // androidx.lifecycle.InterfaceC0258s
    public final void b(androidx.lifecycle.InterfaceC0260u r12, androidx.lifecycle.EnumC0254n r13) {
            r11 = this;
            int[] r0 = r0.i1.f6801a
            int r13 = r13.ordinal()
            r13 = r0[r13]
            r0 = 0
            r1 = 4
            r2 = 1
            if (r13 == r2) goto L8b
            r12 = 2
            if (r13 == r12) goto L2b
            r12 = 3
            if (r13 == r12) goto L1e
            if (r13 == r1) goto L17
            goto L9f
        L17:
            G.z0 r12 = r11.f6821f
            r12.s()
            goto L9f
        L1e:
            G.z0 r12 = r11.f6821f
            java.lang.Object r13 = r12.f1631b
            monitor-enter(r13)
            r12.f1646q = r2     // Catch: java.lang.Throwable -> L28
            monitor-exit(r13)
            goto L9f
        L28:
            r12 = move-exception
            monitor-exit(r13)
            throw r12
        L2b:
            G.l0 r12 = r11.f6820e
            r13 = 0
            if (r12 == 0) goto L6c
            java.lang.Object r12 = r12.f1477f
            G.S r12 = (G.S) r12
            java.lang.Object r1 = r12.f1415a
            monitor-enter(r1)
            java.lang.Object r3 = r12.f1415a     // Catch: java.lang.Throwable -> L60
            monitor-enter(r3)     // Catch: java.lang.Throwable -> L60
            boolean r4 = r12.f1418d     // Catch: java.lang.Throwable -> L67
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L60
            if (r4 == 0) goto L41
            monitor-exit(r1)
            goto L6c
        L41:
            java.util.ArrayList r3 = r12.f1416b     // Catch: java.lang.Throwable -> L60
            java.util.ArrayList r4 = r12.f1417c     // Catch: java.lang.Throwable -> L60
            r12.f1416b = r4     // Catch: java.lang.Throwable -> L60
            r12.f1417c = r3     // Catch: java.lang.Throwable -> L60
            r12.f1418d = r2     // Catch: java.lang.Throwable -> L60
            int r12 = r3.size()     // Catch: java.lang.Throwable -> L60
            r2 = r13
        L50:
            if (r2 >= r12) goto L62
            java.lang.Object r4 = r3.get(r2)     // Catch: java.lang.Throwable -> L60
            v1.d r4 = (v1.d) r4     // Catch: java.lang.Throwable -> L60
            r1.m r5 = r1.C0871m.f7018a     // Catch: java.lang.Throwable -> L60
            r4.r(r5)     // Catch: java.lang.Throwable -> L60
            int r2 = r2 + 1
            goto L50
        L60:
            r12 = move-exception
            goto L6a
        L62:
            r3.clear()     // Catch: java.lang.Throwable -> L60
            monitor-exit(r1)
            goto L6c
        L67:
            r12 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L60
            throw r12     // Catch: java.lang.Throwable -> L60
        L6a:
            monitor-exit(r1)
            throw r12
        L6c:
            G.z0 r12 = r11.f6821f
            java.lang.Object r1 = r12.f1631b
            monitor-enter(r1)
            boolean r2 = r12.f1646q     // Catch: java.lang.Throwable -> L7c
            if (r2 == 0) goto L7e
            r12.f1646q = r13     // Catch: java.lang.Throwable -> L7c
            M1.e r0 = r12.t()     // Catch: java.lang.Throwable -> L7c
            goto L7e
        L7c:
            r12 = move-exception
            goto L89
        L7e:
            monitor-exit(r1)
            if (r0 == 0) goto L9f
            r1.m r12 = r1.C0871m.f7018a
            M1.f r0 = (M1.C0140f) r0
            r0.r(r12)
            goto L9f
        L89:
            monitor-exit(r1)
            throw r12
        L8b:
            R1.d r13 = r11.f6819d
            r0.k1 r10 = new r0.k1
            D1.t r4 = r11.f6822g
            G.z0 r5 = r11.f6821f
            android.view.View r8 = r11.f6823h
            r9 = 0
            r3 = r10
            r6 = r12
            r7 = r11
            r3.<init>(r4, r5, r6, r7, r8, r9)
            M1.AbstractC0157x.p(r13, r0, r1, r10, r2)
        L9f:
            return
    }
}
