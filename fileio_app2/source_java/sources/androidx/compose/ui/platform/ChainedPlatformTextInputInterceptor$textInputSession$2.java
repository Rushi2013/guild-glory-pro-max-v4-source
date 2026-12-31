package androidx.compose.ui.platform;
/* compiled from: PlatformTextInputModifierNode.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0001\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/platform/PlatformTextInputSessionScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor$textInputSession$2", f = "PlatformTextInputModifierNode.kt", i = {}, l = {252}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ChainedPlatformTextInputInterceptor$textInputSession$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.ui.platform.PlatformTextInputSessionScope, kotlin.coroutines.Continuation<?>, java.lang.Object> {
    final /* synthetic */ kotlin.jvm.functions.Function2<androidx.compose.ui.platform.PlatformTextInputSessionScope, kotlin.coroutines.Continuation<?>, java.lang.Object> $session;
    private /* synthetic */ java.lang.Object L$0;
    int label;
    final /* synthetic */ androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor this$0;

    ChainedPlatformTextInputInterceptor$textInputSession$2(kotlin.jvm.functions.Function2<? super androidx.compose.ui.platform.PlatformTextInputSessionScope, ? super kotlin.coroutines.Continuation<?>, ? extends java.lang.Object> r1, androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor r2, kotlin.coroutines.Continuation<? super androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor$textInputSession$2> r3) {
            r0 = this;
            r0.$session = r1
            r0.this$0 = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor$textInputSession$2 r0 = new androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor$textInputSession$2
            kotlin.jvm.functions.Function2<androidx.compose.ui.platform.PlatformTextInputSessionScope, kotlin.coroutines.Continuation<?>, java.lang.Object> r1 = r3.$session
            androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor r2 = r3.this$0
            r0.<init>(r1, r2, r5)
            r0.L$0 = r4
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            return r0
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(androidx.compose.ui.platform.PlatformTextInputSessionScope r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
            androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor$textInputSession$2 r1 = (androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor$textInputSession$2) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ java.lang.Object invoke(androidx.compose.ui.platform.PlatformTextInputSessionScope r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            androidx.compose.ui.platform.PlatformTextInputSessionScope r1 = (androidx.compose.ui.platform.PlatformTextInputSessionScope) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r1 = r0.invoke2(r1, r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 == r2) goto L13
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L13:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L34
        L17:
            kotlin.ResultKt.throwOnFailure(r6)
            java.lang.Object r6 = r5.L$0
            androidx.compose.ui.platform.PlatformTextInputSessionScope r6 = (androidx.compose.ui.platform.PlatformTextInputSessionScope) r6
            java.util.concurrent.atomic.AtomicReference r1 = androidx.compose.ui.SessionMutex.m3448constructorimpl()
            androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor$textInputSession$2$scope$1 r3 = new androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor$textInputSession$2$scope$1
            androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor r4 = r5.this$0
            r3.<init>(r6, r1, r4)
            kotlin.jvm.functions.Function2<androidx.compose.ui.platform.PlatformTextInputSessionScope, kotlin.coroutines.Continuation<?>, java.lang.Object> r6 = r5.$session
            r5.label = r2
            java.lang.Object r6 = r6.invoke(r3, r5)
            if (r6 != r0) goto L34
            return r0
        L34:
            kotlin.KotlinNothingValueException r6 = new kotlin.KotlinNothingValueException
            r6.<init>()
            throw r6
    }
}
