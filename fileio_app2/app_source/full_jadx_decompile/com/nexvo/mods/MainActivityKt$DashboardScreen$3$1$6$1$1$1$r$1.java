package com.nexvo.mods;
/* compiled from: MainActivity.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "com.nexvo.mods.MainActivityKt$DashboardScreen$3$1$6$1$1$1$r$1", f = "MainActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
final class MainActivityKt$DashboardScreen$3$1$6$1$1$1$r$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super java.lang.String>, java.lang.Object> {
    final /* synthetic */ androidx.compose.runtime.MutableState<java.lang.String> $guildId$delegate;
    final /* synthetic */ androidx.compose.runtime.MutableState<java.lang.String> $region$delegate;
    int label;

    MainActivityKt$DashboardScreen$3$1$6$1$1$1$r$1(androidx.compose.runtime.MutableState<java.lang.String> r1, androidx.compose.runtime.MutableState<java.lang.String> r2, kotlin.coroutines.Continuation<? super com.nexvo.mods.MainActivityKt$DashboardScreen$3$1$6$1$1$1$r$1> r3) {
            r0 = this;
            r0.$guildId$delegate = r1
            r0.$region$delegate = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            com.nexvo.mods.MainActivityKt$DashboardScreen$3$1$6$1$1$1$r$1 r3 = new com.nexvo.mods.MainActivityKt$DashboardScreen$3$1$6$1$1$1$r$1
            androidx.compose.runtime.MutableState<java.lang.String> r0 = r2.$guildId$delegate
            androidx.compose.runtime.MutableState<java.lang.String> r1 = r2.$region$delegate
            r3.<init>(r0, r1, r4)
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            return r3
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ java.lang.Object invoke(kotlinx.coroutines.CoroutineScope r1, kotlin.coroutines.Continuation<? super java.lang.String> r2) {
            r0 = this;
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r1 = r0.invoke2(r1, r2)
            return r1
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(kotlinx.coroutines.CoroutineScope r1, kotlin.coroutines.Continuation<? super java.lang.String> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
            com.nexvo.mods.MainActivityKt$DashboardScreen$3$1$6$1$1$1$r$1 r1 = (com.nexvo.mods.MainActivityKt$DashboardScreen$3$1$6$1$1$1$r$1) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r3) {
            r2 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r2.label
            if (r0 != 0) goto L1d
            kotlin.ResultKt.throwOnFailure(r3)
            com.nexvo.mods.NexvoBridge r3 = com.nexvo.mods.NexvoBridge.INSTANCE
            androidx.compose.runtime.MutableState<java.lang.String> r0 = r2.$guildId$delegate
            java.lang.String r0 = com.nexvo.mods.MainActivityKt.access$DashboardScreen$lambda$47(r0)
            androidx.compose.runtime.MutableState<java.lang.String> r1 = r2.$region$delegate
            java.lang.String r1 = com.nexvo.mods.MainActivityKt.access$DashboardScreen$lambda$50(r1)
            java.lang.String r3 = r3.start(r0, r1)
            return r3
        L1d:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r0)
            throw r3
    }
}
