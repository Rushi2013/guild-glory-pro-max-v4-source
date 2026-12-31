package com.nexvo.mods;
/* compiled from: MainActivity.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "com.nexvo.mods.MainActivityKt$ExpiredScreen$1$1", f = "MainActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
final class MainActivityKt$ExpiredScreen$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ androidx.compose.runtime.MutableState<java.lang.Boolean> $autoOpened$delegate;
    final /* synthetic */ android.content.Context $ctx;
    int label;

    MainActivityKt$ExpiredScreen$1$1(android.content.Context r1, androidx.compose.runtime.MutableState<java.lang.Boolean> r2, kotlin.coroutines.Continuation<? super com.nexvo.mods.MainActivityKt$ExpiredScreen$1$1> r3) {
            r0 = this;
            r0.$ctx = r1
            r0.$autoOpened$delegate = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            com.nexvo.mods.MainActivityKt$ExpiredScreen$1$1 r3 = new com.nexvo.mods.MainActivityKt$ExpiredScreen$1$1
            android.content.Context r0 = r2.$ctx
            androidx.compose.runtime.MutableState<java.lang.Boolean> r1 = r2.$autoOpened$delegate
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
            com.nexvo.mods.MainActivityKt$ExpiredScreen$1$1 r1 = (com.nexvo.mods.MainActivityKt$ExpiredScreen$1$1) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r1.label
            if (r0 != 0) goto L26
            kotlin.ResultKt.throwOnFailure(r2)
            androidx.compose.runtime.MutableState<java.lang.Boolean> r2 = r1.$autoOpened$delegate
            boolean r2 = com.nexvo.mods.MainActivityKt.access$ExpiredScreen$lambda$99(r2)
            if (r2 != 0) goto L23
            androidx.compose.runtime.MutableState<java.lang.Boolean> r2 = r1.$autoOpened$delegate
            r0 = 1
            com.nexvo.mods.MainActivityKt.access$ExpiredScreen$lambda$100(r2, r0)
            android.content.Context r2 = r1.$ctx
            com.nexvo.mods.AppState r0 = com.nexvo.mods.AppState.INSTANCE
            java.lang.String r0 = r0.getTgExpired()
            com.nexvo.mods.MainActivityKt.openUrl(r2, r0)
        L23:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
        L26:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r2.<init>(r0)
            throw r2
    }
}
