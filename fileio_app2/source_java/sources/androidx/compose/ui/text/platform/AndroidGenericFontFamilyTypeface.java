package androidx.compose.ui.text.platform;
/* compiled from: AndroidGenericFontFamilyTypeface.android.kt */
@kotlin.Deprecated(message = "This path for preloading loading fonts is not supported.")
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J*\u0010\n\u001a\n \u000b*\u0004\u0018\u00010\t0\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J*\u0010\u0012\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0002\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/text/platform/AndroidGenericFontFamilyTypeface;", "Landroidx/compose/ui/text/platform/AndroidTypeface;", "fontFamily", "Landroidx/compose/ui/text/font/GenericFontFamily;", "(Landroidx/compose/ui/text/font/GenericFontFamily;)V", "Landroidx/compose/ui/text/font/FontFamily;", "getFontFamily", "()Landroidx/compose/ui/text/font/FontFamily;", "nativeTypeface", "Landroid/graphics/Typeface;", "buildStyledTypeface", "kotlin.jvm.PlatformType", "fontWeight", "Landroidx/compose/ui/text/font/FontWeight;", "fontStyle", "Landroidx/compose/ui/text/font/FontStyle;", "buildStyledTypeface-FO1MlWM", "(Landroidx/compose/ui/text/font/FontWeight;I)Landroid/graphics/Typeface;", "getNativeTypeface", "synthesis", "Landroidx/compose/ui/text/font/FontSynthesis;", "getNativeTypeface-PYhJU0U", "(Landroidx/compose/ui/text/font/FontWeight;II)Landroid/graphics/Typeface;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidGenericFontFamilyTypeface implements androidx.compose.ui.text.platform.AndroidTypeface {
    public static final int $stable = 8;
    private final androidx.compose.ui.text.font.FontFamily fontFamily;
    private final android.graphics.Typeface nativeTypeface;

    static {
            return
    }

    public AndroidGenericFontFamilyTypeface(androidx.compose.ui.text.font.GenericFontFamily r2) {
            r1 = this;
            r1.<init>()
            r0 = r2
            androidx.compose.ui.text.font.FontFamily r0 = (androidx.compose.ui.text.font.FontFamily) r0
            r1.fontFamily = r0
            java.lang.String r2 = r2.getName()
            r0 = 0
            android.graphics.Typeface r2 = android.graphics.Typeface.create(r2, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            r1.nativeTypeface = r2
            return
    }

    /* renamed from: buildStyledTypeface-FO1MlWM  reason: not valid java name */
    private final android.graphics.Typeface m6037buildStyledTypefaceFO1MlWM(androidx.compose.ui.text.font.FontWeight r4, int r5) {
            r3 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 >= r1) goto L11
            android.graphics.Typeface r0 = r3.nativeTypeface
            int r4 = androidx.compose.ui.text.font.AndroidFontUtils_androidKt.m5848getAndroidTypefaceStyleFO1MlWM(r4, r5)
            android.graphics.Typeface r4 = android.graphics.Typeface.create(r0, r4)
            goto L27
        L11:
            androidx.compose.ui.text.font.TypefaceHelperMethodsApi28 r0 = androidx.compose.ui.text.font.TypefaceHelperMethodsApi28.INSTANCE
            android.graphics.Typeface r1 = r3.nativeTypeface
            int r4 = r4.getWeight()
            androidx.compose.ui.text.font.FontStyle$Companion r2 = androidx.compose.ui.text.font.FontStyle.Companion
            int r2 = r2.m5900getItalic_LCdwA()
            boolean r5 = androidx.compose.ui.text.font.FontStyle.m5894equalsimpl0(r5, r2)
            android.graphics.Typeface r4 = r0.create(r1, r4, r5)
        L27:
            return r4
    }

    @Override // androidx.compose.ui.text.font.Typeface
    public androidx.compose.ui.text.font.FontFamily getFontFamily() {
            r1 = this;
            androidx.compose.ui.text.font.FontFamily r0 = r1.fontFamily
            return r0
    }

    @Override // androidx.compose.ui.text.platform.AndroidTypeface
    /* renamed from: getNativeTypeface-PYhJU0U */
    public android.graphics.Typeface mo6036getNativeTypefacePYhJU0U(androidx.compose.ui.text.font.FontWeight r1, int r2, int r3) {
            r0 = this;
            android.graphics.Typeface r1 = r0.m6037buildStyledTypefaceFO1MlWM(r1, r2)
            return r1
    }
}
