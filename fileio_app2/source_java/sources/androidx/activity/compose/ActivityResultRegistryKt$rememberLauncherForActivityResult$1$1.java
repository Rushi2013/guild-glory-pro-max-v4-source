package androidx.activity.compose;
/* compiled from: ActivityResultRegistry.kt */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Landroidx/compose/runtime/DisposableEffectResult;", "I", "O", "Landroidx/compose/runtime/DisposableEffectScope;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ActivityResultRegistryKt$rememberLauncherForActivityResult$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1<androidx.compose.runtime.DisposableEffectScope, androidx.compose.runtime.DisposableEffectResult> {
    final /* synthetic */ androidx.activity.result.ActivityResultRegistry $activityResultRegistry;
    final /* synthetic */ androidx.activity.result.contract.ActivityResultContract<I, O> $contract;
    final /* synthetic */ androidx.compose.runtime.State<kotlin.jvm.functions.Function1<O, kotlin.Unit>> $currentOnResult;
    final /* synthetic */ java.lang.String $key;
    final /* synthetic */ androidx.activity.compose.ActivityResultLauncherHolder<I> $realLauncher;

    /* renamed from: $r8$lambda$VLs2Oqd6MzDD-LGilzyhNhDSH_4  reason: not valid java name */
    public static /* synthetic */ void m6$r8$lambda$VLs2Oqd6MzDDLGilzyhNhDSH_4(androidx.compose.runtime.State r0, java.lang.Object r1) {
            invoke$lambda$0(r0, r1)
            return
    }

    ActivityResultRegistryKt$rememberLauncherForActivityResult$1$1(androidx.activity.compose.ActivityResultLauncherHolder<I> r1, androidx.activity.result.ActivityResultRegistry r2, java.lang.String r3, androidx.activity.result.contract.ActivityResultContract<I, O> r4, androidx.compose.runtime.State<? extends kotlin.jvm.functions.Function1<? super O, kotlin.Unit>> r5) {
            r0 = this;
            r0.$realLauncher = r1
            r0.$activityResultRegistry = r2
            r0.$key = r3
            r0.$contract = r4
            r0.$currentOnResult = r5
            r1 = 1
            r0.<init>(r1)
            return
    }

    private static final void invoke$lambda$0(androidx.compose.runtime.State r0, java.lang.Object r1) {
            java.lang.Object r0 = r0.getValue()
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r0.invoke(r1)
            return
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final androidx.compose.runtime.DisposableEffectResult invoke2(androidx.compose.runtime.DisposableEffectScope r6) {
            r5 = this;
            androidx.activity.compose.ActivityResultLauncherHolder<I> r6 = r5.$realLauncher
            androidx.activity.result.ActivityResultRegistry r0 = r5.$activityResultRegistry
            java.lang.String r1 = r5.$key
            androidx.activity.result.contract.ActivityResultContract<I, O> r2 = r5.$contract
            androidx.compose.runtime.State<kotlin.jvm.functions.Function1<O, kotlin.Unit>> r3 = r5.$currentOnResult
            androidx.activity.compose.ActivityResultRegistryKt$rememberLauncherForActivityResult$1$1$$ExternalSyntheticLambda0 r4 = new androidx.activity.compose.ActivityResultRegistryKt$rememberLauncherForActivityResult$1$1$$ExternalSyntheticLambda0
            r4.<init>(r3)
            androidx.activity.result.ActivityResultLauncher r0 = r0.register(r1, r2, r4)
            r6.setLauncher(r0)
            androidx.activity.compose.ActivityResultLauncherHolder<I> r6 = r5.$realLauncher
            androidx.activity.compose.ActivityResultRegistryKt$rememberLauncherForActivityResult$1$1$invoke$$inlined$onDispose$1 r0 = new androidx.activity.compose.ActivityResultRegistryKt$rememberLauncherForActivityResult$1$1$invoke$$inlined$onDispose$1
            r0.<init>(r6)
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
