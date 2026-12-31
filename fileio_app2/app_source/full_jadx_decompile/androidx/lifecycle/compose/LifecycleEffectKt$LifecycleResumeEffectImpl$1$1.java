package androidx.lifecycle.compose;
/* compiled from: LifecycleEffect.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroidx/compose/runtime/DisposableEffectResult;", "Landroidx/compose/runtime/DisposableEffectScope;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
final class LifecycleEffectKt$LifecycleResumeEffectImpl$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1<androidx.compose.runtime.DisposableEffectScope, androidx.compose.runtime.DisposableEffectResult> {
    final /* synthetic */ kotlin.jvm.functions.Function1<androidx.lifecycle.compose.LifecycleResumePauseEffectScope, androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult> $effects;
    final /* synthetic */ androidx.lifecycle.LifecycleOwner $lifecycleOwner;
    final /* synthetic */ androidx.lifecycle.compose.LifecycleResumePauseEffectScope $scope;

    /* compiled from: LifecycleEffect.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                androidx.lifecycle.Lifecycle$Event[] r0 = androidx.lifecycle.Lifecycle.Event.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.lifecycle.Lifecycle$Event r1 = androidx.lifecycle.Lifecycle.Event.ON_RESUME     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.lifecycle.Lifecycle$Event r1 = androidx.lifecycle.Lifecycle.Event.ON_PAUSE     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.lifecycle.compose.LifecycleEffectKt$LifecycleResumeEffectImpl$1$1.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    public static /* synthetic */ void $r8$lambda$Nod3hrV7MVSAWtfyuwZiuOU4Luo(androidx.lifecycle.compose.LifecycleResumePauseEffectScope r0, kotlin.jvm.internal.Ref.ObjectRef r1, kotlin.jvm.functions.Function1 r2, androidx.lifecycle.LifecycleOwner r3, androidx.lifecycle.Lifecycle.Event r4) {
            invoke$lambda$1(r0, r1, r2, r3, r4)
            return
    }

    LifecycleEffectKt$LifecycleResumeEffectImpl$1$1(androidx.lifecycle.LifecycleOwner r1, androidx.lifecycle.compose.LifecycleResumePauseEffectScope r2, kotlin.jvm.functions.Function1<? super androidx.lifecycle.compose.LifecycleResumePauseEffectScope, ? extends androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult> r3) {
            r0 = this;
            r0.$lifecycleOwner = r1
            r0.$scope = r2
            r0.$effects = r3
            r1 = 1
            r0.<init>(r1)
            return
    }

    private static final void invoke$lambda$1(androidx.lifecycle.compose.LifecycleResumePauseEffectScope r0, kotlin.jvm.internal.Ref.ObjectRef r1, kotlin.jvm.functions.Function1 r2, androidx.lifecycle.LifecycleOwner r3, androidx.lifecycle.Lifecycle.Event r4) {
            int[] r3 = androidx.lifecycle.compose.LifecycleEffectKt$LifecycleResumeEffectImpl$1$1.WhenMappings.$EnumSwitchMapping$0
            int r4 = r4.ordinal()
            r3 = r3[r4]
            r4 = 1
            if (r3 == r4) goto L1c
            r0 = 2
            if (r3 == r0) goto Lf
            goto L22
        Lf:
            T r0 = r1.element
            androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult r0 = (androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult) r0
            if (r0 == 0) goto L18
            r0.runPauseOrOnDisposeEffect()
        L18:
            r0 = 0
            r1.element = r0
            goto L22
        L1c:
            java.lang.Object r0 = r2.invoke(r0)
            r1.element = r0
        L22:
            return
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final androidx.compose.runtime.DisposableEffectResult invoke2(androidx.compose.runtime.DisposableEffectScope r4) {
            r3 = this;
            kotlin.jvm.internal.Ref$ObjectRef r4 = new kotlin.jvm.internal.Ref$ObjectRef
            r4.<init>()
            androidx.lifecycle.compose.LifecycleResumePauseEffectScope r0 = r3.$scope
            kotlin.jvm.functions.Function1<androidx.lifecycle.compose.LifecycleResumePauseEffectScope, androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult> r1 = r3.$effects
            androidx.lifecycle.compose.LifecycleEffectKt$LifecycleResumeEffectImpl$1$1$$ExternalSyntheticLambda0 r2 = new androidx.lifecycle.compose.LifecycleEffectKt$LifecycleResumeEffectImpl$1$1$$ExternalSyntheticLambda0
            r2.<init>(r0, r4, r1)
            androidx.lifecycle.LifecycleOwner r0 = r3.$lifecycleOwner
            androidx.lifecycle.Lifecycle r0 = r0.getLifecycle()
            r1 = r2
            androidx.lifecycle.LifecycleObserver r1 = (androidx.lifecycle.LifecycleObserver) r1
            r0.addObserver(r1)
            androidx.lifecycle.LifecycleOwner r0 = r3.$lifecycleOwner
            androidx.lifecycle.compose.LifecycleEffectKt$LifecycleResumeEffectImpl$1$1$invoke$$inlined$onDispose$1 r1 = new androidx.lifecycle.compose.LifecycleEffectKt$LifecycleResumeEffectImpl$1$1$invoke$$inlined$onDispose$1
            r1.<init>(r0, r2, r4)
            androidx.compose.runtime.DisposableEffectResult r1 = (androidx.compose.runtime.DisposableEffectResult) r1
            return r1
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ androidx.compose.runtime.DisposableEffectResult invoke(androidx.compose.runtime.DisposableEffectScope r1) {
            r0 = this;
            androidx.compose.runtime.DisposableEffectScope r1 = (androidx.compose.runtime.DisposableEffectScope) r1
            androidx.compose.runtime.DisposableEffectResult r1 = r0.invoke2(r1)
            return r1
    }
}
