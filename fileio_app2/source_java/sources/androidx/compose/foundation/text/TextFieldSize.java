package androidx.compose.foundation.text;
/* compiled from: TextFieldSize.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0001¢\u0006\u0002\u0010\u000bJ\u0015\u0010&\u001a\u00020\u0019H\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b'\u0010\u001cJ.\u0010(\u001a\u00020)2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R&\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0019@BX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\n\u001a\u00020\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006*"}, d2 = {"Landroidx/compose/foundation/text/TextFieldSize;", "", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "density", "Landroidx/compose/ui/unit/Density;", "fontFamilyResolver", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "resolvedStyle", "Landroidx/compose/ui/text/TextStyle;", "typeface", "(Landroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/text/font/FontFamily$Resolver;Landroidx/compose/ui/text/TextStyle;Ljava/lang/Object;)V", "getDensity", "()Landroidx/compose/ui/unit/Density;", "setDensity", "(Landroidx/compose/ui/unit/Density;)V", "getFontFamilyResolver", "()Landroidx/compose/ui/text/font/FontFamily$Resolver;", "setFontFamilyResolver", "(Landroidx/compose/ui/text/font/FontFamily$Resolver;)V", "getLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "setLayoutDirection", "(Landroidx/compose/ui/unit/LayoutDirection;)V", "<set-?>", "Landroidx/compose/ui/unit/IntSize;", "minSize", "getMinSize-YbymL2g", "()J", "J", "getResolvedStyle", "()Landroidx/compose/ui/text/TextStyle;", "setResolvedStyle", "(Landroidx/compose/ui/text/TextStyle;)V", "getTypeface", "()Ljava/lang/Object;", "setTypeface", "(Ljava/lang/Object;)V", "computeMinSize", "computeMinSize-YbymL2g", "update", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class TextFieldSize {
    private androidx.compose.ui.unit.Density density;
    private androidx.compose.ui.text.font.FontFamily.Resolver fontFamilyResolver;
    private androidx.compose.ui.unit.LayoutDirection layoutDirection;
    private long minSize;
    private androidx.compose.ui.text.TextStyle resolvedStyle;
    private java.lang.Object typeface;

    public TextFieldSize(androidx.compose.ui.unit.LayoutDirection r1, androidx.compose.ui.unit.Density r2, androidx.compose.ui.text.font.FontFamily.Resolver r3, androidx.compose.ui.text.TextStyle r4, java.lang.Object r5) {
            r0 = this;
            r0.<init>()
            r0.layoutDirection = r1
            r0.density = r2
            r0.fontFamilyResolver = r3
            r0.resolvedStyle = r4
            r0.typeface = r5
            long r1 = r0.m1085computeMinSizeYbymL2g()
            r0.minSize = r1
            return
    }

    /* renamed from: computeMinSize-YbymL2g  reason: not valid java name */
    private final long m1085computeMinSizeYbymL2g() {
            r7 = this;
            androidx.compose.ui.text.TextStyle r0 = r7.resolvedStyle
            androidx.compose.ui.unit.Density r1 = r7.density
            androidx.compose.ui.text.font.FontFamily$Resolver r2 = r7.fontFamilyResolver
            r5 = 24
            r6 = 0
            r3 = 0
            r4 = 0
            long r0 = androidx.compose.foundation.text.TextFieldDelegateKt.computeSizeForDefaultText$default(r0, r1, r2, r3, r4, r5, r6)
            return r0
    }

    public final androidx.compose.ui.unit.Density getDensity() {
            r1 = this;
            androidx.compose.ui.unit.Density r0 = r1.density
            return r0
    }

    public final androidx.compose.ui.text.font.FontFamily.Resolver getFontFamilyResolver() {
            r1 = this;
            androidx.compose.ui.text.font.FontFamily$Resolver r0 = r1.fontFamilyResolver
            return r0
    }

    public final androidx.compose.ui.unit.LayoutDirection getLayoutDirection() {
            r1 = this;
            androidx.compose.ui.unit.LayoutDirection r0 = r1.layoutDirection
            return r0
    }

    /* renamed from: getMinSize-YbymL2g  reason: not valid java name */
    public final long m1086getMinSizeYbymL2g() {
            r2 = this;
            long r0 = r2.minSize
            return r0
    }

    public final androidx.compose.ui.text.TextStyle getResolvedStyle() {
            r1 = this;
            androidx.compose.ui.text.TextStyle r0 = r1.resolvedStyle
            return r0
    }

    public final java.lang.Object getTypeface() {
            r1 = this;
            java.lang.Object r0 = r1.typeface
            return r0
    }

    public final void setDensity(androidx.compose.ui.unit.Density r1) {
            r0 = this;
            r0.density = r1
            return
    }

    public final void setFontFamilyResolver(androidx.compose.ui.text.font.FontFamily.Resolver r1) {
            r0 = this;
            r0.fontFamilyResolver = r1
            return
    }

    public final void setLayoutDirection(androidx.compose.ui.unit.LayoutDirection r1) {
            r0 = this;
            r0.layoutDirection = r1
            return
    }

    public final void setResolvedStyle(androidx.compose.ui.text.TextStyle r1) {
            r0 = this;
            r0.resolvedStyle = r1
            return
    }

    public final void setTypeface(java.lang.Object r1) {
            r0 = this;
            r0.typeface = r1
            return
    }

    public final void update(androidx.compose.ui.unit.LayoutDirection r2, androidx.compose.ui.unit.Density r3, androidx.compose.ui.text.font.FontFamily.Resolver r4, androidx.compose.ui.text.TextStyle r5, java.lang.Object r6) {
            r1 = this;
            androidx.compose.ui.unit.LayoutDirection r0 = r1.layoutDirection
            if (r2 != r0) goto L24
            androidx.compose.ui.unit.Density r0 = r1.density
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L24
            androidx.compose.ui.text.font.FontFamily$Resolver r0 = r1.fontFamilyResolver
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L24
            androidx.compose.ui.text.TextStyle r0 = r1.resolvedStyle
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 == 0) goto L24
            java.lang.Object r0 = r1.typeface
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 != 0) goto L34
        L24:
            r1.layoutDirection = r2
            r1.density = r3
            r1.fontFamilyResolver = r4
            r1.resolvedStyle = r5
            r1.typeface = r6
            long r2 = r1.m1085computeMinSizeYbymL2g()
            r1.minSize = r2
        L34:
            return
    }
}
