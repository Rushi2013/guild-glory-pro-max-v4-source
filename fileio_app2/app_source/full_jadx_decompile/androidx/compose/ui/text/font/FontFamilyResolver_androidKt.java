package androidx.compose.ui.text.font;
/* compiled from: FontFamilyResolver.android.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005\u001a\u0010\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007\u001aD\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b*\u00020\u00012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0014"}, d2 = {"createFontFamilyResolver", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "context", "Landroid/content/Context;", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "emptyCacheFontFamilyResolver", "resolveAsTypeface", "Landroidx/compose/runtime/State;", "Landroid/graphics/Typeface;", "fontFamily", "Landroidx/compose/ui/text/font/FontFamily;", "fontWeight", "Landroidx/compose/ui/text/font/FontWeight;", "fontStyle", "Landroidx/compose/ui/text/font/FontStyle;", "fontSynthesis", "Landroidx/compose/ui/text/font/FontSynthesis;", "resolveAsTypeface-Wqqsr6A", "(Landroidx/compose/ui/text/font/FontFamily$Resolver;Landroidx/compose/ui/text/font/FontFamily;Landroidx/compose/ui/text/font/FontWeight;II)Landroidx/compose/runtime/State;", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FontFamilyResolver_androidKt {
    public static final androidx.compose.ui.text.font.FontFamily.Resolver createFontFamilyResolver(android.content.Context r9) {
            androidx.compose.ui.text.font.FontFamilyResolverImpl r8 = new androidx.compose.ui.text.font.FontFamilyResolverImpl
            androidx.compose.ui.text.font.AndroidFontLoader r0 = new androidx.compose.ui.text.font.AndroidFontLoader
            r0.<init>(r9)
            r1 = r0
            androidx.compose.ui.text.font.PlatformFontLoader r1 = (androidx.compose.ui.text.font.PlatformFontLoader) r1
            androidx.compose.ui.text.font.AndroidFontResolveInterceptor r9 = androidx.compose.ui.text.font.AndroidFontResolveInterceptor_androidKt.AndroidFontResolveInterceptor(r9)
            r2 = r9
            androidx.compose.ui.text.font.PlatformResolveInterceptor r2 = (androidx.compose.ui.text.font.PlatformResolveInterceptor) r2
            r6 = 28
            r7 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r0 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            androidx.compose.ui.text.font.FontFamily$Resolver r8 = (androidx.compose.ui.text.font.FontFamily.Resolver) r8
            return r8
    }

    public static final androidx.compose.ui.text.font.FontFamily.Resolver createFontFamilyResolver(android.content.Context r9, kotlin.coroutines.CoroutineContext r10) {
            androidx.compose.ui.text.font.FontFamilyResolverImpl r8 = new androidx.compose.ui.text.font.FontFamilyResolverImpl
            androidx.compose.ui.text.font.AndroidFontLoader r0 = new androidx.compose.ui.text.font.AndroidFontLoader
            r0.<init>(r9)
            r1 = r0
            androidx.compose.ui.text.font.PlatformFontLoader r1 = (androidx.compose.ui.text.font.PlatformFontLoader) r1
            androidx.compose.ui.text.font.AndroidFontResolveInterceptor r9 = androidx.compose.ui.text.font.AndroidFontResolveInterceptor_androidKt.AndroidFontResolveInterceptor(r9)
            r2 = r9
            androidx.compose.ui.text.font.PlatformResolveInterceptor r2 = (androidx.compose.ui.text.font.PlatformResolveInterceptor) r2
            androidx.compose.ui.text.font.TypefaceRequestCache r3 = androidx.compose.ui.text.font.FontFamilyResolverKt.getGlobalTypefaceRequestCache()
            androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter r4 = new androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter
            androidx.compose.ui.text.font.AsyncTypefaceCache r9 = androidx.compose.ui.text.font.FontFamilyResolverKt.getGlobalAsyncTypefaceCache()
            r4.<init>(r9, r10)
            r6 = 16
            r7 = 0
            r5 = 0
            r0 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            androidx.compose.ui.text.font.FontFamily$Resolver r8 = (androidx.compose.ui.text.font.FontFamily.Resolver) r8
            return r8
    }

    public static final androidx.compose.ui.text.font.FontFamily.Resolver emptyCacheFontFamilyResolver(android.content.Context r9) {
            androidx.compose.ui.text.font.FontFamilyResolverImpl r8 = new androidx.compose.ui.text.font.FontFamilyResolverImpl
            androidx.compose.ui.text.font.AndroidFontLoader r0 = new androidx.compose.ui.text.font.AndroidFontLoader
            r0.<init>(r9)
            r1 = r0
            androidx.compose.ui.text.font.PlatformFontLoader r1 = (androidx.compose.ui.text.font.PlatformFontLoader) r1
            androidx.compose.ui.text.font.TypefaceRequestCache r3 = new androidx.compose.ui.text.font.TypefaceRequestCache
            r3.<init>()
            androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter r4 = new androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter
            androidx.compose.ui.text.font.AsyncTypefaceCache r9 = new androidx.compose.ui.text.font.AsyncTypefaceCache
            r9.<init>()
            r0 = 0
            r2 = 2
            r4.<init>(r9, r0, r2, r0)
            r6 = 18
            r7 = 0
            r2 = 0
            r5 = 0
            r0 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            androidx.compose.ui.text.font.FontFamily$Resolver r8 = (androidx.compose.ui.text.font.FontFamily.Resolver) r8
            return r8
    }

    /* renamed from: resolveAsTypeface-Wqqsr6A  reason: not valid java name */
    public static final androidx.compose.runtime.State<android.graphics.Typeface> m5870resolveAsTypefaceWqqsr6A(androidx.compose.ui.text.font.FontFamily.Resolver r0, androidx.compose.ui.text.font.FontFamily r1, androidx.compose.ui.text.font.FontWeight r2, int r3, int r4) {
            androidx.compose.runtime.State r0 = r0.mo5869resolveDPcqOEQ(r1, r2, r3, r4)
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.State<android.graphics.Typeface>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            return r0
    }

    /* renamed from: resolveAsTypeface-Wqqsr6A$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.runtime.State m5871resolveAsTypefaceWqqsr6A$default(androidx.compose.ui.text.font.FontFamily.Resolver r0, androidx.compose.ui.text.font.FontFamily r1, androidx.compose.ui.text.font.FontWeight r2, int r3, int r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            if (r6 == 0) goto L5
            r1 = 0
        L5:
            r6 = r5 & 2
            if (r6 == 0) goto Lf
            androidx.compose.ui.text.font.FontWeight$Companion r2 = androidx.compose.ui.text.font.FontWeight.Companion
            androidx.compose.ui.text.font.FontWeight r2 = r2.getNormal()
        Lf:
            r6 = r5 & 4
            if (r6 == 0) goto L19
            androidx.compose.ui.text.font.FontStyle$Companion r3 = androidx.compose.ui.text.font.FontStyle.Companion
            int r3 = r3.m5901getNormal_LCdwA()
        L19:
            r5 = r5 & 8
            if (r5 == 0) goto L23
            androidx.compose.ui.text.font.FontSynthesis$Companion r4 = androidx.compose.ui.text.font.FontSynthesis.Companion
            int r4 = r4.m5911getAllGVVA2EU()
        L23:
            androidx.compose.runtime.State r0 = m5870resolveAsTypefaceWqqsr6A(r0, r1, r2, r3, r4)
            return r0
    }
}
