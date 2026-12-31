package com.nexvo.mods;
/* compiled from: NexvoService.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "com.nexvo.mods.NexvoService$startWatchdog$1", f = "NexvoService.kt", i = {0, 0, 0}, l = {206}, m = "invokeSuspend", n = {"$this$launch", "did", "ver"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
final class NexvoService$startWatchdog$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    private /* synthetic */ java.lang.Object L$0;
    java.lang.Object L$1;
    java.lang.Object L$2;
    int label;
    final /* synthetic */ com.nexvo.mods.NexvoService this$0;

    NexvoService$startWatchdog$1(com.nexvo.mods.NexvoService r1, kotlin.coroutines.Continuation<? super com.nexvo.mods.NexvoService$startWatchdog$1> r2) {
            r0 = this;
            r0.this$0 = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            com.nexvo.mods.NexvoService$startWatchdog$1 r0 = new com.nexvo.mods.NexvoService$startWatchdog$1
            com.nexvo.mods.NexvoService r1 = r2.this$0
            r0.<init>(r1, r4)
            r0.L$0 = r3
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            return r0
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
            com.nexvo.mods.NexvoService$startWatchdog$1 r1 = (com.nexvo.mods.NexvoService$startWatchdog$1) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            r12 = this;
            java.lang.String r0 = "2.0.17"
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r12.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L26
            if (r2 != r4) goto L1e
            java.lang.Object r0 = r12.L$2
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r2 = r12.L$1
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r5 = r12.L$0
            kotlinx.coroutines.CoroutineScope r5 = (kotlinx.coroutines.CoroutineScope) r5
            kotlin.ResultKt.throwOnFailure(r13)
            goto L4b
        L1e:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L26:
            kotlin.ResultKt.throwOnFailure(r13)
            java.lang.Object r13 = r12.L$0
            kotlinx.coroutines.CoroutineScope r13 = (kotlinx.coroutines.CoroutineScope) r13
            com.nexvo.mods.NexvoService r2 = r12.this$0
            android.content.Context r2 = (android.content.Context) r2
            com.nexvo.mods.NexvoApi r5 = com.nexvo.mods.NexvoApi.INSTANCE
            java.lang.String r5 = r5.deviceId(r2)
            android.content.pm.PackageManager r6 = r2.getPackageManager()     // Catch: java.lang.Exception -> L49
            java.lang.String r2 = r2.getPackageName()     // Catch: java.lang.Exception -> L49
            android.content.pm.PackageInfo r2 = r6.getPackageInfo(r2, r3)     // Catch: java.lang.Exception -> L49
            java.lang.String r2 = r2.versionName     // Catch: java.lang.Exception -> L49
            if (r2 != 0) goto L48
            goto L49
        L48:
            r0 = r2
        L49:
            r2 = r5
            r5 = r13
        L4b:
            boolean r13 = kotlinx.coroutines.CoroutineScopeKt.isActive(r5)
            if (r13 == 0) goto Lce
            com.nexvo.mods.NexvoApi r13 = com.nexvo.mods.NexvoApi.INSTANCE     // Catch: java.lang.Exception -> Lba
            com.nexvo.mods.Cfg r13 = r13.fetchCfg()     // Catch: java.lang.Exception -> Lba
            if (r13 == 0) goto L6b
            com.nexvo.mods.AppState r6 = com.nexvo.mods.AppState.INSTANCE     // Catch: java.lang.Exception -> Lba
            java.lang.String r7 = r13.getTgVerify()     // Catch: java.lang.Exception -> Lba
            r6.setTgVerify(r7)     // Catch: java.lang.Exception -> Lba
            com.nexvo.mods.AppState r6 = com.nexvo.mods.AppState.INSTANCE     // Catch: java.lang.Exception -> Lba
            java.lang.String r13 = r13.getTgExpired()     // Catch: java.lang.Exception -> Lba
            r6.setTgExpired(r13)     // Catch: java.lang.Exception -> Lba
        L6b:
            com.nexvo.mods.NexvoApi r13 = com.nexvo.mods.NexvoApi.INSTANCE     // Catch: java.lang.Exception -> Lba
            com.nexvo.mods.DevInfo r13 = r13.findDevice(r2)     // Catch: java.lang.Exception -> Lba
            if (r13 == 0) goto Lb5
            boolean r6 = r13.getExists()     // Catch: java.lang.Exception -> Lba
            if (r6 == 0) goto Lb5
            long r6 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Lba
            r8 = 1000(0x3e8, float:1.401E-42)
            long r8 = (long) r8     // Catch: java.lang.Exception -> Lba
            long r6 = r6 / r8
            long r8 = r13.getExpireAt()     // Catch: java.lang.Exception -> Lba
            r10 = 0
            int r13 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r13 <= 0) goto Laa
            int r13 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r13 > 0) goto Laa
            com.nexvo.mods.AppState r13 = com.nexvo.mods.AppState.INSTANCE     // Catch: java.lang.Exception -> Lba
            boolean r13 = r13.getExpired()     // Catch: java.lang.Exception -> Lba
            if (r13 != 0) goto Lb5
            com.nexvo.mods.AppState r13 = com.nexvo.mods.AppState.INSTANCE     // Catch: java.lang.Exception -> Lba
            r13.setExpired(r4)     // Catch: java.lang.Exception -> Lba
            com.nexvo.mods.NexvoBridge r13 = com.nexvo.mods.NexvoBridge.INSTANCE     // Catch: java.lang.Exception -> Lb5
            boolean r13 = r13.getBooted()     // Catch: java.lang.Exception -> Lb5
            if (r13 == 0) goto Lb5
            com.nexvo.mods.NexvoBridge r13 = com.nexvo.mods.NexvoBridge.INSTANCE     // Catch: java.lang.Exception -> Lb5
            r13.stop()     // Catch: java.lang.Exception -> Lb5
            goto Lb5
        Laa:
            com.nexvo.mods.AppState r13 = com.nexvo.mods.AppState.INSTANCE     // Catch: java.lang.Exception -> Lba
            boolean r13 = r13.getExpired()     // Catch: java.lang.Exception -> Lba
            if (r13 == 0) goto Lb5
            com.nexvo.mods.ExpiryGuard.clearExpired()     // Catch: java.lang.Exception -> Lba
        Lb5:
            com.nexvo.mods.NexvoApi r13 = com.nexvo.mods.NexvoApi.INSTANCE     // Catch: java.lang.Exception -> Lba
            r13.beat(r2, r0)     // Catch: java.lang.Exception -> Lba
        Lba:
            r13 = r12
            kotlin.coroutines.Continuation r13 = (kotlin.coroutines.Continuation) r13
            r12.L$0 = r5
            r12.L$1 = r2
            r12.L$2 = r0
            r12.label = r4
            r6 = 20000(0x4e20, double:9.8813E-320)
            java.lang.Object r13 = kotlinx.coroutines.DelayKt.delay(r6, r13)
            if (r13 != r1) goto L4b
            return r1
        Lce:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
    }
}
