package androidx.compose.ui.text.font;
/* compiled from: AndroidTypeface.android.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a6\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00012\u001c\b\u0002\u0010\t\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b\u0018\u00010\nH\u0007\u001a\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\u000e"}, d2 = {"FontFamily", "Landroidx/compose/ui/text/font/FontFamily;", "typeface", "Landroid/graphics/Typeface;", "Typeface", "Landroidx/compose/ui/text/font/Typeface;", "context", "Landroid/content/Context;", "fontFamily", "styles", "", "Lkotlin/Pair;", "Landroidx/compose/ui/text/font/FontWeight;", "Landroidx/compose/ui/text/font/FontStyle;", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidTypeface_androidKt {
    public static final androidx.compose.ui.text.font.FontFamily FontFamily(android.graphics.Typeface r0) {
            androidx.compose.ui.text.font.Typeface r0 = Typeface(r0)
            androidx.compose.ui.text.font.FontFamily r0 = androidx.compose.ui.text.font.FontFamilyKt.FontFamily(r0)
            return r0
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "This API is deprecated with the introduction of async fonts which cannot resolve in this context. To preload fonts, use FontFamily.Resolver.", replaceWith = @kotlin.ReplaceWith(expression = "FontFamily.Resolver.preload(fontFamily, Font.AndroidResourceLoader(context))", imports = {}))
    public static final androidx.compose.ui.text.font.Typeface Typeface(android.content.Context r8, androidx.compose.ui.text.font.FontFamily r9, java.util.List<kotlin.Pair<androidx.compose.ui.text.font.FontWeight, androidx.compose.ui.text.font.FontStyle>> r10) {
            boolean r0 = r9 instanceof androidx.compose.ui.text.font.FontListFontFamily
            if (r0 == 0) goto L16
            androidx.compose.ui.text.platform.AndroidFontListTypeface r0 = new androidx.compose.ui.text.platform.AndroidFontListTypeface
            r2 = r9
            androidx.compose.ui.text.font.FontListFontFamily r2 = (androidx.compose.ui.text.font.FontListFontFamily) r2
            r6 = 8
            r7 = 0
            r5 = 0
            r1 = r0
            r3 = r8
            r4 = r10
            r1.<init>(r2, r3, r4, r5, r6, r7)
            androidx.compose.ui.text.font.Typeface r0 = (androidx.compose.ui.text.font.Typeface) r0
            goto L3c
        L16:
            boolean r8 = r9 instanceof androidx.compose.ui.text.font.GenericFontFamily
            if (r8 == 0) goto L25
            androidx.compose.ui.text.platform.AndroidGenericFontFamilyTypeface r8 = new androidx.compose.ui.text.platform.AndroidGenericFontFamilyTypeface
            androidx.compose.ui.text.font.GenericFontFamily r9 = (androidx.compose.ui.text.font.GenericFontFamily) r9
            r8.<init>(r9)
            r0 = r8
            androidx.compose.ui.text.font.Typeface r0 = (androidx.compose.ui.text.font.Typeface) r0
            goto L3c
        L25:
            boolean r8 = r9 instanceof androidx.compose.ui.text.font.DefaultFontFamily
            if (r8 == 0) goto L32
            androidx.compose.ui.text.platform.AndroidDefaultTypeface r8 = new androidx.compose.ui.text.platform.AndroidDefaultTypeface
            r8.<init>()
            r0 = r8
            androidx.compose.ui.text.font.Typeface r0 = (androidx.compose.ui.text.font.Typeface) r0
            goto L3c
        L32:
            boolean r8 = r9 instanceof androidx.compose.ui.text.font.LoadedFontFamily
            if (r8 == 0) goto L3d
            androidx.compose.ui.text.font.LoadedFontFamily r9 = (androidx.compose.ui.text.font.LoadedFontFamily) r9
            androidx.compose.ui.text.font.Typeface r0 = r9.getTypeface()
        L3c:
            return r0
        L3d:
            kotlin.NoWhenBranchMatchedException r8 = new kotlin.NoWhenBranchMatchedException
            r8.<init>()
            throw r8
    }

    public static final androidx.compose.ui.text.font.Typeface Typeface(android.graphics.Typeface r1) {
            androidx.compose.ui.text.platform.AndroidTypefaceWrapper r0 = new androidx.compose.ui.text.platform.AndroidTypefaceWrapper
            r0.<init>(r1)
            androidx.compose.ui.text.font.Typeface r0 = (androidx.compose.ui.text.font.Typeface) r0
            return r0
    }

    public static /* synthetic */ androidx.compose.ui.text.font.Typeface Typeface$default(android.content.Context r0, androidx.compose.ui.text.font.FontFamily r1, java.util.List r2, int r3, java.lang.Object r4) {
            r3 = r3 & 4
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            androidx.compose.ui.text.font.Typeface r0 = Typeface(r0, r1, r2)
            return r0
    }
}
