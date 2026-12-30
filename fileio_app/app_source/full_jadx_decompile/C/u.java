package C;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class u extends android.view.View {

    /* renamed from: i  reason: collision with root package name */
    public static final int[] f407i = null;

    /* renamed from: j  reason: collision with root package name */
    public static final int[] f408j = null;

    /* renamed from: d  reason: collision with root package name */
    public C.H f409d;

    /* renamed from: e  reason: collision with root package name */
    public java.lang.Boolean f410e;

    /* renamed from: f  reason: collision with root package name */
    public java.lang.Long f411f;

    /* renamed from: g  reason: collision with root package name */
    public C.t f412g;

    /* renamed from: h  reason: collision with root package name */
    public D1.j f413h;

    static {
            r0 = 16842919(0x10100a7, float:2.3694026E-38)
            r1 = 16842910(0x101009e, float:2.3694E-38)
            int[] r0 = new int[]{r0, r1}
            C.u.f407i = r0
            r0 = 0
            int[] r0 = new int[r0]
            C.u.f408j = r0
            return
    }

    public static /* synthetic */ void a(C.u r0) {
            setRippleState$lambda$2(r0)
            return
    }

    private final void setRippleState(boolean r7) {
            r6 = this;
            long r0 = android.view.animation.AnimationUtils.currentAnimationTimeMillis()
            C.t r2 = r6.f412g
            if (r2 == 0) goto Le
            r6.removeCallbacks(r2)
            r2.run()
        Le:
            java.lang.Long r2 = r6.f411f
            if (r2 == 0) goto L17
            long r2 = r2.longValue()
            goto L19
        L17:
            r2 = 0
        L19:
            long r2 = r0 - r2
            if (r7 != 0) goto L31
            r4 = 5
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 >= 0) goto L31
            C.t r7 = new C.t
            r2 = 0
            r7.<init>(r2, r6)
            r6.f412g = r7
            r2 = 50
            r6.postDelayed(r7, r2)
            goto L40
        L31:
            if (r7 == 0) goto L36
            int[] r7 = C.u.f407i
            goto L38
        L36:
            int[] r7 = C.u.f408j
        L38:
            C.H r2 = r6.f409d
            if (r2 != 0) goto L3d
            goto L40
        L3d:
            r2.setState(r7)
        L40:
            java.lang.Long r7 = java.lang.Long.valueOf(r0)
            r6.f411f = r7
            return
    }

    private static final void setRippleState$lambda$2(C.u r2) {
            C.H r0 = r2.f409d
            if (r0 != 0) goto L5
            goto La
        L5:
            int[] r1 = C.u.f408j
            r0.setState(r1)
        La:
            r0 = 0
            r2.f412g = r0
            return
    }

    public final void b(q.C0737k r11, boolean r12, long r13, int r15, long r16, float r18, kotlin.jvm.functions.Function0 r19) {
            r10 = this;
            r6 = r10
            r7 = r11
            r8 = r12
            r0 = r15
            C.H r1 = r6.f409d
            if (r1 == 0) goto L14
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r12)
            java.lang.Boolean r2 = r6.f410e
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L24
        L14:
            C.H r1 = new C.H
            r1.<init>(r12)
            r10.setBackground(r1)
            r6.f409d = r1
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r12)
            r6.f410e = r1
        L24:
            C.H r9 = r6.f409d
            D1.i.b(r9)
            r1 = r19
            D1.j r1 = (D1.j) r1
            r6.f413h = r1
            java.lang.Integer r1 = r9.f339f
            if (r1 != 0) goto L34
            goto L3a
        L34:
            int r1 = r1.intValue()
            if (r1 == r0) goto L45
        L3a:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r15)
            r9.f339f = r1
            C.G r1 = C.G.f336a
            r1.a(r9, r15)
        L45:
            r0 = r10
            r1 = r13
            r3 = r16
            r5 = r18
            r0.e(r1, r3, r5)
            if (r8 == 0) goto L60
            long r0 = r7.f6084a
            float r0 = Y.c.d(r0)
            long r1 = r7.f6084a
            float r1 = Y.c.e(r1)
            r9.setHotspot(r0, r1)
            goto L75
        L60:
            android.graphics.Rect r0 = r9.getBounds()
            int r0 = r0.centerX()
            float r0 = (float) r0
            android.graphics.Rect r1 = r9.getBounds()
            int r1 = r1.centerY()
            float r1 = (float) r1
            r9.setHotspot(r0, r1)
        L75:
            r0 = 1
            r10.setRippleState(r0)
            return
    }

    public final void c() {
            r2 = this;
            r0 = 0
            r2.f413h = r0
            C.t r0 = r2.f412g
            if (r0 == 0) goto L13
            r2.removeCallbacks(r0)
            C.t r0 = r2.f412g
            D1.i.b(r0)
            r0.run()
            goto L1d
        L13:
            C.H r0 = r2.f409d
            if (r0 != 0) goto L18
            goto L1d
        L18:
            int[] r1 = C.u.f408j
            r0.setState(r1)
        L1d:
            C.H r0 = r2.f409d
            if (r0 != 0) goto L22
            return
        L22:
            r1 = 0
            r0.setVisible(r1, r1)
            r2.unscheduleDrawable(r0)
            return
    }

    public final void d() {
            r1 = this;
            r0 = 0
            r1.setRippleState(r0)
            return
    }

    public final void e(long r5, long r7, float r9) {
            r4 = this;
            C.H r0 = r4.f409d
            if (r0 != 0) goto L5
            return
        L5:
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 28
            if (r1 >= r2) goto Le
            r1 = 2
            float r1 = (float) r1
            float r9 = r9 * r1
        Le:
            r1 = 1065353216(0x3f800000, float:1.0)
            float r9 = a.AbstractC0220a.r(r9, r1)
            long r7 = Z.C0218t.b(r9, r7)
            Z.t r9 = r0.f338e
            r1 = 0
            if (r9 != 0) goto L1f
            r9 = r1
            goto L25
        L1f:
            long r2 = r9.f3290a
            boolean r9 = Z.C0218t.c(r2, r7)
        L25:
            if (r9 != 0) goto L39
            Z.t r9 = new Z.t
            r9.<init>(r7)
            r0.f338e = r9
            int r7 = Z.J.B(r7)
            android.content.res.ColorStateList r7 = android.content.res.ColorStateList.valueOf(r7)
            r0.setColor(r7)
        L39:
            android.graphics.Rect r7 = new android.graphics.Rect
            float r8 = Y.i.d(r5)
            int r8 = F1.a.a0(r8)
            float r5 = Y.i.b(r5)
            int r5 = F1.a.a0(r5)
            r7.<init>(r1, r1, r8, r5)
            int r5 = r7.left
            r4.setLeft(r5)
            int r5 = r7.top
            r4.setTop(r5)
            int r5 = r7.right
            r4.setRight(r5)
            int r5 = r7.bottom
            r4.setBottom(r5)
            r0.setBounds(r7)
            return
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(android.graphics.drawable.Drawable r1) {
            r0 = this;
            D1.j r1 = r0.f413h
            if (r1 == 0) goto L7
            r1.invoke()
        L7:
            return
    }

    @Override // android.view.View
    public final void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
            r0 = this;
            return
    }

    @Override // android.view.View
    public final void onMeasure(int r1, int r2) {
            r0 = this;
            r1 = 0
            r0.setMeasuredDimension(r1, r1)
            return
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
            r0 = this;
            return
    }
}
