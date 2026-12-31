package androidx.compose.ui.text.font;
/* compiled from: FontListFontFamilyTypefaceAdapter.kt */
@kotlin.Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u000fJB\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000e2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\n0\u00162\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00190\u0016H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Landroidx/compose/ui/text/font/FontListFontFamilyTypefaceAdapter;", "Landroidx/compose/ui/text/font/FontFamilyTypefaceAdapter;", "asyncTypefaceCache", "Landroidx/compose/ui/text/font/AsyncTypefaceCache;", "injectedContext", "Lkotlin/coroutines/CoroutineContext;", "(Landroidx/compose/ui/text/font/AsyncTypefaceCache;Lkotlin/coroutines/CoroutineContext;)V", "asyncLoadScope", "Lkotlinx/coroutines/CoroutineScope;", "preload", "", "family", "Landroidx/compose/ui/text/font/FontFamily;", "resourceLoader", "Landroidx/compose/ui/text/font/PlatformFontLoader;", "(Landroidx/compose/ui/text/font/FontFamily;Landroidx/compose/ui/text/font/PlatformFontLoader;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resolve", "Landroidx/compose/ui/text/font/TypefaceResult;", "typefaceRequest", "Landroidx/compose/ui/text/font/TypefaceRequest;", "platformFontLoader", "onAsyncCompletion", "Lkotlin/Function1;", "Landroidx/compose/ui/text/font/TypefaceResult$Immutable;", "createDefaultTypeface", "", "Companion", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FontListFontFamilyTypefaceAdapter implements androidx.compose.ui.text.font.FontFamilyTypefaceAdapter {
    public static final int $stable = 0;
    public static final androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter.Companion Companion = null;
    private static final kotlinx.coroutines.CoroutineExceptionHandler DropExceptionHandler = null;
    private static final androidx.compose.ui.text.font.FontMatcher fontMatcher = null;
    private kotlinx.coroutines.CoroutineScope asyncLoadScope;
    private final androidx.compose.ui.text.font.AsyncTypefaceCache asyncTypefaceCache;

    /* compiled from: FontListFontFamilyTypefaceAdapter.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/text/font/FontListFontFamilyTypefaceAdapter$Companion;", "", "()V", "DropExceptionHandler", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "getDropExceptionHandler", "()Lkotlinx/coroutines/CoroutineExceptionHandler;", "fontMatcher", "Landroidx/compose/ui/text/font/FontMatcher;", "getFontMatcher", "()Landroidx/compose/ui/text/font/FontMatcher;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final kotlinx.coroutines.CoroutineExceptionHandler getDropExceptionHandler() {
                r1 = this;
                kotlinx.coroutines.CoroutineExceptionHandler r0 = androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter.access$getDropExceptionHandler$cp()
                return r0
        }

        public final androidx.compose.ui.text.font.FontMatcher getFontMatcher() {
                r1 = this;
                androidx.compose.ui.text.font.FontMatcher r0 = androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter.access$getFontMatcher$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$Companion r0 = new androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter.Companion = r0
            r0 = 8
            androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter.$stable = r0
            androidx.compose.ui.text.font.FontMatcher r0 = new androidx.compose.ui.text.font.FontMatcher
            r0.<init>()
            androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter.fontMatcher = r0
            kotlinx.coroutines.CoroutineExceptionHandler$Key r0 = kotlinx.coroutines.CoroutineExceptionHandler.Key
            androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$special$$inlined$CoroutineExceptionHandler$1 r1 = new androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$special$$inlined$CoroutineExceptionHandler$1
            r1.<init>(r0)
            kotlinx.coroutines.CoroutineExceptionHandler r1 = (kotlinx.coroutines.CoroutineExceptionHandler) r1
            androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter.DropExceptionHandler = r1
            return
    }

    public FontListFontFamilyTypefaceAdapter() {
            r2 = this;
            r0 = 0
            r1 = 3
            r2.<init>(r0, r0, r1, r0)
            return
    }

    public FontListFontFamilyTypefaceAdapter(androidx.compose.ui.text.font.AsyncTypefaceCache r2, kotlin.coroutines.CoroutineContext r3) {
            r1 = this;
            r1.<init>()
            r1.asyncTypefaceCache = r2
            kotlinx.coroutines.CoroutineExceptionHandler r2 = androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter.DropExceptionHandler
            kotlinx.coroutines.CoroutineDispatcher r0 = androidx.compose.ui.text.platform.DispatcherKt.getFontCacheManagementDispatcher()
            kotlin.coroutines.CoroutineContext r0 = (kotlin.coroutines.CoroutineContext) r0
            kotlin.coroutines.CoroutineContext r2 = r2.plus(r0)
            kotlin.coroutines.CoroutineContext r2 = r2.plus(r3)
            kotlinx.coroutines.Job$Key r0 = kotlinx.coroutines.Job.Key
            kotlin.coroutines.CoroutineContext$Key r0 = (kotlin.coroutines.CoroutineContext.Key) r0
            kotlin.coroutines.CoroutineContext$Element r3 = r3.get(r0)
            kotlinx.coroutines.Job r3 = (kotlinx.coroutines.Job) r3
            kotlinx.coroutines.CompletableJob r3 = kotlinx.coroutines.SupervisorKt.SupervisorJob(r3)
            kotlin.coroutines.CoroutineContext r3 = (kotlin.coroutines.CoroutineContext) r3
            kotlin.coroutines.CoroutineContext r2 = r2.plus(r3)
            kotlinx.coroutines.CoroutineScope r2 = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(r2)
            r1.asyncLoadScope = r2
            return
    }

    public /* synthetic */ FontListFontFamilyTypefaceAdapter(androidx.compose.ui.text.font.AsyncTypefaceCache r1, kotlin.coroutines.CoroutineContext r2, int r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
            r0 = this;
            r4 = r3 & 1
            if (r4 == 0) goto L9
            androidx.compose.ui.text.font.AsyncTypefaceCache r1 = new androidx.compose.ui.text.font.AsyncTypefaceCache
            r1.<init>()
        L9:
            r3 = r3 & 2
            if (r3 == 0) goto L11
            kotlin.coroutines.EmptyCoroutineContext r2 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            kotlin.coroutines.CoroutineContext r2 = (kotlin.coroutines.CoroutineContext) r2
        L11:
            r0.<init>(r1, r2)
            return
    }

    public static final /* synthetic */ androidx.compose.ui.text.font.AsyncTypefaceCache access$getAsyncTypefaceCache$p(androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter r0) {
            androidx.compose.ui.text.font.AsyncTypefaceCache r0 = r0.asyncTypefaceCache
            return r0
    }

    public static final /* synthetic */ kotlinx.coroutines.CoroutineExceptionHandler access$getDropExceptionHandler$cp() {
            kotlinx.coroutines.CoroutineExceptionHandler r0 = androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter.DropExceptionHandler
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.text.font.FontMatcher access$getFontMatcher$cp() {
            androidx.compose.ui.text.font.FontMatcher r0 = androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter.fontMatcher
            return r0
    }

    public final java.lang.Object preload(androidx.compose.ui.text.font.FontFamily r18, androidx.compose.ui.text.font.PlatformFontLoader r19, kotlin.coroutines.Continuation<? super kotlin.Unit> r20) {
            r17 = this;
            r0 = r17
            r8 = r18
            r9 = r19
            boolean r1 = r8 instanceof androidx.compose.ui.text.font.FontListFontFamily
            if (r1 != 0) goto Ld
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
        Ld:
            r1 = r8
            androidx.compose.ui.text.font.FontListFontFamily r1 = (androidx.compose.ui.text.font.FontListFontFamily) r1
            java.util.List r10 = r1.getFonts()
            java.util.List r1 = r1.getFonts()
            java.util.ArrayList r2 = new java.util.ArrayList
            int r3 = r1.size()
            r2.<init>(r3)
            int r3 = r1.size()
            r4 = 0
            r5 = r4
        L27:
            if (r5 >= r3) goto L49
            java.lang.Object r6 = r1.get(r5)
            r7 = r6
            androidx.compose.ui.text.font.Font r7 = (androidx.compose.ui.text.font.Font) r7
            int r7 = r7.mo5841getLoadingStrategyPKNRLFQ()
            androidx.compose.ui.text.font.FontLoadingStrategy$Companion r11 = androidx.compose.ui.text.font.FontLoadingStrategy.Companion
            int r11 = r11.m5885getAsyncPKNRLFQ()
            boolean r7 = androidx.compose.ui.text.font.FontLoadingStrategy.m5881equalsimpl0(r7, r11)
            if (r7 == 0) goto L46
            r7 = r2
            java.util.Collection r7 = (java.util.Collection) r7
            r7.add(r6)
        L46:
            int r5 = r5 + 1
            goto L27
        L49:
            java.util.List r2 = (java.util.List) r2
            java.util.ArrayList r1 = new java.util.ArrayList
            int r3 = r2.size()
            r1.<init>(r3)
            int r3 = r2.size()
            r5 = r4
        L59:
            if (r5 >= r3) goto L7a
            java.lang.Object r6 = r2.get(r5)
            r7 = r1
            java.util.Collection r7 = (java.util.Collection) r7
            androidx.compose.ui.text.font.Font r6 = (androidx.compose.ui.text.font.Font) r6
            androidx.compose.ui.text.font.FontWeight r11 = r6.getWeight()
            int r6 = r6.mo5849getStyle_LCdwA()
            androidx.compose.ui.text.font.FontStyle r6 = androidx.compose.ui.text.font.FontStyle.m5891boximpl(r6)
            kotlin.Pair r6 = kotlin.TuplesKt.to(r11, r6)
            r7.add(r6)
            int r5 = r5 + 1
            goto L59
        L7a:
            java.util.List r1 = (java.util.List) r1
            java.util.HashSet r2 = new java.util.HashSet
            int r3 = r1.size()
            r2.<init>(r3)
            java.util.ArrayList r3 = new java.util.ArrayList
            int r5 = r1.size()
            r3.<init>(r5)
            int r5 = r1.size()
            r6 = r4
        L93:
            if (r6 >= r5) goto Lab
            java.lang.Object r7 = r1.get(r6)
            r11 = r7
            kotlin.Pair r11 = (kotlin.Pair) r11
            boolean r11 = r2.add(r11)
            if (r11 == 0) goto La8
            r11 = r3
            java.util.Collection r11 = (java.util.Collection) r11
            r11.add(r7)
        La8:
            int r6 = r6 + 1
            goto L93
        Lab:
            r11 = r3
            java.util.List r11 = (java.util.List) r11
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r12 = r1
            java.util.List r12 = (java.util.List) r12
            int r13 = r11.size()
            r14 = r4
        Lbb:
            if (r14 >= r13) goto L10f
            java.lang.Object r1 = r11.get(r14)
            kotlin.Pair r1 = (kotlin.Pair) r1
            java.lang.Object r2 = r1.component1()
            r3 = r2
            androidx.compose.ui.text.font.FontWeight r3 = (androidx.compose.ui.text.font.FontWeight) r3
            java.lang.Object r1 = r1.component2()
            androidx.compose.ui.text.font.FontStyle r1 = (androidx.compose.ui.text.font.FontStyle) r1
            int r4 = r1.m5897unboximpl()
            androidx.compose.ui.text.font.FontMatcher r1 = androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter.fontMatcher
            java.util.List r15 = r1.m5890matchFontRetOiIg(r10, r3, r4)
            androidx.compose.ui.text.font.TypefaceRequest r7 = new androidx.compose.ui.text.font.TypefaceRequest
            androidx.compose.ui.text.font.FontSynthesis$Companion r1 = androidx.compose.ui.text.font.FontSynthesis.Companion
            int r5 = r1.m5911getAllGVVA2EU()
            java.lang.Object r6 = r19.getCacheKey()
            r16 = 0
            r1 = r7
            r2 = r18
            r8 = r7
            r7 = r16
            r1.<init>(r2, r3, r4, r5, r6, r7)
            androidx.compose.ui.text.font.AsyncTypefaceCache r1 = r0.asyncTypefaceCache
            androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$preload$2$1 r2 = androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$preload$2$1.INSTANCE
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            kotlin.Pair r1 = androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapterKt.access$firstImmediatelyAvailable(r15, r8, r1, r9, r2)
            java.lang.Object r1 = r1.component1()
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto L10a
            java.lang.Object r1 = kotlin.collections.CollectionsKt.first(r1)
            r12.add(r1)
        L10a:
            int r14 = r14 + 1
            r8 = r18
            goto Lbb
        L10f:
            androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$preload$3 r1 = new androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$preload$3
            r2 = 0
            r1.<init>(r12, r0, r9, r2)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r2 = r20
            java.lang.Object r1 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r1, r2)
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 != r2) goto L124
            return r1
        L124:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
    }

    @Override // androidx.compose.ui.text.font.FontFamilyTypefaceAdapter
    public androidx.compose.ui.text.font.TypefaceResult resolve(androidx.compose.ui.text.font.TypefaceRequest r16, androidx.compose.ui.text.font.PlatformFontLoader r17, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.font.TypefaceResult.Immutable, kotlin.Unit> r18, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.font.TypefaceRequest, ? extends java.lang.Object> r19) {
            r15 = this;
            r0 = r15
            androidx.compose.ui.text.font.FontFamily r1 = r16.getFontFamily()
            boolean r1 = r1 instanceof androidx.compose.ui.text.font.FontListFontFamily
            r2 = 0
            if (r1 != 0) goto Lb
            return r2
        Lb:
            androidx.compose.ui.text.font.FontMatcher r1 = androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter.fontMatcher
            androidx.compose.ui.text.font.FontFamily r3 = r16.getFontFamily()
            androidx.compose.ui.text.font.FontListFontFamily r3 = (androidx.compose.ui.text.font.FontListFontFamily) r3
            java.util.List r3 = r3.getFonts()
            androidx.compose.ui.text.font.FontWeight r4 = r16.getFontWeight()
            int r5 = r16.m5939getFontStyle_LCdwA()
            java.util.List r1 = r1.m5890matchFontRetOiIg(r3, r4, r5)
            androidx.compose.ui.text.font.AsyncTypefaceCache r3 = r0.asyncTypefaceCache
            r7 = r16
            r10 = r17
            r4 = r19
            kotlin.Pair r1 = androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapterKt.access$firstImmediatelyAvailable(r1, r7, r3, r10, r4)
            java.lang.Object r3 = r1.component1()
            r5 = r3
            java.util.List r5 = (java.util.List) r5
            java.lang.Object r6 = r1.component2()
            if (r5 != 0) goto L46
            androidx.compose.ui.text.font.TypefaceResult$Immutable r1 = new androidx.compose.ui.text.font.TypefaceResult$Immutable
            r3 = 0
            r4 = 2
            r1.<init>(r6, r3, r4, r2)
            androidx.compose.ui.text.font.TypefaceResult r1 = (androidx.compose.ui.text.font.TypefaceResult) r1
            return r1
        L46:
            androidx.compose.ui.text.font.AsyncFontListLoader r1 = new androidx.compose.ui.text.font.AsyncFontListLoader
            androidx.compose.ui.text.font.AsyncTypefaceCache r8 = r0.asyncTypefaceCache
            r4 = r1
            r7 = r16
            r9 = r18
            r10 = r17
            r4.<init>(r5, r6, r7, r8, r9, r10)
            kotlinx.coroutines.CoroutineScope r9 = r0.asyncLoadScope
            kotlinx.coroutines.CoroutineStart r11 = kotlinx.coroutines.CoroutineStart.UNDISPATCHED
            androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$resolve$1 r3 = new androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$resolve$1
            r3.<init>(r1, r2)
            r12 = r3
            kotlin.jvm.functions.Function2 r12 = (kotlin.jvm.functions.Function2) r12
            r13 = 1
            r14 = 0
            r10 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r9, r10, r11, r12, r13, r14)
            androidx.compose.ui.text.font.TypefaceResult$Async r2 = new androidx.compose.ui.text.font.TypefaceResult$Async
            r2.<init>(r1)
            androidx.compose.ui.text.font.TypefaceResult r2 = (androidx.compose.ui.text.font.TypefaceResult) r2
            return r2
    }
}
