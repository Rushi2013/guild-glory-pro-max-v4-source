package androidx.compose.ui.text.font;
/* compiled from: PlatformTypefaces.android.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\b\u0010\u0000\u001a\u00020\u0001H\u0000\u001a\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0001\u001a \u0010\u0007\u001a\u0004\u0018\u00010\b*\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0001¨\u0006\r"}, d2 = {"PlatformTypefaces", "Landroidx/compose/ui/text/font/PlatformTypefaces;", "getWeightSuffixForFallbackFamilyName", "", "name", "fontWeight", "Landroidx/compose/ui/text/font/FontWeight;", "setFontVariationSettings", "Landroid/graphics/Typeface;", "variationSettings", "Landroidx/compose/ui/text/font/FontVariation$Settings;", "context", "Landroid/content/Context;", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PlatformTypefaces_androidKt {
    public static final androidx.compose.ui.text.font.PlatformTypefaces PlatformTypefaces() {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 < r1) goto Le
            androidx.compose.ui.text.font.PlatformTypefacesApi28 r0 = new androidx.compose.ui.text.font.PlatformTypefacesApi28
            r0.<init>()
            androidx.compose.ui.text.font.PlatformTypefaces r0 = (androidx.compose.ui.text.font.PlatformTypefaces) r0
            goto L15
        Le:
            androidx.compose.ui.text.font.PlatformTypefacesApi r0 = new androidx.compose.ui.text.font.PlatformTypefacesApi
            r0.<init>()
            androidx.compose.ui.text.font.PlatformTypefaces r0 = (androidx.compose.ui.text.font.PlatformTypefaces) r0
        L15:
            return r0
    }

    public static final java.lang.String getWeightSuffixForFallbackFamilyName(java.lang.String r2, androidx.compose.ui.text.font.FontWeight r3) {
            int r3 = r3.getWeight()
            int r3 = r3 / 100
            r0 = 2
            if (r3 < 0) goto L1f
            if (r3 >= r0) goto L1f
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.StringBuilder r2 = r3.append(r2)
            java.lang.String r3 = "-thin"
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            goto L73
        L1f:
            r1 = 4
            if (r0 > r3) goto L38
            if (r3 >= r1) goto L38
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.StringBuilder r2 = r3.append(r2)
            java.lang.String r3 = "-light"
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            goto L73
        L38:
            if (r3 != r1) goto L3b
            goto L73
        L3b:
            r0 = 5
            if (r3 != r0) goto L52
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.StringBuilder r2 = r3.append(r2)
            java.lang.String r3 = "-medium"
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            goto L73
        L52:
            r0 = 6
            r1 = 8
            if (r0 > r3) goto L5a
            if (r3 >= r1) goto L5a
            goto L73
        L5a:
            if (r1 > r3) goto L73
            r0 = 11
            if (r3 >= r0) goto L73
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.StringBuilder r2 = r3.append(r2)
            java.lang.String r3 = "-black"
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
        L73:
            return r2
    }

    public static final android.graphics.Typeface setFontVariationSettings(android.graphics.Typeface r2, androidx.compose.ui.text.font.FontVariation.Settings r3, android.content.Context r4) {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 26
            if (r0 < r1) goto Lc
            androidx.compose.ui.text.font.TypefaceCompatApi26 r0 = androidx.compose.ui.text.font.TypefaceCompatApi26.INSTANCE
            android.graphics.Typeface r2 = r0.setFontVariationSettings(r2, r3, r4)
        Lc:
            return r2
    }
}
