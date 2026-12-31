package androidx.compose.foundation.text.modifiers;
/* compiled from: MinLinesConstrainer.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB'\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\"\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u001bH\u0000ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001f"}, d2 = {"Landroidx/compose/foundation/text/modifiers/MinLinesConstrainer;", "", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "inputTextStyle", "Landroidx/compose/ui/text/TextStyle;", "density", "Landroidx/compose/ui/unit/Density;", "fontFamilyResolver", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "(Landroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/text/font/FontFamily$Resolver;)V", "getDensity", "()Landroidx/compose/ui/unit/Density;", "getFontFamilyResolver", "()Landroidx/compose/ui/text/font/FontFamily$Resolver;", "getInputTextStyle", "()Landroidx/compose/ui/text/TextStyle;", "getLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "lineHeightCache", "", "oneLineHeightCache", "resolvedStyle", "coerceMinLines", "Landroidx/compose/ui/unit/Constraints;", "inConstraints", "minLines", "", "coerceMinLines-Oh53vG4$foundation_release", "(JI)J", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MinLinesConstrainer {
    public static final int $stable = 0;
    public static final androidx.compose.foundation.text.modifiers.MinLinesConstrainer.Companion Companion = null;
    private static androidx.compose.foundation.text.modifiers.MinLinesConstrainer last;
    private final androidx.compose.ui.unit.Density density;
    private final androidx.compose.ui.text.font.FontFamily.Resolver fontFamilyResolver;
    private final androidx.compose.ui.text.TextStyle inputTextStyle;
    private final androidx.compose.ui.unit.LayoutDirection layoutDirection;
    private float lineHeightCache;
    private float oneLineHeightCache;
    private final androidx.compose.ui.text.TextStyle resolvedStyle;

    /* compiled from: MinLinesConstrainer.kt */
    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J0\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Landroidx/compose/foundation/text/modifiers/MinLinesConstrainer$Companion;", "", "()V", "last", "Landroidx/compose/foundation/text/modifiers/MinLinesConstrainer;", "from", "minMaxUtil", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "paramStyle", "Landroidx/compose/ui/text/TextStyle;", "density", "Landroidx/compose/ui/unit/Density;", "fontFamilyResolver", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final androidx.compose.foundation.text.modifiers.MinLinesConstrainer from(androidx.compose.foundation.text.modifiers.MinLinesConstrainer r8, androidx.compose.ui.unit.LayoutDirection r9, androidx.compose.ui.text.TextStyle r10, androidx.compose.ui.unit.Density r11, androidx.compose.ui.text.font.FontFamily.Resolver r12) {
                r7 = this;
                if (r8 == 0) goto L29
                androidx.compose.ui.unit.LayoutDirection r0 = r8.getLayoutDirection()
                if (r9 != r0) goto L29
                androidx.compose.ui.text.TextStyle r0 = r8.getInputTextStyle()
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r0)
                if (r0 == 0) goto L29
                float r0 = r11.getDensity()
                androidx.compose.ui.unit.Density r1 = r8.getDensity()
                float r1 = r1.getDensity()
                int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                if (r0 != 0) goto L29
                androidx.compose.ui.text.font.FontFamily$Resolver r0 = r8.getFontFamilyResolver()
                if (r12 != r0) goto L29
                return r8
            L29:
                androidx.compose.foundation.text.modifiers.MinLinesConstrainer r8 = androidx.compose.foundation.text.modifiers.MinLinesConstrainer.access$getLast$cp()
                if (r8 == 0) goto L56
                androidx.compose.ui.unit.LayoutDirection r0 = r8.getLayoutDirection()
                if (r9 != r0) goto L56
                androidx.compose.ui.text.TextStyle r0 = r8.getInputTextStyle()
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r0)
                if (r0 == 0) goto L56
                float r0 = r11.getDensity()
                androidx.compose.ui.unit.Density r1 = r8.getDensity()
                float r1 = r1.getDensity()
                int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                if (r0 != 0) goto L56
                androidx.compose.ui.text.font.FontFamily$Resolver r0 = r8.getFontFamilyResolver()
                if (r12 != r0) goto L56
                return r8
            L56:
                androidx.compose.foundation.text.modifiers.MinLinesConstrainer r8 = new androidx.compose.foundation.text.modifiers.MinLinesConstrainer
                androidx.compose.ui.text.TextStyle r3 = androidx.compose.ui.text.TextStyleKt.resolveDefaults(r10, r9)
                float r10 = r11.getDensity()
                float r11 = r11.getFontScale()
                androidx.compose.ui.unit.Density r4 = androidx.compose.ui.unit.DensityKt.Density(r10, r11)
                r6 = 0
                r1 = r8
                r2 = r9
                r5 = r12
                r1.<init>(r2, r3, r4, r5, r6)
                androidx.compose.foundation.text.modifiers.MinLinesConstrainer$Companion r9 = androidx.compose.foundation.text.modifiers.MinLinesConstrainer.Companion
                androidx.compose.foundation.text.modifiers.MinLinesConstrainer.access$setLast$cp(r8)
                return r8
        }
    }

    static {
            androidx.compose.foundation.text.modifiers.MinLinesConstrainer$Companion r0 = new androidx.compose.foundation.text.modifiers.MinLinesConstrainer$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.text.modifiers.MinLinesConstrainer.Companion = r0
            r0 = 8
            androidx.compose.foundation.text.modifiers.MinLinesConstrainer.$stable = r0
            return
    }

    private MinLinesConstrainer(androidx.compose.ui.unit.LayoutDirection r1, androidx.compose.ui.text.TextStyle r2, androidx.compose.ui.unit.Density r3, androidx.compose.ui.text.font.FontFamily.Resolver r4) {
            r0 = this;
            r0.<init>()
            r0.layoutDirection = r1
            r0.inputTextStyle = r2
            r0.density = r3
            r0.fontFamilyResolver = r4
            androidx.compose.ui.text.TextStyle r1 = androidx.compose.ui.text.TextStyleKt.resolveDefaults(r2, r1)
            r0.resolvedStyle = r1
            r1 = 2143289344(0x7fc00000, float:NaN)
            r0.lineHeightCache = r1
            r0.oneLineHeightCache = r1
            return
    }

    public /* synthetic */ MinLinesConstrainer(androidx.compose.ui.unit.LayoutDirection r1, androidx.compose.ui.text.TextStyle r2, androidx.compose.ui.unit.Density r3, androidx.compose.ui.text.font.FontFamily.Resolver r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4)
            return
    }

    public static final /* synthetic */ androidx.compose.foundation.text.modifiers.MinLinesConstrainer access$getLast$cp() {
            androidx.compose.foundation.text.modifiers.MinLinesConstrainer r0 = androidx.compose.foundation.text.modifiers.MinLinesConstrainer.last
            return r0
    }

    public static final /* synthetic */ void access$setLast$cp(androidx.compose.foundation.text.modifiers.MinLinesConstrainer r0) {
            androidx.compose.foundation.text.modifiers.MinLinesConstrainer.last = r0
            return
    }

    /* renamed from: coerceMinLines-Oh53vG4$foundation_release  reason: not valid java name */
    public final long m1302coerceMinLinesOh53vG4$foundation_release(long r18, int r20) {
            r17 = this;
            r0 = r17
            r1 = r20
            float r2 = r0.oneLineHeightCache
            float r3 = r0.lineHeightCache
            boolean r4 = java.lang.Float.isNaN(r2)
            if (r4 != 0) goto L14
            boolean r4 = java.lang.Float.isNaN(r3)
            if (r4 == 0) goto L60
        L14:
            java.lang.String r5 = androidx.compose.foundation.text.modifiers.MinLinesConstrainerKt.access$getEmptyTextReplacement$p()
            androidx.compose.ui.text.TextStyle r6 = r0.resolvedStyle
            r11 = 15
            r12 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            long r7 = androidx.compose.ui.unit.ConstraintsKt.Constraints$default(r7, r8, r9, r10, r11, r12)
            androidx.compose.ui.unit.Density r9 = r0.density
            androidx.compose.ui.text.font.FontFamily$Resolver r10 = r0.fontFamilyResolver
            r15 = 96
            r16 = 0
            r11 = 0
            r13 = 1
            r14 = 0
            androidx.compose.ui.text.Paragraph r2 = androidx.compose.ui.text.ParagraphKt.m5667ParagraphUdtVg6A$default(r5, r6, r7, r9, r10, r11, r12, r13, r14, r15, r16)
            float r2 = r2.getHeight()
            java.lang.String r3 = androidx.compose.foundation.text.modifiers.MinLinesConstrainerKt.access$getTwoLineTextReplacement$p()
            androidx.compose.ui.text.TextStyle r4 = r0.resolvedStyle
            r9 = 15
            r10 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            long r5 = androidx.compose.ui.unit.ConstraintsKt.Constraints$default(r5, r6, r7, r8, r9, r10)
            androidx.compose.ui.unit.Density r7 = r0.density
            androidx.compose.ui.text.font.FontFamily$Resolver r8 = r0.fontFamilyResolver
            r13 = 96
            r14 = 0
            r9 = 0
            r11 = 2
            r12 = 0
            androidx.compose.ui.text.Paragraph r3 = androidx.compose.ui.text.ParagraphKt.m5667ParagraphUdtVg6A$default(r3, r4, r5, r7, r8, r9, r10, r11, r12, r13, r14)
            float r3 = r3.getHeight()
            float r3 = r3 - r2
            r0.oneLineHeightCache = r2
            r0.lineHeightCache = r3
        L60:
            r4 = 1
            if (r1 == r4) goto L79
            int r1 = r1 - r4
            float r1 = (float) r1
            float r3 = r3 * r1
            float r2 = r2 + r3
            int r1 = java.lang.Math.round(r2)
            r2 = 0
            int r1 = kotlin.ranges.RangesKt.coerceAtLeast(r1, r2)
            int r2 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r18)
            int r1 = kotlin.ranges.RangesKt.coerceAtMost(r1, r2)
            goto L7d
        L79:
            int r1 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r18)
        L7d:
            int r2 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r18)
            int r3 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r18)
            int r4 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r18)
            long r1 = androidx.compose.ui.unit.ConstraintsKt.Constraints(r3, r4, r1, r2)
            return r1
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

    public final androidx.compose.ui.text.TextStyle getInputTextStyle() {
            r1 = this;
            androidx.compose.ui.text.TextStyle r0 = r1.inputTextStyle
            return r0
    }

    public final androidx.compose.ui.unit.LayoutDirection getLayoutDirection() {
            r1 = this;
            androidx.compose.ui.unit.LayoutDirection r0 = r1.layoutDirection
            return r0
    }
}
