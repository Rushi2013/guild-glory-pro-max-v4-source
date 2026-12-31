package com.nexvo.mods;
/* compiled from: MainActivity.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "com.nexvo.mods.MainActivityKt$ExpiredScreen$2$1$2$1$1", f = "MainActivity.kt", i = {}, l = {922}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
final class MainActivityKt$ExpiredScreen$2$1$2$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ android.content.Context $ctx;
    final /* synthetic */ kotlin.jvm.functions.Function0<kotlin.Unit> $onRecover;
    int label;

    MainActivityKt$ExpiredScreen$2$1$2$1$1(android.content.Context r1, kotlin.jvm.functions.Function0<kotlin.Unit> r2, kotlin.coroutines.Continuation<? super com.nexvo.mods.MainActivityKt$ExpiredScreen$2$1$2$1$1> r3) {
            r0 = this;
            r0.$ctx = r1
            r0.$onRecover = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            com.nexvo.mods.MainActivityKt$ExpiredScreen$2$1$2$1$1 r3 = new com.nexvo.mods.MainActivityKt$ExpiredScreen$2$1$2$1$1
            android.content.Context r0 = r2.$ctx
            kotlin.jvm.functions.Function0<kotlin.Unit> r1 = r2.$onRecover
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
            com.nexvo.mods.MainActivityKt$ExpiredScreen$2$1$2$1$1 r1 = (com.nexvo.mods.MainActivityKt$ExpiredScreen$2$1$2$1$1) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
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
            goto L3c
        Lf:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L17:
            kotlin.ResultKt.throwOnFailure(r7)
            com.nexvo.mods.NexvoApi r7 = com.nexvo.mods.NexvoApi.INSTANCE
            android.content.Context r1 = r6.$ctx
            java.lang.String r7 = r7.deviceId(r1)
            kotlinx.coroutines.CoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getIO()
            kotlin.coroutines.CoroutineContext r1 = (kotlin.coroutines.CoroutineContext) r1
            com.nexvo.mods.MainActivityKt$ExpiredScreen$2$1$2$1$1$info$1 r3 = new com.nexvo.mods.MainActivityKt$ExpiredScreen$2$1$2$1$1$info$1
            r4 = 0
            r3.<init>(r7, r4)
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r7 = r6
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
            r6.label = r2
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r1, r3, r7)
            if (r7 != r0) goto L3c
            return r0
        L3c:
            com.nexvo.mods.DevInfo r7 = (com.nexvo.mods.DevInfo) r7
            if (r7 == 0) goto L64
            boolean r0 = r7.getExists()
            if (r0 == 0) goto L64
            long r0 = java.lang.System.currentTimeMillis()
            r2 = 1000(0x3e8, float:1.401E-42)
            long r2 = (long) r2
            long r0 = r0 / r2
            long r2 = r7.getExpireAt()
            r4 = 0
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 == 0) goto L5c
            int r7 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r7 <= 0) goto L64
        L5c:
            com.nexvo.mods.ExpiryGuard.clearExpired()
            kotlin.jvm.functions.Function0<kotlin.Unit> r7 = r6.$onRecover
            r7.invoke()
        L64:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
    }
}
