package androidx.compose.ui.text.font;
/* compiled from: PlatformTypefaces.android.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J.\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ\"\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ*\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J,\u0010\u0015\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\nH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\fJ<\u0010\u001a\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 \u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006!"}, d2 = {"Landroidx/compose/ui/text/font/PlatformTypefacesApi28;", "Landroidx/compose/ui/text/font/PlatformTypefaces;", "()V", "createAndroidTypefaceApi28", "Landroid/graphics/Typeface;", "genericFontFamily", "", "fontWeight", "Landroidx/compose/ui/text/font/FontWeight;", "fontStyle", "Landroidx/compose/ui/text/font/FontStyle;", "createAndroidTypefaceApi28-RetOiIg", "(Ljava/lang/String;Landroidx/compose/ui/text/font/FontWeight;I)Landroid/graphics/Typeface;", "createDefault", "createDefault-FO1MlWM", "(Landroidx/compose/ui/text/font/FontWeight;I)Landroid/graphics/Typeface;", "createNamed", "name", "Landroidx/compose/ui/text/font/GenericFontFamily;", "createNamed-RetOiIg", "(Landroidx/compose/ui/text/font/GenericFontFamily;Landroidx/compose/ui/text/font/FontWeight;I)Landroid/graphics/Typeface;", "loadNamedFromTypefaceCacheOrNull", "familyName", "weight", "style", "loadNamedFromTypefaceCacheOrNull-RetOiIg", "optionalOnDeviceFontFamilyByName", "variationSettings", "Landroidx/compose/ui/text/font/FontVariation$Settings;", "context", "Landroid/content/Context;", "optionalOnDeviceFontFamilyByName-78DK7lM", "(Ljava/lang/String;Landroidx/compose/ui/text/font/FontWeight;ILandroidx/compose/ui/text/font/FontVariation$Settings;Landroid/content/Context;)Landroid/graphics/Typeface;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class PlatformTypefacesApi28 implements androidx.compose.ui.text.font.PlatformTypefaces {
    public PlatformTypefacesApi28() {
            r0 = this;
            r0.<init>()
            return
    }

    /* renamed from: createAndroidTypefaceApi28-RetOiIg  reason: not valid java name */
    private final android.graphics.Typeface m5927createAndroidTypefaceApi28RetOiIg(java.lang.String r2, androidx.compose.ui.text.font.FontWeight r3, int r4) {
            r1 = this;
            androidx.compose.ui.text.font.FontStyle$Companion r0 = androidx.compose.ui.text.font.FontStyle.Companion
            int r0 = r0.m5901getNormal_LCdwA()
            boolean r0 = androidx.compose.ui.text.font.FontStyle.m5894equalsimpl0(r4, r0)
            if (r0 == 0) goto L26
            androidx.compose.ui.text.font.FontWeight$Companion r0 = androidx.compose.ui.text.font.FontWeight.Companion
            androidx.compose.ui.text.font.FontWeight r0 = r0.getNormal()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L26
            r0 = r2
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            if (r0 == 0) goto L23
            int r0 = r0.length()
            if (r0 != 0) goto L26
        L23:
            android.graphics.Typeface r2 = android.graphics.Typeface.DEFAULT
            return r2
        L26:
            if (r2 != 0) goto L2b
            android.graphics.Typeface r2 = android.graphics.Typeface.DEFAULT
            goto L30
        L2b:
            r0 = 0
            android.graphics.Typeface r2 = android.graphics.Typeface.create(r2, r0)
        L30:
            int r3 = r3.getWeight()
            androidx.compose.ui.text.font.FontStyle$Companion r0 = androidx.compose.ui.text.font.FontStyle.Companion
            int r0 = r0.m5900getItalic_LCdwA()
            boolean r4 = androidx.compose.ui.text.font.FontStyle.m5894equalsimpl0(r4, r0)
            android.graphics.Typeface r2 = android.graphics.Typeface.create(r2, r3, r4)
            return r2
    }

    /* renamed from: createAndroidTypefaceApi28-RetOiIg$default  reason: not valid java name */
    static /* synthetic */ android.graphics.Typeface m5928createAndroidTypefaceApi28RetOiIg$default(androidx.compose.ui.text.font.PlatformTypefacesApi28 r0, java.lang.String r1, androidx.compose.ui.text.font.FontWeight r2, int r3, int r4, java.lang.Object r5) {
            r4 = r4 & 1
            if (r4 == 0) goto L5
            r1 = 0
        L5:
            android.graphics.Typeface r0 = r0.m5927createAndroidTypefaceApi28RetOiIg(r1, r2, r3)
            return r0
    }

    /* renamed from: loadNamedFromTypefaceCacheOrNull-RetOiIg  reason: not valid java name */
    private final android.graphics.Typeface m5929loadNamedFromTypefaceCacheOrNullRetOiIg(java.lang.String r6, androidx.compose.ui.text.font.FontWeight r7, int r8) {
            r5 = this;
            r0 = r6
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            r1 = 0
            if (r0 != 0) goto Lb
            return r1
        Lb:
            android.graphics.Typeface r6 = r5.m5927createAndroidTypefaceApi28RetOiIg(r6, r7, r8)
            androidx.compose.ui.text.font.FontStyle$Companion r0 = androidx.compose.ui.text.font.FontStyle.Companion
            int r0 = r0.m5900getItalic_LCdwA()
            boolean r0 = androidx.compose.ui.text.font.FontStyle.m5894equalsimpl0(r8, r0)
            androidx.compose.ui.text.font.TypefaceHelperMethodsApi28 r2 = androidx.compose.ui.text.font.TypefaceHelperMethodsApi28.INSTANCE
            android.graphics.Typeface r3 = android.graphics.Typeface.DEFAULT
            int r4 = r7.getWeight()
            android.graphics.Typeface r0 = r2.create(r3, r4, r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 != 0) goto L36
            android.graphics.Typeface r7 = r5.m5927createAndroidTypefaceApi28RetOiIg(r1, r7, r8)
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r7)
            if (r7 != 0) goto L36
            r1 = r6
        L36:
            return r1
    }

    @Override // androidx.compose.ui.text.font.PlatformTypefaces
    /* renamed from: createDefault-FO1MlWM */
    public android.graphics.Typeface mo5921createDefaultFO1MlWM(androidx.compose.ui.text.font.FontWeight r2, int r3) {
            r1 = this;
            r0 = 0
            android.graphics.Typeface r2 = r1.m5927createAndroidTypefaceApi28RetOiIg(r0, r2, r3)
            return r2
    }

    @Override // androidx.compose.ui.text.font.PlatformTypefaces
    /* renamed from: createNamed-RetOiIg */
    public android.graphics.Typeface mo5922createNamedRetOiIg(androidx.compose.ui.text.font.GenericFontFamily r1, androidx.compose.ui.text.font.FontWeight r2, int r3) {
            r0 = this;
            java.lang.String r1 = r1.getName()
            android.graphics.Typeface r1 = r0.m5927createAndroidTypefaceApi28RetOiIg(r1, r2, r3)
            return r1
    }

    @Override // androidx.compose.ui.text.font.PlatformTypefaces
    /* renamed from: optionalOnDeviceFontFamilyByName-78DK7lM */
    public android.graphics.Typeface mo5923optionalOnDeviceFontFamilyByName78DK7lM(java.lang.String r2, androidx.compose.ui.text.font.FontWeight r3, int r4, androidx.compose.ui.text.font.FontVariation.Settings r5, android.content.Context r6) {
            r1 = this;
            androidx.compose.ui.text.font.FontFamily$Companion r0 = androidx.compose.ui.text.font.FontFamily.Companion
            androidx.compose.ui.text.font.GenericFontFamily r0 = r0.getSansSerif()
            java.lang.String r0 = r0.getName()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L1b
            androidx.compose.ui.text.font.FontFamily$Companion r2 = androidx.compose.ui.text.font.FontFamily.Companion
            androidx.compose.ui.text.font.GenericFontFamily r2 = r2.getSansSerif()
            android.graphics.Typeface r2 = r1.mo5922createNamedRetOiIg(r2, r3, r4)
            goto L70
        L1b:
            androidx.compose.ui.text.font.FontFamily$Companion r0 = androidx.compose.ui.text.font.FontFamily.Companion
            androidx.compose.ui.text.font.GenericFontFamily r0 = r0.getSerif()
            java.lang.String r0 = r0.getName()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L36
            androidx.compose.ui.text.font.FontFamily$Companion r2 = androidx.compose.ui.text.font.FontFamily.Companion
            androidx.compose.ui.text.font.GenericFontFamily r2 = r2.getSerif()
            android.graphics.Typeface r2 = r1.mo5922createNamedRetOiIg(r2, r3, r4)
            goto L70
        L36:
            androidx.compose.ui.text.font.FontFamily$Companion r0 = androidx.compose.ui.text.font.FontFamily.Companion
            androidx.compose.ui.text.font.GenericFontFamily r0 = r0.getMonospace()
            java.lang.String r0 = r0.getName()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L51
            androidx.compose.ui.text.font.FontFamily$Companion r2 = androidx.compose.ui.text.font.FontFamily.Companion
            androidx.compose.ui.text.font.GenericFontFamily r2 = r2.getMonospace()
            android.graphics.Typeface r2 = r1.mo5922createNamedRetOiIg(r2, r3, r4)
            goto L70
        L51:
            androidx.compose.ui.text.font.FontFamily$Companion r0 = androidx.compose.ui.text.font.FontFamily.Companion
            androidx.compose.ui.text.font.GenericFontFamily r0 = r0.getCursive()
            java.lang.String r0 = r0.getName()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L6c
            androidx.compose.ui.text.font.FontFamily$Companion r2 = androidx.compose.ui.text.font.FontFamily.Companion
            androidx.compose.ui.text.font.GenericFontFamily r2 = r2.getCursive()
            android.graphics.Typeface r2 = r1.mo5922createNamedRetOiIg(r2, r3, r4)
            goto L70
        L6c:
            android.graphics.Typeface r2 = r1.m5929loadNamedFromTypefaceCacheOrNullRetOiIg(r2, r3, r4)
        L70:
            android.graphics.Typeface r2 = androidx.compose.ui.text.font.PlatformTypefaces_androidKt.setFontVariationSettings(r2, r5, r6)
            return r2
    }
}
