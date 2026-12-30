package androidx.lifecycle;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class z {
    public static final void a(android.app.Activity r1, android.app.Application.ActivityLifecycleCallbacks r2) {
            java.lang.String r0 = "activity"
            D1.i.e(r1, r0)
            java.lang.String r0 = "callback"
            D1.i.e(r2, r0)
            r1.registerActivityLifecycleCallbacks(r2)
            return
    }
}
