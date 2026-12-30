package r0;
/* renamed from: r0.z  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class View$OnAttachStateChangeListenerC0857z implements android.view.View.OnAttachStateChangeListener {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f7005d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f7006e;

    public /* synthetic */ View$OnAttachStateChangeListenerC0857z(int r1, java.lang.Object r2) {
            r0 = this;
            r0.f7005d = r1
            r0.f7006e = r2
            r0.<init>()
            return
    }

    private final void a(android.view.View r1) {
            r0 = this;
            return
    }

    private final void b(android.view.View r1) {
            r0 = this;
            return
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(android.view.View r3) {
            r2 = this;
            int r3 = r2.f7005d
            switch(r3) {
                case 0: goto L6;
                case 1: goto L5;
                default: goto L5;
            }
        L5:
            return
        L6:
            java.lang.Object r3 = r2.f7006e
            r0.I r3 = (r0.I) r3
            android.view.accessibility.AccessibilityManager r0 = r3.f6618g
            r0.x r1 = r3.f6620i
            r0.addAccessibilityStateChangeListener(r1)
            r0.y r3 = r3.f6621j
            r0.addTouchExplorationStateChangeListener(r3)
            return
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(android.view.View r7) {
            r6 = this;
            int r0 = r6.f7005d
            switch(r0) {
                case 0: goto L66;
                case 1: goto L11;
                default: goto L5;
            }
        L5:
            r7.removeOnAttachStateChangeListener(r6)
            java.lang.Object r7 = r6.f7006e
            M1.k0 r7 = (M1.k0) r7
            r0 = 0
            r7.a(r0)
            return
        L11:
            java.lang.Object r7 = r6.f7006e
            r0.a r7 = (r0.AbstractC0808a) r7
            java.lang.String r0 = "<this>"
            D1.i.e(r7, r0)
            android.view.ViewParent r1 = r7.getParent()
            Y0.w r2 = Y0.C0199w.f3182l
            K1.f r1 = K1.h.l0(r1, r2)
            java.util.Iterator r1 = r1.iterator()
        L28:
            boolean r2 = r1.hasNext()
            r3 = 0
            r4 = 0
            if (r2 == 0) goto L57
            java.lang.Object r2 = r1.next()
            android.view.ViewParent r2 = (android.view.ViewParent) r2
            boolean r5 = r2 instanceof android.view.View
            if (r5 == 0) goto L28
            android.view.View r2 = (android.view.View) r2
            D1.i.e(r2, r0)
            r5 = 2131034166(0x7f050036, float:1.7678842E38)
            java.lang.Object r2 = r2.getTag(r5)
            boolean r5 = r2 instanceof java.lang.Boolean
            if (r5 == 0) goto L4d
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            goto L4e
        L4d:
            r2 = r3
        L4e:
            if (r2 == 0) goto L54
            boolean r4 = r2.booleanValue()
        L54:
            if (r4 == 0) goto L28
            r4 = 1
        L57:
            if (r4 != 0) goto L65
            r0.s1 r0 = r7.f6750f
            if (r0 == 0) goto L60
            r0.e()
        L60:
            r7.f6750f = r3
            r7.requestLayout()
        L65:
            return
        L66:
            java.lang.Object r7 = r6.f7006e
            r0.I r7 = (r0.I) r7
            android.os.Handler r0 = r7.f6623l
            C.t r1 = r7.f6612K
            r0.removeCallbacks(r1)
            android.view.accessibility.AccessibilityManager r0 = r7.f6618g
            r0.x r1 = r7.f6620i
            r0.removeAccessibilityStateChangeListener(r1)
            r0.y r7 = r7.f6621j
            r0.removeTouchExplorationStateChangeListener(r7)
            return
    }
}
