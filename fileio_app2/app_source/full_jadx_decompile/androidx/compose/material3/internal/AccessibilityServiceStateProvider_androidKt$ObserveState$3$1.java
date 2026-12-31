package androidx.compose.material3.internal;
/* compiled from: AccessibilityServiceStateProvider.android.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroidx/compose/runtime/DisposableEffectResult;", "Landroidx/compose/runtime/DisposableEffectScope;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class AccessibilityServiceStateProvider_androidKt$ObserveState$3$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1<androidx.compose.runtime.DisposableEffectScope, androidx.compose.runtime.DisposableEffectResult> {
    final /* synthetic */ kotlin.jvm.functions.Function1<androidx.lifecycle.Lifecycle.Event, kotlin.Unit> $handleEvent;
    final /* synthetic */ androidx.lifecycle.LifecycleOwner $lifecycleOwner;
    final /* synthetic */ kotlin.jvm.functions.Function0<kotlin.Unit> $onDispose;

    /* renamed from: $r8$lambda$yeEUViOxZWVUw-a-AGb2tQ74neY  reason: not valid java name */
    public static /* synthetic */ void m2569$r8$lambda$yeEUViOxZWVUwaAGb2tQ74neY(kotlin.jvm.functions.Function1 r0, androidx.lifecycle.LifecycleOwner r1, androidx.lifecycle.Lifecycle.Event r2) {
            invoke$lambda$0(r0, r1, r2)
            return
    }

    AccessibilityServiceStateProvider_androidKt$ObserveState$3$1(androidx.lifecycle.LifecycleOwner r1, kotlin.jvm.functions.Function1<? super androidx.lifecycle.Lifecycle.Event, kotlin.Unit> r2, kotlin.jvm.functions.Function0<kotlin.Unit> r3) {
            r0 = this;
            r0.$lifecycleOwner = r1
            r0.$handleEvent = r2
            r0.$onDispose = r3
            r1 = 1
            r0.<init>(r1)
            return
    }

    private static final void invoke$lambda$0(kotlin.jvm.functions.Function1 r0, androidx.lifecycle.LifecycleOwner r1, androidx.lifecycle.Lifecycle.Event r2) {
            r0.invoke(r2)
            return
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final androidx.compose.runtime.DisposableEffectResult invoke2(androidx.compose.runtime.DisposableEffectScope r4) {
            r3 = this;
            kotlin.jvm.functions.Function1<androidx.lifecycle.Lifecycle$Event, kotlin.Unit> r4 = r3.$handleEvent
            androidx.compose.material3.internal.AccessibilityServiceStateProvider_androidKt$ObserveState$3$1$$ExternalSyntheticLambda0 r0 = new androidx.compose.material3.internal.AccessibilityServiceStateProvider_androidKt$ObserveState$3$1$$ExternalSyntheticLambda0
            r0.<init>(r4)
            androidx.lifecycle.LifecycleOwner r4 = r3.$lifecycleOwner
            androidx.lifecycle.Lifecycle r4 = r4.getLifecycle()
            r1 = r0
            androidx.lifecycle.LifecycleObserver r1 = (androidx.lifecycle.LifecycleObserver) r1
            r4.addObserver(r1)
            kotlin.jvm.functions.Function0<kotlin.Unit> r4 = r3.$onDispose
            androidx.lifecycle.LifecycleOwner r1 = r3.$lifecycleOwner
            androidx.compose.material3.internal.AccessibilityServiceStateProvider_androidKt$ObserveState$3$1$invoke$$inlined$onDispose$1 r2 = new androidx.compose.material3.internal.AccessibilityServiceStateProvider_androidKt$ObserveState$3$1$invoke$$inlined$onDispose$1
            r2.<init>(r4, r1, r0)
            androidx.compose.runtime.DisposableEffectResult r2 = (androidx.compose.runtime.DisposableEffectResult) r2
            return r2
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ androidx.compose.runtime.DisposableEffectResult invoke(androidx.compose.runtime.DisposableEffectScope r1) {
            r0 = this;
            androidx.compose.runtime.DisposableEffectScope r1 = (androidx.compose.runtime.DisposableEffectScope) r1
            androidx.compose.runtime.DisposableEffectResult r1 = r0.invoke2(r1)
            return r1
    }
}
