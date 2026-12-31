package androidx.activity.compose;
/* compiled from: ActivityResultRegistry.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u001d\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00028\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u000fJ\u0006\u0010\u0010\u001a\u00020\u000bR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0011"}, d2 = {"Landroidx/activity/compose/ActivityResultLauncherHolder;", "I", "", "()V", "launcher", "Landroidx/activity/result/ActivityResultLauncher;", "getLauncher", "()Landroidx/activity/result/ActivityResultLauncher;", "setLauncher", "(Landroidx/activity/result/ActivityResultLauncher;)V", "launch", "", "input", "options", "Landroidx/core/app/ActivityOptionsCompat;", "(Ljava/lang/Object;Landroidx/core/app/ActivityOptionsCompat;)V", "unregister", "activity-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ActivityResultLauncherHolder<I> {
    public static final int $stable = 8;
    private androidx.activity.result.ActivityResultLauncher<I> launcher;

    static {
            return
    }

    public ActivityResultLauncherHolder() {
            r0 = this;
            r0.<init>()
            return
    }

    public final androidx.activity.result.ActivityResultLauncher<I> getLauncher() {
            r1 = this;
            androidx.activity.result.ActivityResultLauncher<I> r0 = r1.launcher
            return r0
    }

    public final void launch(I r2, androidx.core.app.ActivityOptionsCompat r3) {
            r1 = this;
            androidx.activity.result.ActivityResultLauncher<I> r0 = r1.launcher
            if (r0 == 0) goto La
            r0.launch(r2, r3)
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            goto Lb
        La:
            r2 = 0
        Lb:
            if (r2 == 0) goto Le
            return
        Le:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "Launcher has not been initialized"
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
    }

    public final void setLauncher(androidx.activity.result.ActivityResultLauncher<I> r1) {
            r0 = this;
            r0.launcher = r1
            return
    }

    public final void unregister() {
            r2 = this;
            androidx.activity.result.ActivityResultLauncher<I> r0 = r2.launcher
            if (r0 == 0) goto La
            r0.unregister()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            goto Lb
        La:
            r0 = 0
        Lb:
            if (r0 == 0) goto Le
            return
        Le:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Launcher has not been initialized"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }
}
