package Y0;
/* renamed from: Y0.e  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final /* synthetic */ class C0182e implements androidx.lifecycle.InterfaceC0258s {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f3158d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f3159e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f3160f;

    public /* synthetic */ C0182e(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f3158d = r2
            r0.f3159e = r1
            r0.f3160f = r3
            r0.<init>()
            return
    }

    @Override // androidx.lifecycle.InterfaceC0258s
    public final void b(androidx.lifecycle.InterfaceC0260u r6, androidx.lifecycle.EnumC0254n r7) {
            r5 = this;
            int r6 = r5.f3158d
            switch(r6) {
                case 0: goto L2e;
                default: goto L5;
            }
        L5:
            java.lang.Object r6 = r5.f3159e
            b.F r6 = (b.F) r6
            java.lang.String r0 = "$dispatcher"
            D1.i.e(r6, r0)
            java.lang.Object r0 = r5.f3160f
            b.p r0 = (b.p) r0
            java.lang.String r1 = "this$0"
            D1.i.e(r0, r1)
            androidx.lifecycle.n r1 = androidx.lifecycle.EnumC0254n.ON_CREATE
            if (r7 != r1) goto L2d
            b.g r7 = b.C0268g.f3721a
            android.window.OnBackInvokedDispatcher r7 = r7.a(r0)
            java.lang.String r0 = "invoker"
            D1.i.e(r7, r0)
            r6.f3704e = r7
            boolean r7 = r6.f3706g
            r6.d(r7)
        L2d:
            return
        L2e:
            java.lang.Object r6 = r5.f3159e
            Y0.h r6 = (Y0.C0185h) r6
            r6.getClass()
            androidx.lifecycle.l r0 = androidx.lifecycle.EnumC0254n.Companion
            r0.getClass()
            java.lang.Object r0 = r5.f3160f
            androidx.lifecycle.o r0 = (androidx.lifecycle.EnumC0255o) r0
            java.lang.String r1 = "state"
            D1.i.e(r0, r1)
            int r1 = r0.ordinal()
            r2 = 2
            r3 = 0
            if (r1 == r2) goto L59
            r2 = 3
            if (r1 == r2) goto L56
            r2 = 4
            if (r1 == r2) goto L53
            r1 = r3
            goto L5b
        L53:
            androidx.lifecycle.n r1 = androidx.lifecycle.EnumC0254n.ON_RESUME
            goto L5b
        L56:
            androidx.lifecycle.n r1 = androidx.lifecycle.EnumC0254n.ON_START
            goto L5b
        L59:
            androidx.lifecycle.n r1 = androidx.lifecycle.EnumC0254n.ON_CREATE
        L5b:
            b.d r2 = r6.f3165a
            java.util.concurrent.CopyOnWriteArrayList r4 = r6.f3166b
            if (r7 != r1) goto L68
            r4.add(r3)
            r2.run()
            goto L7c
        L68:
            androidx.lifecycle.n r1 = androidx.lifecycle.EnumC0254n.ON_DESTROY
            if (r7 != r1) goto L70
            r6.a()
            goto L7c
        L70:
            androidx.lifecycle.n r6 = androidx.lifecycle.C0252l.a(r0)
            if (r7 != r6) goto L7c
            r4.remove(r3)
            r2.run()
        L7c:
            return
    }
}
