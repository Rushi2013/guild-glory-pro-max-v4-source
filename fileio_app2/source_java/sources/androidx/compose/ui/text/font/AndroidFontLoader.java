package androidx.compose.ui.text.font;
/* compiled from: AndroidFontLoader.android.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0002\u001a\n \t*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/text/font/AndroidFontLoader;", "Landroidx/compose/ui/text/font/PlatformFontLoader;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "cacheKey", "", "getCacheKey", "()Ljava/lang/Object;", "kotlin.jvm.PlatformType", "awaitLoad", "Landroid/graphics/Typeface;", "font", "Landroidx/compose/ui/text/font/Font;", "(Landroidx/compose/ui/text/font/Font;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadBlocking", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidFontLoader implements androidx.compose.ui.text.font.PlatformFontLoader {
    public static final int $stable = 8;
    private final java.lang.Object cacheKey;
    private final android.content.Context context;

    static {
            return
    }

    public AndroidFontLoader(android.content.Context r1) {
            r0 = this;
            r0.<init>()
            android.content.Context r1 = r1.getApplicationContext()
            r0.context = r1
            return
    }

    @Override // androidx.compose.ui.text.font.PlatformFontLoader
    public java.lang.Object awaitLoad(androidx.compose.ui.text.font.Font r6, kotlin.coroutines.Continuation<? super android.graphics.Typeface> r7) {
            r5 = this;
            boolean r0 = r7 instanceof androidx.compose.ui.text.font.AndroidFontLoader$awaitLoad$1
            if (r0 == 0) goto L14
            r0 = r7
            androidx.compose.ui.text.font.AndroidFontLoader$awaitLoad$1 r0 = (androidx.compose.ui.text.font.AndroidFontLoader$awaitLoad$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            androidx.compose.ui.text.font.AndroidFontLoader$awaitLoad$1 r0 = new androidx.compose.ui.text.font.AndroidFontLoader$awaitLoad$1
            r0.<init>(r5, r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L41
            if (r2 == r4) goto L3d
            if (r2 != r3) goto L35
            java.lang.Object r6 = r0.L$1
            androidx.compose.ui.text.font.Font r6 = (androidx.compose.ui.text.font.Font) r6
            java.lang.Object r0 = r0.L$0
            androidx.compose.ui.text.font.AndroidFontLoader r0 = (androidx.compose.ui.text.font.AndroidFontLoader) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L71
        L35:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3d:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L59
        L41:
            kotlin.ResultKt.throwOnFailure(r7)
            boolean r7 = r6 instanceof androidx.compose.ui.text.font.AndroidFont
            if (r7 == 0) goto L5a
            androidx.compose.ui.text.font.AndroidFont r6 = (androidx.compose.ui.text.font.AndroidFont) r6
            androidx.compose.ui.text.font.AndroidFont$TypefaceLoader r7 = r6.getTypefaceLoader()
            android.content.Context r2 = r5.context
            r0.label = r4
            java.lang.Object r7 = r7.awaitLoad(r2, r6, r0)
            if (r7 != r1) goto L59
            return r1
        L59:
            return r7
        L5a:
            boolean r7 = r6 instanceof androidx.compose.ui.text.font.ResourceFont
            if (r7 == 0) goto L80
            r7 = r6
            androidx.compose.ui.text.font.ResourceFont r7 = (androidx.compose.ui.text.font.ResourceFont) r7
            android.content.Context r2 = r5.context
            r0.L$0 = r5
            r0.L$1 = r6
            r0.label = r3
            java.lang.Object r7 = androidx.compose.ui.text.font.AndroidFontLoader_androidKt.access$loadAsync(r7, r2, r0)
            if (r7 != r1) goto L70
            return r1
        L70:
            r0 = r5
        L71:
            android.graphics.Typeface r7 = (android.graphics.Typeface) r7
            androidx.compose.ui.text.font.ResourceFont r6 = (androidx.compose.ui.text.font.ResourceFont) r6
            androidx.compose.ui.text.font.FontVariation$Settings r6 = r6.getVariationSettings()
            android.content.Context r0 = r0.context
            android.graphics.Typeface r6 = androidx.compose.ui.text.font.PlatformTypefaces_androidKt.setFontVariationSettings(r7, r6, r0)
            return r6
        L80:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unknown font type: "
            r0.<init>(r1)
            java.lang.StringBuilder r6 = r0.append(r6)
            java.lang.String r6 = r6.toString()
            r7.<init>(r6)
            throw r7
    }

    @Override // androidx.compose.ui.text.font.PlatformFontLoader
    public java.lang.Object getCacheKey() {
            r1 = this;
            java.lang.Object r0 = r1.cacheKey
            return r0
    }

    @Override // androidx.compose.ui.text.font.PlatformFontLoader
    public android.graphics.Typeface loadBlocking(androidx.compose.ui.text.font.Font r4) {
            r3 = this;
            boolean r0 = r4 instanceof androidx.compose.ui.text.font.AndroidFont
            if (r0 == 0) goto L12
            androidx.compose.ui.text.font.AndroidFont r4 = (androidx.compose.ui.text.font.AndroidFont) r4
            androidx.compose.ui.text.font.AndroidFont$TypefaceLoader r0 = r4.getTypefaceLoader()
            android.content.Context r1 = r3.context
            android.graphics.Typeface r4 = r0.loadBlocking(r1, r4)
            goto La5
        L12:
            boolean r0 = r4 instanceof androidx.compose.ui.text.font.ResourceFont
            r1 = 0
            if (r0 == 0) goto La4
            int r0 = r4.mo5841getLoadingStrategyPKNRLFQ()
            androidx.compose.ui.text.font.FontLoadingStrategy$Companion r2 = androidx.compose.ui.text.font.FontLoadingStrategy.Companion
            int r2 = r2.m5886getBlockingPKNRLFQ()
            boolean r2 = androidx.compose.ui.text.font.FontLoadingStrategy.m5881equalsimpl0(r0, r2)
            if (r2 == 0) goto L31
            r0 = r4
            androidx.compose.ui.text.font.ResourceFont r0 = (androidx.compose.ui.text.font.ResourceFont) r0
            android.content.Context r1 = r3.context
            android.graphics.Typeface r0 = androidx.compose.ui.text.font.AndroidFontLoader_androidKt.access$load(r0, r1)
            goto L66
        L31:
            androidx.compose.ui.text.font.FontLoadingStrategy$Companion r2 = androidx.compose.ui.text.font.FontLoadingStrategy.Companion
            int r2 = r2.m5887getOptionalLocalPKNRLFQ()
            boolean r2 = androidx.compose.ui.text.font.FontLoadingStrategy.m5881equalsimpl0(r0, r2)
            if (r2 == 0) goto L73
            kotlin.Result$Companion r0 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L50
            r0 = r3
            androidx.compose.ui.text.font.AndroidFontLoader r0 = (androidx.compose.ui.text.font.AndroidFontLoader) r0     // Catch: java.lang.Throwable -> L50
            r0 = r4
            androidx.compose.ui.text.font.ResourceFont r0 = (androidx.compose.ui.text.font.ResourceFont) r0     // Catch: java.lang.Throwable -> L50
            android.content.Context r2 = r3.context     // Catch: java.lang.Throwable -> L50
            android.graphics.Typeface r0 = androidx.compose.ui.text.font.AndroidFontLoader_androidKt.access$load(r0, r2)     // Catch: java.lang.Throwable -> L50
            java.lang.Object r0 = kotlin.Result.m6622constructorimpl(r0)     // Catch: java.lang.Throwable -> L50
            goto L5b
        L50:
            r0 = move-exception
            kotlin.Result$Companion r2 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            java.lang.Object r0 = kotlin.Result.m6622constructorimpl(r0)
        L5b:
            boolean r2 = kotlin.Result.m6628isFailureimpl(r0)
            if (r2 == 0) goto L62
            goto L63
        L62:
            r1 = r0
        L63:
            r0 = r1
            android.graphics.Typeface r0 = (android.graphics.Typeface) r0
        L66:
            androidx.compose.ui.text.font.ResourceFont r4 = (androidx.compose.ui.text.font.ResourceFont) r4
            androidx.compose.ui.text.font.FontVariation$Settings r4 = r4.getVariationSettings()
            android.content.Context r1 = r3.context
            android.graphics.Typeface r4 = androidx.compose.ui.text.font.PlatformTypefaces_androidKt.setFontVariationSettings(r0, r4, r1)
            goto La5
        L73:
            androidx.compose.ui.text.font.FontLoadingStrategy$Companion r1 = androidx.compose.ui.text.font.FontLoadingStrategy.Companion
            int r1 = r1.m5885getAsyncPKNRLFQ()
            boolean r0 = androidx.compose.ui.text.font.FontLoadingStrategy.m5881equalsimpl0(r0, r1)
            if (r0 == 0) goto L87
            java.lang.UnsupportedOperationException r4 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Unsupported Async font load path"
            r4.<init>(r0)
            throw r4
        L87:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unknown loading type "
            r1.<init>(r2)
            int r4 = r4.mo5841getLoadingStrategyPKNRLFQ()
            java.lang.String r4 = androidx.compose.ui.text.font.FontLoadingStrategy.m5883toStringimpl(r4)
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
        La4:
            r4 = r1
        La5:
            return r4
    }

    @Override // androidx.compose.ui.text.font.PlatformFontLoader
    public /* bridge */ /* synthetic */ java.lang.Object loadBlocking(androidx.compose.ui.text.font.Font r1) {
            r0 = this;
            android.graphics.Typeface r1 = r0.loadBlocking(r1)
            return r1
    }
}
