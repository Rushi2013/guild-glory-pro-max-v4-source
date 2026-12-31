package androidx.compose.ui.text.font;
/* compiled from: FontFamilyResolver.kt */
@kotlin.Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0096@¢\u0006\u0002\u0010\u0017J:\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00100\u00192\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016ø\u0001\u0000¢\u0006\u0004\b \u0010!J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00100\u00192\u0006\u0010\"\u001a\u00020\u000fH\u0002R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006#"}, d2 = {"Landroidx/compose/ui/text/font/FontFamilyResolverImpl;", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "platformFontLoader", "Landroidx/compose/ui/text/font/PlatformFontLoader;", "platformResolveInterceptor", "Landroidx/compose/ui/text/font/PlatformResolveInterceptor;", "typefaceRequestCache", "Landroidx/compose/ui/text/font/TypefaceRequestCache;", "fontListFontFamilyTypefaceAdapter", "Landroidx/compose/ui/text/font/FontListFontFamilyTypefaceAdapter;", "platformFamilyTypefaceAdapter", "Landroidx/compose/ui/text/font/PlatformFontFamilyTypefaceAdapter;", "(Landroidx/compose/ui/text/font/PlatformFontLoader;Landroidx/compose/ui/text/font/PlatformResolveInterceptor;Landroidx/compose/ui/text/font/TypefaceRequestCache;Landroidx/compose/ui/text/font/FontListFontFamilyTypefaceAdapter;Landroidx/compose/ui/text/font/PlatformFontFamilyTypefaceAdapter;)V", "createDefaultTypeface", "Lkotlin/Function1;", "Landroidx/compose/ui/text/font/TypefaceRequest;", "", "getPlatformFontLoader$ui_text_release", "()Landroidx/compose/ui/text/font/PlatformFontLoader;", "preload", "", "fontFamily", "Landroidx/compose/ui/text/font/FontFamily;", "(Landroidx/compose/ui/text/font/FontFamily;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resolve", "Landroidx/compose/runtime/State;", "fontWeight", "Landroidx/compose/ui/text/font/FontWeight;", "fontStyle", "Landroidx/compose/ui/text/font/FontStyle;", "fontSynthesis", "Landroidx/compose/ui/text/font/FontSynthesis;", "resolve-DPcqOEQ", "(Landroidx/compose/ui/text/font/FontFamily;Landroidx/compose/ui/text/font/FontWeight;II)Landroidx/compose/runtime/State;", "typefaceRequest", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FontFamilyResolverImpl implements androidx.compose.ui.text.font.FontFamily.Resolver {
    public static final int $stable = 8;
    private final kotlin.jvm.functions.Function1<androidx.compose.ui.text.font.TypefaceRequest, java.lang.Object> createDefaultTypeface;
    private final androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter fontListFontFamilyTypefaceAdapter;
    private final androidx.compose.ui.text.font.PlatformFontFamilyTypefaceAdapter platformFamilyTypefaceAdapter;
    private final androidx.compose.ui.text.font.PlatformFontLoader platformFontLoader;
    private final androidx.compose.ui.text.font.PlatformResolveInterceptor platformResolveInterceptor;
    private final androidx.compose.ui.text.font.TypefaceRequestCache typefaceRequestCache;

    static {
            return
    }

    public FontFamilyResolverImpl(androidx.compose.ui.text.font.PlatformFontLoader r1, androidx.compose.ui.text.font.PlatformResolveInterceptor r2, androidx.compose.ui.text.font.TypefaceRequestCache r3, androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter r4, androidx.compose.ui.text.font.PlatformFontFamilyTypefaceAdapter r5) {
            r0 = this;
            r0.<init>()
            r0.platformFontLoader = r1
            r0.platformResolveInterceptor = r2
            r0.typefaceRequestCache = r3
            r0.fontListFontFamilyTypefaceAdapter = r4
            r0.platformFamilyTypefaceAdapter = r5
            androidx.compose.ui.text.font.FontFamilyResolverImpl$createDefaultTypeface$1 r1 = new androidx.compose.ui.text.font.FontFamilyResolverImpl$createDefaultTypeface$1
            r1.<init>(r0)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r0.createDefaultTypeface = r1
            return
    }

    public /* synthetic */ FontFamilyResolverImpl(androidx.compose.ui.text.font.PlatformFontLoader r7, androidx.compose.ui.text.font.PlatformResolveInterceptor r8, androidx.compose.ui.text.font.TypefaceRequestCache r9, androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter r10, androidx.compose.ui.text.font.PlatformFontFamilyTypefaceAdapter r11, int r12, kotlin.jvm.internal.DefaultConstructorMarker r13) {
            r6 = this;
            r13 = r12 & 2
            if (r13 == 0) goto La
            androidx.compose.ui.text.font.PlatformResolveInterceptor$Companion r8 = androidx.compose.ui.text.font.PlatformResolveInterceptor.Companion
            androidx.compose.ui.text.font.PlatformResolveInterceptor r8 = r8.getDefault$ui_text_release()
        La:
            r2 = r8
            r8 = r12 & 4
            if (r8 == 0) goto L13
            androidx.compose.ui.text.font.TypefaceRequestCache r9 = androidx.compose.ui.text.font.FontFamilyResolverKt.getGlobalTypefaceRequestCache()
        L13:
            r3 = r9
            r8 = r12 & 8
            if (r8 == 0) goto L23
            androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter r10 = new androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter
            androidx.compose.ui.text.font.AsyncTypefaceCache r8 = androidx.compose.ui.text.font.FontFamilyResolverKt.getGlobalAsyncTypefaceCache()
            r9 = 0
            r13 = 2
            r10.<init>(r8, r9, r13, r9)
        L23:
            r4 = r10
            r8 = r12 & 16
            if (r8 == 0) goto L2d
            androidx.compose.ui.text.font.PlatformFontFamilyTypefaceAdapter r11 = new androidx.compose.ui.text.font.PlatformFontFamilyTypefaceAdapter
            r11.<init>()
        L2d:
            r5 = r11
            r0 = r6
            r1 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function1 access$getCreateDefaultTypeface$p(androidx.compose.ui.text.font.FontFamilyResolverImpl r0) {
            kotlin.jvm.functions.Function1<androidx.compose.ui.text.font.TypefaceRequest, java.lang.Object> r0 = r0.createDefaultTypeface
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter access$getFontListFontFamilyTypefaceAdapter$p(androidx.compose.ui.text.font.FontFamilyResolverImpl r0) {
            androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter r0 = r0.fontListFontFamilyTypefaceAdapter
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.text.font.PlatformFontFamilyTypefaceAdapter access$getPlatformFamilyTypefaceAdapter$p(androidx.compose.ui.text.font.FontFamilyResolverImpl r0) {
            androidx.compose.ui.text.font.PlatformFontFamilyTypefaceAdapter r0 = r0.platformFamilyTypefaceAdapter
            return r0
    }

    public static final /* synthetic */ androidx.compose.runtime.State access$resolve(androidx.compose.ui.text.font.FontFamilyResolverImpl r0, androidx.compose.ui.text.font.TypefaceRequest r1) {
            androidx.compose.runtime.State r0 = r0.resolve(r1)
            return r0
    }

    private final androidx.compose.runtime.State<java.lang.Object> resolve(androidx.compose.ui.text.font.TypefaceRequest r3) {
            r2 = this;
            androidx.compose.ui.text.font.TypefaceRequestCache r0 = r2.typefaceRequestCache
            androidx.compose.ui.text.font.FontFamilyResolverImpl$resolve$result$1 r1 = new androidx.compose.ui.text.font.FontFamilyResolverImpl$resolve$result$1
            r1.<init>(r2, r3)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.runtime.State r3 = r0.runCached(r3, r1)
            return r3
    }

    public final androidx.compose.ui.text.font.PlatformFontLoader getPlatformFontLoader$ui_text_release() {
            r1 = this;
            androidx.compose.ui.text.font.PlatformFontLoader r0 = r1.platformFontLoader
            return r0
    }

    @Override // androidx.compose.ui.text.font.FontFamily.Resolver
    public java.lang.Object preload(androidx.compose.ui.text.font.FontFamily r17, kotlin.coroutines.Continuation<? super kotlin.Unit> r18) {
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r18
            boolean r3 = r2 instanceof androidx.compose.ui.text.font.FontFamilyResolverImpl$preload$1
            if (r3 == 0) goto L1a
            r3 = r2
            androidx.compose.ui.text.font.FontFamilyResolverImpl$preload$1 r3 = (androidx.compose.ui.text.font.FontFamilyResolverImpl$preload$1) r3
            int r4 = r3.label
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r4 & r5
            if (r4 == 0) goto L1a
            int r2 = r3.label
            int r2 = r2 - r5
            r3.label = r2
            goto L1f
        L1a:
            androidx.compose.ui.text.font.FontFamilyResolverImpl$preload$1 r3 = new androidx.compose.ui.text.font.FontFamilyResolverImpl$preload$1
            r3.<init>(r0, r2)
        L1f:
            java.lang.Object r2 = r3.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r5 = r3.label
            r6 = 1
            if (r5 == 0) goto L40
            if (r5 != r6) goto L38
            java.lang.Object r1 = r3.L$1
            androidx.compose.ui.text.font.FontFamily r1 = (androidx.compose.ui.text.font.FontFamily) r1
            java.lang.Object r3 = r3.L$0
            androidx.compose.ui.text.font.FontFamilyResolverImpl r3 = (androidx.compose.ui.text.font.FontFamilyResolverImpl) r3
            kotlin.ResultKt.throwOnFailure(r2)
            goto L5c
        L38:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L40:
            kotlin.ResultKt.throwOnFailure(r2)
            boolean r2 = r1 instanceof androidx.compose.ui.text.font.FontListFontFamily
            if (r2 != 0) goto L4a
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
        L4a:
            androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter r2 = r0.fontListFontFamilyTypefaceAdapter
            androidx.compose.ui.text.font.PlatformFontLoader r5 = r0.platformFontLoader
            r3.L$0 = r0
            r3.L$1 = r1
            r3.label = r6
            java.lang.Object r2 = r2.preload(r1, r5, r3)
            if (r2 != r4) goto L5b
            return r4
        L5b:
            r3 = r0
        L5c:
            r2 = r1
            androidx.compose.ui.text.font.FontListFontFamily r2 = (androidx.compose.ui.text.font.FontListFontFamily) r2
            java.util.List r2 = r2.getFonts()
            java.util.ArrayList r4 = new java.util.ArrayList
            int r5 = r2.size()
            r4.<init>(r5)
            int r5 = r2.size()
            r6 = 0
        L71:
            if (r6 >= r5) goto Lb3
            java.lang.Object r7 = r2.get(r6)
            r8 = r4
            java.util.Collection r8 = (java.util.Collection) r8
            androidx.compose.ui.text.font.Font r7 = (androidx.compose.ui.text.font.Font) r7
            androidx.compose.ui.text.font.TypefaceRequest r15 = new androidx.compose.ui.text.font.TypefaceRequest
            androidx.compose.ui.text.font.PlatformResolveInterceptor r9 = r3.platformResolveInterceptor
            androidx.compose.ui.text.font.FontFamily r10 = r9.interceptFontFamily(r1)
            androidx.compose.ui.text.font.PlatformResolveInterceptor r9 = r3.platformResolveInterceptor
            androidx.compose.ui.text.font.FontWeight r11 = r7.getWeight()
            androidx.compose.ui.text.font.FontWeight r11 = r9.interceptFontWeight(r11)
            androidx.compose.ui.text.font.PlatformResolveInterceptor r9 = r3.platformResolveInterceptor
            int r7 = r7.mo5849getStyle_LCdwA()
            int r12 = r9.m5919interceptFontStyleT2F_aPo(r7)
            androidx.compose.ui.text.font.FontSynthesis$Companion r7 = androidx.compose.ui.text.font.FontSynthesis.Companion
            int r13 = r7.m5911getAllGVVA2EU()
            androidx.compose.ui.text.font.PlatformFontLoader r7 = r3.platformFontLoader
            java.lang.Object r14 = r7.getCacheKey()
            r7 = 0
            r9 = r15
            r0 = r15
            r15 = r7
            r9.<init>(r10, r11, r12, r13, r14, r15)
            r8.add(r0)
            int r6 = r6 + 1
            r0 = r16
            goto L71
        Lb3:
            java.util.List r4 = (java.util.List) r4
            androidx.compose.ui.text.font.TypefaceRequestCache r0 = r3.typefaceRequestCache
            androidx.compose.ui.text.font.FontFamilyResolverImpl$preload$2 r1 = new androidx.compose.ui.text.font.FontFamilyResolverImpl$preload$2
            r1.<init>(r3)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r0.preWarmCache(r4, r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
    }

    @Override // androidx.compose.ui.text.font.FontFamily.Resolver
    /* renamed from: resolve-DPcqOEQ */
    public androidx.compose.runtime.State<java.lang.Object> mo5869resolveDPcqOEQ(androidx.compose.ui.text.font.FontFamily r9, androidx.compose.ui.text.font.FontWeight r10, int r11, int r12) {
            r8 = this;
            androidx.compose.ui.text.font.TypefaceRequest r7 = new androidx.compose.ui.text.font.TypefaceRequest
            androidx.compose.ui.text.font.PlatformResolveInterceptor r0 = r8.platformResolveInterceptor
            androidx.compose.ui.text.font.FontFamily r1 = r0.interceptFontFamily(r9)
            androidx.compose.ui.text.font.PlatformResolveInterceptor r9 = r8.platformResolveInterceptor
            androidx.compose.ui.text.font.FontWeight r2 = r9.interceptFontWeight(r10)
            androidx.compose.ui.text.font.PlatformResolveInterceptor r9 = r8.platformResolveInterceptor
            int r3 = r9.m5919interceptFontStyleT2F_aPo(r11)
            androidx.compose.ui.text.font.PlatformResolveInterceptor r9 = r8.platformResolveInterceptor
            int r4 = r9.m5920interceptFontSynthesisMscr08Y(r12)
            androidx.compose.ui.text.font.PlatformFontLoader r9 = r8.platformFontLoader
            java.lang.Object r5 = r9.getCacheKey()
            r6 = 0
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            androidx.compose.runtime.State r9 = r8.resolve(r7)
            return r9
    }
}
