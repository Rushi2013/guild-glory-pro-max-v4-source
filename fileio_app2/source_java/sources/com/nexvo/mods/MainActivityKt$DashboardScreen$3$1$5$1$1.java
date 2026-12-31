package com.nexvo.mods;
/* compiled from: MainActivity.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "com.nexvo.mods.MainActivityKt$DashboardScreen$3$1$5$1$1", f = "MainActivity.kt", i = {}, l = {663}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
final class MainActivityKt$DashboardScreen$3$1$5$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ androidx.compose.runtime.MutableState<java.lang.Boolean> $busy$delegate;
    final /* synthetic */ androidx.compose.runtime.MutableState<java.lang.Integer> $count$delegate;
    final /* synthetic */ androidx.compose.runtime.MutableState<java.lang.String> $guildId$delegate;
    final /* synthetic */ androidx.compose.runtime.MutableState<java.lang.String> $note$delegate;
    final /* synthetic */ androidx.compose.runtime.MutableState<java.lang.String> $region$delegate;
    int label;

    MainActivityKt$DashboardScreen$3$1$5$1$1(androidx.compose.runtime.MutableState<java.lang.Integer> r1, androidx.compose.runtime.MutableState<java.lang.String> r2, androidx.compose.runtime.MutableState<java.lang.String> r3, androidx.compose.runtime.MutableState<java.lang.String> r4, androidx.compose.runtime.MutableState<java.lang.Boolean> r5, kotlin.coroutines.Continuation<? super com.nexvo.mods.MainActivityKt$DashboardScreen$3$1$5$1$1> r6) {
            r0 = this;
            r0.$count$delegate = r1
            r0.$guildId$delegate = r2
            r0.$region$delegate = r3
            r0.$note$delegate = r4
            r0.$busy$delegate = r5
            r1 = 2
            r0.<init>(r1, r6)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
            r7 = this;
            com.nexvo.mods.MainActivityKt$DashboardScreen$3$1$5$1$1 r8 = new com.nexvo.mods.MainActivityKt$DashboardScreen$3$1$5$1$1
            androidx.compose.runtime.MutableState<java.lang.Integer> r1 = r7.$count$delegate
            androidx.compose.runtime.MutableState<java.lang.String> r2 = r7.$guildId$delegate
            androidx.compose.runtime.MutableState<java.lang.String> r3 = r7.$region$delegate
            androidx.compose.runtime.MutableState<java.lang.String> r4 = r7.$note$delegate
            androidx.compose.runtime.MutableState<java.lang.Boolean> r5 = r7.$busy$delegate
            r0 = r8
            r6 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
            return r8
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
            com.nexvo.mods.MainActivityKt$DashboardScreen$3$1$5$1$1 r1 = (com.nexvo.mods.MainActivityKt$DashboardScreen$3$1$5$1$1) r1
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
            r3 = 1
            if (r1 == 0) goto L18
            if (r1 != r3) goto L10
            kotlin.ResultKt.throwOnFailure(r8)
            goto L3f
        L10:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L18:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.String r4 = "⏳ Generator ho raha hai…"
            com.nexvo.mods.ToastUtil.show(r4)
            kotlinx.coroutines.CoroutineDispatcher r8 = kotlinx.coroutines.Dispatchers.getIO()
            kotlin.coroutines.CoroutineContext r8 = (kotlin.coroutines.CoroutineContext) r8
            com.nexvo.mods.MainActivityKt$DashboardScreen$3$1$5$1$1$r$1 r1 = new com.nexvo.mods.MainActivityKt$DashboardScreen$3$1$5$1$1$r$1
            androidx.compose.runtime.MutableState<java.lang.Integer> r4 = r7.$count$delegate
            androidx.compose.runtime.MutableState<java.lang.String> r5 = r7.$guildId$delegate
            androidx.compose.runtime.MutableState<java.lang.String> r6 = r7.$region$delegate
            r1.<init>(r4, r5, r6, r2)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r4 = r7
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r7.label = r3
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r8, r1, r4)
            if (r8 != r0) goto L3f
            return r0
        L3f:
            java.lang.String r8 = (java.lang.String) r8
            java.lang.String r0 = "ERR"
            r1 = 2
            r3 = 0
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r8, r0, r3, r1, r2)
            if (r0 == 0) goto L60
            androidx.compose.runtime.MutableState<java.lang.String> r0 = r7.$note$delegate
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "error: "
            r1.<init>(r2)
            java.lang.StringBuilder r8 = r1.append(r8)
            java.lang.String r8 = r8.toString()
            com.nexvo.mods.MainActivityKt.access$DashboardScreen$lambda$72(r0, r8)
            goto L65
        L60:
            java.lang.String r0 = "✅ Generator ho gaya"
            com.nexvo.mods.ToastUtil.show(r0)
        L65:
            androidx.compose.runtime.MutableState<java.lang.Boolean> r8 = r7.$busy$delegate
            com.nexvo.mods.MainActivityKt.access$DashboardScreen$lambda$60(r8, r3)
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
    }
}
