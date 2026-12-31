package androidx.compose.ui.platform;
/* compiled from: ViewCompositionStrategy.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001e\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002¨\u0006\u0007"}, d2 = {"installForLifecycle", "Lkotlin/Function0;", "", "view", "Landroidx/compose/ui/platform/AbstractComposeView;", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ViewCompositionStrategy_androidKt {
    /* renamed from: $r8$lambda$D5Cf8m1NCNtbpusdZlfnNWwNV-M  reason: not valid java name */
    public static /* synthetic */ void m5570$r8$lambda$D5Cf8m1NCNtbpusdZlfnNWwNVM(androidx.compose.ui.platform.AbstractComposeView r0, androidx.lifecycle.LifecycleOwner r1, androidx.lifecycle.Lifecycle.Event r2) {
            installForLifecycle$lambda$1(r0, r1, r2)
            return
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function0 access$installForLifecycle(androidx.compose.ui.platform.AbstractComposeView r0, androidx.lifecycle.Lifecycle r1) {
            kotlin.jvm.functions.Function0 r0 = installForLifecycle(r0, r1)
            return r0
    }

    private static final kotlin.jvm.functions.Function0<kotlin.Unit> installForLifecycle(androidx.compose.ui.platform.AbstractComposeView r2, androidx.lifecycle.Lifecycle r3) {
            androidx.lifecycle.Lifecycle$State r0 = r3.getCurrentState()
            androidx.lifecycle.Lifecycle$State r1 = androidx.lifecycle.Lifecycle.State.DESTROYED
            java.lang.Enum r1 = (java.lang.Enum) r1
            int r0 = r0.compareTo(r1)
            if (r0 <= 0) goto L21
            androidx.compose.ui.platform.ViewCompositionStrategy_androidKt$$ExternalSyntheticLambda0 r0 = new androidx.compose.ui.platform.ViewCompositionStrategy_androidKt$$ExternalSyntheticLambda0
            r0.<init>(r2)
            r2 = r0
            androidx.lifecycle.LifecycleObserver r2 = (androidx.lifecycle.LifecycleObserver) r2
            r3.addObserver(r2)
            androidx.compose.ui.platform.ViewCompositionStrategy_androidKt$installForLifecycle$2 r2 = new androidx.compose.ui.platform.ViewCompositionStrategy_androidKt$installForLifecycle$2
            r2.<init>(r3, r0)
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            return r2
        L21:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Cannot configure "
            r0.<init>(r1)
            java.lang.StringBuilder r2 = r0.append(r2)
            java.lang.String r0 = " to disposeComposition at Lifecycle ON_DESTROY: "
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r3 = "is already destroyed"
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
    }

    private static final void installForLifecycle$lambda$1(androidx.compose.ui.platform.AbstractComposeView r0, androidx.lifecycle.LifecycleOwner r1, androidx.lifecycle.Lifecycle.Event r2) {
            androidx.lifecycle.Lifecycle$Event r1 = androidx.lifecycle.Lifecycle.Event.ON_DESTROY
            if (r2 != r1) goto L7
            r0.disposeComposition()
        L7:
            return
    }
}
