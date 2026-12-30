package r0;
/* renamed from: r0.a  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class AbstractC0808a extends android.view.ViewGroup {

    /* renamed from: d  reason: collision with root package name */
    public java.lang.ref.WeakReference f6748d;

    /* renamed from: e  reason: collision with root package name */
    public android.os.IBinder f6749e;

    /* renamed from: f  reason: collision with root package name */
    public r0.s1 f6750f;

    /* renamed from: g  reason: collision with root package name */
    public G.r f6751g;

    /* renamed from: h  reason: collision with root package name */
    public n.C0495o f6752h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f6753i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f6754j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f6755k;

    public /* synthetic */ AbstractC0808a(android.content.Context r3) {
            r2 = this;
            r0 = 0
            r1 = 0
            r2.<init>(r3, r1, r0)
            return
    }

    public AbstractC0808a(android.content.Context r2, android.util.AttributeSet r3, int r4) {
            r1 = this;
            r1.<init>(r2, r3, r4)
            r2 = 0
            r1.setClipChildren(r2)
            r1.setClipToPadding(r2)
            r0.z r2 = new r0.z
            r3 = 1
            r2.<init>(r3, r1)
            r1.addOnAttachStateChangeListener(r2)
            A.s r3 = new A.s
            r4 = 9
            r3.<init>(r4)
            b1.a r4 = Y.h.v(r1)
            java.util.ArrayList r4 = r4.f3763a
            r4.add(r3)
            n.o r4 = new n.o
            r0 = 4
            r4.<init>(r1, r2, r3, r0)
            r1.f6752h = r4
            return
    }

    private static /* synthetic */ void getDisposeViewCompositionStrategy$annotations() {
            return
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
            return
    }

    private final void setParentContext(G.r r2) {
            r1 = this;
            G.r r0 = r1.f6751g
            if (r0 == r2) goto L1d
            r1.f6751g = r2
            r0 = 0
            if (r2 == 0) goto Lb
            r1.f6748d = r0
        Lb:
            r0.s1 r2 = r1.f6750f
            if (r2 == 0) goto L1d
            r2.e()
            r1.f6750f = r0
            boolean r2 = r1.isAttachedToWindow()
            if (r2 == 0) goto L1d
            r1.c()
        L1d:
            return
    }

    private final void setPreviousAttachedWindowToken(android.os.IBinder r2) {
            r1 = this;
            android.os.IBinder r0 = r1.f6749e
            if (r0 == r2) goto L9
            r1.f6749e = r2
            r2 = 0
            r1.f6748d = r2
        L9:
            return
    }

    public abstract void a(int r1, G.C0113p r2);

    @Override // android.view.ViewGroup
    public final void addView(android.view.View r1) {
            r0 = this;
            r0.b()
            super.addView(r1)
            return
    }

    @Override // android.view.ViewGroup
    public final void addView(android.view.View r1, int r2) {
            r0 = this;
            r0.b()
            super.addView(r1, r2)
            return
    }

    @Override // android.view.ViewGroup
    public final void addView(android.view.View r1, int r2, int r3) {
            r0 = this;
            r0.b()
            super.addView(r1, r2, r3)
            return
    }

    @Override // android.view.ViewGroup
    public final void addView(android.view.View r1, int r2, android.view.ViewGroup.LayoutParams r3) {
            r0 = this;
            r0.b()
            super.addView(r1, r2, r3)
            return
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(android.view.View r1, android.view.ViewGroup.LayoutParams r2) {
            r0 = this;
            r0.b()
            super.addView(r1, r2)
            return
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(android.view.View r1, int r2, android.view.ViewGroup.LayoutParams r3) {
            r0 = this;
            r0.b()
            boolean r1 = super.addViewInLayout(r1, r2, r3)
            return r1
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(android.view.View r1, int r2, android.view.ViewGroup.LayoutParams r3, boolean r4) {
            r0 = this;
            r0.b()
            boolean r1 = super.addViewInLayout(r1, r2, r3, r4)
            return r1
    }

    public final void b() {
            r3 = this;
            boolean r0 = r3.f6754j
            if (r0 == 0) goto L5
            return
        L5:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Cannot add views to "
            r1.<init>(r2)
            java.lang.Class r2 = r3.getClass()
            java.lang.String r2 = r2.getSimpleName()
            r1.append(r2)
            java.lang.String r2 = "; only Compose content is supported"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    public final void c() {
            r6 = this;
            r0.s1 r0 = r6.f6750f
            if (r0 != 0) goto L28
            r0 = 0
            r1 = 1
            r6.f6754j = r1     // Catch: java.lang.Throwable -> L24
            G.r r2 = r6.f()     // Catch: java.lang.Throwable -> L24
            D.z r3 = new D.z     // Catch: java.lang.Throwable -> L24
            r4 = 11
            r3.<init>(r4, r6)     // Catch: java.lang.Throwable -> L24
            O.o r4 = new O.o     // Catch: java.lang.Throwable -> L24
            r5 = -656146368(0xffffffffd8e40040, float:-2.0055178E15)
            r4.<init>(r5, r3, r1)     // Catch: java.lang.Throwable -> L24
            r0.s1 r1 = r0.u1.a(r6, r2, r4)     // Catch: java.lang.Throwable -> L24
            r6.f6750f = r1     // Catch: java.lang.Throwable -> L24
            r6.f6754j = r0
            goto L28
        L24:
            r1 = move-exception
            r6.f6754j = r0
            throw r1
        L28:
            return
    }

    public void d(boolean r3, int r4, int r5, int r6, int r7) {
            r2 = this;
            r3 = 0
            android.view.View r3 = r2.getChildAt(r3)
            if (r3 == 0) goto L1e
            int r0 = r2.getPaddingLeft()
            int r1 = r2.getPaddingTop()
            int r6 = r6 - r4
            int r4 = r2.getPaddingRight()
            int r6 = r6 - r4
            int r7 = r7 - r5
            int r4 = r2.getPaddingBottom()
            int r7 = r7 - r4
            r3.layout(r0, r1, r6, r7)
        L1e:
            return
    }

    public void e(int r6, int r7) {
            r5 = this;
            r0 = 0
            android.view.View r1 = r5.getChildAt(r0)
            if (r1 != 0) goto Lb
            super.onMeasure(r6, r7)
            return
        Lb:
            int r2 = android.view.View.MeasureSpec.getSize(r6)
            int r3 = r5.getPaddingLeft()
            int r2 = r2 - r3
            int r3 = r5.getPaddingRight()
            int r2 = r2 - r3
            int r2 = java.lang.Math.max(r0, r2)
            int r3 = android.view.View.MeasureSpec.getSize(r7)
            int r4 = r5.getPaddingTop()
            int r3 = r3 - r4
            int r4 = r5.getPaddingBottom()
            int r3 = r3 - r4
            int r0 = java.lang.Math.max(r0, r3)
            int r6 = android.view.View.MeasureSpec.getMode(r6)
            int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r6)
            int r7 = android.view.View.MeasureSpec.getMode(r7)
            int r7 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r7)
            r1.measure(r6, r7)
            int r6 = r1.getMeasuredWidth()
            int r7 = r5.getPaddingLeft()
            int r7 = r7 + r6
            int r6 = r5.getPaddingRight()
            int r6 = r6 + r7
            int r7 = r1.getMeasuredHeight()
            int r0 = r5.getPaddingTop()
            int r0 = r0 + r7
            int r7 = r5.getPaddingBottom()
            int r7 = r7 + r0
            r5.setMeasuredDimension(r6, r7)
            return
    }

    public final G.r f() {
            r13 = this;
            r0 = 2
            G.r r1 = r13.f6751g
            if (r1 != 0) goto L1c4
            G.r r1 = r0.o1.b(r13)
            if (r1 == 0) goto Lc
            goto L22
        Lc:
            android.view.ViewParent r2 = r13.getParent()
        L10:
            if (r1 != 0) goto L22
            boolean r3 = r2 instanceof android.view.View
            if (r3 == 0) goto L22
            r1 = r2
            android.view.View r1 = (android.view.View) r1
            G.r r1 = r0.o1.b(r1)
            android.view.ViewParent r2 = r2.getParent()
            goto L10
        L22:
            r2 = 0
            if (r1 == 0) goto L4a
            boolean r3 = r1 instanceof G.z0
            if (r3 == 0) goto L3f
            r3 = r1
            G.z0 r3 = (G.z0) r3
            P1.G r3 = r3.f1647r
            java.lang.Object r3 = r3.getValue()
            G.t0 r3 = (G.EnumC0121t0) r3
            G.t0 r4 = G.EnumC0121t0.f1566e
            int r3 = r3.compareTo(r4)
            if (r3 <= 0) goto L3d
            goto L3f
        L3d:
            r3 = r2
            goto L40
        L3f:
            r3 = r1
        L40:
            if (r3 == 0) goto L4b
            java.lang.ref.WeakReference r4 = new java.lang.ref.WeakReference
            r4.<init>(r3)
            r13.f6748d = r4
            goto L4b
        L4a:
            r1 = r2
        L4b:
            if (r1 != 0) goto L1c4
            java.lang.ref.WeakReference r1 = r13.f6748d
            if (r1 == 0) goto L71
            java.lang.Object r1 = r1.get()
            G.r r1 = (G.r) r1
            if (r1 == 0) goto L71
            boolean r3 = r1 instanceof G.z0
            if (r3 == 0) goto L72
            r3 = r1
            G.z0 r3 = (G.z0) r3
            P1.G r3 = r3.f1647r
            java.lang.Object r3 = r3.getValue()
            G.t0 r3 = (G.EnumC0121t0) r3
            G.t0 r4 = G.EnumC0121t0.f1566e
            int r3 = r3.compareTo(r4)
            if (r3 <= 0) goto L71
            goto L72
        L71:
            r1 = r2
        L72:
            if (r1 != 0) goto L1c4
            boolean r1 = r13.isAttachedToWindow()
            if (r1 == 0) goto L1ad
            android.view.ViewParent r1 = r13.getParent()
            r9 = r13
        L7f:
            boolean r3 = r1 instanceof android.view.View
            if (r3 == 0) goto L96
            android.view.View r1 = (android.view.View) r1
            int r3 = r1.getId()
            r4 = 16908290(0x1020002, float:2.3877235E-38)
            if (r3 != r4) goto L8f
            goto L96
        L8f:
            android.view.ViewParent r3 = r1.getParent()
            r9 = r1
            r1 = r3
            goto L7f
        L96:
            G.r r1 = r0.o1.b(r9)
            if (r1 != 0) goto L184
            java.util.concurrent.atomic.AtomicReference r1 = r0.g1.f6794a
            java.lang.Object r1 = r1.get()
            r0.e1 r1 = (r0.e1) r1
            r1.getClass()
            v1.j r1 = v1.j.f7354d
            r1.k r3 = r0.C0811b0.f6760p
            android.os.Looper r3 = android.os.Looper.myLooper()
            android.os.Looper r4 = android.os.Looper.getMainLooper()
            if (r3 != r4) goto Lbe
            r1.k r3 = r0.C0811b0.f6760p
            java.lang.Object r3 = r3.getValue()
            v1.i r3 = (v1.i) r3
            goto Lc8
        Lbe:
            G1.b r3 = r0.C0811b0.f6761q
            java.lang.Object r3 = r3.get()
            v1.i r3 = (v1.i) r3
            if (r3 == 0) goto L17c
        Lc8:
            v1.i r3 = r3.o(r1)
            G.W r4 = G.W.f1425e
            v1.g r4 = r3.j(r4)
            G.X r4 = (G.X) r4
            r10 = 0
            if (r4 == 0) goto Lea
            G.l0 r5 = new G.l0
            r5.<init>(r4)
            java.lang.Object r4 = r5.f1477f
            G.S r4 = (G.S) r4
            java.lang.Object r6 = r4.f1415a
            monitor-enter(r6)
            r4.f1418d = r10     // Catch: java.lang.Throwable -> Le7
            monitor-exit(r6)
            goto Leb
        Le7:
            r0 = move-exception
            monitor-exit(r6)
            throw r0
        Lea:
            r5 = r2
        Leb:
            D1.t r7 = new D1.t
            r7.<init>()
            S.b r4 = S.b.f2848s
            v1.g r4 = r3.j(r4)
            S.r r4 = (S.r) r4
            if (r4 != 0) goto L101
            r0.C0 r4 = new r0.C0
            r4.<init>()
            r7.f943d = r4
        L101:
            if (r5 == 0) goto L104
            r1 = r5
        L104:
            v1.i r1 = r3.o(r1)
            v1.i r1 = r1.o(r4)
            G.z0 r11 = new G.z0
            r11.<init>(r1)
            java.lang.Object r3 = r11.f1631b
            monitor-enter(r3)
            r4 = 1
            r11.f1646q = r4     // Catch: java.lang.Throwable -> L179
            monitor-exit(r3)
            R1.d r4 = M1.AbstractC0157x.a(r1)
            androidx.lifecycle.u r1 = androidx.lifecycle.J.d(r9)
            if (r1 == 0) goto L127
            androidx.lifecycle.p r1 = r1.getLifecycle()
            goto L128
        L127:
            r1 = r2
        L128:
            if (r1 == 0) goto L167
            r0.h1 r3 = new r0.h1
            r3.<init>(r9, r11)
            r9.addOnAttachStateChangeListener(r3)
            r0.l1 r12 = new r0.l1
            r3 = r12
            r6 = r11
            r8 = r9
            r3.<init>(r4, r5, r6, r7, r8)
            r1.a(r12)
            r1 = 2131034150(0x7f050026, float:1.767881E38)
            r9.setTag(r1, r11)
            M1.N r1 = M1.N.f1972d
            android.os.Handler r3 = r9.getHandler()
            java.lang.String r4 = "windowRecomposer cleanup"
            int r5 = N1.e.f2058a
            N1.d r5 = new N1.d
            r5.<init>(r3, r4, r10)
            N1.d r3 = r5.f2057i
            r0.f1 r4 = new r0.f1
            r4.<init>(r11, r9, r2)
            M1.k0 r1 = M1.AbstractC0157x.p(r1, r3, r10, r4, r0)
            r0.z r3 = new r0.z
            r3.<init>(r0, r1)
            r9.addOnAttachStateChangeListener(r3)
            r1 = r11
            goto L18a
        L167:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ViewTreeLifecycleOwner not found from "
            r0.<init>(r1)
            r0.append(r9)
            java.lang.String r0 = r0.toString()
            Y.h.J(r0)
            throw r2
        L179:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        L17c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "no AndroidUiDispatcher for this thread"
            r0.<init>(r1)
            throw r0
        L184:
            boolean r0 = r1 instanceof G.z0
            if (r0 == 0) goto L1a5
            G.z0 r1 = (G.z0) r1
        L18a:
            P1.G r0 = r1.f1647r
            java.lang.Object r0 = r0.getValue()
            G.t0 r0 = (G.EnumC0121t0) r0
            G.t0 r3 = G.EnumC0121t0.f1566e
            int r0 = r0.compareTo(r3)
            if (r0 <= 0) goto L19b
            r2 = r1
        L19b:
            if (r2 == 0) goto L1c4
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r2)
            r13.f6748d = r0
            goto L1c4
        L1a5:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "root viewTreeParentCompositionContext is not a Recomposer"
            r0.<init>(r1)
            throw r0
        L1ad:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Cannot locate windowRecomposer; View "
            r0.<init>(r1)
            r0.append(r13)
            java.lang.String r1 = " is not attached to a window"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            Y.h.I(r0)
            throw r2
        L1c4:
            return r1
    }

    public final boolean getHasComposition() {
            r1 = this;
            r0.s1 r0 = r1.f6750f
            if (r0 == 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    public boolean getShouldCreateCompositionOnAttachedToWindow() {
            r1 = this;
            r0 = 1
            return r0
    }

    public final boolean getShowLayoutBounds() {
            r1 = this;
            boolean r0 = r1.f6753i
            return r0
    }

    @Override // android.view.ViewGroup
    public final boolean isTransitionGroup() {
            r1 = this;
            boolean r0 = r1.f6755k
            if (r0 == 0) goto Ld
            boolean r0 = super.isTransitionGroup()
            if (r0 == 0) goto Lb
            goto Ld
        Lb:
            r0 = 0
            goto Le
        Ld:
            r0 = 1
        Le:
            return r0
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
            r1 = this;
            super.onAttachedToWindow()
            android.os.IBinder r0 = r1.getWindowToken()
            r1.setPreviousAttachedWindowToken(r0)
            boolean r0 = r1.getShouldCreateCompositionOnAttachedToWindow()
            if (r0 == 0) goto L13
            r1.c()
        L13:
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
            r0 = this;
            r0.d(r1, r2, r3, r4, r5)
            return
    }

    @Override // android.view.View
    public final void onMeasure(int r1, int r2) {
            r0 = this;
            r0.c()
            r0.e(r1, r2)
            return
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int r2) {
            r1 = this;
            r0 = 0
            android.view.View r0 = r1.getChildAt(r0)
            if (r0 != 0) goto L8
            goto Lb
        L8:
            r0.setLayoutDirection(r2)
        Lb:
            return
    }

    public final void setParentCompositionContext(G.r r1) {
            r0 = this;
            r0.setParentContext(r1)
            return
    }

    public final void setShowLayoutBounds(boolean r2) {
            r1 = this;
            r1.f6753i = r2
            r0 = 0
            android.view.View r0 = r1.getChildAt(r0)
            if (r0 == 0) goto L10
            q0.f0 r0 = (q0.f0) r0
            r0.w r0 = (r0.C0851w) r0
            r0.setShowLayoutBounds(r2)
        L10:
            return
    }

    @Override // android.view.ViewGroup
    public void setTransitionGroup(boolean r1) {
            r0 = this;
            super.setTransitionGroup(r1)
            r1 = 1
            r0.f6755k = r1
            return
    }

    public final void setViewCompositionStrategy(r0.V0 r4) {
            r3 = this;
            n.o r0 = r3.f6752h
            if (r0 == 0) goto L7
            r0.invoke()
        L7:
            r0.Q r4 = (r0.Q) r4
            r4.getClass()
            r0.z r4 = new r0.z
            r0 = 1
            r4.<init>(r0, r3)
            r3.addOnAttachStateChangeListener(r4)
            A.s r0 = new A.s
            r1 = 9
            r0.<init>(r1)
            b1.a r1 = Y.h.v(r3)
            java.util.ArrayList r1 = r1.f3763a
            r1.add(r0)
            n.o r1 = new n.o
            r2 = 4
            r1.<init>(r3, r4, r0, r2)
            r3.f6752h = r1
            return
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
            r1 = this;
            r0 = 0
            return r0
    }
}
