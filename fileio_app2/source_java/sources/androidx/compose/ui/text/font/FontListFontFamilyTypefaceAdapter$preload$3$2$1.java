package androidx.compose.ui.text.font;
/* compiled from: FontListFontFamilyTypefaceAdapter.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$preload$3$2$1", f = "FontListFontFamilyTypefaceAdapter.kt", i = {}, l = {107}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class FontListFontFamilyTypefaceAdapter$preload$3$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super java.lang.Object>, java.lang.Object> {
    final /* synthetic */ androidx.compose.ui.text.font.Font $font;
    final /* synthetic */ androidx.compose.ui.text.font.PlatformFontLoader $resourceLoader;
    int label;
    final /* synthetic */ androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter this$0;

    /* compiled from: FontListFontFamilyTypefaceAdapter.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$preload$3$2$1$1", f = "FontListFontFamilyTypefaceAdapter.kt", i = {}, l = {109}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$preload$3$2$1$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super java.lang.Object>, java.lang.Object> {
        final /* synthetic */ androidx.compose.ui.text.font.Font $font;
        final /* synthetic */ androidx.compose.ui.text.font.PlatformFontLoader $resourceLoader;
        int label;

        /* compiled from: FontListFontFamilyTypefaceAdapter.kt */
        @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$preload$3$2$1$1$1", f = "FontListFontFamilyTypefaceAdapter.kt", i = {}, l = {110}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$preload$3$2$1$1$1  reason: invalid class name and collision with other inner class name */
        /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
        static final class C00511 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super java.lang.Object>, java.lang.Object> {
            final /* synthetic */ androidx.compose.ui.text.font.Font $font;
            final /* synthetic */ androidx.compose.ui.text.font.PlatformFontLoader $resourceLoader;
            int label;

            C00511(androidx.compose.ui.text.font.PlatformFontLoader r1, androidx.compose.ui.text.font.Font r2, kotlin.coroutines.Continuation<? super androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$preload$3$2$1.AnonymousClass1.C00511> r3) {
                    r0 = this;
                    r0.$resourceLoader = r1
                    r0.$font = r2
                    r1 = 2
                    r0.<init>(r1, r3)
                    return
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                    r2 = this;
                    androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$preload$3$2$1$1$1 r3 = new androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$preload$3$2$1$1$1
                    androidx.compose.ui.text.font.PlatformFontLoader r0 = r2.$resourceLoader
                    androidx.compose.ui.text.font.Font r1 = r2.$font
                    r3.<init>(r0, r1, r4)
                    kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                    return r3
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ java.lang.Object invoke(kotlinx.coroutines.CoroutineScope r1, kotlin.coroutines.Continuation<? super java.lang.Object> r2) {
                    r0 = this;
                    kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    java.lang.Object r1 = r0.invoke2(r1, r2)
                    return r1
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final java.lang.Object invoke2(kotlinx.coroutines.CoroutineScope r1, kotlin.coroutines.Continuation<java.lang.Object> r2) {
                    r0 = this;
                    kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
                    androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$preload$3$2$1$1$1 r1 = (androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$preload$3$2$1.AnonymousClass1.C00511) r1
                    kotlin.Unit r2 = kotlin.Unit.INSTANCE
                    java.lang.Object r1 = r1.invokeSuspend(r2)
                    return r1
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                    r4 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r4.label
                    r2 = 1
                    if (r1 == 0) goto L17
                    if (r1 != r2) goto Lf
                    kotlin.ResultKt.throwOnFailure(r5)
                    goto L2a
                Lf:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r0)
                    throw r5
                L17:
                    kotlin.ResultKt.throwOnFailure(r5)
                    androidx.compose.ui.text.font.PlatformFontLoader r5 = r4.$resourceLoader
                    androidx.compose.ui.text.font.Font r1 = r4.$font
                    r3 = r4
                    kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                    r4.label = r2
                    java.lang.Object r5 = r5.awaitLoad(r1, r3)
                    if (r5 != r0) goto L2a
                    return r0
                L2a:
                    return r5
            }
        }

        AnonymousClass1(androidx.compose.ui.text.font.Font r1, androidx.compose.ui.text.font.PlatformFontLoader r2, kotlin.coroutines.Continuation<? super androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$preload$3$2$1.AnonymousClass1> r3) {
                r0 = this;
                r0.$font = r1
                r0.$resourceLoader = r2
                r1 = 1
                r0.<init>(r1, r3)
                return
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r4) {
                r3 = this;
                androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$preload$3$2$1$1 r0 = new androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$preload$3$2$1$1
                androidx.compose.ui.text.font.Font r1 = r3.$font
                androidx.compose.ui.text.font.PlatformFontLoader r2 = r3.$resourceLoader
                r0.<init>(r1, r2, r4)
                kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
                return r0
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ java.lang.Object invoke(kotlin.coroutines.Continuation<? super java.lang.Object> r1) {
                r0 = this;
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                java.lang.Object r1 = r0.invoke2(r1)
                return r1
        }

        /* renamed from: invoke  reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(kotlin.coroutines.Continuation<java.lang.Object> r2) {
                r1 = this;
                kotlin.coroutines.Continuation r2 = r1.create(r2)
                androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$preload$3$2$1$1 r2 = (androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$preload$3$2$1.AnonymousClass1) r2
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                java.lang.Object r2 = r2.invokeSuspend(r0)
                return r2
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                java.lang.String r2 = "Unable to load font "
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 != r3) goto L13
                kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L11
                goto L38
            L11:
                r7 = move-exception
                goto L50
            L13:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1b:
                kotlin.ResultKt.throwOnFailure(r7)
                androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$preload$3$2$1$1$1 r7 = new androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$preload$3$2$1$1$1     // Catch: java.lang.Exception -> L11
                androidx.compose.ui.text.font.PlatformFontLoader r1 = r6.$resourceLoader     // Catch: java.lang.Exception -> L11
                androidx.compose.ui.text.font.Font r4 = r6.$font     // Catch: java.lang.Exception -> L11
                r5 = 0
                r7.<init>(r1, r4, r5)     // Catch: java.lang.Exception -> L11
                kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7     // Catch: java.lang.Exception -> L11
                r1 = r6
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1     // Catch: java.lang.Exception -> L11
                r6.label = r3     // Catch: java.lang.Exception -> L11
                r3 = 15000(0x3a98, double:7.411E-320)
                java.lang.Object r7 = kotlinx.coroutines.TimeoutKt.withTimeout(r3, r7, r1)     // Catch: java.lang.Exception -> L11
                if (r7 != r0) goto L38
                return r0
            L38:
                if (r7 == 0) goto L3b
                return r7
            L3b:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>(r2)
                androidx.compose.ui.text.font.Font r1 = r6.$font
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                r7.<init>(r0)
                throw r7
            L50:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>(r2)
                androidx.compose.ui.text.font.Font r2 = r6.$font
                java.lang.StringBuilder r1 = r1.append(r2)
                java.lang.String r1 = r1.toString()
                java.lang.Throwable r7 = (java.lang.Throwable) r7
                r0.<init>(r1, r7)
                throw r0
        }
    }

    FontListFontFamilyTypefaceAdapter$preload$3$2$1(androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter r1, androidx.compose.ui.text.font.Font r2, androidx.compose.ui.text.font.PlatformFontLoader r3, kotlin.coroutines.Continuation<? super androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$preload$3$2$1> r4) {
            r0 = this;
            r0.this$0 = r1
            r0.$font = r2
            r0.$resourceLoader = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$preload$3$2$1 r4 = new androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$preload$3$2$1
            androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter r0 = r3.this$0
            androidx.compose.ui.text.font.Font r1 = r3.$font
            androidx.compose.ui.text.font.PlatformFontLoader r2 = r3.$resourceLoader
            r4.<init>(r0, r1, r2, r5)
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            return r4
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ java.lang.Object invoke(kotlinx.coroutines.CoroutineScope r1, kotlin.coroutines.Continuation<? super java.lang.Object> r2) {
            r0 = this;
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r1 = r0.invoke2(r1, r2)
            return r1
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(kotlinx.coroutines.CoroutineScope r1, kotlin.coroutines.Continuation<java.lang.Object> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
            androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$preload$3$2$1 r1 = (androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$preload$3$2$1) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            r9 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r9.label
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            kotlin.ResultKt.throwOnFailure(r10)
            goto L3e
        Lf:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L17:
            kotlin.ResultKt.throwOnFailure(r10)
            androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter r10 = r9.this$0
            androidx.compose.ui.text.font.AsyncTypefaceCache r3 = androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter.access$getAsyncTypefaceCache$p(r10)
            androidx.compose.ui.text.font.Font r4 = r9.$font
            androidx.compose.ui.text.font.PlatformFontLoader r5 = r9.$resourceLoader
            androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$preload$3$2$1$1 r10 = new androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$preload$3$2$1$1
            androidx.compose.ui.text.font.Font r1 = r9.$font
            androidx.compose.ui.text.font.PlatformFontLoader r6 = r9.$resourceLoader
            r7 = 0
            r10.<init>(r1, r6, r7)
            r7 = r10
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            r8 = r9
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
            r9.label = r2
            r6 = 1
            java.lang.Object r10 = r3.runCached(r4, r5, r6, r7, r8)
            if (r10 != r0) goto L3e
            return r0
        L3e:
            return r10
    }
}
