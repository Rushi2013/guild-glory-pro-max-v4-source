package androidx.compose.material3;
/* compiled from: AppBar.kt */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "velocity", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.material3.AppBarKt$SingleRowTopAppBar$appBarDragModifier$2$1", f = "AppBar.kt", i = {}, l = {1911}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class AppBarKt$SingleRowTopAppBar$appBarDragModifier$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function3<kotlinx.coroutines.CoroutineScope, java.lang.Float, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ androidx.compose.material3.TopAppBarScrollBehavior $scrollBehavior;
    /* synthetic */ float F$0;
    int label;

    AppBarKt$SingleRowTopAppBar$appBarDragModifier$2$1(androidx.compose.material3.TopAppBarScrollBehavior r1, kotlin.coroutines.Continuation<? super androidx.compose.material3.AppBarKt$SingleRowTopAppBar$appBarDragModifier$2$1> r2) {
            r0 = this;
            r0.$scrollBehavior = r1
            r1 = 3
            r0.<init>(r1, r2)
            return
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ java.lang.Object invoke(kotlinx.coroutines.CoroutineScope r1, java.lang.Float r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
            r0 = this;
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            java.lang.Object r1 = r0.invoke(r1, r2, r3)
            return r1
    }

    public final java.lang.Object invoke(kotlinx.coroutines.CoroutineScope r2, float r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r1 = this;
            androidx.compose.material3.AppBarKt$SingleRowTopAppBar$appBarDragModifier$2$1 r2 = new androidx.compose.material3.AppBarKt$SingleRowTopAppBar$appBarDragModifier$2$1
            androidx.compose.material3.TopAppBarScrollBehavior r0 = r1.$scrollBehavior
            r2.<init>(r0, r4)
            r2.F$0 = r3
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            java.lang.Object r2 = r2.invokeSuspend(r3)
            return r2
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            kotlin.ResultKt.throwOnFailure(r7)
            goto L3a
        Lf:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L17:
            kotlin.ResultKt.throwOnFailure(r7)
            float r7 = r6.F$0
            androidx.compose.material3.TopAppBarScrollBehavior r1 = r6.$scrollBehavior
            androidx.compose.material3.TopAppBarState r1 = r1.getState()
            androidx.compose.material3.TopAppBarScrollBehavior r3 = r6.$scrollBehavior
            androidx.compose.animation.core.DecayAnimationSpec r3 = r3.getFlingAnimationSpec()
            androidx.compose.material3.TopAppBarScrollBehavior r4 = r6.$scrollBehavior
            androidx.compose.animation.core.AnimationSpec r4 = r4.getSnapAnimationSpec()
            r5 = r6
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r6.label = r2
            java.lang.Object r7 = androidx.compose.material3.AppBarKt.access$settleAppBar(r1, r7, r3, r4, r5)
            if (r7 != r0) goto L3a
            return r0
        L3a:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
    }
}
