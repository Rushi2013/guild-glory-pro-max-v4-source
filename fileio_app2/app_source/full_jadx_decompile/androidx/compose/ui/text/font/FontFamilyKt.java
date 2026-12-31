package androidx.compose.ui.text.font;
/* compiled from: FontFamily.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007\u001a!\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\"\u00020\u0006H\u0007¢\u0006\u0002\u0010\u0007\u001a\u0016\u0010\u0000\u001a\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0007¨\u0006\t"}, d2 = {"FontFamily", "Landroidx/compose/ui/text/font/FontFamily;", "typeface", "Landroidx/compose/ui/text/font/Typeface;", "fonts", "", "Landroidx/compose/ui/text/font/Font;", "([Landroidx/compose/ui/text/font/Font;)Landroidx/compose/ui/text/font/FontFamily;", "", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FontFamilyKt {
    public static final androidx.compose.ui.text.font.FontFamily FontFamily(androidx.compose.ui.text.font.Typeface r1) {
            androidx.compose.ui.text.font.LoadedFontFamily r0 = new androidx.compose.ui.text.font.LoadedFontFamily
            r0.<init>(r1)
            androidx.compose.ui.text.font.FontFamily r0 = (androidx.compose.ui.text.font.FontFamily) r0
            return r0
    }

    public static final androidx.compose.ui.text.font.FontFamily FontFamily(java.util.List<? extends androidx.compose.ui.text.font.Font> r1) {
            androidx.compose.ui.text.font.FontListFontFamily r0 = new androidx.compose.ui.text.font.FontListFontFamily
            r0.<init>(r1)
            androidx.compose.ui.text.font.FontFamily r0 = (androidx.compose.ui.text.font.FontFamily) r0
            return r0
    }

    public static final androidx.compose.ui.text.font.FontFamily FontFamily(androidx.compose.ui.text.font.Font... r1) {
            androidx.compose.ui.text.font.FontListFontFamily r0 = new androidx.compose.ui.text.font.FontListFontFamily
            java.util.List r1 = kotlin.collections.ArraysKt.asList(r1)
            r0.<init>(r1)
            androidx.compose.ui.text.font.FontFamily r0 = (androidx.compose.ui.text.font.FontFamily) r0
            return r0
    }
}
