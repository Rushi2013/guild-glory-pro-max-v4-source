package androidx.compose.ui.text.font;
/* compiled from: DeviceFontFamilyNameFont.android.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a6\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\f"}, d2 = {"Font", "Landroidx/compose/ui/text/font/Font;", "familyName", "Landroidx/compose/ui/text/font/DeviceFontFamilyName;", "weight", "Landroidx/compose/ui/text/font/FontWeight;", "style", "Landroidx/compose/ui/text/font/FontStyle;", "variationSettings", "Landroidx/compose/ui/text/font/FontVariation$Settings;", "Font-vxs03AY", "(Ljava/lang/String;Landroidx/compose/ui/text/font/FontWeight;ILandroidx/compose/ui/text/font/FontVariation$Settings;)Landroidx/compose/ui/text/font/Font;", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DeviceFontFamilyNameFontKt {
    /* renamed from: Font-vxs03AY  reason: not valid java name */
    public static final androidx.compose.ui.text.font.Font m5866Fontvxs03AY(java.lang.String r7, androidx.compose.ui.text.font.FontWeight r8, int r9, androidx.compose.ui.text.font.FontVariation.Settings r10) {
            androidx.compose.ui.text.font.DeviceFontFamilyNameFont r6 = new androidx.compose.ui.text.font.DeviceFontFamilyNameFont
            r5 = 0
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            androidx.compose.ui.text.font.Font r6 = (androidx.compose.ui.text.font.Font) r6
            return r6
    }

    /* renamed from: Font-vxs03AY$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.text.font.Font m5867Fontvxs03AY$default(java.lang.String r0, androidx.compose.ui.text.font.FontWeight r1, int r2, androidx.compose.ui.text.font.FontVariation.Settings r3, int r4, java.lang.Object r5) {
            r5 = r4 & 2
            if (r5 == 0) goto La
            androidx.compose.ui.text.font.FontWeight$Companion r1 = androidx.compose.ui.text.font.FontWeight.Companion
            androidx.compose.ui.text.font.FontWeight r1 = r1.getNormal()
        La:
            r5 = r4 & 4
            if (r5 == 0) goto L14
            androidx.compose.ui.text.font.FontStyle$Companion r2 = androidx.compose.ui.text.font.FontStyle.Companion
            int r2 = r2.m5901getNormal_LCdwA()
        L14:
            r4 = r4 & 8
            if (r4 == 0) goto L20
            androidx.compose.ui.text.font.FontVariation$Settings r3 = new androidx.compose.ui.text.font.FontVariation$Settings
            r4 = 0
            androidx.compose.ui.text.font.FontVariation$Setting[] r4 = new androidx.compose.ui.text.font.FontVariation.Setting[r4]
            r3.<init>(r4)
        L20:
            androidx.compose.ui.text.font.Font r0 = m5866Fontvxs03AY(r0, r1, r2, r3)
            return r0
    }
}
