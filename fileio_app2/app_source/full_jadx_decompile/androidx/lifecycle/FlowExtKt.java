package androidx.lifecycle;
/* compiled from: FlowExt.kt */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a.\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"flowWithLifecycle", "Lkotlinx/coroutines/flow/Flow;", "T", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "minActiveState", "Landroidx/lifecycle/Lifecycle$State;", "lifecycle-runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class FlowExtKt {
    public static final <T> kotlinx.coroutines.flow.Flow<T> flowWithLifecycle(kotlinx.coroutines.flow.Flow<? extends T> r2, androidx.lifecycle.Lifecycle r3, androidx.lifecycle.Lifecycle.State r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "lifecycle"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "minActiveState"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            androidx.lifecycle.FlowExtKt$flowWithLifecycle$1 r0 = new androidx.lifecycle.FlowExtKt$flowWithLifecycle$1
            r1 = 0
            r0.<init>(r3, r4, r2, r1)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            kotlinx.coroutines.flow.Flow r2 = kotlinx.coroutines.flow.FlowKt.callbackFlow(r0)
            return r2
    }

    public static /* synthetic */ kotlinx.coroutines.flow.Flow flowWithLifecycle$default(kotlinx.coroutines.flow.Flow r0, androidx.lifecycle.Lifecycle r1, androidx.lifecycle.Lifecycle.State r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto L6
            androidx.lifecycle.Lifecycle$State r2 = androidx.lifecycle.Lifecycle.State.STARTED
        L6:
            kotlinx.coroutines.flow.Flow r0 = flowWithLifecycle(r0, r1, r2)
            return r0
    }
}
