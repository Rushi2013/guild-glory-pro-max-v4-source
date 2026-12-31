package androidx.compose.runtime;
/* compiled from: ActualAndroid.android.kt */
@kotlin.Metadata(d1 = {"\u0000h\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0000\u001a\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0016H\u0000\u001a\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u0019H\u0000\u001a\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\rH\u0000\u001a/\u0010\u001c\u001a\b\u0012\u0004\u0012\u0002H\u001e0\u001d\"\u0004\b\u0000\u0010\u001e2\u0006\u0010\u0012\u001a\u0002H\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u0002H\u001e0 H\u0000¢\u0006\u0002\u0010!\u001a\u0018\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020&H\u0000\"!\u0010\u0000\u001a\u00020\u00018FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u0012\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005\"\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000\"\u0014\u0010\f\u001a\u00020\rX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f*\f\b\u0000\u0010'\"\u00020(2\u00020(¨\u0006)"}, d2 = {"DefaultMonotonicFrameClock", "Landroidx/compose/runtime/MonotonicFrameClock;", "getDefaultMonotonicFrameClock$annotations", "()V", "getDefaultMonotonicFrameClock", "()Landroidx/compose/runtime/MonotonicFrameClock;", "DefaultMonotonicFrameClock$delegate", "Lkotlin/Lazy;", "DisallowDefaultMonotonicFrameClock", "", "LogTag", "", "MainThreadId", "", "getMainThreadId", "()J", "createSnapshotMutableDoubleState", "Landroidx/compose/runtime/MutableDoubleState;", "value", "", "createSnapshotMutableFloatState", "Landroidx/compose/runtime/MutableFloatState;", "", "createSnapshotMutableIntState", "Landroidx/compose/runtime/MutableIntState;", "", "createSnapshotMutableLongState", "Landroidx/compose/runtime/MutableLongState;", "createSnapshotMutableState", "Landroidx/compose/runtime/snapshots/SnapshotMutableState;", "T", "policy", "Landroidx/compose/runtime/SnapshotMutationPolicy;", "(Ljava/lang/Object;Landroidx/compose/runtime/SnapshotMutationPolicy;)Landroidx/compose/runtime/snapshots/SnapshotMutableState;", "logError", "", "message", "e", "", "CheckResult", "Landroidx/annotation/CheckResult;", "runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ActualAndroid_androidKt {
    private static final kotlin.Lazy DefaultMonotonicFrameClock$delegate = null;
    private static final boolean DisallowDefaultMonotonicFrameClock = false;
    private static final java.lang.String LogTag = "ComposeInternal";
    private static final long MainThreadId = 0;

    static {
            androidx.compose.runtime.ActualAndroid_androidKt$DefaultMonotonicFrameClock$2 r0 = androidx.compose.runtime.ActualAndroid_androidKt$DefaultMonotonicFrameClock$2.INSTANCE
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            kotlin.Lazy r0 = kotlin.LazyKt.lazy(r0)
            androidx.compose.runtime.ActualAndroid_androidKt.DefaultMonotonicFrameClock$delegate = r0
            android.os.Looper r0 = android.os.Looper.getMainLooper()     // Catch: java.lang.Exception -> L17
            java.lang.Thread r0 = r0.getThread()     // Catch: java.lang.Exception -> L17
            long r0 = r0.getId()     // Catch: java.lang.Exception -> L17
            goto L19
        L17:
            r0 = -1
        L19:
            androidx.compose.runtime.ActualAndroid_androidKt.MainThreadId = r0
            return
    }

    public static final androidx.compose.runtime.MutableDoubleState createSnapshotMutableDoubleState(double r1) {
            androidx.compose.runtime.ParcelableSnapshotMutableDoubleState r0 = new androidx.compose.runtime.ParcelableSnapshotMutableDoubleState
            r0.<init>(r1)
            androidx.compose.runtime.MutableDoubleState r0 = (androidx.compose.runtime.MutableDoubleState) r0
            return r0
    }

    public static final androidx.compose.runtime.MutableFloatState createSnapshotMutableFloatState(float r1) {
            androidx.compose.runtime.ParcelableSnapshotMutableFloatState r0 = new androidx.compose.runtime.ParcelableSnapshotMutableFloatState
            r0.<init>(r1)
            androidx.compose.runtime.MutableFloatState r0 = (androidx.compose.runtime.MutableFloatState) r0
            return r0
    }

    public static final androidx.compose.runtime.MutableIntState createSnapshotMutableIntState(int r1) {
            androidx.compose.runtime.ParcelableSnapshotMutableIntState r0 = new androidx.compose.runtime.ParcelableSnapshotMutableIntState
            r0.<init>(r1)
            androidx.compose.runtime.MutableIntState r0 = (androidx.compose.runtime.MutableIntState) r0
            return r0
    }

    public static final androidx.compose.runtime.MutableLongState createSnapshotMutableLongState(long r1) {
            androidx.compose.runtime.ParcelableSnapshotMutableLongState r0 = new androidx.compose.runtime.ParcelableSnapshotMutableLongState
            r0.<init>(r1)
            androidx.compose.runtime.MutableLongState r0 = (androidx.compose.runtime.MutableLongState) r0
            return r0
    }

    public static final <T> androidx.compose.runtime.snapshots.SnapshotMutableState<T> createSnapshotMutableState(T r1, androidx.compose.runtime.SnapshotMutationPolicy<T> r2) {
            androidx.compose.runtime.ParcelableSnapshotMutableState r0 = new androidx.compose.runtime.ParcelableSnapshotMutableState
            r0.<init>(r1, r2)
            androidx.compose.runtime.snapshots.SnapshotMutableState r0 = (androidx.compose.runtime.snapshots.SnapshotMutableState) r0
            return r0
    }

    public static final androidx.compose.runtime.MonotonicFrameClock getDefaultMonotonicFrameClock() {
            kotlin.Lazy r0 = androidx.compose.runtime.ActualAndroid_androidKt.DefaultMonotonicFrameClock$delegate
            java.lang.Object r0 = r0.getValue()
            androidx.compose.runtime.MonotonicFrameClock r0 = (androidx.compose.runtime.MonotonicFrameClock) r0
            return r0
    }

    @kotlin.Deprecated(message = "MonotonicFrameClocks are not globally applicable across platforms. Use an appropriate local clock.")
    public static /* synthetic */ void getDefaultMonotonicFrameClock$annotations() {
            return
    }

    public static final long getMainThreadId() {
            long r0 = androidx.compose.runtime.ActualAndroid_androidKt.MainThreadId
            return r0
    }

    public static final void logError(java.lang.String r1, java.lang.Throwable r2) {
            java.lang.String r0 = "ComposeInternal"
            android.util.Log.e(r0, r1, r2)
            return
    }
}
