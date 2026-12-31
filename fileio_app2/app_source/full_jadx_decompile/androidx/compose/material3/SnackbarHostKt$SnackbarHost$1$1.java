package androidx.compose.material3;
/* compiled from: SnackbarHost.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.material3.SnackbarHostKt$SnackbarHost$1$1", f = "SnackbarHost.kt", i = {}, l = {232}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class SnackbarHostKt$SnackbarHost$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ androidx.compose.ui.platform.AccessibilityManager $accessibilityManager;
    final /* synthetic */ androidx.compose.material3.SnackbarData $currentSnackbarData;
    int label;

    SnackbarHostKt$SnackbarHost$1$1(androidx.compose.material3.SnackbarData r1, androidx.compose.ui.platform.AccessibilityManager r2, kotlin.coroutines.Continuation<? super androidx.compose.material3.SnackbarHostKt$SnackbarHost$1$1> r3) {
            r0 = this;
            r0.$currentSnackbarData = r1
            r0.$accessibilityManager = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            androidx.compose.material3.SnackbarHostKt$SnackbarHost$1$1 r3 = new androidx.compose.material3.SnackbarHostKt$SnackbarHost$1$1
            androidx.compose.material3.SnackbarData r0 = r2.$currentSnackbarData
            androidx.compose.ui.platform.AccessibilityManager r1 = r2.$accessibilityManager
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
            androidx.compose.material3.SnackbarHostKt$SnackbarHost$1$1 r1 = (androidx.compose.material3.SnackbarHostKt$SnackbarHost$1$1) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            kotlin.ResultKt.throwOnFailure(r6)
            goto L47
        Lf:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L17:
            kotlin.ResultKt.throwOnFailure(r6)
            androidx.compose.material3.SnackbarData r6 = r5.$currentSnackbarData
            if (r6 == 0) goto L4c
            androidx.compose.material3.SnackbarVisuals r6 = r6.getVisuals()
            androidx.compose.material3.SnackbarDuration r6 = r6.getDuration()
            androidx.compose.material3.SnackbarData r1 = r5.$currentSnackbarData
            androidx.compose.material3.SnackbarVisuals r1 = r1.getVisuals()
            java.lang.String r1 = r1.getActionLabel()
            if (r1 == 0) goto L34
            r1 = r2
            goto L35
        L34:
            r1 = 0
        L35:
            androidx.compose.ui.platform.AccessibilityManager r3 = r5.$accessibilityManager
            long r3 = androidx.compose.material3.SnackbarHostKt.toMillis(r6, r1, r3)
            r6 = r5
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            r5.label = r2
            java.lang.Object r6 = kotlinx.coroutines.DelayKt.delay(r3, r6)
            if (r6 != r0) goto L47
            return r0
        L47:
            androidx.compose.material3.SnackbarData r6 = r5.$currentSnackbarData
            r6.dismiss()
        L4c:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
    }
}
