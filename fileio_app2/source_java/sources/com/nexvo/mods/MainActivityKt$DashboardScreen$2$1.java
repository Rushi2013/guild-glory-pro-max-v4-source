package com.nexvo.mods;
/* compiled from: MainActivity.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "com.nexvo.mods.MainActivityKt$DashboardScreen$2$1", f = "MainActivity.kt", i = {2}, l = {522, 524, 525}, m = "invokeSuspend", n = {"s"}, s = {"L$0"})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
final class MainActivityKt$DashboardScreen$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ androidx.compose.runtime.MutableState<java.lang.Integer> $count$delegate;
    final /* synthetic */ androidx.compose.runtime.MutableState<java.util.List<java.lang.String>> $logs$delegate;
    final /* synthetic */ androidx.compose.runtime.MutableState<org.json.JSONObject> $status$delegate;
    java.lang.Object L$0;
    int label;

    MainActivityKt$DashboardScreen$2$1(androidx.compose.runtime.MutableState<java.lang.Integer> r1, androidx.compose.runtime.MutableState<org.json.JSONObject> r2, androidx.compose.runtime.MutableState<java.util.List<java.lang.String>> r3, kotlin.coroutines.Continuation<? super com.nexvo.mods.MainActivityKt$DashboardScreen$2$1> r4) {
            r0 = this;
            r0.$count$delegate = r1
            r0.$status$delegate = r2
            r0.$logs$delegate = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            com.nexvo.mods.MainActivityKt$DashboardScreen$2$1 r4 = new com.nexvo.mods.MainActivityKt$DashboardScreen$2$1
            androidx.compose.runtime.MutableState<java.lang.Integer> r0 = r3.$count$delegate
            androidx.compose.runtime.MutableState<org.json.JSONObject> r1 = r3.$status$delegate
            androidx.compose.runtime.MutableState<java.util.List<java.lang.String>> r2 = r3.$logs$delegate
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
            com.nexvo.mods.MainActivityKt$DashboardScreen$2$1 r1 = (com.nexvo.mods.MainActivityKt$DashboardScreen$2$1) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            r9 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r9.label
            r2 = 3
            r3 = 2
            r4 = 0
            r5 = 1
            if (r1 == 0) goto L2a
            if (r1 == r5) goto L26
            if (r1 == r3) goto L22
            if (r1 != r2) goto L1a
            java.lang.Object r1 = r9.L$0
            java.lang.String r1 = (java.lang.String) r1
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L2d
            goto L76
        L1a:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L22:
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L2d
            goto L58
        L26:
            kotlin.ResultKt.throwOnFailure(r10)
            goto L3d
        L2a:
            kotlin.ResultKt.throwOnFailure(r10)
        L2d:
            r10 = r9
            kotlin.coroutines.Continuation r10 = (kotlin.coroutines.Continuation) r10
            r9.L$0 = r4
            r9.label = r5
            r6 = 2500(0x9c4, double:1.235E-320)
            java.lang.Object r10 = kotlinx.coroutines.DelayKt.delay(r6, r10)
            if (r10 != r0) goto L3d
            return r0
        L3d:
            kotlinx.coroutines.CoroutineDispatcher r10 = kotlinx.coroutines.Dispatchers.getIO()     // Catch: java.lang.Exception -> L2d
            kotlin.coroutines.CoroutineContext r10 = (kotlin.coroutines.CoroutineContext) r10     // Catch: java.lang.Exception -> L2d
            com.nexvo.mods.MainActivityKt$DashboardScreen$2$1$s$1 r1 = new com.nexvo.mods.MainActivityKt$DashboardScreen$2$1$s$1     // Catch: java.lang.Exception -> L2d
            androidx.compose.runtime.MutableState<java.lang.Integer> r6 = r9.$count$delegate     // Catch: java.lang.Exception -> L2d
            r1.<init>(r6, r4)     // Catch: java.lang.Exception -> L2d
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1     // Catch: java.lang.Exception -> L2d
            r6 = r9
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6     // Catch: java.lang.Exception -> L2d
            r9.label = r3     // Catch: java.lang.Exception -> L2d
            java.lang.Object r10 = kotlinx.coroutines.BuildersKt.withContext(r10, r1, r6)     // Catch: java.lang.Exception -> L2d
            if (r10 != r0) goto L58
            return r0
        L58:
            r1 = r10
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L2d
            kotlinx.coroutines.CoroutineDispatcher r10 = kotlinx.coroutines.Dispatchers.getIO()     // Catch: java.lang.Exception -> L2d
            kotlin.coroutines.CoroutineContext r10 = (kotlin.coroutines.CoroutineContext) r10     // Catch: java.lang.Exception -> L2d
            com.nexvo.mods.MainActivityKt$DashboardScreen$2$1$lg$1 r6 = new com.nexvo.mods.MainActivityKt$DashboardScreen$2$1$lg$1     // Catch: java.lang.Exception -> L2d
            r6.<init>(r4)     // Catch: java.lang.Exception -> L2d
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6     // Catch: java.lang.Exception -> L2d
            r7 = r9
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7     // Catch: java.lang.Exception -> L2d
            r9.L$0 = r1     // Catch: java.lang.Exception -> L2d
            r9.label = r2     // Catch: java.lang.Exception -> L2d
            java.lang.Object r10 = kotlinx.coroutines.BuildersKt.withContext(r10, r6, r7)     // Catch: java.lang.Exception -> L2d
            if (r10 != r0) goto L76
            return r0
        L76:
            java.lang.String r10 = (java.lang.String) r10     // Catch: java.lang.Exception -> L2d
            androidx.compose.runtime.MutableState<org.json.JSONObject> r6 = r9.$status$delegate     // Catch: java.lang.Exception -> L82
            org.json.JSONObject r7 = new org.json.JSONObject     // Catch: java.lang.Exception -> L82
            r7.<init>(r1)     // Catch: java.lang.Exception -> L82
            com.nexvo.mods.MainActivityKt.access$DashboardScreen$lambda$63(r6, r7)     // Catch: java.lang.Exception -> L82
        L82:
            org.json.JSONArray r1 = new org.json.JSONArray     // Catch: java.lang.Exception -> L2d
            r1.<init>(r10)     // Catch: java.lang.Exception -> L2d
            java.util.ArrayList r10 = new java.util.ArrayList     // Catch: java.lang.Exception -> L2d
            r10.<init>()     // Catch: java.lang.Exception -> L2d
            int r6 = r1.length()     // Catch: java.lang.Exception -> L2d
            r7 = 0
        L91:
            if (r7 >= r6) goto L9d
            java.lang.String r8 = r1.getString(r7)     // Catch: java.lang.Exception -> L2d
            r10.add(r8)     // Catch: java.lang.Exception -> L2d
            int r7 = r7 + 1
            goto L91
        L9d:
            androidx.compose.runtime.MutableState<java.util.List<java.lang.String>> r1 = r9.$logs$delegate     // Catch: java.lang.Exception -> L2d
            java.util.List r10 = (java.util.List) r10     // Catch: java.lang.Exception -> L2d
            com.nexvo.mods.MainActivityKt.access$DashboardScreen$lambda$66(r1, r10)     // Catch: java.lang.Exception -> L2d
            goto L2d
    }
}
