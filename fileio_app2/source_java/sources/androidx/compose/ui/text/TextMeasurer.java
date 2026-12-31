package androidx.compose.ui.text;
/* compiled from: TextMeasurer.kt */
@kotlin.Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001'B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u008a\u0001\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\t2\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u00072\b\b\u0002\u0010\u001f\u001a\u00020\u00052\b\b\u0002\u0010 \u001a\u00020\u00032\b\b\u0002\u0010!\u001a\u00020\u0016H\u0007ø\u0001\u0000¢\u0006\u0004\b\"\u0010#Jt\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020$2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\t2\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u00072\b\b\u0002\u0010\u001f\u001a\u00020\u00052\b\b\u0002\u0010 \u001a\u00020\u00032\b\b\u0002\u0010!\u001a\u00020\u0016H\u0007ø\u0001\u0000¢\u0006\u0004\b%\u0010&R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006("}, d2 = {"Landroidx/compose/ui/text/TextMeasurer;", "", "defaultFontFamilyResolver", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "defaultDensity", "Landroidx/compose/ui/unit/Density;", "defaultLayoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "cacheSize", "", "(Landroidx/compose/ui/text/font/FontFamily$Resolver;Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/unit/LayoutDirection;I)V", "textLayoutCache", "Landroidx/compose/ui/text/TextLayoutCache;", "measure", "Landroidx/compose/ui/text/TextLayoutResult;", "text", "Landroidx/compose/ui/text/AnnotatedString;", "style", "Landroidx/compose/ui/text/TextStyle;", "overflow", "Landroidx/compose/ui/text/style/TextOverflow;", "softWrap", "", "maxLines", "placeholders", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/Placeholder;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "layoutDirection", "density", "fontFamilyResolver", "skipCache", "measure-xDpz5zY", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/text/TextStyle;IZILjava/util/List;JLandroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/text/font/FontFamily$Resolver;Z)Landroidx/compose/ui/text/TextLayoutResult;", "", "measure-wNUYSr0", "(Ljava/lang/String;Landroidx/compose/ui/text/TextStyle;IZIJLandroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/text/font/FontFamily$Resolver;Z)Landroidx/compose/ui/text/TextLayoutResult;", "Companion", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextMeasurer {
    public static final int $stable = 0;
    public static final androidx.compose.ui.text.TextMeasurer.Companion Companion = null;
    private final int cacheSize;
    private final androidx.compose.ui.unit.Density defaultDensity;
    private final androidx.compose.ui.text.font.FontFamily.Resolver defaultFontFamilyResolver;
    private final androidx.compose.ui.unit.LayoutDirection defaultLayoutDirection;
    private final androidx.compose.ui.text.TextLayoutCache textLayoutCache;

    /* compiled from: TextMeasurer.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/text/TextMeasurer$Companion;", "", "()V", "layout", "Landroidx/compose/ui/text/TextLayoutResult;", "textLayoutInput", "Landroidx/compose/ui/text/TextLayoutInput;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public static final /* synthetic */ androidx.compose.ui.text.TextLayoutResult access$layout(androidx.compose.ui.text.TextMeasurer.Companion r0, androidx.compose.ui.text.TextLayoutInput r1) {
                androidx.compose.ui.text.TextLayoutResult r0 = r0.layout(r1)
                return r0
        }

        private final androidx.compose.ui.text.TextLayoutResult layout(androidx.compose.ui.text.TextLayoutInput r18) {
                r17 = this;
                androidx.compose.ui.text.AnnotatedString r1 = r18.getText()
                androidx.compose.ui.text.TextStyle r0 = r18.getStyle()
                androidx.compose.ui.unit.LayoutDirection r2 = r18.getLayoutDirection()
                androidx.compose.ui.text.TextStyle r2 = androidx.compose.ui.text.TextStyleKt.resolveDefaults(r0, r2)
                androidx.compose.ui.unit.Density r4 = r18.getDensity()
                androidx.compose.ui.text.font.FontFamily$Resolver r5 = r18.getFontFamilyResolver()
                java.util.List r3 = r18.getPlaceholders()
                androidx.compose.ui.text.MultiParagraphIntrinsics r7 = new androidx.compose.ui.text.MultiParagraphIntrinsics
                r0 = r7
                r0.<init>(r1, r2, r3, r4, r5)
                long r0 = r18.m5752getConstraintsmsEJaDk()
                int r0 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r0)
                boolean r1 = r18.getSoftWrap()
                if (r1 != 0) goto L40
                int r1 = r18.m5753getOverflowgIe3tQ8()
                androidx.compose.ui.text.style.TextOverflow$Companion r2 = androidx.compose.ui.text.style.TextOverflow.Companion
                int r2 = r2.m6238getEllipsisgIe3tQ8()
                boolean r1 = androidx.compose.ui.text.style.TextOverflow.m6230equalsimpl0(r1, r2)
                if (r1 == 0) goto L53
            L40:
                long r1 = r18.m5752getConstraintsmsEJaDk()
                boolean r1 = androidx.compose.ui.unit.Constraints.m6248getHasBoundedWidthimpl(r1)
                if (r1 == 0) goto L53
                long r1 = r18.m5752getConstraintsmsEJaDk()
                int r1 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r1)
                goto L56
            L53:
                r1 = 2147483647(0x7fffffff, float:NaN)
            L56:
                boolean r2 = r18.getSoftWrap()
                if (r2 != 0) goto L6e
                int r2 = r18.m5753getOverflowgIe3tQ8()
                androidx.compose.ui.text.style.TextOverflow$Companion r3 = androidx.compose.ui.text.style.TextOverflow.Companion
                int r3 = r3.m6238getEllipsisgIe3tQ8()
                boolean r2 = androidx.compose.ui.text.style.TextOverflow.m6230equalsimpl0(r2, r3)
                if (r2 == 0) goto L6e
                r2 = 1
                goto L72
            L6e:
                int r2 = r18.getMaxLines()
            L72:
                r10 = r2
                if (r0 != r1) goto L76
                goto L82
            L76:
                float r2 = r7.getMaxIntrinsicWidth()
                int r2 = androidx.compose.ui.text.ParagraphKt.ceilToInt(r2)
                int r1 = kotlin.ranges.RangesKt.coerceIn(r2, r0, r1)
            L82:
                androidx.compose.ui.text.MultiParagraph r13 = new androidx.compose.ui.text.MultiParagraph
                androidx.compose.ui.unit.Constraints$Companion r0 = androidx.compose.ui.unit.Constraints.Companion
                long r2 = r18.m5752getConstraintsmsEJaDk()
                int r2 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r2)
                r3 = 0
                long r8 = r0.m6261fitPrioritizingWidthZbe2FdA(r3, r1, r3, r2)
                int r0 = r18.m5753getOverflowgIe3tQ8()
                androidx.compose.ui.text.style.TextOverflow$Companion r1 = androidx.compose.ui.text.style.TextOverflow.Companion
                int r1 = r1.m6238getEllipsisgIe3tQ8()
                boolean r11 = androidx.compose.ui.text.style.TextOverflow.m6230equalsimpl0(r0, r1)
                r12 = 0
                r6 = r13
                r6.<init>(r7, r8, r10, r11, r12)
                androidx.compose.ui.text.TextLayoutResult r0 = new androidx.compose.ui.text.TextLayoutResult
                long r1 = r18.m5752getConstraintsmsEJaDk()
                float r3 = r13.getWidth()
                double r3 = (double) r3
                double r3 = java.lang.Math.ceil(r3)
                float r3 = (float) r3
                int r3 = (int) r3
                float r4 = r13.getHeight()
                double r4 = (double) r4
                double r4 = java.lang.Math.ceil(r4)
                float r4 = (float) r4
                int r4 = (int) r4
                long r3 = androidx.compose.ui.unit.IntSizeKt.IntSize(r3, r4)
                long r14 = androidx.compose.ui.unit.ConstraintsKt.m6266constrain4WqzIAM(r1, r3)
                r16 = 0
                r11 = r0
                r12 = r18
                r11.<init>(r12, r13, r14, r16)
                return r0
        }
    }

    static {
            androidx.compose.ui.text.TextMeasurer$Companion r0 = new androidx.compose.ui.text.TextMeasurer$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.text.TextMeasurer.Companion = r0
            return
    }

    public TextMeasurer(androidx.compose.ui.text.font.FontFamily.Resolver r1, androidx.compose.ui.unit.Density r2, androidx.compose.ui.unit.LayoutDirection r3, int r4) {
            r0 = this;
            r0.<init>()
            r0.defaultFontFamilyResolver = r1
            r0.defaultDensity = r2
            r0.defaultLayoutDirection = r3
            r0.cacheSize = r4
            if (r4 <= 0) goto L13
            androidx.compose.ui.text.TextLayoutCache r1 = new androidx.compose.ui.text.TextLayoutCache
            r1.<init>(r4)
            goto L14
        L13:
            r1 = 0
        L14:
            r0.textLayoutCache = r1
            return
    }

    public /* synthetic */ TextMeasurer(androidx.compose.ui.text.font.FontFamily.Resolver r1, androidx.compose.ui.unit.Density r2, androidx.compose.ui.unit.LayoutDirection r3, int r4, int r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
            r0 = this;
            r5 = r5 & 8
            if (r5 == 0) goto L8
            int r4 = androidx.compose.ui.text.TextMeasurerKt.access$getDefaultCacheSize$p()
        L8:
            r0.<init>(r1, r2, r3, r4)
            return
    }

    /* renamed from: measure-wNUYSr0$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.text.TextLayoutResult m5759measurewNUYSr0$default(androidx.compose.ui.text.TextMeasurer r12, java.lang.String r13, androidx.compose.ui.text.TextStyle r14, int r15, boolean r16, int r17, long r18, androidx.compose.ui.unit.LayoutDirection r20, androidx.compose.ui.unit.Density r21, androidx.compose.ui.text.font.FontFamily.Resolver r22, boolean r23, int r24, java.lang.Object r25) {
            r0 = r12
            r1 = r24
            r2 = r1 & 2
            if (r2 == 0) goto Le
            androidx.compose.ui.text.TextStyle$Companion r2 = androidx.compose.ui.text.TextStyle.Companion
            androidx.compose.ui.text.TextStyle r2 = r2.getDefault()
            goto Lf
        Le:
            r2 = r14
        Lf:
            r3 = r1 & 4
            if (r3 == 0) goto L1a
            androidx.compose.ui.text.style.TextOverflow$Companion r3 = androidx.compose.ui.text.style.TextOverflow.Companion
            int r3 = r3.m6237getClipgIe3tQ8()
            goto L1b
        L1a:
            r3 = r15
        L1b:
            r4 = r1 & 8
            if (r4 == 0) goto L21
            r4 = 1
            goto L23
        L21:
            r4 = r16
        L23:
            r5 = r1 & 16
            if (r5 == 0) goto L2b
            r5 = 2147483647(0x7fffffff, float:NaN)
            goto L2d
        L2b:
            r5 = r17
        L2d:
            r6 = r1 & 32
            if (r6 == 0) goto L47
            r6 = 15
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r14 = r8
            r15 = r9
            r16 = r10
            r17 = r11
            r18 = r6
            r19 = r7
            long r6 = androidx.compose.ui.unit.ConstraintsKt.Constraints$default(r14, r15, r16, r17, r18, r19)
            goto L49
        L47:
            r6 = r18
        L49:
            r8 = r1 & 64
            if (r8 == 0) goto L50
            androidx.compose.ui.unit.LayoutDirection r8 = r0.defaultLayoutDirection
            goto L52
        L50:
            r8 = r20
        L52:
            r9 = r1 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L59
            androidx.compose.ui.unit.Density r9 = r0.defaultDensity
            goto L5b
        L59:
            r9 = r21
        L5b:
            r10 = r1 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L62
            androidx.compose.ui.text.font.FontFamily$Resolver r10 = r0.defaultFontFamilyResolver
            goto L64
        L62:
            r10 = r22
        L64:
            r1 = r1 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L6a
            r1 = 0
            goto L6c
        L6a:
            r1 = r23
        L6c:
            r14 = r12
            r15 = r13
            r16 = r2
            r17 = r3
            r18 = r4
            r19 = r5
            r20 = r6
            r22 = r8
            r23 = r9
            r24 = r10
            r25 = r1
            androidx.compose.ui.text.TextLayoutResult r0 = r14.m5761measurewNUYSr0(r15, r16, r17, r18, r19, r20, r22, r23, r24, r25)
            return r0
    }

    /* renamed from: measure-xDpz5zY$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.text.TextLayoutResult m5760measurexDpz5zY$default(androidx.compose.ui.text.TextMeasurer r13, androidx.compose.ui.text.AnnotatedString r14, androidx.compose.ui.text.TextStyle r15, int r16, boolean r17, int r18, java.util.List r19, long r20, androidx.compose.ui.unit.LayoutDirection r22, androidx.compose.ui.unit.Density r23, androidx.compose.ui.text.font.FontFamily.Resolver r24, boolean r25, int r26, java.lang.Object r27) {
            r0 = r13
            r1 = r26
            r2 = r1 & 2
            if (r2 == 0) goto Le
            androidx.compose.ui.text.TextStyle$Companion r2 = androidx.compose.ui.text.TextStyle.Companion
            androidx.compose.ui.text.TextStyle r2 = r2.getDefault()
            goto Lf
        Le:
            r2 = r15
        Lf:
            r3 = r1 & 4
            if (r3 == 0) goto L1a
            androidx.compose.ui.text.style.TextOverflow$Companion r3 = androidx.compose.ui.text.style.TextOverflow.Companion
            int r3 = r3.m6237getClipgIe3tQ8()
            goto L1c
        L1a:
            r3 = r16
        L1c:
            r4 = r1 & 8
            if (r4 == 0) goto L22
            r4 = 1
            goto L24
        L22:
            r4 = r17
        L24:
            r5 = r1 & 16
            if (r5 == 0) goto L2c
            r5 = 2147483647(0x7fffffff, float:NaN)
            goto L2e
        L2c:
            r5 = r18
        L2e:
            r6 = r1 & 32
            if (r6 == 0) goto L37
            java.util.List r6 = kotlin.collections.CollectionsKt.emptyList()
            goto L39
        L37:
            r6 = r19
        L39:
            r7 = r1 & 64
            if (r7 == 0) goto L54
            r7 = 15
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r15 = r9
            r16 = r10
            r17 = r11
            r18 = r12
            r19 = r7
            r20 = r8
            long r7 = androidx.compose.ui.unit.ConstraintsKt.Constraints$default(r15, r16, r17, r18, r19, r20)
            goto L56
        L54:
            r7 = r20
        L56:
            r9 = r1 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L5d
            androidx.compose.ui.unit.LayoutDirection r9 = r0.defaultLayoutDirection
            goto L5f
        L5d:
            r9 = r22
        L5f:
            r10 = r1 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L66
            androidx.compose.ui.unit.Density r10 = r0.defaultDensity
            goto L68
        L66:
            r10 = r23
        L68:
            r11 = r1 & 512(0x200, float:7.17E-43)
            if (r11 == 0) goto L6f
            androidx.compose.ui.text.font.FontFamily$Resolver r11 = r0.defaultFontFamilyResolver
            goto L71
        L6f:
            r11 = r24
        L71:
            r1 = r1 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L77
            r1 = 0
            goto L79
        L77:
            r1 = r25
        L79:
            r15 = r13
            r16 = r14
            r17 = r2
            r18 = r3
            r19 = r4
            r20 = r5
            r21 = r6
            r22 = r7
            r24 = r9
            r25 = r10
            r26 = r11
            r27 = r1
            androidx.compose.ui.text.TextLayoutResult r0 = r15.m5762measurexDpz5zY(r16, r17, r18, r19, r20, r21, r22, r24, r25, r26, r27)
            return r0
    }

    /* renamed from: measure-wNUYSr0  reason: not valid java name */
    public final androidx.compose.ui.text.TextLayoutResult m5761measurewNUYSr0(java.lang.String r16, androidx.compose.ui.text.TextStyle r17, int r18, boolean r19, int r20, long r21, androidx.compose.ui.unit.LayoutDirection r23, androidx.compose.ui.unit.Density r24, androidx.compose.ui.text.font.FontFamily.Resolver r25, boolean r26) {
            r15 = this;
            androidx.compose.ui.text.AnnotatedString r6 = new androidx.compose.ui.text.AnnotatedString
            r4 = 6
            r5 = 0
            r2 = 0
            r3 = 0
            r0 = r6
            r1 = r16
            r0.<init>(r1, r2, r3, r4, r5)
            r13 = 32
            r14 = 0
            r7 = 0
            r0 = r15
            r1 = r6
            r2 = r17
            r3 = r18
            r4 = r19
            r5 = r20
            r6 = r7
            r7 = r21
            r9 = r23
            r10 = r24
            r11 = r25
            r12 = r26
            androidx.compose.ui.text.TextLayoutResult r0 = m5760measurexDpz5zY$default(r0, r1, r2, r3, r4, r5, r6, r7, r9, r10, r11, r12, r13, r14)
            return r0
    }

    /* renamed from: measure-xDpz5zY  reason: not valid java name */
    public final androidx.compose.ui.text.TextLayoutResult m5762measurexDpz5zY(androidx.compose.ui.text.AnnotatedString r16, androidx.compose.ui.text.TextStyle r17, int r18, boolean r19, int r20, java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.Placeholder>> r21, long r22, androidx.compose.ui.unit.LayoutDirection r24, androidx.compose.ui.unit.Density r25, androidx.compose.ui.text.font.FontFamily.Resolver r26, boolean r27) {
            r15 = this;
            r0 = r15
            androidx.compose.ui.text.TextLayoutInput r14 = new androidx.compose.ui.text.TextLayoutInput
            r13 = 0
            r1 = r14
            r2 = r16
            r3 = r17
            r4 = r21
            r5 = r20
            r6 = r19
            r7 = r18
            r8 = r25
            r9 = r24
            r10 = r26
            r11 = r22
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r13)
            if (r27 != 0) goto L27
            androidx.compose.ui.text.TextLayoutCache r1 = r0.textLayoutCache
            if (r1 == 0) goto L27
            androidx.compose.ui.text.TextLayoutResult r1 = r1.get(r14)
            goto L28
        L27:
            r1 = 0
        L28:
            if (r1 == 0) goto L51
            androidx.compose.ui.text.MultiParagraph r2 = r1.getMultiParagraph()
            float r2 = r2.getWidth()
            int r2 = androidx.compose.ui.text.ParagraphKt.ceilToInt(r2)
            androidx.compose.ui.text.MultiParagraph r3 = r1.getMultiParagraph()
            float r3 = r3.getHeight()
            int r3 = androidx.compose.ui.text.ParagraphKt.ceilToInt(r3)
            long r2 = androidx.compose.ui.unit.IntSizeKt.IntSize(r2, r3)
            r4 = r22
            long r2 = androidx.compose.ui.unit.ConstraintsKt.m6266constrain4WqzIAM(r4, r2)
            androidx.compose.ui.text.TextLayoutResult r1 = r1.m5755copyO0kMr_c(r14, r2)
            goto L5e
        L51:
            androidx.compose.ui.text.TextMeasurer$Companion r1 = androidx.compose.ui.text.TextMeasurer.Companion
            androidx.compose.ui.text.TextLayoutResult r1 = androidx.compose.ui.text.TextMeasurer.Companion.access$layout(r1, r14)
            androidx.compose.ui.text.TextLayoutCache r2 = r0.textLayoutCache
            if (r2 == 0) goto L5e
            r2.put(r14, r1)
        L5e:
            return r1
    }
}
