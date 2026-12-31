package com.nexvo.mods;
/* compiled from: MainActivity.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "com.nexvo.mods.MainActivityKt$NexvoRoot$1$1", f = "MainActivity.kt", i = {}, l = {170, 177, 192}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
final class MainActivityKt$NexvoRoot$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ android.content.Context $ctx;
    final /* synthetic */ android.content.SharedPreferences $prefs;
    final /* synthetic */ androidx.compose.runtime.MutableState<com.nexvo.mods.Screen> $screen$delegate;
    int label;

    /* compiled from: MainActivity.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "com.nexvo.mods.MainActivityKt$NexvoRoot$1$1$1", f = "MainActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.nexvo.mods.MainActivityKt$NexvoRoot$1$1$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
    static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ java.lang.String $did;
        final /* synthetic */ java.lang.String $ver;
        int label;

        AnonymousClass1(java.lang.String r1, java.lang.String r2, kotlin.coroutines.Continuation<? super com.nexvo.mods.MainActivityKt$NexvoRoot$1$1.AnonymousClass1> r3) {
                r0 = this;
                r0.$did = r1
                r0.$ver = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.nexvo.mods.MainActivityKt$NexvoRoot$1$1$1 r3 = new com.nexvo.mods.MainActivityKt$NexvoRoot$1$1$1
                java.lang.String r0 = r2.$did
                java.lang.String r1 = r2.$ver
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
                com.nexvo.mods.MainActivityKt$NexvoRoot$1$1$1 r1 = (com.nexvo.mods.MainActivityKt$NexvoRoot$1$1.AnonymousClass1) r1
                kotlin.Unit r2 = kotlin.Unit.INSTANCE
                java.lang.Object r1 = r1.invokeSuspend(r2)
                return r1
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r6.label
                if (r0 != 0) goto L76
                kotlin.ResultKt.throwOnFailure(r7)
                com.nexvo.mods.NexvoApi r7 = com.nexvo.mods.NexvoApi.INSTANCE     // Catch: java.lang.Exception -> L73
                java.lang.String r0 = r6.$did     // Catch: java.lang.Exception -> L73
                com.nexvo.mods.DevInfo r7 = r7.findDevice(r0)     // Catch: java.lang.Exception -> L73
                if (r7 == 0) goto L73
                boolean r0 = r7.getExists()     // Catch: java.lang.Exception -> L73
                if (r0 != 0) goto L4a
                java.lang.String r7 = android.os.Build.MANUFACTURER     // Catch: java.lang.Exception -> L73
                java.lang.String r0 = android.os.Build.MODEL     // Catch: java.lang.Exception -> L73
                java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L73
                r1.<init>()     // Catch: java.lang.Exception -> L73
                java.lang.StringBuilder r7 = r1.append(r7)     // Catch: java.lang.Exception -> L73
                java.lang.String r1 = " "
                java.lang.StringBuilder r7 = r7.append(r1)     // Catch: java.lang.Exception -> L73
                java.lang.StringBuilder r7 = r7.append(r0)     // Catch: java.lang.Exception -> L73
                java.lang.String r7 = r7.toString()     // Catch: java.lang.Exception -> L73
                com.nexvo.mods.NexvoApi r0 = com.nexvo.mods.NexvoApi.INSTANCE     // Catch: java.lang.Exception -> L73
                java.lang.String r1 = r6.$did     // Catch: java.lang.Exception -> L73
                java.lang.String r2 = android.os.Build.MODEL     // Catch: java.lang.Exception -> L73
                java.lang.String r3 = "MODEL"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)     // Catch: java.lang.Exception -> L73
                java.lang.String r3 = r6.$ver     // Catch: java.lang.Exception -> L73
                boolean r7 = r0.register(r1, r2, r7, r3)     // Catch: java.lang.Exception -> L73
                kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r7)     // Catch: java.lang.Exception -> L73
                goto L6a
            L4a:
                long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L73
                r2 = 1000(0x3e8, float:1.401E-42)
                long r2 = (long) r2     // Catch: java.lang.Exception -> L73
                long r0 = r0 / r2
                long r2 = r7.getExpireAt()     // Catch: java.lang.Exception -> L73
                r4 = 0
                int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r2 <= 0) goto L6a
                long r2 = r7.getExpireAt()     // Catch: java.lang.Exception -> L73
                int r7 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r7 > 0) goto L6a
                com.nexvo.mods.AppState r7 = com.nexvo.mods.AppState.INSTANCE     // Catch: java.lang.Exception -> L73
                r0 = 1
                r7.setExpired(r0)     // Catch: java.lang.Exception -> L73
            L6a:
                com.nexvo.mods.NexvoApi r7 = com.nexvo.mods.NexvoApi.INSTANCE     // Catch: java.lang.Exception -> L73
                java.lang.String r0 = r6.$did     // Catch: java.lang.Exception -> L73
                java.lang.String r1 = r6.$ver     // Catch: java.lang.Exception -> L73
                r7.beat(r0, r1)     // Catch: java.lang.Exception -> L73
            L73:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            L76:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
        }
    }

    MainActivityKt$NexvoRoot$1$1(android.content.Context r1, android.content.SharedPreferences r2, androidx.compose.runtime.MutableState<com.nexvo.mods.Screen> r3, kotlin.coroutines.Continuation<? super com.nexvo.mods.MainActivityKt$NexvoRoot$1$1> r4) {
            r0 = this;
            r0.$ctx = r1
            r0.$prefs = r2
            r0.$screen$delegate = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            com.nexvo.mods.MainActivityKt$NexvoRoot$1$1 r4 = new com.nexvo.mods.MainActivityKt$NexvoRoot$1$1
            android.content.Context r0 = r3.$ctx
            android.content.SharedPreferences r1 = r3.$prefs
            androidx.compose.runtime.MutableState<com.nexvo.mods.Screen> r2 = r3.$screen$delegate
            r4.<init>(r0, r1, r2, r5)
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            return r4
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
            com.nexvo.mods.MainActivityKt$NexvoRoot$1$1 r1 = (com.nexvo.mods.MainActivityKt$NexvoRoot$1$1) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L27
            if (r1 == r5) goto L23
            if (r1 == r4) goto L1f
            if (r1 != r3) goto L17
            kotlin.ResultKt.throwOnFailure(r8)
            goto L8e
        L17:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1f:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L80
        L23:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L43
        L27:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.CoroutineDispatcher r8 = kotlinx.coroutines.Dispatchers.getIO()
            kotlin.coroutines.CoroutineContext r8 = (kotlin.coroutines.CoroutineContext) r8
            com.nexvo.mods.MainActivityKt$NexvoRoot$1$1$c$1 r1 = new com.nexvo.mods.MainActivityKt$NexvoRoot$1$1$c$1
            r1.<init>(r2)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r6 = r7
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            r7.label = r5
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r8, r1, r6)
            if (r8 != r0) goto L43
            return r0
        L43:
            com.nexvo.mods.Cfg r8 = (com.nexvo.mods.Cfg) r8
            if (r8 == 0) goto L59
            com.nexvo.mods.AppState r1 = com.nexvo.mods.AppState.INSTANCE
            java.lang.String r5 = r8.getTgVerify()
            r1.setTgVerify(r5)
            com.nexvo.mods.AppState r1 = com.nexvo.mods.AppState.INSTANCE
            java.lang.String r8 = r8.getTgExpired()
            r1.setTgExpired(r8)
        L59:
            com.nexvo.mods.NexvoApi r8 = com.nexvo.mods.NexvoApi.INSTANCE
            android.content.Context r1 = r7.$ctx
            java.lang.String r8 = r8.deviceId(r1)
            android.content.Context r1 = r7.$ctx
            java.lang.String r1 = com.nexvo.mods.MainActivityKt.appVersion(r1)
            kotlinx.coroutines.CoroutineDispatcher r5 = kotlinx.coroutines.Dispatchers.getIO()
            kotlin.coroutines.CoroutineContext r5 = (kotlin.coroutines.CoroutineContext) r5
            com.nexvo.mods.MainActivityKt$NexvoRoot$1$1$1 r6 = new com.nexvo.mods.MainActivityKt$NexvoRoot$1$1$1
            r6.<init>(r8, r1, r2)
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            r8 = r7
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
            r7.label = r4
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r5, r6, r8)
            if (r8 != r0) goto L80
            return r0
        L80:
            r8 = r7
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
            r7.label = r3
            r1 = 1500(0x5dc, double:7.41E-321)
            java.lang.Object r8 = kotlinx.coroutines.DelayKt.delay(r1, r8)
            if (r8 != r0) goto L8e
            return r0
        L8e:
            androidx.compose.runtime.MutableState<com.nexvo.mods.Screen> r8 = r7.$screen$delegate
            com.nexvo.mods.AppState r0 = com.nexvo.mods.AppState.INSTANCE
            boolean r0 = r0.getExpired()
            if (r0 == 0) goto L9b
            com.nexvo.mods.Screen r0 = com.nexvo.mods.Screen.EXPIRED
            goto Lc5
        L9b:
            android.content.SharedPreferences r0 = r7.$prefs
            java.lang.String r1 = "verified"
            r2 = 0
            boolean r0 = r0.getBoolean(r1, r2)
            if (r0 != 0) goto La9
            com.nexvo.mods.Screen r0 = com.nexvo.mods.Screen.VERIFY
            goto Lc5
        La9:
            android.content.SharedPreferences r0 = r7.$prefs
            java.lang.String r1 = "welcomed"
            boolean r0 = r0.getBoolean(r1, r2)
            if (r0 != 0) goto Lb6
            com.nexvo.mods.Screen r0 = com.nexvo.mods.Screen.WELCOME
            goto Lc5
        Lb6:
            android.content.SharedPreferences r0 = r7.$prefs
            java.lang.String r1 = "perms_done"
            boolean r0 = r0.getBoolean(r1, r2)
            if (r0 != 0) goto Lc3
            com.nexvo.mods.Screen r0 = com.nexvo.mods.Screen.PERMS
            goto Lc5
        Lc3:
            com.nexvo.mods.Screen r0 = com.nexvo.mods.Screen.MAIN
        Lc5:
            com.nexvo.mods.MainActivityKt.access$NexvoRoot$lambda$6(r8, r0)
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
    }
}
