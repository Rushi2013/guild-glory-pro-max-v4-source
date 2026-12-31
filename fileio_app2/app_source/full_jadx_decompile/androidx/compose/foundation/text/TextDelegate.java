package androidx.compose.foundation.text;
/* compiled from: TextDelegate.kt */
@kotlin.Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 G2\u00020\u0001:\u0001GBc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0012¢\u0006\u0002\u0010\u0015J,\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020\u001b2\n\b\u0002\u0010>\u001a\u0004\u0018\u00010:ø\u0001\u0000¢\u0006\u0004\b?\u0010@J\u000e\u0010A\u001a\u00020B2\u0006\u0010=\u001a\u00020\u001bJ\"\u0010C\u001a\u00020D2\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020\u001bH\u0002ø\u0001\u0000¢\u0006\u0004\bE\u0010FR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0011\u0010 \u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0011\u0010$\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b%\u0010\"R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\"R\u0014\u0010'\u001a\u00020(8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0019\u0010\u000b\u001a\u00020\fø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010,\u001a\u0004\b+\u0010\"R\u001c\u0010-\u001a\u0004\u0018\u00010(X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010*\"\u0004\b/\u00100R\u001d\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0012¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u00108\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006H"}, d2 = {"Landroidx/compose/foundation/text/TextDelegate;", "", "text", "Landroidx/compose/ui/text/AnnotatedString;", "style", "Landroidx/compose/ui/text/TextStyle;", "maxLines", "", "minLines", "softWrap", "", "overflow", "Landroidx/compose/ui/text/style/TextOverflow;", "density", "Landroidx/compose/ui/unit/Density;", "fontFamilyResolver", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "placeholders", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/Placeholder;", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/text/TextStyle;IIZILandroidx/compose/ui/unit/Density;Landroidx/compose/ui/text/font/FontFamily$Resolver;Ljava/util/List;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getDensity", "()Landroidx/compose/ui/unit/Density;", "getFontFamilyResolver", "()Landroidx/compose/ui/text/font/FontFamily$Resolver;", "intrinsicsLayoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "getIntrinsicsLayoutDirection$foundation_release", "()Landroidx/compose/ui/unit/LayoutDirection;", "setIntrinsicsLayoutDirection$foundation_release", "(Landroidx/compose/ui/unit/LayoutDirection;)V", "maxIntrinsicWidth", "getMaxIntrinsicWidth", "()I", "getMaxLines", "minIntrinsicWidth", "getMinIntrinsicWidth", "getMinLines", "nonNullIntrinsics", "Landroidx/compose/ui/text/MultiParagraphIntrinsics;", "getNonNullIntrinsics", "()Landroidx/compose/ui/text/MultiParagraphIntrinsics;", "getOverflow-gIe3tQ8", "I", "paragraphIntrinsics", "getParagraphIntrinsics$foundation_release", "setParagraphIntrinsics$foundation_release", "(Landroidx/compose/ui/text/MultiParagraphIntrinsics;)V", "getPlaceholders", "()Ljava/util/List;", "getSoftWrap", "()Z", "getStyle", "()Landroidx/compose/ui/text/TextStyle;", "getText", "()Landroidx/compose/ui/text/AnnotatedString;", "layout", "Landroidx/compose/ui/text/TextLayoutResult;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "layoutDirection", "prevResult", "layout-NN6Ew-U", "(JLandroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/text/TextLayoutResult;)Landroidx/compose/ui/text/TextLayoutResult;", "layoutIntrinsics", "", "layoutText", "Landroidx/compose/ui/text/MultiParagraph;", "layoutText-K40F9xA", "(JLandroidx/compose/ui/unit/LayoutDirection;)Landroidx/compose/ui/text/MultiParagraph;", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextDelegate {
    public static final int $stable = 0;
    public static final androidx.compose.foundation.text.TextDelegate.Companion Companion = null;
    private final androidx.compose.ui.unit.Density density;
    private final androidx.compose.ui.text.font.FontFamily.Resolver fontFamilyResolver;
    private androidx.compose.ui.unit.LayoutDirection intrinsicsLayoutDirection;
    private final int maxLines;
    private final int minLines;
    private final int overflow;
    private androidx.compose.ui.text.MultiParagraphIntrinsics paragraphIntrinsics;
    private final java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.Placeholder>> placeholders;
    private final boolean softWrap;
    private final androidx.compose.ui.text.TextStyle style;
    private final androidx.compose.ui.text.AnnotatedString text;

    /* compiled from: TextDelegate.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Landroidx/compose/foundation/text/TextDelegate$Companion;", "", "()V", "paint", "", "canvas", "Landroidx/compose/ui/graphics/Canvas;", "textLayoutResult", "Landroidx/compose/ui/text/TextLayoutResult;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public final void paint(androidx.compose.ui.graphics.Canvas r2, androidx.compose.ui.text.TextLayoutResult r3) {
                r1 = this;
                androidx.compose.ui.text.TextPainter r0 = androidx.compose.ui.text.TextPainter.INSTANCE
                r0.paint(r2, r3)
                return
        }
    }

    static {
            androidx.compose.foundation.text.TextDelegate$Companion r0 = new androidx.compose.foundation.text.TextDelegate$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.text.TextDelegate.Companion = r0
            return
    }

    private TextDelegate(androidx.compose.ui.text.AnnotatedString r1, androidx.compose.ui.text.TextStyle r2, int r3, int r4, boolean r5, int r6, androidx.compose.ui.unit.Density r7, androidx.compose.ui.text.font.FontFamily.Resolver r8, java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.Placeholder>> r9) {
            r0 = this;
            r0.<init>()
            r0.text = r1
            r0.style = r2
            r0.maxLines = r3
            r0.minLines = r4
            r0.softWrap = r5
            r0.overflow = r6
            r0.density = r7
            r0.fontFamilyResolver = r8
            r0.placeholders = r9
            if (r3 <= 0) goto L34
            if (r4 <= 0) goto L28
            if (r4 > r3) goto L1c
            return
        L1c:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "minLines greater than maxLines"
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L28:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "no minLines"
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L34:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "no maxLines"
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
    }

    public /* synthetic */ TextDelegate(androidx.compose.ui.text.AnnotatedString r14, androidx.compose.ui.text.TextStyle r15, int r16, int r17, boolean r18, int r19, androidx.compose.ui.unit.Density r20, androidx.compose.ui.text.font.FontFamily.Resolver r21, java.util.List r22, int r23, kotlin.jvm.internal.DefaultConstructorMarker r24) {
            r13 = this;
            r0 = r23
            r1 = r0 & 4
            if (r1 == 0) goto Lb
            r1 = 2147483647(0x7fffffff, float:NaN)
            r5 = r1
            goto Ld
        Lb:
            r5 = r16
        Ld:
            r1 = r0 & 8
            r2 = 1
            if (r1 == 0) goto L14
            r6 = r2
            goto L16
        L14:
            r6 = r17
        L16:
            r1 = r0 & 16
            if (r1 == 0) goto L1c
            r7 = r2
            goto L1e
        L1c:
            r7 = r18
        L1e:
            r1 = r0 & 32
            if (r1 == 0) goto L2a
            androidx.compose.ui.text.style.TextOverflow$Companion r1 = androidx.compose.ui.text.style.TextOverflow.Companion
            int r1 = r1.m6237getClipgIe3tQ8()
            r8 = r1
            goto L2c
        L2a:
            r8 = r19
        L2c:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L36
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            r11 = r0
            goto L38
        L36:
            r11 = r22
        L38:
            r12 = 0
            r2 = r13
            r3 = r14
            r4 = r15
            r9 = r20
            r10 = r21
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return
    }

    public /* synthetic */ TextDelegate(androidx.compose.ui.text.AnnotatedString r1, androidx.compose.ui.text.TextStyle r2, int r3, int r4, boolean r5, int r6, androidx.compose.ui.unit.Density r7, androidx.compose.ui.text.font.FontFamily.Resolver r8, java.util.List r9, kotlin.jvm.internal.DefaultConstructorMarker r10) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return
    }

    private final androidx.compose.ui.text.MultiParagraphIntrinsics getNonNullIntrinsics() {
            r2 = this;
            androidx.compose.ui.text.MultiParagraphIntrinsics r0 = r2.paragraphIntrinsics
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "layoutIntrinsics must be called first"
            r0.<init>(r1)
            throw r0
    }

    /* renamed from: layout-NN6Ew-U$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.text.TextLayoutResult m1052layoutNN6EwU$default(androidx.compose.foundation.text.TextDelegate r0, long r1, androidx.compose.ui.unit.LayoutDirection r3, androidx.compose.ui.text.TextLayoutResult r4, int r5, java.lang.Object r6) {
            r5 = r5 & 4
            if (r5 == 0) goto L5
            r4 = 0
        L5:
            androidx.compose.ui.text.TextLayoutResult r0 = r0.m1055layoutNN6EwU(r1, r3, r4)
            return r0
    }

    /* renamed from: layoutText-K40F9xA  reason: not valid java name */
    private final androidx.compose.ui.text.MultiParagraph m1053layoutTextK40F9xA(long r10, androidx.compose.ui.unit.LayoutDirection r12) {
            r9 = this;
            r9.layoutIntrinsics(r12)
            int r12 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r10)
            boolean r0 = r9.softWrap
            if (r0 != 0) goto L19
            int r0 = r9.overflow
            androidx.compose.ui.text.style.TextOverflow$Companion r1 = androidx.compose.ui.text.style.TextOverflow.Companion
            int r1 = r1.m6238getEllipsisgIe3tQ8()
            boolean r0 = androidx.compose.ui.text.style.TextOverflow.m6230equalsimpl0(r0, r1)
            if (r0 == 0) goto L24
        L19:
            boolean r0 = androidx.compose.ui.unit.Constraints.m6248getHasBoundedWidthimpl(r10)
            if (r0 == 0) goto L24
            int r0 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r10)
            goto L27
        L24:
            r0 = 2147483647(0x7fffffff, float:NaN)
        L27:
            boolean r1 = r9.softWrap
            if (r1 != 0) goto L3b
            int r1 = r9.overflow
            androidx.compose.ui.text.style.TextOverflow$Companion r2 = androidx.compose.ui.text.style.TextOverflow.Companion
            int r2 = r2.m6238getEllipsisgIe3tQ8()
            boolean r1 = androidx.compose.ui.text.style.TextOverflow.m6230equalsimpl0(r1, r2)
            if (r1 == 0) goto L3b
            r1 = 1
            goto L3d
        L3b:
            int r1 = r9.maxLines
        L3d:
            r6 = r1
            if (r12 != r0) goto L41
            goto L49
        L41:
            int r1 = r9.getMaxIntrinsicWidth()
            int r0 = kotlin.ranges.RangesKt.coerceIn(r1, r12, r0)
        L49:
            androidx.compose.ui.text.MultiParagraph r12 = new androidx.compose.ui.text.MultiParagraph
            androidx.compose.ui.text.MultiParagraphIntrinsics r3 = r9.getNonNullIntrinsics()
            androidx.compose.ui.unit.Constraints$Companion r1 = androidx.compose.ui.unit.Constraints.Companion
            int r10 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r10)
            r11 = 0
            long r4 = r1.m6261fitPrioritizingWidthZbe2FdA(r11, r0, r11, r10)
            int r10 = r9.overflow
            androidx.compose.ui.text.style.TextOverflow$Companion r11 = androidx.compose.ui.text.style.TextOverflow.Companion
            int r11 = r11.m6238getEllipsisgIe3tQ8()
            boolean r7 = androidx.compose.ui.text.style.TextOverflow.m6230equalsimpl0(r10, r11)
            r8 = 0
            r2 = r12
            r2.<init>(r3, r4, r6, r7, r8)
            return r12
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

    public final androidx.compose.ui.unit.LayoutDirection getIntrinsicsLayoutDirection$foundation_release() {
            r1 = this;
            androidx.compose.ui.unit.LayoutDirection r0 = r1.intrinsicsLayoutDirection
            return r0
    }

    public final int getMaxIntrinsicWidth() {
            r1 = this;
            androidx.compose.ui.text.MultiParagraphIntrinsics r0 = r1.getNonNullIntrinsics()
            float r0 = r0.getMaxIntrinsicWidth()
            int r0 = androidx.compose.foundation.text.TextDelegateKt.ceilToIntPx(r0)
            return r0
    }

    public final int getMaxLines() {
            r1 = this;
            int r0 = r1.maxLines
            return r0
    }

    public final int getMinIntrinsicWidth() {
            r1 = this;
            androidx.compose.ui.text.MultiParagraphIntrinsics r0 = r1.getNonNullIntrinsics()
            float r0 = r0.getMinIntrinsicWidth()
            int r0 = androidx.compose.foundation.text.TextDelegateKt.ceilToIntPx(r0)
            return r0
    }

    public final int getMinLines() {
            r1 = this;
            int r0 = r1.minLines
            return r0
    }

    /* renamed from: getOverflow-gIe3tQ8  reason: not valid java name */
    public final int m1054getOverflowgIe3tQ8() {
            r1 = this;
            int r0 = r1.overflow
            return r0
    }

    public final androidx.compose.ui.text.MultiParagraphIntrinsics getParagraphIntrinsics$foundation_release() {
            r1 = this;
            androidx.compose.ui.text.MultiParagraphIntrinsics r0 = r1.paragraphIntrinsics
            return r0
    }

    public final java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.Placeholder>> getPlaceholders() {
            r1 = this;
            java.util.List<androidx.compose.ui.text.AnnotatedString$Range<androidx.compose.ui.text.Placeholder>> r0 = r1.placeholders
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

    /* renamed from: layout-NN6Ew-U  reason: not valid java name */
    public final androidx.compose.ui.text.TextLayoutResult m1055layoutNN6EwU(long r22, androidx.compose.ui.unit.LayoutDirection r24, androidx.compose.ui.text.TextLayoutResult r25) {
            r21 = this;
            r0 = r21
            r14 = r22
            r13 = r25
            if (r13 == 0) goto L9a
            androidx.compose.ui.text.AnnotatedString r2 = r0.text
            androidx.compose.ui.text.TextStyle r3 = r0.style
            java.util.List<androidx.compose.ui.text.AnnotatedString$Range<androidx.compose.ui.text.Placeholder>> r4 = r0.placeholders
            int r5 = r0.maxLines
            boolean r6 = r0.softWrap
            int r7 = r0.overflow
            androidx.compose.ui.unit.Density r8 = r0.density
            androidx.compose.ui.text.font.FontFamily$Resolver r10 = r0.fontFamilyResolver
            r1 = r25
            r9 = r24
            r11 = r22
            boolean r1 = androidx.compose.foundation.text.TextLayoutHelperKt.m1088canReuse7_7YC6M(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            if (r1 == 0) goto L9a
            androidx.compose.ui.text.TextLayoutInput r11 = new androidx.compose.ui.text.TextLayoutInput
            androidx.compose.ui.text.TextLayoutInput r1 = r25.getLayoutInput()
            androidx.compose.ui.text.AnnotatedString r2 = r1.getText()
            androidx.compose.ui.text.TextStyle r3 = r0.style
            androidx.compose.ui.text.TextLayoutInput r1 = r25.getLayoutInput()
            java.util.List r4 = r1.getPlaceholders()
            androidx.compose.ui.text.TextLayoutInput r1 = r25.getLayoutInput()
            int r5 = r1.getMaxLines()
            androidx.compose.ui.text.TextLayoutInput r1 = r25.getLayoutInput()
            boolean r6 = r1.getSoftWrap()
            androidx.compose.ui.text.TextLayoutInput r1 = r25.getLayoutInput()
            int r7 = r1.m5753getOverflowgIe3tQ8()
            androidx.compose.ui.text.TextLayoutInput r1 = r25.getLayoutInput()
            androidx.compose.ui.unit.Density r8 = r1.getDensity()
            androidx.compose.ui.text.TextLayoutInput r1 = r25.getLayoutInput()
            androidx.compose.ui.unit.LayoutDirection r9 = r1.getLayoutDirection()
            androidx.compose.ui.text.TextLayoutInput r1 = r25.getLayoutInput()
            androidx.compose.ui.text.font.FontFamily$Resolver r10 = r1.getFontFamilyResolver()
            r16 = 0
            r1 = r11
            r0 = r11
            r11 = r22
            r13 = r16
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r13)
            androidx.compose.ui.text.MultiParagraph r1 = r25.getMultiParagraph()
            float r1 = r1.getWidth()
            int r1 = androidx.compose.foundation.text.TextDelegateKt.ceilToIntPx(r1)
            androidx.compose.ui.text.MultiParagraph r2 = r25.getMultiParagraph()
            float r2 = r2.getHeight()
            int r2 = androidx.compose.foundation.text.TextDelegateKt.ceilToIntPx(r2)
            long r1 = androidx.compose.ui.unit.IntSizeKt.IntSize(r1, r2)
            long r1 = androidx.compose.ui.unit.ConstraintsKt.m6266constrain4WqzIAM(r14, r1)
            r3 = r25
            androidx.compose.ui.text.TextLayoutResult r0 = r3.m5755copyO0kMr_c(r0, r1)
            return r0
        L9a:
            androidx.compose.ui.text.MultiParagraph r0 = r21.m1053layoutTextK40F9xA(r22, r24)
            float r1 = r0.getWidth()
            int r1 = androidx.compose.foundation.text.TextDelegateKt.ceilToIntPx(r1)
            float r2 = r0.getHeight()
            int r2 = androidx.compose.foundation.text.TextDelegateKt.ceilToIntPx(r2)
            long r1 = androidx.compose.ui.unit.IntSizeKt.IntSize(r1, r2)
            long r16 = androidx.compose.ui.unit.ConstraintsKt.m6266constrain4WqzIAM(r14, r1)
            androidx.compose.ui.text.TextLayoutResult r18 = new androidx.compose.ui.text.TextLayoutResult
            androidx.compose.ui.text.TextLayoutInput r19 = new androidx.compose.ui.text.TextLayoutInput
            r13 = r21
            androidx.compose.ui.text.AnnotatedString r2 = r13.text
            androidx.compose.ui.text.TextStyle r3 = r13.style
            java.util.List<androidx.compose.ui.text.AnnotatedString$Range<androidx.compose.ui.text.Placeholder>> r4 = r13.placeholders
            int r5 = r13.maxLines
            boolean r6 = r13.softWrap
            int r7 = r13.overflow
            androidx.compose.ui.unit.Density r8 = r13.density
            androidx.compose.ui.text.font.FontFamily$Resolver r10 = r13.fontFamilyResolver
            r20 = 0
            r1 = r19
            r9 = r24
            r11 = r22
            r13 = r20
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r13)
            r6 = 0
            r1 = r18
            r2 = r19
            r3 = r0
            r4 = r16
            r1.<init>(r2, r3, r4, r6)
            return r18
    }

    public final void layoutIntrinsics(androidx.compose.ui.unit.LayoutDirection r9) {
            r8 = this;
            androidx.compose.ui.text.MultiParagraphIntrinsics r0 = r8.paragraphIntrinsics
            if (r0 == 0) goto Le
            androidx.compose.ui.unit.LayoutDirection r1 = r8.intrinsicsLayoutDirection
            if (r9 != r1) goto Le
            boolean r1 = r0.getHasStaleResolvedFonts()
            if (r1 == 0) goto L24
        Le:
            r8.intrinsicsLayoutDirection = r9
            androidx.compose.ui.text.AnnotatedString r3 = r8.text
            androidx.compose.ui.text.TextStyle r0 = r8.style
            androidx.compose.ui.text.TextStyle r4 = androidx.compose.ui.text.TextStyleKt.resolveDefaults(r0, r9)
            androidx.compose.ui.unit.Density r6 = r8.density
            androidx.compose.ui.text.font.FontFamily$Resolver r7 = r8.fontFamilyResolver
            java.util.List<androidx.compose.ui.text.AnnotatedString$Range<androidx.compose.ui.text.Placeholder>> r5 = r8.placeholders
            androidx.compose.ui.text.MultiParagraphIntrinsics r0 = new androidx.compose.ui.text.MultiParagraphIntrinsics
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7)
        L24:
            r8.paragraphIntrinsics = r0
            return
    }

    public final void setIntrinsicsLayoutDirection$foundation_release(androidx.compose.ui.unit.LayoutDirection r1) {
            r0 = this;
            r0.intrinsicsLayoutDirection = r1
            return
    }

    public final void setParagraphIntrinsics$foundation_release(androidx.compose.ui.text.MultiParagraphIntrinsics r1) {
            r0 = this;
            r0.paragraphIntrinsics = r1
            return
    }
}
