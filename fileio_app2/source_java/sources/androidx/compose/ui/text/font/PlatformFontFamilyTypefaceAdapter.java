package androidx.compose.ui.text.font;
/* compiled from: PlatformFontFamilyTypefaceAdapter.android.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002JB\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00100\fH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/text/font/PlatformFontFamilyTypefaceAdapter;", "Landroidx/compose/ui/text/font/FontFamilyTypefaceAdapter;", "()V", "platformTypefaceResolver", "Landroidx/compose/ui/text/font/PlatformTypefaces;", "resolve", "Landroidx/compose/ui/text/font/TypefaceResult;", "typefaceRequest", "Landroidx/compose/ui/text/font/TypefaceRequest;", "platformFontLoader", "Landroidx/compose/ui/text/font/PlatformFontLoader;", "onAsyncCompletion", "Lkotlin/Function1;", "Landroidx/compose/ui/text/font/TypefaceResult$Immutable;", "", "createDefaultTypeface", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PlatformFontFamilyTypefaceAdapter implements androidx.compose.ui.text.font.FontFamilyTypefaceAdapter {
    public static final int $stable = 8;
    private final androidx.compose.ui.text.font.PlatformTypefaces platformTypefaceResolver;

    static {
            return
    }

    public PlatformFontFamilyTypefaceAdapter() {
            r1 = this;
            r1.<init>()
            androidx.compose.ui.text.font.PlatformTypefaces r0 = androidx.compose.ui.text.font.PlatformTypefaces_androidKt.PlatformTypefaces()
            r1.platformTypefaceResolver = r0
            return
    }

    @Override // androidx.compose.ui.text.font.FontFamilyTypefaceAdapter
    public androidx.compose.ui.text.font.TypefaceResult resolve(androidx.compose.ui.text.font.TypefaceRequest r2, androidx.compose.ui.text.font.PlatformFontLoader r3, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.font.TypefaceResult.Immutable, kotlin.Unit> r4, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.font.TypefaceRequest, ? extends java.lang.Object> r5) {
            r1 = this;
            androidx.compose.ui.text.font.FontFamily r3 = r2.getFontFamily()
            if (r3 != 0) goto L8
            r4 = 1
            goto La
        L8:
            boolean r4 = r3 instanceof androidx.compose.ui.text.font.DefaultFontFamily
        La:
            r5 = 0
            if (r4 == 0) goto L1c
            androidx.compose.ui.text.font.PlatformTypefaces r3 = r1.platformTypefaceResolver
            androidx.compose.ui.text.font.FontWeight r4 = r2.getFontWeight()
            int r2 = r2.m5939getFontStyle_LCdwA()
            android.graphics.Typeface r2 = r3.mo5921createDefaultFO1MlWM(r4, r2)
            goto L5a
        L1c:
            boolean r4 = r3 instanceof androidx.compose.ui.text.font.GenericFontFamily
            if (r4 == 0) goto L35
            androidx.compose.ui.text.font.PlatformTypefaces r3 = r1.platformTypefaceResolver
            androidx.compose.ui.text.font.FontFamily r4 = r2.getFontFamily()
            androidx.compose.ui.text.font.GenericFontFamily r4 = (androidx.compose.ui.text.font.GenericFontFamily) r4
            androidx.compose.ui.text.font.FontWeight r0 = r2.getFontWeight()
            int r2 = r2.m5939getFontStyle_LCdwA()
            android.graphics.Typeface r2 = r3.mo5922createNamedRetOiIg(r4, r0, r2)
            goto L5a
        L35:
            boolean r3 = r3 instanceof androidx.compose.ui.text.font.LoadedFontFamily
            if (r3 == 0) goto L64
            androidx.compose.ui.text.font.FontFamily r3 = r2.getFontFamily()
            androidx.compose.ui.text.font.LoadedFontFamily r3 = (androidx.compose.ui.text.font.LoadedFontFamily) r3
            androidx.compose.ui.text.font.Typeface r3 = r3.getTypeface()
            java.lang.String r4 = "null cannot be cast to non-null type androidx.compose.ui.text.platform.AndroidTypeface"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r4)
            androidx.compose.ui.text.platform.AndroidTypeface r3 = (androidx.compose.ui.text.platform.AndroidTypeface) r3
            androidx.compose.ui.text.font.FontWeight r4 = r2.getFontWeight()
            int r0 = r2.m5939getFontStyle_LCdwA()
            int r2 = r2.m5940getFontSynthesisGVVA2EU()
            android.graphics.Typeface r2 = r3.mo6036getNativeTypefacePYhJU0U(r4, r0, r2)
        L5a:
            androidx.compose.ui.text.font.TypefaceResult$Immutable r3 = new androidx.compose.ui.text.font.TypefaceResult$Immutable
            r4 = 0
            r0 = 2
            r3.<init>(r2, r4, r0, r5)
            androidx.compose.ui.text.font.TypefaceResult r3 = (androidx.compose.ui.text.font.TypefaceResult) r3
            return r3
        L64:
            return r5
    }
}
