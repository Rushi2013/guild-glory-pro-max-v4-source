package androidx.compose.ui.text.font;
/* compiled from: FontListFontFamilyTypefaceAdapter.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$preload$3", f = "FontListFontFamilyTypefaceAdapter.kt", i = {}, l = {117}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class FontListFontFamilyTypefaceAdapter$preload$3 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ java.util.List<androidx.compose.ui.text.font.Font> $asyncLoads;
    final /* synthetic */ androidx.compose.ui.text.font.PlatformFontLoader $resourceLoader;
    private /* synthetic */ java.lang.Object L$0;
    int label;
    final /* synthetic */ androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter this$0;

    FontListFontFamilyTypefaceAdapter$preload$3(java.util.List<androidx.compose.ui.text.font.Font> r1, androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter r2, androidx.compose.ui.text.font.PlatformFontLoader r3, kotlin.coroutines.Continuation<? super androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$preload$3> r4) {
            r0 = this;
            r0.$asyncLoads = r1
            r0.this$0 = r2
            r0.$resourceLoader = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r5, kotlin.coroutines.Continuation<?> r6) {
            r4 = this;
            androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$preload$3 r0 = new androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$preload$3
            java.util.List<androidx.compose.ui.text.font.Font> r1 = r4.$asyncLoads
            androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter r2 = r4.this$0
            androidx.compose.ui.text.font.PlatformFontLoader r3 = r4.$resourceLoader
            r0.<init>(r1, r2, r3, r6)
            r0.L$0 = r5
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
            androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$preload$3 r1 = (androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$preload$3) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            r17 = this;
            r0 = r17
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L1a
            if (r2 != r3) goto L12
            kotlin.ResultKt.throwOnFailure(r18)
            goto La0
        L12:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L1a:
            kotlin.ResultKt.throwOnFailure(r18)
            java.lang.Object r2 = r0.L$0
            kotlinx.coroutines.CoroutineScope r2 = (kotlinx.coroutines.CoroutineScope) r2
            java.util.List<androidx.compose.ui.text.font.Font> r4 = r0.$asyncLoads
            java.util.HashSet r5 = new java.util.HashSet
            int r6 = r4.size()
            r5.<init>(r6)
            java.util.ArrayList r6 = new java.util.ArrayList
            int r7 = r4.size()
            r6.<init>(r7)
            int r7 = r4.size()
            r8 = 0
            r9 = r8
        L3b:
            if (r9 >= r7) goto L53
            java.lang.Object r10 = r4.get(r9)
            r11 = r10
            androidx.compose.ui.text.font.Font r11 = (androidx.compose.ui.text.font.Font) r11
            boolean r11 = r5.add(r11)
            if (r11 == 0) goto L50
            r11 = r6
            java.util.Collection r11 = (java.util.Collection) r11
            r11.add(r10)
        L50:
            int r9 = r9 + 1
            goto L3b
        L53:
            r10 = r6
            java.util.List r10 = (java.util.List) r10
            androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter r11 = r0.this$0
            androidx.compose.ui.text.font.PlatformFontLoader r12 = r0.$resourceLoader
            java.util.ArrayList r13 = new java.util.ArrayList
            int r4 = r10.size()
            r13.<init>(r4)
            int r14 = r10.size()
            r15 = r8
        L68:
            if (r15 >= r14) goto L8f
            java.lang.Object r4 = r10.get(r15)
            r9 = r13
            java.util.Collection r9 = (java.util.Collection) r9
            androidx.compose.ui.text.font.Font r4 = (androidx.compose.ui.text.font.Font) r4
            androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$preload$3$2$1 r5 = new androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$preload$3$2$1
            r6 = 0
            r5.<init>(r11, r4, r12, r6)
            r7 = r5
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            r8 = 3
            r16 = 0
            r5 = 0
            r4 = r2
            r3 = r9
            r9 = r16
            kotlinx.coroutines.Deferred r4 = kotlinx.coroutines.BuildersKt.async$default(r4, r5, r6, r7, r8, r9)
            r3.add(r4)
            int r15 = r15 + 1
            r3 = 1
            goto L68
        L8f:
            java.util.List r13 = (java.util.List) r13
            java.util.Collection r13 = (java.util.Collection) r13
            r2 = r0
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            r3 = 1
            r0.label = r3
            java.lang.Object r2 = kotlinx.coroutines.AwaitKt.joinAll(r13, r2)
            if (r2 != r1) goto La0
            return r1
        La0:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
    }
}
