package r0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class h1 implements android.view.View.OnAttachStateChangeListener {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ android.view.View f6796d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ G.z0 f6797e;

    public h1(android.view.View r1, G.z0 r2) {
            r0 = this;
            r0.<init>()
            r0.f6796d = r1
            r0.f6797e = r2
            return
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(android.view.View r1) {
            r0 = this;
            return
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(android.view.View r1) {
            r0 = this;
            android.view.View r1 = r0.f6796d
            r1.removeOnAttachStateChangeListener(r0)
            G.z0 r1 = r0.f6797e
            r1.s()
            return
    }
}
