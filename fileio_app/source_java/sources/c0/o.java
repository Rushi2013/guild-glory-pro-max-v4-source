package c0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class o extends android.view.View {

    /* renamed from: n  reason: collision with root package name */
    public static final O0.x f3889n = null;

    /* renamed from: d  reason: collision with root package name */
    public final d0.AbstractC0301a f3890d;

    /* renamed from: e  reason: collision with root package name */
    public final Z.C0216q f3891e;

    /* renamed from: f  reason: collision with root package name */
    public final b0.C0273b f3892f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f3893g;

    /* renamed from: h  reason: collision with root package name */
    public android.graphics.Outline f3894h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f3895i;

    /* renamed from: j  reason: collision with root package name */
    public L0.b f3896j;

    /* renamed from: k  reason: collision with root package name */
    public L0.k f3897k;

    /* renamed from: l  reason: collision with root package name */
    public D1.j f3898l;

    /* renamed from: m  reason: collision with root package name */
    public c0.C0289b f3899m;

    static {
            O0.x r0 = new O0.x
            r1 = 2
            r0.<init>(r1)
            c0.o.f3889n = r0
            return
    }

    public o(d0.AbstractC0301a r2, Z.C0216q r3, b0.C0273b r4) {
            r1 = this;
            android.content.Context r0 = r2.getContext()
            r1.<init>(r0)
            r1.f3890d = r2
            r1.f3891e = r3
            r1.f3892f = r4
            O0.x r2 = c0.o.f3889n
            r1.setOutlineProvider(r2)
            r2 = 1
            r1.f3895i = r2
            L0.c r2 = b0.AbstractC0274c.f3757a
            r1.f3896j = r2
            L0.k r2 = L0.k.f1917d
            r1.f3897k = r2
            c0.c r2 = c0.InterfaceC0291d.f3808a
            r2.getClass()
            c0.a r2 = c0.C0288a.f3782g
            r1.f3898l = r2
            r2 = 0
            r1.setWillNotDraw(r2)
            r2 = 0
            r1.setClipBounds(r2)
            return
    }

    @Override // android.view.View
    public final void dispatchDraw(android.graphics.Canvas r17) {
            r16 = this;
            r1 = r16
            Z.q r0 = r1.f3891e
            Z.c r2 = r0.f3281a
            android.graphics.Canvas r3 = r2.f3257a
            r4 = r17
            r2.f3257a = r4
            L0.b r4 = r1.f3896j
            L0.k r5 = r1.f3897k
            int r6 = r16.getWidth()
            float r6 = (float) r6
            int r7 = r16.getHeight()
            float r7 = (float) r7
            long r6 = Y.d.E(r6, r7)
            c0.b r8 = r1.f3899m
            D1.j r9 = r1.f3898l
            b0.b r10 = r1.f3892f
            F0.n r11 = r10.f3754e
            L0.b r11 = r11.j()
            F0.n r12 = r10.f3754e
            L0.k r13 = r12.n()
            Z.p r14 = r12.h()
            r17 = r14
            long r14 = r12.p()
            java.lang.Object r1 = r12.f1268a
            c0.b r1 = (c0.C0289b) r1
            r12.x(r4)
            r12.z(r5)
            r12.w(r2)
            r12.A(r6)
            r12.f1268a = r8
            r2.h()
            r9.invoke(r10)     // Catch: java.lang.Throwable -> L6f
            r2.b()
            r12.x(r11)
            r12.z(r13)
            r4 = r17
            r12.w(r4)
            r12.A(r14)
            r12.f1268a = r1
            Z.c r0 = r0.f3281a
            r0.f3257a = r3
            r0 = 0
            r3 = r16
            r3.f3893g = r0
            return
        L6f:
            r0 = move-exception
            r3 = r16
            r4 = r17
            r5 = r0
            r2.b()
            r12.x(r11)
            r12.z(r13)
            r12.w(r4)
            r12.A(r14)
            r12.f1268a = r1
            throw r5
    }

    @Override // android.view.View
    public final void forceLayout() {
            r0 = this;
            return
    }

    public final boolean getCanUseCompositingLayer$ui_graphics_release() {
            r1 = this;
            boolean r0 = r1.f3895i
            return r0
    }

    public final Z.C0216q getCanvasHolder() {
            r1 = this;
            Z.q r0 = r1.f3891e
            return r0
    }

    public final android.view.View getOwnerView() {
            r1 = this;
            d0.a r0 = r1.f3890d
            return r0
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
            r1 = this;
            boolean r0 = r1.f3895i
            return r0
    }

    @Override // android.view.View
    public final void invalidate() {
            r1 = this;
            boolean r0 = r1.f3893g
            if (r0 != 0) goto La
            r0 = 1
            r1.f3893g = r0
            super.invalidate()
        La:
            return
    }

    @Override // android.view.View
    public final void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
            r0 = this;
            return
    }

    public final void setCanUseCompositingLayer$ui_graphics_release(boolean r2) {
            r1 = this;
            boolean r0 = r1.f3895i
            if (r0 == r2) goto L9
            r1.f3895i = r2
            r1.invalidate()
        L9:
            return
    }

    public final void setInvalidated(boolean r1) {
            r0 = this;
            r0.f3893g = r1
            return
    }
}
