package androidx.compose.foundation.text;
/* compiled from: CoreTextField.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$2$1", f = "CoreTextField.kt", i = {}, l = {357}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class CoreTextFieldKt$CoreTextField$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ androidx.compose.ui.text.input.ImeOptions $imeOptions;
    final /* synthetic */ androidx.compose.foundation.text.selection.TextFieldSelectionManager $manager;
    final /* synthetic */ androidx.compose.foundation.text.LegacyTextFieldState $state;
    final /* synthetic */ androidx.compose.ui.text.input.TextInputService $textInputService;
    final /* synthetic */ androidx.compose.runtime.State<java.lang.Boolean> $writeable$delegate;
    int label;



    CoreTextFieldKt$CoreTextField$2$1(androidx.compose.foundation.text.LegacyTextFieldState r1, androidx.compose.runtime.State<java.lang.Boolean> r2, androidx.compose.ui.text.input.TextInputService r3, androidx.compose.foundation.text.selection.TextFieldSelectionManager r4, androidx.compose.ui.text.input.ImeOptions r5, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$2$1> r6) {
            r0 = this;
            r0.$state = r1
            r0.$writeable$delegate = r2
            r0.$textInputService = r3
            r0.$manager = r4
            r0.$imeOptions = r5
            r1 = 2
            r0.<init>(r1, r6)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
            r7 = this;
            androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$2$1 r8 = new androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$2$1
            androidx.compose.foundation.text.LegacyTextFieldState r1 = r7.$state
            androidx.compose.runtime.State<java.lang.Boolean> r2 = r7.$writeable$delegate
            androidx.compose.ui.text.input.TextInputService r3 = r7.$textInputService
            androidx.compose.foundation.text.selection.TextFieldSelectionManager r4 = r7.$manager
            androidx.compose.ui.text.input.ImeOptions r5 = r7.$imeOptions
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
            androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$2$1 r1 = (androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$2$1) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> Lf
            goto L44
        Lf:
            r8 = move-exception
            goto L4c
        L11:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L19:
            kotlin.ResultKt.throwOnFailure(r8)
            androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$2$1$1 r8 = new androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$2$1$1     // Catch: java.lang.Throwable -> Lf
            androidx.compose.runtime.State<java.lang.Boolean> r1 = r7.$writeable$delegate     // Catch: java.lang.Throwable -> Lf
            r8.<init>(r1)     // Catch: java.lang.Throwable -> Lf
            kotlin.jvm.functions.Function0 r8 = (kotlin.jvm.functions.Function0) r8     // Catch: java.lang.Throwable -> Lf
            kotlinx.coroutines.flow.Flow r8 = androidx.compose.runtime.SnapshotStateKt.snapshotFlow(r8)     // Catch: java.lang.Throwable -> Lf
            androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$2$1$2 r1 = new androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$2$1$2     // Catch: java.lang.Throwable -> Lf
            androidx.compose.foundation.text.LegacyTextFieldState r3 = r7.$state     // Catch: java.lang.Throwable -> Lf
            androidx.compose.ui.text.input.TextInputService r4 = r7.$textInputService     // Catch: java.lang.Throwable -> Lf
            androidx.compose.foundation.text.selection.TextFieldSelectionManager r5 = r7.$manager     // Catch: java.lang.Throwable -> Lf
            androidx.compose.ui.text.input.ImeOptions r6 = r7.$imeOptions     // Catch: java.lang.Throwable -> Lf
            r1.<init>(r3, r4, r5, r6)     // Catch: java.lang.Throwable -> Lf
            kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1     // Catch: java.lang.Throwable -> Lf
            r3 = r7
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3     // Catch: java.lang.Throwable -> Lf
            r7.label = r2     // Catch: java.lang.Throwable -> Lf
            java.lang.Object r8 = r8.collect(r1, r3)     // Catch: java.lang.Throwable -> Lf
            if (r8 != r0) goto L44
            return r0
        L44:
            androidx.compose.foundation.text.LegacyTextFieldState r8 = r7.$state
            androidx.compose.foundation.text.CoreTextFieldKt.access$endInputSession(r8)
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L4c:
            androidx.compose.foundation.text.LegacyTextFieldState r0 = r7.$state
            androidx.compose.foundation.text.CoreTextFieldKt.access$endInputSession(r0)
            throw r8
    }
}
