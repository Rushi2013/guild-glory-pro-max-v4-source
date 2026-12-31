package androidx.compose.ui.text.font;
/* compiled from: FontFamilyResolver.kt */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"GlobalAsyncTypefaceCache", "Landroidx/compose/ui/text/font/AsyncTypefaceCache;", "getGlobalAsyncTypefaceCache", "()Landroidx/compose/ui/text/font/AsyncTypefaceCache;", "GlobalTypefaceRequestCache", "Landroidx/compose/ui/text/font/TypefaceRequestCache;", "getGlobalTypefaceRequestCache", "()Landroidx/compose/ui/text/font/TypefaceRequestCache;", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FontFamilyResolverKt {
    private static final androidx.compose.ui.text.font.AsyncTypefaceCache GlobalAsyncTypefaceCache = null;
    private static final androidx.compose.ui.text.font.TypefaceRequestCache GlobalTypefaceRequestCache = null;

    static {
            androidx.compose.ui.text.font.TypefaceRequestCache r0 = new androidx.compose.ui.text.font.TypefaceRequestCache
            r0.<init>()
            androidx.compose.ui.text.font.FontFamilyResolverKt.GlobalTypefaceRequestCache = r0
            androidx.compose.ui.text.font.AsyncTypefaceCache r0 = new androidx.compose.ui.text.font.AsyncTypefaceCache
            r0.<init>()
            androidx.compose.ui.text.font.FontFamilyResolverKt.GlobalAsyncTypefaceCache = r0
            return
    }

    public static final androidx.compose.ui.text.font.AsyncTypefaceCache getGlobalAsyncTypefaceCache() {
            androidx.compose.ui.text.font.AsyncTypefaceCache r0 = androidx.compose.ui.text.font.FontFamilyResolverKt.GlobalAsyncTypefaceCache
            return r0
    }

    public static final androidx.compose.ui.text.font.TypefaceRequestCache getGlobalTypefaceRequestCache() {
            androidx.compose.ui.text.font.TypefaceRequestCache r0 = androidx.compose.ui.text.font.FontFamilyResolverKt.GlobalTypefaceRequestCache
            return r0
    }
}
