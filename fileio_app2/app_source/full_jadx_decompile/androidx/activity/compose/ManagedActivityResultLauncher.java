package androidx.activity.compose;
/* compiled from: ActivityResultRegistry.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B/\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b0\u0007¢\u0006\u0002\u0010\tJ\u001f\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00028\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0002\u0010\u0012J\b\u0010\u0013\u001a\u00020\u000eH\u0017R \u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR \u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Landroidx/activity/compose/ManagedActivityResultLauncher;", "I", "O", "Landroidx/activity/result/ActivityResultLauncher;", "launcher", "Landroidx/activity/compose/ActivityResultLauncherHolder;", "currentContract", "Landroidx/compose/runtime/State;", "Landroidx/activity/result/contract/ActivityResultContract;", "(Landroidx/activity/compose/ActivityResultLauncherHolder;Landroidx/compose/runtime/State;)V", "contract", "getContract", "()Landroidx/activity/result/contract/ActivityResultContract;", "launch", "", "input", "options", "Landroidx/core/app/ActivityOptionsCompat;", "(Ljava/lang/Object;Landroidx/core/app/ActivityOptionsCompat;)V", "unregister", "activity-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ManagedActivityResultLauncher<I, O> extends androidx.activity.result.ActivityResultLauncher<I> {
    public static final int $stable = 8;
    private final androidx.compose.runtime.State<androidx.activity.result.contract.ActivityResultContract<I, O>> currentContract;
    private final androidx.activity.compose.ActivityResultLauncherHolder<I> launcher;

    static {
            return
    }

    public ManagedActivityResultLauncher(androidx.activity.compose.ActivityResultLauncherHolder<I> r1, androidx.compose.runtime.State<? extends androidx.activity.result.contract.ActivityResultContract<I, O>> r2) {
            r0 = this;
            r0.<init>()
            r0.launcher = r1
            r0.currentContract = r2
            return
    }

    @Override // androidx.activity.result.ActivityResultLauncher
    public androidx.activity.result.contract.ActivityResultContract<I, O> getContract() {
            r1 = this;
            androidx.compose.runtime.State<androidx.activity.result.contract.ActivityResultContract<I, O>> r0 = r1.currentContract
            java.lang.Object r0 = r0.getValue()
            androidx.activity.result.contract.ActivityResultContract r0 = (androidx.activity.result.contract.ActivityResultContract) r0
            return r0
    }

    @Override // androidx.activity.result.ActivityResultLauncher
    public void launch(I r2, androidx.core.app.ActivityOptionsCompat r3) {
            r1 = this;
            androidx.activity.compose.ActivityResultLauncherHolder<I> r0 = r1.launcher
            r0.launch(r2, r3)
            return
    }

    @Override // androidx.activity.result.ActivityResultLauncher
    @kotlin.Deprecated(message = "Registration is automatically handled by rememberLauncherForActivityResult")
    public void unregister() {
            r2 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Registration is automatically handled by rememberLauncherForActivityResult"
            r0.<init>(r1)
            throw r0
    }
}
