package androidx.lifecycle;
/* renamed from: androidx.lifecycle.h  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class AbstractC0248h implements android.app.Application.ActivityLifecycleCallbacks {
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(android.app.Activity r1, android.os.Bundle r2) {
            r0 = this;
            java.lang.String r2 = "activity"
            D1.i.e(r1, r2)
            return
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(android.app.Activity r2) {
            r1 = this;
            java.lang.String r0 = "activity"
            D1.i.e(r2, r0)
            return
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(android.app.Activity r2) {
            r1 = this;
            java.lang.String r0 = "activity"
            D1.i.e(r2, r0)
            return
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(android.app.Activity r2) {
            r1 = this;
            java.lang.String r0 = "activity"
            D1.i.e(r2, r0)
            return
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(android.app.Activity r2, android.os.Bundle r3) {
            r1 = this;
            java.lang.String r0 = "activity"
            D1.i.e(r2, r0)
            java.lang.String r2 = "outState"
            D1.i.e(r3, r2)
            return
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(android.app.Activity r2) {
            r1 = this;
            java.lang.String r0 = "activity"
            D1.i.e(r2, r0)
            return
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(android.app.Activity r2) {
            r1 = this;
            java.lang.String r0 = "activity"
            D1.i.e(r2, r0)
            return
    }
}
