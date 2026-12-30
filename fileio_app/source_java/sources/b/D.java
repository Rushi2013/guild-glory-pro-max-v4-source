package b;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class D implements androidx.lifecycle.InterfaceC0258s, b.InterfaceC0264c {

    /* renamed from: d  reason: collision with root package name */
    public final androidx.lifecycle.AbstractC0256p f3694d;

    /* renamed from: e  reason: collision with root package name */
    public final b.x f3695e;

    /* renamed from: f  reason: collision with root package name */
    public b.E f3696f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ b.F f3697g;

    public D(b.F r2, androidx.lifecycle.AbstractC0256p r3, b.x r4) {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "onBackPressedCallback"
            D1.i.e(r4, r0)
            r1.f3697g = r2
            r1.f3694d = r3
            r1.f3695e = r4
            r3.a(r1)
            return
    }

    @Override // androidx.lifecycle.InterfaceC0258s
    public final void b(androidx.lifecycle.InterfaceC0260u r10, androidx.lifecycle.EnumC0254n r11) {
            r9 = this;
            androidx.lifecycle.n r10 = androidx.lifecycle.EnumC0254n.ON_START
            if (r11 != r10) goto L36
            b.F r2 = r9.f3697g
            r2.getClass()
            java.lang.String r10 = "onBackPressedCallback"
            b.x r11 = r9.f3695e
            D1.i.e(r11, r10)
            s1.j r10 = r2.f3701b
            r10.addLast(r11)
            b.E r10 = new b.E
            r10.<init>(r2, r11)
            java.util.concurrent.CopyOnWriteArrayList r0 = r11.f3743b
            r0.add(r10)
            r2.e()
            X.e r8 = new X.e
            java.lang.String r5 = "updateEnabledCallbacks()V"
            r6 = 0
            r1 = 0
            java.lang.Class<b.F> r3 = b.F.class
            java.lang.String r4 = "updateEnabledCallbacks"
            r7 = 3
            r0 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r11.f3744c = r8
            r9.f3696f = r10
            goto L49
        L36:
            androidx.lifecycle.n r10 = androidx.lifecycle.EnumC0254n.ON_STOP
            if (r11 != r10) goto L42
            b.E r10 = r9.f3696f
            if (r10 == 0) goto L49
            r10.cancel()
            goto L49
        L42:
            androidx.lifecycle.n r10 = androidx.lifecycle.EnumC0254n.ON_DESTROY
            if (r11 != r10) goto L49
            r9.cancel()
        L49:
            return
    }

    @Override // b.InterfaceC0264c
    public final void cancel() {
            r1 = this;
            androidx.lifecycle.p r0 = r1.f3694d
            r0.b(r1)
            b.x r0 = r1.f3695e
            java.util.concurrent.CopyOnWriteArrayList r0 = r0.f3743b
            r0.remove(r1)
            b.E r0 = r1.f3696f
            if (r0 == 0) goto L13
            r0.cancel()
        L13:
            r0 = 0
            r1.f3696f = r0
            return
    }
}
