package androidx.lifecycle.compose;
/* compiled from: LifecycleExt.kt */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"currentStateAsState", "Landroidx/compose/runtime/State;", "Landroidx/lifecycle/Lifecycle$State;", "Landroidx/lifecycle/Lifecycle;", "(Landroidx/lifecycle/Lifecycle;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "lifecycle-runtime-compose_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class LifecycleExtKt {
    public static final androidx.compose.runtime.State<androidx.lifecycle.Lifecycle.State> currentStateAsState(androidx.lifecycle.Lifecycle r3, androidx.compose.runtime.Composer r4, int r5) {
            r0 = -1892357376(0xffffffff8f34eb00, float:-8.9199445E-30)
            r4.startReplaceableGroup(r0)
            java.lang.String r1 = "C(currentStateAsState)31@1273L16:LifecycleExt.kt#2vxrgp"
            androidx.compose.runtime.ComposerKt.sourceInformation(r4, r1)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L17
            r1 = -1
            java.lang.String r2 = "androidx.lifecycle.compose.currentStateAsState (LifecycleExt.kt:31)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r5, r1, r2)
        L17:
            kotlinx.coroutines.flow.StateFlow r3 = r3.getCurrentStateFlow()
            r5 = 0
            r0 = 1
            r1 = 0
            androidx.compose.runtime.State r3 = androidx.compose.runtime.SnapshotStateKt.collectAsState(r3, r1, r4, r5, r0)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L2b
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L2b:
            r4.endReplaceableGroup()
            return r3
    }
}
