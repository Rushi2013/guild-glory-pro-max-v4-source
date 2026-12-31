package androidx.compose.ui.text.font;
/* compiled from: DeviceFontFamilyNameFont.android.kt */
@kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0096\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ\b\u0010\u001b\u001a\u00020\u001cH\u0016R\u0016\u0010\u0002\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u000bR\u001c\u0010\u0006\u001a\u00020\u0007X\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001d"}, d2 = {"Landroidx/compose/ui/text/font/DeviceFontFamilyNameFont;", "Landroidx/compose/ui/text/font/AndroidFont;", "familyName", "Landroidx/compose/ui/text/font/DeviceFontFamilyName;", "weight", "Landroidx/compose/ui/text/font/FontWeight;", "style", "Landroidx/compose/ui/text/font/FontStyle;", "variationSettings", "Landroidx/compose/ui/text/font/FontVariation$Settings;", "(Ljava/lang/String;Landroidx/compose/ui/text/font/FontWeight;ILandroidx/compose/ui/text/font/FontVariation$Settings;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Ljava/lang/String;", "getStyle-_-LCdwA", "()I", "I", "getWeight", "()Landroidx/compose/ui/text/font/FontWeight;", "equals", "", "other", "", "hashCode", "", "loadCached", "Landroid/graphics/Typeface;", "context", "Landroid/content/Context;", "toString", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class DeviceFontFamilyNameFont extends androidx.compose.ui.text.font.AndroidFont {
    private final java.lang.String familyName;
    private final int style;
    private final androidx.compose.ui.text.font.FontWeight weight;

    private DeviceFontFamilyNameFont(java.lang.String r4, androidx.compose.ui.text.font.FontWeight r5, int r6, androidx.compose.ui.text.font.FontVariation.Settings r7) {
            r3 = this;
            androidx.compose.ui.text.font.FontLoadingStrategy$Companion r0 = androidx.compose.ui.text.font.FontLoadingStrategy.Companion
            int r0 = r0.m5887getOptionalLocalPKNRLFQ()
            androidx.compose.ui.text.font.NamedFontLoader r1 = androidx.compose.ui.text.font.NamedFontLoader.INSTANCE
            androidx.compose.ui.text.font.AndroidFont$TypefaceLoader r1 = (androidx.compose.ui.text.font.AndroidFont.TypefaceLoader) r1
            r2 = 0
            r3.<init>(r0, r1, r7, r2)
            r3.familyName = r4
            r3.weight = r5
            r3.style = r6
            return
    }

    public /* synthetic */ DeviceFontFamilyNameFont(java.lang.String r1, androidx.compose.ui.text.font.FontWeight r2, int r3, androidx.compose.ui.text.font.FontVariation.Settings r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4)
            return
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.ui.text.font.DeviceFontFamilyNameFont
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            java.lang.String r1 = r4.familyName
            androidx.compose.ui.text.font.DeviceFontFamilyNameFont r5 = (androidx.compose.ui.text.font.DeviceFontFamilyNameFont) r5
            java.lang.String r3 = r5.familyName
            boolean r1 = androidx.compose.ui.text.font.DeviceFontFamilyName.m5862equalsimpl0(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            androidx.compose.ui.text.font.FontWeight r1 = r4.getWeight()
            androidx.compose.ui.text.font.FontWeight r3 = r5.getWeight()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L26
            return r2
        L26:
            int r1 = r4.mo5849getStyle_LCdwA()
            int r3 = r5.mo5849getStyle_LCdwA()
            boolean r1 = androidx.compose.ui.text.font.FontStyle.m5894equalsimpl0(r1, r3)
            if (r1 != 0) goto L35
            return r2
        L35:
            androidx.compose.ui.text.font.FontVariation$Settings r1 = r4.getVariationSettings()
            androidx.compose.ui.text.font.FontVariation$Settings r5 = r5.getVariationSettings()
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto L44
            return r2
        L44:
            return r0
    }

    @Override // androidx.compose.ui.text.font.Font
    /* renamed from: getStyle-_-LCdwA */
    public int mo5849getStyle_LCdwA() {
            r1 = this;
            int r0 = r1.style
            return r0
    }

    @Override // androidx.compose.ui.text.font.Font
    public androidx.compose.ui.text.font.FontWeight getWeight() {
            r1 = this;
            androidx.compose.ui.text.font.FontWeight r0 = r1.weight
            return r0
    }

    public int hashCode() {
            r2 = this;
            java.lang.String r0 = r2.familyName
            int r0 = androidx.compose.ui.text.font.DeviceFontFamilyName.m5863hashCodeimpl(r0)
            int r0 = r0 * 31
            androidx.compose.ui.text.font.FontWeight r1 = r2.getWeight()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.mo5849getStyle_LCdwA()
            int r1 = androidx.compose.ui.text.font.FontStyle.m5895hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.text.font.FontVariation$Settings r1 = r2.getVariationSettings()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }

    public final android.graphics.Typeface loadCached(android.content.Context r7) {
            r6 = this;
            androidx.compose.ui.text.font.PlatformTypefaces r0 = androidx.compose.ui.text.font.PlatformTypefaces_androidKt.PlatformTypefaces()
            java.lang.String r1 = r6.familyName
            androidx.compose.ui.text.font.FontWeight r2 = r6.getWeight()
            int r3 = r6.mo5849getStyle_LCdwA()
            androidx.compose.ui.text.font.FontVariation$Settings r4 = r6.getVariationSettings()
            r5 = r7
            android.graphics.Typeface r7 = r0.mo5923optionalOnDeviceFontFamilyByName78DK7lM(r1, r2, r3, r4, r5)
            return r7
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Font(familyName=\""
            r0.<init>(r1)
            java.lang.String r1 = r2.familyName
            java.lang.String r1 = androidx.compose.ui.text.font.DeviceFontFamilyName.m5864toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "\", weight="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.ui.text.font.FontWeight r1 = r2.getWeight()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", style="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.mo5849getStyle_LCdwA()
            java.lang.String r1 = androidx.compose.ui.text.font.FontStyle.m5896toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
