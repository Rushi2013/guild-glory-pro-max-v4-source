package Y0;
/* renamed from: Y0.k  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class ViewTreeObserver$OnPreDrawListenerC0188k implements android.view.ViewTreeObserver.OnPreDrawListener, android.view.View.OnAttachStateChangeListener {

    /* renamed from: d  reason: collision with root package name */
    public final android.view.View f3168d;

    /* renamed from: e  reason: collision with root package name */
    public android.view.ViewTreeObserver f3169e;

    /* renamed from: f  reason: collision with root package name */
    public final N1.c f3170f;

    public ViewTreeObserver$OnPreDrawListenerC0188k(android.view.View r1, N1.c r2) {
            r0 = this;
            r0.<init>()
            r0.f3168d = r1
            android.view.ViewTreeObserver r1 = r1.getViewTreeObserver()
            r0.f3169e = r1
            r0.f3170f = r2
            return
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
            r2 = this;
            android.view.ViewTreeObserver r0 = r2.f3169e
            boolean r0 = r0.isAlive()
            android.view.View r1 = r2.f3168d
            if (r0 == 0) goto L10
            android.view.ViewTreeObserver r0 = r2.f3169e
            r0.removeOnPreDrawListener(r2)
            goto L17
        L10:
            android.view.ViewTreeObserver r0 = r1.getViewTreeObserver()
            r0.removeOnPreDrawListener(r2)
        L17:
            r1.removeOnAttachStateChangeListener(r2)
            N1.c r0 = r2.f3170f
            r0.run()
            r0 = 1
            return r0
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(android.view.View r1) {
            r0 = this;
            android.view.ViewTreeObserver r1 = r1.getViewTreeObserver()
            r0.f3169e = r1
            return
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(android.view.View r2) {
            r1 = this;
            android.view.ViewTreeObserver r2 = r1.f3169e
            boolean r2 = r2.isAlive()
            android.view.View r0 = r1.f3168d
            if (r2 == 0) goto L10
            android.view.ViewTreeObserver r2 = r1.f3169e
            r2.removeOnPreDrawListener(r1)
            goto L17
        L10:
            android.view.ViewTreeObserver r2 = r0.getViewTreeObserver()
            r2.removeOnPreDrawListener(r1)
        L17:
            r0.removeOnAttachStateChangeListener(r1)
            return
    }
}
