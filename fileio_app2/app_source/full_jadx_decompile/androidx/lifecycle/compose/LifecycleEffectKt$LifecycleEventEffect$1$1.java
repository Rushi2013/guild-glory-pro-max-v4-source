package androidx.lifecycle.compose;
/* compiled from: LifecycleEffect.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroidx/compose/runtime/DisposableEffectResult;", "Landroidx/compose/runtime/DisposableEffectScope;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
final class LifecycleEffectKt$LifecycleEventEffect$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1<androidx.compose.runtime.DisposableEffectScope, androidx.compose.runtime.DisposableEffectResult> {
    final /* synthetic */ androidx.compose.runtime.State<kotlin.jvm.functions.Function0<kotlin.Unit>> $currentOnEvent$delegate;
    final /* synthetic */ androidx.lifecycle.Lifecycle.Event $event;
    final /* synthetic */ androidx.lifecycle.LifecycleOwner $lifecycleOwner;

    public static /* synthetic */ void $r8$lambda$5CDU9RPItTyLuJXL3QdHpllQNOM(androidx.lifecycle.Lifecycle.Event r0, androidx.compose.runtime.State r1, androidx.lifecycle.LifecycleOwner r2, androidx.lifecycle.Lifecycle.Event r3) {
            invoke$lambda$0(r0, r1, r2, r3)
            return
    }

    LifecycleEffectKt$LifecycleEventEffect$1$1(androidx.lifecycle.LifecycleOwner r1, androidx.lifecycle.Lifecycle.Event r2, androidx.compose.runtime.State<? extends kotlin.jvm.functions.Function0<kotlin.Unit>> r3) {
            r0 = this;
            r0.$lifecycleOwner = r1
            r0.$event = r2
            r0.$currentOnEvent$delegate = r3
            r1 = 1
            r0.<init>(r1)
            return
    }

    private static final void invoke$lambda$0(androidx.lifecycle.Lifecycle.Event r0, androidx.compose.runtime.State r1, androidx.lifecycle.LifecycleOwner r2, androidx.lifecycle.Lifecycle.Event r3) {
            if (r3 != r0) goto L9
            kotlin.jvm.functions.Function0 r0 = androidx.lifecycle.compose.LifecycleEffectKt.access$LifecycleEventEffect$lambda$0(r1)
            r0.invoke()
        L9:
            return
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final androidx.compose.runtime.DisposableEffectResult invoke2(androidx.compose.runtime.DisposableEffectScope r3) {
            r2 = this;
            androidx.lifecycle.Lifecycle$Event r3 = r2.$event
            androidx.compose.runtime.State<kotlin.jvm.functions.Function0<kotlin.Unit>> r0 = r2.$currentOnEvent$delegate
            androidx.lifecycle.compose.LifecycleEffectKt$LifecycleEventEffect$1$1$$ExternalSyntheticLambda0 r1 = new androidx.lifecycle.compose.LifecycleEffectKt$LifecycleEventEffect$1$1$$ExternalSyntheticLambda0
            r1.<init>(r3, r0)
            androidx.lifecycle.LifecycleOwner r3 = r2.$lifecycleOwner
            androidx.lifecycle.Lifecycle r3 = r3.getLifecycle()
            r0 = r1
            androidx.lifecycle.LifecycleObserver r0 = (androidx.lifecycle.LifecycleObserver) r0
            r3.addObserver(r0)
            androidx.lifecycle.LifecycleOwner r3 = r2.$lifecycleOwner
            androidx.lifecycle.compose.LifecycleEffectKt$LifecycleEventEffect$1$1$invoke$$inlined$onDispose$1 r0 = new androidx.lifecycle.compose.LifecycleEffectKt$LifecycleEventEffect$1$1$invoke$$inlined$onDispose$1
            r0.<init>(r3, r1)
            androidx.compose.runtime.DisposableEffectResult r0 = (androidx.compose.runtime.DisposableEffectResult) r0
            return r0
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ androidx.compose.runtime.DisposableEffectResult invoke(androidx.compose.runtime.DisposableEffectScope r1) {
            r0 = this;
            androidx.compose.runtime.DisposableEffectScope r1 = (androidx.compose.runtime.DisposableEffectScope) r1
            androidx.compose.runtime.DisposableEffectResult r1 = r0.invoke2(r1)
            return r1
    }
}
