package androidx.compose.ui.text.font;
/* compiled from: DeviceFontFamilyNameFont.android.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010\tJ\u001a\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/text/font/NamedFontLoader;", "Landroidx/compose/ui/text/font/AndroidFont$TypefaceLoader;", "()V", "awaitLoad", "Landroid/graphics/Typeface;", "context", "Landroid/content/Context;", "font", "Landroidx/compose/ui/text/font/AndroidFont;", "(Landroid/content/Context;Landroidx/compose/ui/text/font/AndroidFont;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadBlocking", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class NamedFontLoader implements androidx.compose.ui.text.font.AndroidFont.TypefaceLoader {
    public static final androidx.compose.ui.text.font.NamedFontLoader INSTANCE = null;

    static {
            androidx.compose.ui.text.font.NamedFontLoader r0 = new androidx.compose.ui.text.font.NamedFontLoader
            r0.<init>()
            androidx.compose.ui.text.font.NamedFontLoader.INSTANCE = r0
            return
    }

    private NamedFontLoader() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // androidx.compose.ui.text.font.AndroidFont.TypefaceLoader
    public java.lang.Object awaitLoad(android.content.Context r1, androidx.compose.ui.text.font.AndroidFont r2, kotlin.coroutines.Continuation<? super android.graphics.Typeface> r3) {
            r0 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "All preloaded fonts are optional local."
            r1.<init>(r2)
            throw r1
    }

    @Override // androidx.compose.ui.text.font.AndroidFont.TypefaceLoader
    public android.graphics.Typeface loadBlocking(android.content.Context r3, androidx.compose.ui.text.font.AndroidFont r4) {
            r2 = this;
            boolean r0 = r4 instanceof androidx.compose.ui.text.font.DeviceFontFamilyNameFont
            r1 = 0
            if (r0 == 0) goto L8
            androidx.compose.ui.text.font.DeviceFontFamilyNameFont r4 = (androidx.compose.ui.text.font.DeviceFontFamilyNameFont) r4
            goto L9
        L8:
            r4 = r1
        L9:
            if (r4 == 0) goto Lf
            android.graphics.Typeface r1 = r4.loadCached(r3)
        Lf:
            return r1
    }
}
