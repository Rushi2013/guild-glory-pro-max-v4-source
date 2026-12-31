package androidx.compose.ui.platform;
/* compiled from: WindowRecomposer.android.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.ui.platform.WindowRecomposerPolicy$createAndInstallWindowRecomposer$unsetJob$1", f = "WindowRecomposer.android.kt", i = {}, l = {235}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class WindowRecomposerPolicy$createAndInstallWindowRecomposer$unsetJob$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ androidx.compose.runtime.Recomposer $newRecomposer;
    final /* synthetic */ android.view.View $rootView;
    int label;

    WindowRecomposerPolicy$createAndInstallWindowRecomposer$unsetJob$1(androidx.compose.runtime.Recomposer r1, android.view.View r2, kotlin.coroutines.Continuation<? super androidx.compose.ui.platform.WindowRecomposerPolicy$createAndInstallWindowRecomposer$unsetJob$1> r3) {
            r0 = this;
            r0.$newRecomposer = r1
            r0.$rootView = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            androidx.compose.ui.platform.WindowRecomposerPolicy$createAndInstallWindowRecomposer$unsetJob$1 r3 = new androidx.compose.ui.platform.WindowRecomposerPolicy$createAndInstallWindowRecomposer$unsetJob$1
            androidx.compose.runtime.Recomposer r0 = r2.$newRecomposer
            android.view.View r1 = r2.$rootView
            r3.<init>(r0, r1, r4)
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            return r3
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ java.lang.Object invoke(kotlinx.coroutines.CoroutineScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r1 = r0.invoke2(r1, r2)
            return r1
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(kotlinx.coroutines.CoroutineScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
            androidx.compose.ui.platform.WindowRecomposerPolicy$createAndInstallWindowRecomposer$unsetJob$1 r1 = (androidx.compose.ui.platform.WindowRecomposerPolicy$createAndInstallWindowRecomposer$unsetJob$1) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L1a
            if (r1 != r3) goto L12
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Throwable -> L10
            goto L2b
        L10:
            r5 = move-exception
            goto L3d
        L12:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L1a:
            kotlin.ResultKt.throwOnFailure(r5)
            androidx.compose.runtime.Recomposer r5 = r4.$newRecomposer     // Catch: java.lang.Throwable -> L10
            r1 = r4
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1     // Catch: java.lang.Throwable -> L10
            r4.label = r3     // Catch: java.lang.Throwable -> L10
            java.lang.Object r5 = r5.join(r1)     // Catch: java.lang.Throwable -> L10
            if (r5 != r0) goto L2b
            return r0
        L2b:
            android.view.View r5 = r4.$rootView
            androidx.compose.runtime.CompositionContext r5 = androidx.compose.ui.platform.WindowRecomposer_androidKt.getCompositionContext(r5)
            androidx.compose.runtime.Recomposer r0 = r4.$newRecomposer
            if (r5 != r0) goto L3a
            android.view.View r5 = r4.$rootView
            androidx.compose.ui.platform.WindowRecomposer_androidKt.setCompositionContext(r5, r2)
        L3a:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L3d:
            android.view.View r0 = r4.$rootView
            androidx.compose.runtime.CompositionContext r0 = androidx.compose.ui.platform.WindowRecomposer_androidKt.getCompositionContext(r0)
            androidx.compose.runtime.Recomposer r1 = r4.$newRecomposer
            if (r0 != r1) goto L4c
            android.view.View r0 = r4.$rootView
            androidx.compose.ui.platform.WindowRecomposer_androidKt.setCompositionContext(r0, r2)
        L4c:
            throw r5
    }
}
