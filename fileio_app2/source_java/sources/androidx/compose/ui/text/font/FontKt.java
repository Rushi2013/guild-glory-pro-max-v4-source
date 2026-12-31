package androidx.compose.ui.text.font;
/* compiled from: Font.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a.\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a8\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0007ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001aB\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\f\u0010\u0012\u001a\u00020\u0013*\u00020\u0001H\u0007\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0014"}, d2 = {"Font", "Landroidx/compose/ui/text/font/Font;", "resId", "", "weight", "Landroidx/compose/ui/text/font/FontWeight;", "style", "Landroidx/compose/ui/text/font/FontStyle;", "Font-RetOiIg", "(ILandroidx/compose/ui/text/font/FontWeight;I)Landroidx/compose/ui/text/font/Font;", "loadingStrategy", "Landroidx/compose/ui/text/font/FontLoadingStrategy;", "Font-YpTlLL0", "(ILandroidx/compose/ui/text/font/FontWeight;II)Landroidx/compose/ui/text/font/Font;", "variationSettings", "Landroidx/compose/ui/text/font/FontVariation$Settings;", "Font-F3nL8kk", "(ILandroidx/compose/ui/text/font/FontWeight;IILandroidx/compose/ui/text/font/FontVariation$Settings;)Landroidx/compose/ui/text/font/Font;", "toFontFamily", "Landroidx/compose/ui/text/font/FontFamily;", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FontKt {
    /* renamed from: Font-F3nL8kk  reason: not valid java name */
    public static final androidx.compose.ui.text.font.Font m5872FontF3nL8kk(int r8, androidx.compose.ui.text.font.FontWeight r9, int r10, int r11, androidx.compose.ui.text.font.FontVariation.Settings r12) {
            androidx.compose.ui.text.font.ResourceFont r7 = new androidx.compose.ui.text.font.ResourceFont
            r6 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r12
            r5 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6)
            androidx.compose.ui.text.font.Font r7 = (androidx.compose.ui.text.font.Font) r7
            return r7
    }

    /* renamed from: Font-F3nL8kk$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.text.font.Font m5873FontF3nL8kk$default(int r0, androidx.compose.ui.text.font.FontWeight r1, int r2, int r3, androidx.compose.ui.text.font.FontVariation.Settings r4, int r5, java.lang.Object r6) {
            r6 = r5 & 2
            if (r6 == 0) goto La
            androidx.compose.ui.text.font.FontWeight$Companion r1 = androidx.compose.ui.text.font.FontWeight.Companion
            androidx.compose.ui.text.font.FontWeight r1 = r1.getNormal()
        La:
            r6 = r5 & 4
            if (r6 == 0) goto L14
            androidx.compose.ui.text.font.FontStyle$Companion r2 = androidx.compose.ui.text.font.FontStyle.Companion
            int r2 = r2.m5901getNormal_LCdwA()
        L14:
            r6 = r5 & 8
            if (r6 == 0) goto L1e
            androidx.compose.ui.text.font.FontLoadingStrategy$Companion r3 = androidx.compose.ui.text.font.FontLoadingStrategy.Companion
            int r3 = r3.m5886getBlockingPKNRLFQ()
        L1e:
            r5 = r5 & 16
            if (r5 == 0) goto L2b
            androidx.compose.ui.text.font.FontVariation r4 = androidx.compose.ui.text.font.FontVariation.INSTANCE
            r5 = 0
            androidx.compose.ui.text.font.FontVariation$Setting[] r5 = new androidx.compose.ui.text.font.FontVariation.Setting[r5]
            androidx.compose.ui.text.font.FontVariation$Settings r4 = r4.m5916Settings6EWAqTQ(r1, r2, r5)
        L2b:
            androidx.compose.ui.text.font.Font r0 = m5872FontF3nL8kk(r0, r1, r2, r3, r4)
            return r0
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility until Compose 1.3.", replaceWith = @kotlin.ReplaceWith(expression = "Font(resId, weight, style)", imports = {}))
    /* renamed from: Font-RetOiIg  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.text.font.Font m5874FontRetOiIg(int r9, androidx.compose.ui.text.font.FontWeight r10, int r11) {
            androidx.compose.ui.text.font.ResourceFont r8 = new androidx.compose.ui.text.font.ResourceFont
            androidx.compose.ui.text.font.FontLoadingStrategy$Companion r0 = androidx.compose.ui.text.font.FontLoadingStrategy.Companion
            int r5 = r0.m5886getBlockingPKNRLFQ()
            r6 = 8
            r7 = 0
            r4 = 0
            r0 = r8
            r1 = r9
            r2 = r10
            r3 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            androidx.compose.ui.text.font.Font r8 = (androidx.compose.ui.text.font.Font) r8
            return r8
    }

    /* renamed from: Font-RetOiIg$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.text.font.Font m5875FontRetOiIg$default(int r0, androidx.compose.ui.text.font.FontWeight r1, int r2, int r3, java.lang.Object r4) {
            r4 = r3 & 2
            if (r4 == 0) goto La
            androidx.compose.ui.text.font.FontWeight$Companion r1 = androidx.compose.ui.text.font.FontWeight.Companion
            androidx.compose.ui.text.font.FontWeight r1 = r1.getNormal()
        La:
            r3 = r3 & 4
            if (r3 == 0) goto L14
            androidx.compose.ui.text.font.FontStyle$Companion r2 = androidx.compose.ui.text.font.FontStyle.Companion
            int r2 = r2.m5901getNormal_LCdwA()
        L14:
            androidx.compose.ui.text.font.Font r0 = m5874FontRetOiIg(r0, r1, r2)
            return r0
    }

    /* renamed from: Font-YpTlLL0  reason: not valid java name */
    public static final androidx.compose.ui.text.font.Font m5876FontYpTlLL0(int r8, androidx.compose.ui.text.font.FontWeight r9, int r10, int r11) {
            androidx.compose.ui.text.font.ResourceFont r7 = new androidx.compose.ui.text.font.ResourceFont
            androidx.compose.ui.text.font.FontVariation$Settings r4 = new androidx.compose.ui.text.font.FontVariation$Settings
            r0 = 0
            androidx.compose.ui.text.font.FontVariation$Setting[] r0 = new androidx.compose.ui.text.font.FontVariation.Setting[r0]
            r4.<init>(r0)
            r6 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r5 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6)
            androidx.compose.ui.text.font.Font r7 = (androidx.compose.ui.text.font.Font) r7
            return r7
    }

    /* renamed from: Font-YpTlLL0$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.text.font.Font m5877FontYpTlLL0$default(int r0, androidx.compose.ui.text.font.FontWeight r1, int r2, int r3, int r4, java.lang.Object r5) {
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
            if (r4 == 0) goto L1e
            androidx.compose.ui.text.font.FontLoadingStrategy$Companion r3 = androidx.compose.ui.text.font.FontLoadingStrategy.Companion
            int r3 = r3.m5886getBlockingPKNRLFQ()
        L1e:
            androidx.compose.ui.text.font.Font r0 = m5876FontYpTlLL0(r0, r1, r2, r3)
            return r0
    }

    public static final androidx.compose.ui.text.font.FontFamily toFontFamily(androidx.compose.ui.text.font.Font r2) {
            r0 = 1
            androidx.compose.ui.text.font.Font[] r0 = new androidx.compose.ui.text.font.Font[r0]
            r1 = 0
            r0[r1] = r2
            androidx.compose.ui.text.font.FontFamily r2 = androidx.compose.ui.text.font.FontFamilyKt.FontFamily(r0)
            return r2
    }
}
