package Y0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class y extends android.animation.AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Y0.E f3188a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ android.view.View f3189b;

    public y(Y0.E r1, android.view.View r2) {
            r0 = this;
            r0.f3188a = r1
            r0.f3189b = r2
            r0.<init>()
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(android.animation.Animator r3) {
            r2 = this;
            Y0.E r3 = r2.f3188a
            Y0.D r0 = r3.f3122a
            r1 = 1065353216(0x3f800000, float:1.0)
            r0.c(r1)
            android.view.View r0 = r2.f3189b
            Y0.A.d(r3, r0)
            return
    }
}
