package androidx.compose.ui.text;
/* compiled from: TextLayoutResult.kt */
@kotlin.Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001Bc\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0002\u0010\u0018Bc\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0002\u0010\u001bBm\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0002\u0010\u001cJ\u0082\u0001\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u0017H\u0007ø\u0001\u0000¢\u0006\u0004\b8\u00109J\u0013\u0010:\u001a\u00020\r2\b\u0010;\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010<\u001a\u00020\u000bH\u0016J\b\u0010=\u001a\u00020>H\u0016R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0019\u0010\u0016\u001a\u00020\u0017ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0019\u0010\u000e\u001a\u00020\u000fø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010*\u001a\u0004\b)\u0010(R\u001d\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u001a\u0010\u0014\u001a\u00020\u00158FX\u0087\u0004¢\u0006\f\u0012\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u00106\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006?"}, d2 = {"Landroidx/compose/ui/text/TextLayoutInput;", "", "text", "Landroidx/compose/ui/text/AnnotatedString;", "style", "Landroidx/compose/ui/text/TextStyle;", "placeholders", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/Placeholder;", "maxLines", "", "softWrap", "", "overflow", "Landroidx/compose/ui/text/style/TextOverflow;", "density", "Landroidx/compose/ui/unit/Density;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "resourceLoader", "Landroidx/compose/ui/text/font/Font$ResourceLoader;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/text/TextStyle;Ljava/util/List;IZILandroidx/compose/ui/unit/Density;Landroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/text/font/Font$ResourceLoader;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "fontFamilyResolver", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/text/TextStyle;Ljava/util/List;IZILandroidx/compose/ui/unit/Density;Landroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/text/font/FontFamily$Resolver;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/text/TextStyle;Ljava/util/List;IZILandroidx/compose/ui/unit/Density;Landroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/text/font/Font$ResourceLoader;Landroidx/compose/ui/text/font/FontFamily$Resolver;J)V", "_developerSuppliedResourceLoader", "getConstraints-msEJaDk", "()J", "J", "getDensity", "()Landroidx/compose/ui/unit/Density;", "getFontFamilyResolver", "()Landroidx/compose/ui/text/font/FontFamily$Resolver;", "getLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "getMaxLines", "()I", "getOverflow-gIe3tQ8", "I", "getPlaceholders", "()Ljava/util/List;", "getResourceLoader$annotations", "()V", "getResourceLoader", "()Landroidx/compose/ui/text/font/Font$ResourceLoader;", "getSoftWrap", "()Z", "getStyle", "()Landroidx/compose/ui/text/TextStyle;", "getText", "()Landroidx/compose/ui/text/AnnotatedString;", "copy", "copy-hu-1Yfo", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/text/TextStyle;Ljava/util/List;IZILandroidx/compose/ui/unit/Density;Landroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/text/font/Font$ResourceLoader;J)Landroidx/compose/ui/text/TextLayoutInput;", "equals", "other", "hashCode", "toString", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextLayoutInput {
    public static final int $stable = 8;
    private androidx.compose.ui.text.font.Font.ResourceLoader _developerSuppliedResourceLoader;
    private final long constraints;
    private final androidx.compose.ui.unit.Density density;
    private final androidx.compose.ui.text.font.FontFamily.Resolver fontFamilyResolver;
    private final androidx.compose.ui.unit.LayoutDirection layoutDirection;
    private final int maxLines;
    private final int overflow;
    private final java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.Placeholder>> placeholders;
    private final boolean softWrap;
    private final androidx.compose.ui.text.TextStyle style;
    private final androidx.compose.ui.text.AnnotatedString text;

    static {
            return
    }

    private TextLayoutInput(androidx.compose.ui.text.AnnotatedString r14, androidx.compose.ui.text.TextStyle r15, java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.Placeholder>> r16, int r17, boolean r18, int r19, androidx.compose.ui.unit.Density r20, androidx.compose.ui.unit.LayoutDirection r21, androidx.compose.ui.text.font.Font.ResourceLoader r22, long r23) {
            r13 = this;
            androidx.compose.ui.text.font.FontFamily$Resolver r10 = androidx.compose.ui.text.font.DelegatingFontLoaderForDeprecatedUsage_androidKt.createFontFamilyResolver(r22)
            r0 = r13
            r1 = r14
            r2 = r15
            r3 = r16
            r4 = r17
            r5 = r18
            r6 = r19
            r7 = r20
            r8 = r21
            r9 = r22
            r11 = r23
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return
    }

    @kotlin.Deprecated(message = "Font.ResourceLoader is replaced with FontFamily.Resolver", replaceWith = @kotlin.ReplaceWith(expression = "TextLayoutInput(text, style, placeholders, maxLines, softWrap, overflow, density, layoutDirection, fontFamilyResolver, constraints", imports = {}))
    public /* synthetic */ TextLayoutInput(androidx.compose.ui.text.AnnotatedString r1, androidx.compose.ui.text.TextStyle r2, java.util.List r3, int r4, boolean r5, int r6, androidx.compose.ui.unit.Density r7, androidx.compose.ui.unit.LayoutDirection r8, androidx.compose.ui.text.font.Font.ResourceLoader r9, long r10, kotlin.jvm.internal.DefaultConstructorMarker r12) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
    }

    private TextLayoutInput(androidx.compose.ui.text.AnnotatedString r1, androidx.compose.ui.text.TextStyle r2, java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.Placeholder>> r3, int r4, boolean r5, int r6, androidx.compose.ui.unit.Density r7, androidx.compose.ui.unit.LayoutDirection r8, androidx.compose.ui.text.font.Font.ResourceLoader r9, androidx.compose.ui.text.font.FontFamily.Resolver r10, long r11) {
            r0 = this;
            r0.<init>()
            r0.text = r1
            r0.style = r2
            r0.placeholders = r3
            r0.maxLines = r4
            r0.softWrap = r5
            r0.overflow = r6
            r0.density = r7
            r0.layoutDirection = r8
            r0.fontFamilyResolver = r10
            r0.constraints = r11
            r0._developerSuppliedResourceLoader = r9
            return
    }

    private TextLayoutInput(androidx.compose.ui.text.AnnotatedString r14, androidx.compose.ui.text.TextStyle r15, java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.Placeholder>> r16, int r17, boolean r18, int r19, androidx.compose.ui.unit.Density r20, androidx.compose.ui.unit.LayoutDirection r21, androidx.compose.ui.text.font.FontFamily.Resolver r22, long r23) {
            r13 = this;
            r9 = 0
            r0 = r13
            r1 = r14
            r2 = r15
            r3 = r16
            r4 = r17
            r5 = r18
            r6 = r19
            r7 = r20
            r8 = r21
            r10 = r22
            r11 = r23
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return
    }

    public /* synthetic */ TextLayoutInput(androidx.compose.ui.text.AnnotatedString r1, androidx.compose.ui.text.TextStyle r2, java.util.List r3, int r4, boolean r5, int r6, androidx.compose.ui.unit.Density r7, androidx.compose.ui.unit.LayoutDirection r8, androidx.compose.ui.text.font.FontFamily.Resolver r9, long r10, kotlin.jvm.internal.DefaultConstructorMarker r12) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
    }

    /* renamed from: copy-hu-1Yfo$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.text.TextLayoutInput m5750copyhu1Yfo$default(androidx.compose.ui.text.TextLayoutInput r13, androidx.compose.ui.text.AnnotatedString r14, androidx.compose.ui.text.TextStyle r15, java.util.List r16, int r17, boolean r18, int r19, androidx.compose.ui.unit.Density r20, androidx.compose.ui.unit.LayoutDirection r21, androidx.compose.ui.text.font.Font.ResourceLoader r22, long r23, int r25, java.lang.Object r26) {
            r0 = r13
            r1 = r25
            r2 = r1 & 1
            if (r2 == 0) goto La
            androidx.compose.ui.text.AnnotatedString r2 = r0.text
            goto Lb
        La:
            r2 = r14
        Lb:
            r3 = r1 & 2
            if (r3 == 0) goto L12
            androidx.compose.ui.text.TextStyle r3 = r0.style
            goto L13
        L12:
            r3 = r15
        L13:
            r4 = r1 & 4
            if (r4 == 0) goto L1a
            java.util.List<androidx.compose.ui.text.AnnotatedString$Range<androidx.compose.ui.text.Placeholder>> r4 = r0.placeholders
            goto L1c
        L1a:
            r4 = r16
        L1c:
            r5 = r1 & 8
            if (r5 == 0) goto L23
            int r5 = r0.maxLines
            goto L25
        L23:
            r5 = r17
        L25:
            r6 = r1 & 16
            if (r6 == 0) goto L2c
            boolean r6 = r0.softWrap
            goto L2e
        L2c:
            r6 = r18
        L2e:
            r7 = r1 & 32
            if (r7 == 0) goto L35
            int r7 = r0.overflow
            goto L37
        L35:
            r7 = r19
        L37:
            r8 = r1 & 64
            if (r8 == 0) goto L3e
            androidx.compose.ui.unit.Density r8 = r0.density
            goto L40
        L3e:
            r8 = r20
        L40:
            r9 = r1 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L47
            androidx.compose.ui.unit.LayoutDirection r9 = r0.layoutDirection
            goto L49
        L47:
            r9 = r21
        L49:
            r10 = r1 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L52
            androidx.compose.ui.text.font.Font$ResourceLoader r10 = r13.getResourceLoader()
            goto L54
        L52:
            r10 = r22
        L54:
            r1 = r1 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L5b
            long r11 = r0.constraints
            goto L5d
        L5b:
            r11 = r23
        L5d:
            r14 = r2
            r15 = r3
            r16 = r4
            r17 = r5
            r18 = r6
            r19 = r7
            r20 = r8
            r21 = r9
            r22 = r10
            r23 = r11
            androidx.compose.ui.text.TextLayoutInput r0 = r13.m5751copyhu1Yfo(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            return r0
    }

    @kotlin.Deprecated(message = "Replaced with FontFamily.Resolver", replaceWith = @kotlin.ReplaceWith(expression = "fontFamilyResolver", imports = {}))
    public static /* synthetic */ void getResourceLoader$annotations() {
            return
    }

    @kotlin.Deprecated(message = "Font.ResourceLoader is deprecated", replaceWith = @kotlin.ReplaceWith(expression = "TextLayoutInput(text, style, placeholders, maxLines, softWrap, overFlow, density, layoutDirection, fontFamilyResolver, constraints)", imports = {}))
    /* renamed from: copy-hu-1Yfo  reason: not valid java name */
    public final androidx.compose.ui.text.TextLayoutInput m5751copyhu1Yfo(androidx.compose.ui.text.AnnotatedString r16, androidx.compose.ui.text.TextStyle r17, java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.Placeholder>> r18, int r19, boolean r20, int r21, androidx.compose.ui.unit.Density r22, androidx.compose.ui.unit.LayoutDirection r23, androidx.compose.ui.text.font.Font.ResourceLoader r24, long r25) {
            r15 = this;
            androidx.compose.ui.text.TextLayoutInput r13 = new androidx.compose.ui.text.TextLayoutInput
            r14 = r15
            androidx.compose.ui.text.font.FontFamily$Resolver r10 = r14.fontFamilyResolver
            r0 = r13
            r1 = r16
            r2 = r17
            r3 = r18
            r4 = r19
            r5 = r20
            r6 = r21
            r7 = r22
            r8 = r23
            r9 = r24
            r11 = r25
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r13
    }

    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof androidx.compose.ui.text.TextLayoutInput
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.text.AnnotatedString r1 = r7.text
            androidx.compose.ui.text.TextLayoutInput r8 = (androidx.compose.ui.text.TextLayoutInput) r8
            androidx.compose.ui.text.AnnotatedString r3 = r8.text
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            androidx.compose.ui.text.TextStyle r1 = r7.style
            androidx.compose.ui.text.TextStyle r3 = r8.style
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.util.List<androidx.compose.ui.text.AnnotatedString$Range<androidx.compose.ui.text.Placeholder>> r1 = r7.placeholders
            java.util.List<androidx.compose.ui.text.AnnotatedString$Range<androidx.compose.ui.text.Placeholder>> r3 = r8.placeholders
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            int r1 = r7.maxLines
            int r3 = r8.maxLines
            if (r1 == r3) goto L34
            return r2
        L34:
            boolean r1 = r7.softWrap
            boolean r3 = r8.softWrap
            if (r1 == r3) goto L3b
            return r2
        L3b:
            int r1 = r7.overflow
            int r3 = r8.overflow
            boolean r1 = androidx.compose.ui.text.style.TextOverflow.m6230equalsimpl0(r1, r3)
            if (r1 != 0) goto L46
            return r2
        L46:
            androidx.compose.ui.unit.Density r1 = r7.density
            androidx.compose.ui.unit.Density r3 = r8.density
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L51
            return r2
        L51:
            androidx.compose.ui.unit.LayoutDirection r1 = r7.layoutDirection
            androidx.compose.ui.unit.LayoutDirection r3 = r8.layoutDirection
            if (r1 == r3) goto L58
            return r2
        L58:
            androidx.compose.ui.text.font.FontFamily$Resolver r1 = r7.fontFamilyResolver
            androidx.compose.ui.text.font.FontFamily$Resolver r3 = r8.fontFamilyResolver
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L63
            return r2
        L63:
            long r3 = r7.constraints
            long r5 = r8.constraints
            boolean r8 = androidx.compose.ui.unit.Constraints.m6245equalsimpl0(r3, r5)
            if (r8 != 0) goto L6e
            return r2
        L6e:
            return r0
    }

    /* renamed from: getConstraints-msEJaDk  reason: not valid java name */
    public final long m5752getConstraintsmsEJaDk() {
            r2 = this;
            long r0 = r2.constraints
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

    public final int getMaxLines() {
            r1 = this;
            int r0 = r1.maxLines
            return r0
    }

    /* renamed from: getOverflow-gIe3tQ8  reason: not valid java name */
    public final int m5753getOverflowgIe3tQ8() {
            r1 = this;
            int r0 = r1.overflow
            return r0
    }

    public final java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.Placeholder>> getPlaceholders() {
            r1 = this;
            java.util.List<androidx.compose.ui.text.AnnotatedString$Range<androidx.compose.ui.text.Placeholder>> r0 = r1.placeholders
            return r0
    }

    public final androidx.compose.ui.text.font.Font.ResourceLoader getResourceLoader() {
            r2 = this;
            androidx.compose.ui.text.font.Font$ResourceLoader r0 = r2._developerSuppliedResourceLoader
            if (r0 != 0) goto Lc
            androidx.compose.ui.text.DeprecatedBridgeFontResourceLoader$Companion r0 = androidx.compose.ui.text.DeprecatedBridgeFontResourceLoader.Companion
            androidx.compose.ui.text.font.FontFamily$Resolver r1 = r2.fontFamilyResolver
            androidx.compose.ui.text.font.Font$ResourceLoader r0 = r0.from(r1)
        Lc:
            return r0
    }

    public final boolean getSoftWrap() {
            r1 = this;
            boolean r0 = r1.softWrap
            return r0
    }

    public final androidx.compose.ui.text.TextStyle getStyle() {
            r1 = this;
            androidx.compose.ui.text.TextStyle r0 = r1.style
            return r0
    }

    public final androidx.compose.ui.text.AnnotatedString getText() {
            r1 = this;
            androidx.compose.ui.text.AnnotatedString r0 = r1.text
            return r0
    }

    public int hashCode() {
            r3 = this;
            androidx.compose.ui.text.AnnotatedString r0 = r3.text
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            androidx.compose.ui.text.TextStyle r1 = r3.style
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.util.List<androidx.compose.ui.text.AnnotatedString$Range<androidx.compose.ui.text.Placeholder>> r1 = r3.placeholders
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r3.maxLines
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r3.softWrap
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r3.overflow
            int r1 = androidx.compose.ui.text.style.TextOverflow.m6231hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.unit.Density r1 = r3.density
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.unit.LayoutDirection r1 = r3.layoutDirection
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.text.font.FontFamily$Resolver r1 = r3.fontFamilyResolver
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.constraints
            int r1 = androidx.compose.ui.unit.Constraints.m6255hashCodeimpl(r1)
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TextLayoutInput(text="
            r0.<init>(r1)
            androidx.compose.ui.text.AnnotatedString r1 = r3.text
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", style="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.ui.text.TextStyle r1 = r3.style
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", placeholders="
            java.lang.StringBuilder r0 = r0.append(r1)
            java.util.List<androidx.compose.ui.text.AnnotatedString$Range<androidx.compose.ui.text.Placeholder>> r1 = r3.placeholders
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", maxLines="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r3.maxLines
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", softWrap="
            java.lang.StringBuilder r0 = r0.append(r1)
            boolean r1 = r3.softWrap
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", overflow="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r3.overflow
            java.lang.String r1 = androidx.compose.ui.text.style.TextOverflow.m6232toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", density="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.ui.unit.Density r1 = r3.density
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", layoutDirection="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.ui.unit.LayoutDirection r1 = r3.layoutDirection
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", fontFamilyResolver="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.ui.text.font.FontFamily$Resolver r1 = r3.fontFamilyResolver
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", constraints="
            java.lang.StringBuilder r0 = r0.append(r1)
            long r1 = r3.constraints
            java.lang.String r1 = androidx.compose.ui.unit.Constraints.m6257toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
