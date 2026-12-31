package androidx.compose.ui.text;
/* compiled from: MultiParagraph.kt */
@kotlin.Metadata(d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B+\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nBY\b\u0017\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u0010\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016¢\u0006\u0002\u0010\u0017BY\b\u0017\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u0010\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\u001aBY\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u001b\u001a\u00020\u001c\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u0010\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\u001dB)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u001b\u001a\u00020\u001c\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\u001eJ*\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020>2\b\b\u0001\u0010B\u001a\u00020\u0005ø\u0001\u0000¢\u0006\u0004\bC\u0010DJ\u000e\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020\u0005J\u000e\u0010H\u001a\u00020:2\u0006\u0010G\u001a\u00020\u0005J\u000e\u0010I\u001a\u00020:2\u0006\u0010G\u001a\u00020\u0005J\u0016\u0010J\u001a\u00020\t2\u0006\u0010G\u001a\u00020\u00052\u0006\u0010K\u001a\u00020\u0007J\u000e\u0010L\u001a\u00020\t2\u0006\u0010M\u001a\u00020\u0005J\u000e\u0010N\u001a\u00020\t2\u0006\u0010M\u001a\u00020\u0005J\u0018\u0010O\u001a\u00020\u00052\u0006\u0010M\u001a\u00020\u00052\b\b\u0002\u0010P\u001a\u00020\u0007J\u000e\u0010Q\u001a\u00020\u00052\u0006\u0010G\u001a\u00020\u0005J\u000e\u0010R\u001a\u00020\u00052\u0006\u0010S\u001a\u00020\tJ\u000e\u0010T\u001a\u00020\t2\u0006\u0010M\u001a\u00020\u0005J\u000e\u0010U\u001a\u00020\t2\u0006\u0010M\u001a\u00020\u0005J\u000e\u0010V\u001a\u00020\t2\u0006\u0010M\u001a\u00020\u0005J\u000e\u0010W\u001a\u00020\u00052\u0006\u0010M\u001a\u00020\u0005J\u000e\u0010X\u001a\u00020\t2\u0006\u0010M\u001a\u00020\u0005J\u000e\u0010Y\u001a\u00020\t2\u0006\u0010M\u001a\u00020\u0005J\u0018\u0010Z\u001a\u00020\u00052\u0006\u0010[\u001a\u00020\\ø\u0001\u0000¢\u0006\u0004\b]\u0010^J\u000e\u0010_\u001a\u00020F2\u0006\u0010G\u001a\u00020\u0005J\u0016\u0010`\u001a\u00020a2\u0006\u0010b\u001a\u00020\u00052\u0006\u0010c\u001a\u00020\u0005J(\u0010d\u001a\u00020@2\u0006\u0010e\u001a\u00020:2\u0006\u0010f\u001a\u00020g2\u0006\u0010h\u001a\u00020iø\u0001\u0000¢\u0006\u0004\bj\u0010kJ\u001b\u0010l\u001a\u00020@2\u0006\u0010G\u001a\u00020\u0005ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bm\u0010nJ\u000e\u0010o\u001a\u00020\u00072\u0006\u0010M\u001a\u00020\u0005JY\u0010p\u001a\u00020q2\u0006\u0010r\u001a\u00020s2\u0006\u0010t\u001a\u00020u2\b\b\u0002\u0010v\u001a\u00020\t2\n\b\u0002\u0010w\u001a\u0004\u0018\u00010x2\n\b\u0002\u0010y\u001a\u0004\u0018\u00010z2\n\b\u0002\u0010{\u001a\u0004\u0018\u00010|2\b\b\u0002\u0010}\u001a\u00020~ø\u0001\u0000¢\u0006\u0005\b\u007f\u0010\u0080\u0001J@\u0010p\u001a\u00020q2\u0006\u0010r\u001a\u00020s2\n\b\u0002\u0010\u0081\u0001\u001a\u00030\u0082\u00012\n\b\u0002\u0010w\u001a\u0004\u0018\u00010x2\n\b\u0002\u0010y\u001a\u0004\u0018\u00010zH\u0007ø\u0001\u0000¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001JT\u0010p\u001a\u00020q2\u0006\u0010r\u001a\u00020s2\n\b\u0002\u0010\u0081\u0001\u001a\u00030\u0082\u00012\n\b\u0002\u0010w\u001a\u0004\u0018\u00010x2\n\b\u0002\u0010y\u001a\u0004\u0018\u00010z2\n\b\u0002\u0010{\u001a\u0004\u0018\u00010|2\b\b\u0002\u0010}\u001a\u00020~ø\u0001\u0000¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u0011\u0010\u0087\u0001\u001a\u00020q2\u0006\u0010G\u001a\u00020\u0005H\u0002J\u0011\u0010\u0088\u0001\u001a\u00020q2\u0006\u0010G\u001a\u00020\u0005H\u0002J\u0011\u0010\u0089\u0001\u001a\u00020q2\u0006\u0010M\u001a\u00020\u0005H\u0002R\u0014\u0010\u000b\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0011\u0010!\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010$\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0011\u0010'\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b(\u0010&R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010+\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b,\u0010&R\u0011\u0010-\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u00100\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b1\u0010&R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b2\u0010/R\u0011\u00103\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b4\u0010&R\u001a\u00105\u001a\b\u0012\u0004\u0012\u0002060\u0010X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0019\u00109\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010:0\u0010¢\u0006\b\n\u0000\u001a\u0004\b;\u00108R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b<\u0010&\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u008a\u0001"}, d2 = {"Landroidx/compose/ui/text/MultiParagraph;", "", "intrinsics", "Landroidx/compose/ui/text/MultiParagraphIntrinsics;", "maxLines", "", "ellipsis", "", "width", "", "(Landroidx/compose/ui/text/MultiParagraphIntrinsics;IZF)V", "annotatedString", "Landroidx/compose/ui/text/AnnotatedString;", "style", "Landroidx/compose/ui/text/TextStyle;", "placeholders", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/Placeholder;", "density", "Landroidx/compose/ui/unit/Density;", "resourceLoader", "Landroidx/compose/ui/text/font/Font$ResourceLoader;", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/text/TextStyle;Ljava/util/List;IZFLandroidx/compose/ui/unit/Density;Landroidx/compose/ui/text/font/Font$ResourceLoader;)V", "fontFamilyResolver", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/text/TextStyle;FLandroidx/compose/ui/unit/Density;Landroidx/compose/ui/text/font/FontFamily$Resolver;Ljava/util/List;IZ)V", "constraints", "Landroidx/compose/ui/unit/Constraints;", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/text/TextStyle;JLandroidx/compose/ui/unit/Density;Landroidx/compose/ui/text/font/FontFamily$Resolver;Ljava/util/List;IZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "(Landroidx/compose/ui/text/MultiParagraphIntrinsics;JIZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getAnnotatedString", "()Landroidx/compose/ui/text/AnnotatedString;", "didExceedMaxLines", "getDidExceedMaxLines", "()Z", "firstBaseline", "getFirstBaseline", "()F", "height", "getHeight", "getIntrinsics", "()Landroidx/compose/ui/text/MultiParagraphIntrinsics;", "lastBaseline", "getLastBaseline", "lineCount", "getLineCount", "()I", "maxIntrinsicWidth", "getMaxIntrinsicWidth", "getMaxLines", "minIntrinsicWidth", "getMinIntrinsicWidth", "paragraphInfoList", "Landroidx/compose/ui/text/ParagraphInfo;", "getParagraphInfoList$ui_text_release", "()Ljava/util/List;", "placeholderRects", "Landroidx/compose/ui/geometry/Rect;", "getPlaceholderRects", "getWidth", "fillBoundingBoxes", "", "range", "Landroidx/compose/ui/text/TextRange;", "array", "arrayStart", "fillBoundingBoxes-8ffj60Q", "(J[FI)[F", "getBidiRunDirection", "Landroidx/compose/ui/text/style/ResolvedTextDirection;", "offset", "getBoundingBox", "getCursorRect", "getHorizontalPosition", "usePrimaryDirection", "getLineBaseline", "lineIndex", "getLineBottom", "getLineEnd", "visibleEnd", "getLineForOffset", "getLineForVerticalPosition", "vertical", "getLineHeight", "getLineLeft", "getLineRight", "getLineStart", "getLineTop", "getLineWidth", "getOffsetForPosition", "position", "Landroidx/compose/ui/geometry/Offset;", "getOffsetForPosition-k-4lQ0M", "(J)I", "getParagraphDirection", "getPathForRange", "Landroidx/compose/ui/graphics/Path;", "start", "end", "getRangeForRect", "rect", "granularity", "Landroidx/compose/ui/text/TextGranularity;", "inclusionStrategy", "Landroidx/compose/ui/text/TextInclusionStrategy;", "getRangeForRect-8-6BmAI", "(Landroidx/compose/ui/geometry/Rect;ILandroidx/compose/ui/text/TextInclusionStrategy;)J", "getWordBoundary", "getWordBoundary--jx7JFs", "(I)J", "isLineEllipsized", "paint", "", "canvas", "Landroidx/compose/ui/graphics/Canvas;", "brush", "Landroidx/compose/ui/graphics/Brush;", "alpha", "shadow", "Landroidx/compose/ui/graphics/Shadow;", "decoration", "Landroidx/compose/ui/text/style/TextDecoration;", "drawStyle", "Landroidx/compose/ui/graphics/drawscope/DrawStyle;", "blendMode", "Landroidx/compose/ui/graphics/BlendMode;", "paint-hn5TExg", "(Landroidx/compose/ui/graphics/Canvas;Landroidx/compose/ui/graphics/Brush;FLandroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/drawscope/DrawStyle;I)V", "color", "Landroidx/compose/ui/graphics/Color;", "paint-RPmYEkk", "(Landroidx/compose/ui/graphics/Canvas;JLandroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/text/style/TextDecoration;)V", "paint-LG529CI", "(Landroidx/compose/ui/graphics/Canvas;JLandroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/drawscope/DrawStyle;I)V", "requireIndexInRange", "requireIndexInRangeInclusiveEnd", "requireLineIndexInRange", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MultiParagraph {
    public static final int $stable = 8;
    private final boolean didExceedMaxLines;
    private final float height;
    private final androidx.compose.ui.text.MultiParagraphIntrinsics intrinsics;
    private final int lineCount;
    private final int maxLines;
    private final java.util.List<androidx.compose.ui.text.ParagraphInfo> paragraphInfoList;
    private final java.util.List<androidx.compose.ui.geometry.Rect> placeholderRects;
    private final float width;

    static {
            return
    }

    @kotlin.Deprecated(message = "MultiParagraph that takes maximum allowed width is deprecated, pass constraints instead.", replaceWith = @kotlin.ReplaceWith(expression = "MultiParagraph(annotatedString, style, Constraints(maxWidth = ceil(width).toInt()), density, fontFamilyResolver, placeholders, maxLines, ellipsis)", imports = {"kotlin.math.ceil", "androidx.compose.ui.unit.Constraints"}))
    public MultiParagraph(androidx.compose.ui.text.AnnotatedString r8, androidx.compose.ui.text.TextStyle r9, float r10, androidx.compose.ui.unit.Density r11, androidx.compose.ui.text.font.FontFamily.Resolver r12, java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.Placeholder>> r13, int r14, boolean r15) {
            r7 = this;
            androidx.compose.ui.text.MultiParagraphIntrinsics r6 = new androidx.compose.ui.text.MultiParagraphIntrinsics
            r0 = r6
            r1 = r8
            r2 = r9
            r3 = r13
            r4 = r11
            r5 = r12
            r0.<init>(r1, r2, r3, r4, r5)
            int r9 = androidx.compose.ui.text.ParagraphKt.ceilToInt(r10)
            r12 = 13
            r13 = 0
            r8 = 0
            r10 = 0
            r11 = 0
            long r2 = androidx.compose.ui.unit.ConstraintsKt.Constraints$default(r8, r9, r10, r11, r12, r13)
            r8 = 0
            r0 = r7
            r1 = r6
            r4 = r14
            r5 = r15
            r6 = r8
            r0.<init>(r1, r2, r4, r5, r6)
            return
    }

    public /* synthetic */ MultiParagraph(androidx.compose.ui.text.AnnotatedString r12, androidx.compose.ui.text.TextStyle r13, float r14, androidx.compose.ui.unit.Density r15, androidx.compose.ui.text.font.FontFamily.Resolver r16, java.util.List r17, int r18, boolean r19, int r20, kotlin.jvm.internal.DefaultConstructorMarker r21) {
            r11 = this;
            r0 = r20
            r1 = r0 & 32
            if (r1 == 0) goto Lc
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
            r8 = r1
            goto Le
        Lc:
            r8 = r17
        Le:
            r1 = r0 & 64
            if (r1 == 0) goto L17
            r1 = 2147483647(0x7fffffff, float:NaN)
            r9 = r1
            goto L19
        L17:
            r9 = r18
        L19:
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L20
            r0 = 0
            r10 = r0
            goto L22
        L20:
            r10 = r19
        L22:
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            r7 = r16
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            return
    }

    private MultiParagraph(androidx.compose.ui.text.AnnotatedString r9, androidx.compose.ui.text.TextStyle r10, long r11, androidx.compose.ui.unit.Density r13, androidx.compose.ui.text.font.FontFamily.Resolver r14, java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.Placeholder>> r15, int r16, boolean r17) {
            r8 = this;
            androidx.compose.ui.text.MultiParagraphIntrinsics r6 = new androidx.compose.ui.text.MultiParagraphIntrinsics
            r0 = r6
            r1 = r9
            r2 = r10
            r3 = r15
            r4 = r13
            r5 = r14
            r0.<init>(r1, r2, r3, r4, r5)
            r7 = 0
            r0 = r8
            r1 = r6
            r2 = r11
            r4 = r16
            r5 = r17
            r6 = r7
            r0.<init>(r1, r2, r4, r5, r6)
            return
    }

    public /* synthetic */ MultiParagraph(androidx.compose.ui.text.AnnotatedString r14, androidx.compose.ui.text.TextStyle r15, long r16, androidx.compose.ui.unit.Density r18, androidx.compose.ui.text.font.FontFamily.Resolver r19, java.util.List r20, int r21, boolean r22, int r23, kotlin.jvm.internal.DefaultConstructorMarker r24) {
            r13 = this;
            r0 = r23
            r1 = r0 & 32
            if (r1 == 0) goto Lc
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
            r9 = r1
            goto Le
        Lc:
            r9 = r20
        Le:
            r1 = r0 & 64
            if (r1 == 0) goto L17
            r1 = 2147483647(0x7fffffff, float:NaN)
            r10 = r1
            goto L19
        L17:
            r10 = r21
        L19:
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L20
            r0 = 0
            r11 = r0
            goto L22
        L20:
            r11 = r22
        L22:
            r12 = 0
            r2 = r13
            r3 = r14
            r4 = r15
            r5 = r16
            r7 = r18
            r8 = r19
            r2.<init>(r3, r4, r5, r7, r8, r9, r10, r11, r12)
            return
    }

    public /* synthetic */ MultiParagraph(androidx.compose.ui.text.AnnotatedString r1, androidx.compose.ui.text.TextStyle r2, long r3, androidx.compose.ui.unit.Density r5, androidx.compose.ui.text.font.FontFamily.Resolver r6, java.util.List r7, int r8, boolean r9, kotlin.jvm.internal.DefaultConstructorMarker r10) {
            r0 = this;
            r0.<init>(r1, r2, r3, r5, r6, r7, r8, r9)
            return
    }

    @kotlin.Deprecated(message = "Font.ResourceLoader is deprecated, use fontFamilyResolver instead", replaceWith = @kotlin.ReplaceWith(expression = "MultiParagraph(annotatedString, style, placeholders, maxLines, ellipsis, width, density, fontFamilyResolver)", imports = {}))
    public MultiParagraph(androidx.compose.ui.text.AnnotatedString r14, androidx.compose.ui.text.TextStyle r15, java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.Placeholder>> r16, int r17, boolean r18, float r19, androidx.compose.ui.unit.Density r20, androidx.compose.ui.text.font.Font.ResourceLoader r21) {
            r13 = this;
            androidx.compose.ui.text.MultiParagraphIntrinsics r6 = new androidx.compose.ui.text.MultiParagraphIntrinsics
            androidx.compose.ui.text.font.FontFamily$Resolver r5 = androidx.compose.ui.text.font.DelegatingFontLoaderForDeprecatedUsage_androidKt.createFontFamilyResolver(r21)
            r0 = r6
            r1 = r14
            r2 = r15
            r3 = r16
            r4 = r20
            r0.<init>(r1, r2, r3, r4, r5)
            int r8 = androidx.compose.ui.text.ParagraphKt.ceilToInt(r19)
            r11 = 13
            r12 = 0
            r7 = 0
            r9 = 0
            r10 = 0
            long r2 = androidx.compose.ui.unit.ConstraintsKt.Constraints$default(r7, r8, r9, r10, r11, r12)
            r7 = 0
            r0 = r13
            r1 = r6
            r4 = r17
            r5 = r18
            r6 = r7
            r0.<init>(r1, r2, r4, r5, r6)
            return
    }

    public /* synthetic */ MultiParagraph(androidx.compose.ui.text.AnnotatedString r11, androidx.compose.ui.text.TextStyle r12, java.util.List r13, int r14, boolean r15, float r16, androidx.compose.ui.unit.Density r17, androidx.compose.ui.text.font.Font.ResourceLoader r18, int r19, kotlin.jvm.internal.DefaultConstructorMarker r20) {
            r10 = this;
            r0 = r19 & 4
            if (r0 == 0) goto La
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            r4 = r0
            goto Lb
        La:
            r4 = r13
        Lb:
            r0 = r19 & 8
            if (r0 == 0) goto L14
            r0 = 2147483647(0x7fffffff, float:NaN)
            r5 = r0
            goto L15
        L14:
            r5 = r14
        L15:
            r0 = r19 & 16
            if (r0 == 0) goto L1c
            r0 = 0
            r6 = r0
            goto L1d
        L1c:
            r6 = r15
        L1d:
            r1 = r10
            r2 = r11
            r3 = r12
            r7 = r16
            r8 = r17
            r9 = r18
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            return
    }

    @kotlin.Deprecated(message = "MultiParagraph that takes maximum allowed width is deprecated, pass constraints instead.", replaceWith = @kotlin.ReplaceWith(expression = "MultiParagraph(intrinsics, Constraints(maxWidth = ceil(width).toInt()), maxLines, ellipsis)", imports = {"kotlin.math.ceil", "androidx.compose.ui.unit.Constraints"}))
    public MultiParagraph(androidx.compose.ui.text.MultiParagraphIntrinsics r14, int r15, boolean r16, float r17) {
            r13 = this;
            int r1 = androidx.compose.ui.text.ParagraphKt.ceilToInt(r17)
            r4 = 13
            r5 = 0
            r0 = 0
            r2 = 0
            r3 = 0
            long r8 = androidx.compose.ui.unit.ConstraintsKt.Constraints$default(r0, r1, r2, r3, r4, r5)
            r12 = 0
            r6 = r13
            r7 = r14
            r10 = r15
            r11 = r16
            r6.<init>(r7, r8, r10, r11, r12)
            return
    }

    public /* synthetic */ MultiParagraph(androidx.compose.ui.text.MultiParagraphIntrinsics r1, int r2, boolean r3, float r4, int r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
            r0 = this;
            r6 = r5 & 2
            if (r6 == 0) goto L7
            r2 = 2147483647(0x7fffffff, float:NaN)
        L7:
            r5 = r5 & 4
            if (r5 == 0) goto Lc
            r3 = 0
        Lc:
            r0.<init>(r1, r2, r3, r4)
            return
    }

    private MultiParagraph(androidx.compose.ui.text.MultiParagraphIntrinsics r20, long r21, int r23, boolean r24) {
            r19 = this;
            r0 = r19
            r19.<init>()
            r1 = r20
            r0.intrinsics = r1
            r2 = r23
            r0.maxLines = r2
            int r2 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r21)
            if (r2 != 0) goto L155
            int r2 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r21)
            if (r2 != 0) goto L155
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.List r2 = (java.util.List) r2
            java.util.List r1 = r20.getInfoList$ui_text_release()
            int r3 = r1.size()
            r4 = 0
            r5 = 0
            r10 = r4
            r12 = r5
            r5 = r10
        L2d:
            if (r5 >= r3) goto Lb5
            java.lang.Object r6 = r1.get(r5)
            androidx.compose.ui.text.ParagraphIntrinsicInfo r6 = (androidx.compose.ui.text.ParagraphIntrinsicInfo) r6
            androidx.compose.ui.text.ParagraphIntrinsics r7 = r6.getIntrinsics()
            int r14 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r21)
            boolean r8 = androidx.compose.ui.unit.Constraints.m6247getHasBoundedHeightimpl(r21)
            if (r8 == 0) goto L51
            int r8 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r21)
            int r9 = androidx.compose.ui.text.ParagraphKt.ceilToInt(r12)
            int r8 = r8 - r9
            int r8 = kotlin.ranges.RangesKt.coerceAtLeast(r8, r4)
            goto L55
        L51:
            int r8 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r21)
        L55:
            r16 = r8
            r17 = 5
            r18 = 0
            r13 = 0
            r15 = 0
            long r8 = androidx.compose.ui.unit.ConstraintsKt.Constraints$default(r13, r14, r15, r16, r17, r18)
            int r11 = r0.maxLines
            int r11 = r11 - r10
            r14 = r24
            androidx.compose.ui.text.Paragraph r15 = androidx.compose.ui.text.ParagraphKt.m5668Paragraph_EkL_Y(r7, r8, r11, r14)
            float r7 = r15.getHeight()
            float r16 = r12 + r7
            int r7 = r15.getLineCount()
            int r13 = r10 + r7
            androidx.compose.ui.text.ParagraphInfo r11 = new androidx.compose.ui.text.ParagraphInfo
            int r8 = r6.getStartIndex()
            int r9 = r6.getEndIndex()
            r6 = r11
            r7 = r15
            r4 = r11
            r11 = r13
            r23 = r1
            r1 = r13
            r13 = r16
            r6.<init>(r7, r8, r9, r10, r11, r12, r13)
            r2.add(r4)
            boolean r4 = r15.getDidExceedMaxLines()
            if (r4 != 0) goto Lb0
            int r4 = r0.maxLines
            if (r1 != r4) goto La6
            androidx.compose.ui.text.MultiParagraphIntrinsics r4 = r0.intrinsics
            java.util.List r4 = r4.getInfoList$ui_text_release()
            int r4 = kotlin.collections.CollectionsKt.getLastIndex(r4)
            if (r5 == r4) goto La6
            goto Lb0
        La6:
            int r5 = r5 + 1
            r10 = r1
            r12 = r16
            r4 = 0
            r1 = r23
            goto L2d
        Lb0:
            r3 = 1
            r10 = r1
            r12 = r16
            goto Lb6
        Lb5:
            r3 = 0
        Lb6:
            r0.height = r12
            r0.lineCount = r10
            r0.didExceedMaxLines = r3
            r0.paragraphInfoList = r2
            int r1 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r21)
            float r1 = (float) r1
            r0.width = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            int r3 = r2.size()
            r1.<init>(r3)
            int r3 = r2.size()
            r4 = 0
        Ld3:
            r5 = 0
            if (r4 >= r3) goto L118
            java.lang.Object r6 = r2.get(r4)
            androidx.compose.ui.text.ParagraphInfo r6 = (androidx.compose.ui.text.ParagraphInfo) r6
            androidx.compose.ui.text.Paragraph r7 = r6.getParagraph()
            java.util.List r7 = r7.getPlaceholderRects()
            java.util.ArrayList r8 = new java.util.ArrayList
            int r9 = r7.size()
            r8.<init>(r9)
            int r9 = r7.size()
            r10 = 0
        Lf2:
            if (r10 >= r9) goto L10b
            java.lang.Object r11 = r7.get(r10)
            r12 = r8
            java.util.Collection r12 = (java.util.Collection) r12
            androidx.compose.ui.geometry.Rect r11 = (androidx.compose.ui.geometry.Rect) r11
            if (r11 == 0) goto L104
            androidx.compose.ui.geometry.Rect r11 = r6.toGlobal(r11)
            goto L105
        L104:
            r11 = r5
        L105:
            r12.add(r11)
            int r10 = r10 + 1
            goto Lf2
        L10b:
            java.util.List r8 = (java.util.List) r8
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            r5 = r1
            java.util.Collection r5 = (java.util.Collection) r5
            kotlin.collections.CollectionsKt.addAll(r5, r8)
            int r4 = r4 + 1
            goto Ld3
        L118:
            java.util.List r1 = (java.util.List) r1
            int r2 = r1.size()
            androidx.compose.ui.text.MultiParagraphIntrinsics r3 = r0.intrinsics
            java.util.List r3 = r3.getPlaceholders()
            int r3 = r3.size()
            if (r2 >= r3) goto L152
            r2 = r1
            java.util.Collection r2 = (java.util.Collection) r2
            androidx.compose.ui.text.MultiParagraphIntrinsics r3 = r0.intrinsics
            java.util.List r3 = r3.getPlaceholders()
            int r3 = r3.size()
            int r1 = r1.size()
            int r3 = r3 - r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r3)
            r4 = 0
        L142:
            if (r4 >= r3) goto L14a
            r1.add(r5)
            int r4 = r4 + 1
            goto L142
        L14a:
            java.util.List r1 = (java.util.List) r1
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.List r1 = kotlin.collections.CollectionsKt.plus(r2, r1)
        L152:
            r0.placeholderRects = r1
            return
        L155:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead."
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
    }

    public /* synthetic */ MultiParagraph(androidx.compose.ui.text.MultiParagraphIntrinsics r8, long r9, int r11, boolean r12, int r13, kotlin.jvm.internal.DefaultConstructorMarker r14) {
            r7 = this;
            r14 = r13 & 4
            if (r14 == 0) goto L7
            r11 = 2147483647(0x7fffffff, float:NaN)
        L7:
            r4 = r11
            r11 = r13 & 8
            if (r11 == 0) goto Ld
            r12 = 0
        Ld:
            r5 = r12
            r6 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            r0.<init>(r1, r2, r4, r5, r6)
            return
    }

    public /* synthetic */ MultiParagraph(androidx.compose.ui.text.MultiParagraphIntrinsics r1, long r2, int r4, boolean r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
            r0 = this;
            r0.<init>(r1, r2, r4, r5)
            return
    }

    private final androidx.compose.ui.text.AnnotatedString getAnnotatedString() {
            r1 = this;
            androidx.compose.ui.text.MultiParagraphIntrinsics r0 = r1.intrinsics
            androidx.compose.ui.text.AnnotatedString r0 = r0.getAnnotatedString()
            return r0
    }

    public static /* synthetic */ int getLineEnd$default(androidx.compose.ui.text.MultiParagraph r0, int r1, boolean r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            int r0 = r0.getLineEnd(r1, r2)
            return r0
    }

    /* renamed from: paint-LG529CI$default  reason: not valid java name */
    public static /* synthetic */ void m5646paintLG529CI$default(androidx.compose.ui.text.MultiParagraph r6, androidx.compose.ui.graphics.Canvas r7, long r8, androidx.compose.ui.graphics.Shadow r10, androidx.compose.ui.text.style.TextDecoration r11, androidx.compose.ui.graphics.drawscope.DrawStyle r12, int r13, int r14, java.lang.Object r15) {
            r0 = r14 & 2
            if (r0 == 0) goto Lb
            androidx.compose.ui.graphics.Color$Companion r0 = androidx.compose.ui.graphics.Color.Companion
            long r0 = r0.m3876getUnspecified0d7_KjU()
            goto Lc
        Lb:
            r0 = r8
        Lc:
            r2 = r14 & 4
            r3 = 0
            if (r2 == 0) goto L13
            r2 = r3
            goto L14
        L13:
            r2 = r10
        L14:
            r4 = r14 & 8
            if (r4 == 0) goto L1a
            r4 = r3
            goto L1b
        L1a:
            r4 = r11
        L1b:
            r5 = r14 & 16
            if (r5 == 0) goto L20
            goto L21
        L20:
            r3 = r12
        L21:
            r5 = r14 & 32
            if (r5 == 0) goto L2c
            androidx.compose.ui.graphics.drawscope.DrawScope$Companion r5 = androidx.compose.ui.graphics.drawscope.DrawScope.Companion
            int r5 = r5.m4398getDefaultBlendMode0nO6VwU()
            goto L2d
        L2c:
            r5 = r13
        L2d:
            r8 = r6
            r9 = r7
            r10 = r0
            r12 = r2
            r13 = r4
            r14 = r3
            r15 = r5
            r8.m5653paintLG529CI(r9, r10, r12, r13, r14, r15)
            return
    }

    /* renamed from: paint-RPmYEkk$default  reason: not valid java name */
    public static /* synthetic */ void m5647paintRPmYEkk$default(androidx.compose.ui.text.MultiParagraph r6, androidx.compose.ui.graphics.Canvas r7, long r8, androidx.compose.ui.graphics.Shadow r10, androidx.compose.ui.text.style.TextDecoration r11, int r12, java.lang.Object r13) {
            r13 = r12 & 2
            if (r13 == 0) goto La
            androidx.compose.ui.graphics.Color$Companion r8 = androidx.compose.ui.graphics.Color.Companion
            long r8 = r8.m3876getUnspecified0d7_KjU()
        La:
            r2 = r8
            r8 = r12 & 4
            r9 = 0
            if (r8 == 0) goto L12
            r4 = r9
            goto L13
        L12:
            r4 = r10
        L13:
            r8 = r12 & 8
            if (r8 == 0) goto L19
            r5 = r9
            goto L1a
        L19:
            r5 = r11
        L1a:
            r0 = r6
            r1 = r7
            r0.m5654paintRPmYEkk(r1, r2, r4, r5)
            return
    }

    /* renamed from: paint-hn5TExg$default  reason: not valid java name */
    public static /* synthetic */ void m5648painthn5TExg$default(androidx.compose.ui.text.MultiParagraph r9, androidx.compose.ui.graphics.Canvas r10, androidx.compose.ui.graphics.Brush r11, float r12, androidx.compose.ui.graphics.Shadow r13, androidx.compose.ui.text.style.TextDecoration r14, androidx.compose.ui.graphics.drawscope.DrawStyle r15, int r16, int r17, java.lang.Object r18) {
            r0 = r17 & 4
            if (r0 == 0) goto L8
            r0 = 2143289344(0x7fc00000, float:NaN)
            r4 = r0
            goto L9
        L8:
            r4 = r12
        L9:
            r0 = r17 & 8
            r1 = 0
            if (r0 == 0) goto L10
            r5 = r1
            goto L11
        L10:
            r5 = r13
        L11:
            r0 = r17 & 16
            if (r0 == 0) goto L17
            r6 = r1
            goto L18
        L17:
            r6 = r14
        L18:
            r0 = r17 & 32
            if (r0 == 0) goto L1e
            r7 = r1
            goto L1f
        L1e:
            r7 = r15
        L1f:
            r0 = r17 & 64
            if (r0 == 0) goto L2b
            androidx.compose.ui.graphics.drawscope.DrawScope$Companion r0 = androidx.compose.ui.graphics.drawscope.DrawScope.Companion
            int r0 = r0.m4398getDefaultBlendMode0nO6VwU()
            r8 = r0
            goto L2d
        L2b:
            r8 = r16
        L2d:
            r1 = r9
            r2 = r10
            r3 = r11
            r1.m5655painthn5TExg(r2, r3, r4, r5, r6, r7, r8)
            return
    }

    private final void requireIndexInRange(int r3) {
            r2 = this;
            if (r3 < 0) goto L11
            androidx.compose.ui.text.AnnotatedString r0 = r2.getAnnotatedString()
            java.lang.String r0 = r0.getText()
            int r0 = r0.length()
            if (r3 >= r0) goto L11
            return
        L11:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "offset("
            r0.<init>(r1)
            java.lang.StringBuilder r3 = r0.append(r3)
            java.lang.String r0 = ") is out of bounds [0, "
            java.lang.StringBuilder r3 = r3.append(r0)
            androidx.compose.ui.text.AnnotatedString r0 = r2.getAnnotatedString()
            int r0 = r0.length()
            java.lang.StringBuilder r3 = r3.append(r0)
            r0 = 41
            java.lang.StringBuilder r3 = r3.append(r0)
            java.lang.String r3 = r3.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
    }

    private final void requireIndexInRangeInclusiveEnd(int r3) {
            r2 = this;
            if (r3 < 0) goto L11
            androidx.compose.ui.text.AnnotatedString r0 = r2.getAnnotatedString()
            java.lang.String r0 = r0.getText()
            int r0 = r0.length()
            if (r3 > r0) goto L11
            return
        L11:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "offset("
            r0.<init>(r1)
            java.lang.StringBuilder r3 = r0.append(r3)
            java.lang.String r0 = ") is out of bounds [0, "
            java.lang.StringBuilder r3 = r3.append(r0)
            androidx.compose.ui.text.AnnotatedString r0 = r2.getAnnotatedString()
            int r0 = r0.length()
            java.lang.StringBuilder r3 = r3.append(r0)
            r0 = 93
            java.lang.StringBuilder r3 = r3.append(r0)
            java.lang.String r3 = r3.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
    }

    private final void requireLineIndexInRange(int r3) {
            r2 = this;
            if (r3 < 0) goto L7
            int r0 = r2.lineCount
            if (r3 >= r0) goto L7
            return
        L7:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "lineIndex("
            r0.<init>(r1)
            java.lang.StringBuilder r3 = r0.append(r3)
            java.lang.String r0 = ") is out of bounds [0, "
            java.lang.StringBuilder r3 = r3.append(r0)
            int r0 = r2.lineCount
            java.lang.StringBuilder r3 = r3.append(r0)
            r0 = 41
            java.lang.StringBuilder r3 = r3.append(r0)
            java.lang.String r3 = r3.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
    }

    /* renamed from: fillBoundingBoxes-8ffj60Q  reason: not valid java name */
    public final float[] m5649fillBoundingBoxes8ffj60Q(long r8, float[] r10, int r11) {
            r7 = this;
            int r0 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r8)
            r7.requireIndexInRange(r0)
            int r0 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r8)
            r7.requireIndexInRangeInclusiveEnd(r0)
            kotlin.jvm.internal.Ref$IntRef r5 = new kotlin.jvm.internal.Ref$IntRef
            r5.<init>()
            r5.element = r11
            kotlin.jvm.internal.Ref$FloatRef r6 = new kotlin.jvm.internal.Ref$FloatRef
            r6.<init>()
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r11 = r7.paragraphInfoList
            androidx.compose.ui.text.MultiParagraph$fillBoundingBoxes$1 r0 = new androidx.compose.ui.text.MultiParagraph$fillBoundingBoxes$1
            r1 = r0
            r2 = r8
            r4 = r10
            r1.<init>(r2, r4, r5, r6)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.ui.text.MultiParagraphKt.m5656findParagraphsByRangeSbBc2M(r11, r8, r0)
            return r10
    }

    public final androidx.compose.ui.text.style.ResolvedTextDirection getBidiRunDirection(int r3) {
            r2 = this;
            r2.requireIndexInRangeInclusiveEnd(r3)
            androidx.compose.ui.text.AnnotatedString r0 = r2.getAnnotatedString()
            int r0 = r0.length()
            if (r3 != r0) goto L14
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r0 = r2.paragraphInfoList
            int r0 = kotlin.collections.CollectionsKt.getLastIndex(r0)
            goto L1a
        L14:
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r0 = r2.paragraphInfoList
            int r0 = androidx.compose.ui.text.MultiParagraphKt.findParagraphByIndex(r0, r3)
        L1a:
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r1 = r2.paragraphInfoList
            java.lang.Object r0 = r1.get(r0)
            androidx.compose.ui.text.ParagraphInfo r0 = (androidx.compose.ui.text.ParagraphInfo) r0
            androidx.compose.ui.text.Paragraph r1 = r0.getParagraph()
            int r3 = r0.toLocalIndex(r3)
            androidx.compose.ui.text.style.ResolvedTextDirection r3 = r1.getBidiRunDirection(r3)
            return r3
    }

    public final androidx.compose.ui.geometry.Rect getBoundingBox(int r3) {
            r2 = this;
            r2.requireIndexInRange(r3)
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r0 = r2.paragraphInfoList
            int r0 = androidx.compose.ui.text.MultiParagraphKt.findParagraphByIndex(r0, r3)
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r1 = r2.paragraphInfoList
            java.lang.Object r0 = r1.get(r0)
            androidx.compose.ui.text.ParagraphInfo r0 = (androidx.compose.ui.text.ParagraphInfo) r0
            androidx.compose.ui.text.Paragraph r1 = r0.getParagraph()
            int r3 = r0.toLocalIndex(r3)
            androidx.compose.ui.geometry.Rect r3 = r1.getBoundingBox(r3)
            androidx.compose.ui.geometry.Rect r3 = r0.toGlobal(r3)
            return r3
    }

    public final androidx.compose.ui.geometry.Rect getCursorRect(int r3) {
            r2 = this;
            r2.requireIndexInRangeInclusiveEnd(r3)
            androidx.compose.ui.text.AnnotatedString r0 = r2.getAnnotatedString()
            int r0 = r0.length()
            if (r3 != r0) goto L14
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r0 = r2.paragraphInfoList
            int r0 = kotlin.collections.CollectionsKt.getLastIndex(r0)
            goto L1a
        L14:
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r0 = r2.paragraphInfoList
            int r0 = androidx.compose.ui.text.MultiParagraphKt.findParagraphByIndex(r0, r3)
        L1a:
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r1 = r2.paragraphInfoList
            java.lang.Object r0 = r1.get(r0)
            androidx.compose.ui.text.ParagraphInfo r0 = (androidx.compose.ui.text.ParagraphInfo) r0
            androidx.compose.ui.text.Paragraph r1 = r0.getParagraph()
            int r3 = r0.toLocalIndex(r3)
            androidx.compose.ui.geometry.Rect r3 = r1.getCursorRect(r3)
            androidx.compose.ui.geometry.Rect r3 = r0.toGlobal(r3)
            return r3
    }

    public final boolean getDidExceedMaxLines() {
            r1 = this;
            boolean r0 = r1.didExceedMaxLines
            return r0
    }

    public final float getFirstBaseline() {
            r2 = this;
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r0 = r2.paragraphInfoList
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto La
            r0 = 0
            goto L1b
        La:
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r0 = r2.paragraphInfoList
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            androidx.compose.ui.text.ParagraphInfo r0 = (androidx.compose.ui.text.ParagraphInfo) r0
            androidx.compose.ui.text.Paragraph r0 = r0.getParagraph()
            float r0 = r0.getFirstBaseline()
        L1b:
            return r0
    }

    public final float getHeight() {
            r1 = this;
            float r0 = r1.height
            return r0
    }

    public final float getHorizontalPosition(int r3, boolean r4) {
            r2 = this;
            r2.requireIndexInRangeInclusiveEnd(r3)
            androidx.compose.ui.text.AnnotatedString r0 = r2.getAnnotatedString()
            int r0 = r0.length()
            if (r3 != r0) goto L14
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r0 = r2.paragraphInfoList
            int r0 = kotlin.collections.CollectionsKt.getLastIndex(r0)
            goto L1a
        L14:
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r0 = r2.paragraphInfoList
            int r0 = androidx.compose.ui.text.MultiParagraphKt.findParagraphByIndex(r0, r3)
        L1a:
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r1 = r2.paragraphInfoList
            java.lang.Object r0 = r1.get(r0)
            androidx.compose.ui.text.ParagraphInfo r0 = (androidx.compose.ui.text.ParagraphInfo) r0
            androidx.compose.ui.text.Paragraph r1 = r0.getParagraph()
            int r3 = r0.toLocalIndex(r3)
            float r3 = r1.getHorizontalPosition(r3, r4)
            return r3
    }

    public final androidx.compose.ui.text.MultiParagraphIntrinsics getIntrinsics() {
            r1 = this;
            androidx.compose.ui.text.MultiParagraphIntrinsics r0 = r1.intrinsics
            return r0
    }

    public final float getLastBaseline() {
            r2 = this;
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r0 = r2.paragraphInfoList
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto La
            r0 = 0
            goto L1e
        La:
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r0 = r2.paragraphInfoList
            java.lang.Object r0 = kotlin.collections.CollectionsKt.last(r0)
            androidx.compose.ui.text.ParagraphInfo r0 = (androidx.compose.ui.text.ParagraphInfo) r0
            androidx.compose.ui.text.Paragraph r1 = r0.getParagraph()
            float r1 = r1.getLastBaseline()
            float r0 = r0.toGlobalYPosition(r1)
        L1e:
            return r0
    }

    public final float getLineBaseline(int r3) {
            r2 = this;
            r2.requireLineIndexInRange(r3)
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r0 = r2.paragraphInfoList
            int r0 = androidx.compose.ui.text.MultiParagraphKt.findParagraphByLineIndex(r0, r3)
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r1 = r2.paragraphInfoList
            java.lang.Object r0 = r1.get(r0)
            androidx.compose.ui.text.ParagraphInfo r0 = (androidx.compose.ui.text.ParagraphInfo) r0
            androidx.compose.ui.text.Paragraph r1 = r0.getParagraph()
            int r3 = r0.toLocalLineIndex(r3)
            float r3 = r1.getLineBaseline(r3)
            float r3 = r0.toGlobalYPosition(r3)
            return r3
    }

    public final float getLineBottom(int r3) {
            r2 = this;
            r2.requireLineIndexInRange(r3)
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r0 = r2.paragraphInfoList
            int r0 = androidx.compose.ui.text.MultiParagraphKt.findParagraphByLineIndex(r0, r3)
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r1 = r2.paragraphInfoList
            java.lang.Object r0 = r1.get(r0)
            androidx.compose.ui.text.ParagraphInfo r0 = (androidx.compose.ui.text.ParagraphInfo) r0
            androidx.compose.ui.text.Paragraph r1 = r0.getParagraph()
            int r3 = r0.toLocalLineIndex(r3)
            float r3 = r1.getLineBottom(r3)
            float r3 = r0.toGlobalYPosition(r3)
            return r3
    }

    public final int getLineCount() {
            r1 = this;
            int r0 = r1.lineCount
            return r0
    }

    public final int getLineEnd(int r3, boolean r4) {
            r2 = this;
            r2.requireLineIndexInRange(r3)
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r0 = r2.paragraphInfoList
            int r0 = androidx.compose.ui.text.MultiParagraphKt.findParagraphByLineIndex(r0, r3)
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r1 = r2.paragraphInfoList
            java.lang.Object r0 = r1.get(r0)
            androidx.compose.ui.text.ParagraphInfo r0 = (androidx.compose.ui.text.ParagraphInfo) r0
            androidx.compose.ui.text.Paragraph r1 = r0.getParagraph()
            int r3 = r0.toLocalLineIndex(r3)
            int r3 = r1.getLineEnd(r3, r4)
            int r3 = r0.toGlobalIndex(r3)
            return r3
    }

    public final int getLineForOffset(int r3) {
            r2 = this;
            androidx.compose.ui.text.AnnotatedString r0 = r2.getAnnotatedString()
            int r0 = r0.length()
            if (r3 < r0) goto L11
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r0 = r2.paragraphInfoList
            int r0 = kotlin.collections.CollectionsKt.getLastIndex(r0)
            goto L1b
        L11:
            if (r3 >= 0) goto L15
            r0 = 0
            goto L1b
        L15:
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r0 = r2.paragraphInfoList
            int r0 = androidx.compose.ui.text.MultiParagraphKt.findParagraphByIndex(r0, r3)
        L1b:
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r1 = r2.paragraphInfoList
            java.lang.Object r0 = r1.get(r0)
            androidx.compose.ui.text.ParagraphInfo r0 = (androidx.compose.ui.text.ParagraphInfo) r0
            androidx.compose.ui.text.Paragraph r1 = r0.getParagraph()
            int r3 = r0.toLocalIndex(r3)
            int r3 = r1.getLineForOffset(r3)
            int r3 = r0.toGlobalLineIndex(r3)
            return r3
    }

    public final int getLineForVerticalPosition(float r3) {
            r2 = this;
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r0 = r2.paragraphInfoList
            int r0 = androidx.compose.ui.text.MultiParagraphKt.findParagraphByY(r0, r3)
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r1 = r2.paragraphInfoList
            java.lang.Object r0 = r1.get(r0)
            androidx.compose.ui.text.ParagraphInfo r0 = (androidx.compose.ui.text.ParagraphInfo) r0
            int r1 = r0.getLength()
            if (r1 != 0) goto L19
            int r3 = r0.getStartLineIndex()
            goto L29
        L19:
            androidx.compose.ui.text.Paragraph r1 = r0.getParagraph()
            float r3 = r0.toLocalYPosition(r3)
            int r3 = r1.getLineForVerticalPosition(r3)
            int r3 = r0.toGlobalLineIndex(r3)
        L29:
            return r3
    }

    public final float getLineHeight(int r3) {
            r2 = this;
            r2.requireLineIndexInRange(r3)
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r0 = r2.paragraphInfoList
            int r0 = androidx.compose.ui.text.MultiParagraphKt.findParagraphByLineIndex(r0, r3)
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r1 = r2.paragraphInfoList
            java.lang.Object r0 = r1.get(r0)
            androidx.compose.ui.text.ParagraphInfo r0 = (androidx.compose.ui.text.ParagraphInfo) r0
            androidx.compose.ui.text.Paragraph r1 = r0.getParagraph()
            int r3 = r0.toLocalLineIndex(r3)
            float r3 = r1.getLineHeight(r3)
            return r3
    }

    public final float getLineLeft(int r3) {
            r2 = this;
            r2.requireLineIndexInRange(r3)
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r0 = r2.paragraphInfoList
            int r0 = androidx.compose.ui.text.MultiParagraphKt.findParagraphByLineIndex(r0, r3)
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r1 = r2.paragraphInfoList
            java.lang.Object r0 = r1.get(r0)
            androidx.compose.ui.text.ParagraphInfo r0 = (androidx.compose.ui.text.ParagraphInfo) r0
            androidx.compose.ui.text.Paragraph r1 = r0.getParagraph()
            int r3 = r0.toLocalLineIndex(r3)
            float r3 = r1.getLineLeft(r3)
            return r3
    }

    public final float getLineRight(int r3) {
            r2 = this;
            r2.requireLineIndexInRange(r3)
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r0 = r2.paragraphInfoList
            int r0 = androidx.compose.ui.text.MultiParagraphKt.findParagraphByLineIndex(r0, r3)
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r1 = r2.paragraphInfoList
            java.lang.Object r0 = r1.get(r0)
            androidx.compose.ui.text.ParagraphInfo r0 = (androidx.compose.ui.text.ParagraphInfo) r0
            androidx.compose.ui.text.Paragraph r1 = r0.getParagraph()
            int r3 = r0.toLocalLineIndex(r3)
            float r3 = r1.getLineRight(r3)
            return r3
    }

    public final int getLineStart(int r3) {
            r2 = this;
            r2.requireLineIndexInRange(r3)
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r0 = r2.paragraphInfoList
            int r0 = androidx.compose.ui.text.MultiParagraphKt.findParagraphByLineIndex(r0, r3)
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r1 = r2.paragraphInfoList
            java.lang.Object r0 = r1.get(r0)
            androidx.compose.ui.text.ParagraphInfo r0 = (androidx.compose.ui.text.ParagraphInfo) r0
            androidx.compose.ui.text.Paragraph r1 = r0.getParagraph()
            int r3 = r0.toLocalLineIndex(r3)
            int r3 = r1.getLineStart(r3)
            int r3 = r0.toGlobalIndex(r3)
            return r3
    }

    public final float getLineTop(int r3) {
            r2 = this;
            r2.requireLineIndexInRange(r3)
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r0 = r2.paragraphInfoList
            int r0 = androidx.compose.ui.text.MultiParagraphKt.findParagraphByLineIndex(r0, r3)
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r1 = r2.paragraphInfoList
            java.lang.Object r0 = r1.get(r0)
            androidx.compose.ui.text.ParagraphInfo r0 = (androidx.compose.ui.text.ParagraphInfo) r0
            androidx.compose.ui.text.Paragraph r1 = r0.getParagraph()
            int r3 = r0.toLocalLineIndex(r3)
            float r3 = r1.getLineTop(r3)
            float r3 = r0.toGlobalYPosition(r3)
            return r3
    }

    public final float getLineWidth(int r3) {
            r2 = this;
            r2.requireLineIndexInRange(r3)
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r0 = r2.paragraphInfoList
            int r0 = androidx.compose.ui.text.MultiParagraphKt.findParagraphByLineIndex(r0, r3)
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r1 = r2.paragraphInfoList
            java.lang.Object r0 = r1.get(r0)
            androidx.compose.ui.text.ParagraphInfo r0 = (androidx.compose.ui.text.ParagraphInfo) r0
            androidx.compose.ui.text.Paragraph r1 = r0.getParagraph()
            int r3 = r0.toLocalLineIndex(r3)
            float r3 = r1.getLineWidth(r3)
            return r3
    }

    public final float getMaxIntrinsicWidth() {
            r1 = this;
            androidx.compose.ui.text.MultiParagraphIntrinsics r0 = r1.intrinsics
            float r0 = r0.getMaxIntrinsicWidth()
            return r0
    }

    public final int getMaxLines() {
            r1 = this;
            int r0 = r1.maxLines
            return r0
    }

    public final float getMinIntrinsicWidth() {
            r1 = this;
            androidx.compose.ui.text.MultiParagraphIntrinsics r0 = r1.intrinsics
            float r0 = r0.getMinIntrinsicWidth()
            return r0
    }

    /* renamed from: getOffsetForPosition-k-4lQ0M  reason: not valid java name */
    public final int m5650getOffsetForPositionk4lQ0M(long r3) {
            r2 = this;
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r0 = r2.paragraphInfoList
            float r1 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r3)
            int r0 = androidx.compose.ui.text.MultiParagraphKt.findParagraphByY(r0, r1)
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r1 = r2.paragraphInfoList
            java.lang.Object r0 = r1.get(r0)
            androidx.compose.ui.text.ParagraphInfo r0 = (androidx.compose.ui.text.ParagraphInfo) r0
            int r1 = r0.getLength()
            if (r1 != 0) goto L1d
            int r3 = r0.getStartIndex()
            goto L2d
        L1d:
            androidx.compose.ui.text.Paragraph r1 = r0.getParagraph()
            long r3 = r0.m5665toLocalMKHz9U(r3)
            int r3 = r1.mo5617getOffsetForPositionk4lQ0M(r3)
            int r3 = r0.toGlobalIndex(r3)
        L2d:
            return r3
    }

    public final androidx.compose.ui.text.style.ResolvedTextDirection getParagraphDirection(int r3) {
            r2 = this;
            r2.requireIndexInRangeInclusiveEnd(r3)
            androidx.compose.ui.text.AnnotatedString r0 = r2.getAnnotatedString()
            int r0 = r0.length()
            if (r3 != r0) goto L14
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r0 = r2.paragraphInfoList
            int r0 = kotlin.collections.CollectionsKt.getLastIndex(r0)
            goto L1a
        L14:
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r0 = r2.paragraphInfoList
            int r0 = androidx.compose.ui.text.MultiParagraphKt.findParagraphByIndex(r0, r3)
        L1a:
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r1 = r2.paragraphInfoList
            java.lang.Object r0 = r1.get(r0)
            androidx.compose.ui.text.ParagraphInfo r0 = (androidx.compose.ui.text.ParagraphInfo) r0
            androidx.compose.ui.text.Paragraph r1 = r0.getParagraph()
            int r3 = r0.toLocalIndex(r3)
            androidx.compose.ui.text.style.ResolvedTextDirection r3 = r1.getParagraphDirection(r3)
            return r3
    }

    public final java.util.List<androidx.compose.ui.text.ParagraphInfo> getParagraphInfoList$ui_text_release() {
            r1 = this;
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r0 = r1.paragraphInfoList
            return r0
    }

    public final androidx.compose.ui.graphics.Path getPathForRange(int r6, int r7) {
            r5 = this;
            if (r6 < 0) goto L2e
            if (r6 > r7) goto L2e
            androidx.compose.ui.text.AnnotatedString r0 = r5.getAnnotatedString()
            java.lang.String r0 = r0.getText()
            int r0 = r0.length()
            if (r7 > r0) goto L2e
            if (r6 != r7) goto L19
            androidx.compose.ui.graphics.Path r6 = androidx.compose.ui.graphics.AndroidPath_androidKt.Path()
            return r6
        L19:
            androidx.compose.ui.graphics.Path r0 = androidx.compose.ui.graphics.AndroidPath_androidKt.Path()
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r1 = r5.paragraphInfoList
            long r2 = androidx.compose.ui.text.TextRangeKt.TextRange(r6, r7)
            androidx.compose.ui.text.MultiParagraph$getPathForRange$2 r4 = new androidx.compose.ui.text.MultiParagraph$getPathForRange$2
            r4.<init>(r0, r6, r7)
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            androidx.compose.ui.text.MultiParagraphKt.m5656findParagraphsByRangeSbBc2M(r1, r2, r4)
            return r0
        L2e:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Start("
            r0.<init>(r1)
            java.lang.StringBuilder r6 = r0.append(r6)
            java.lang.String r0 = ") or End("
            java.lang.StringBuilder r6 = r6.append(r0)
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r7 = ") is out of range [0.."
            java.lang.StringBuilder r6 = r6.append(r7)
            androidx.compose.ui.text.AnnotatedString r7 = r5.getAnnotatedString()
            java.lang.String r7 = r7.getText()
            int r7 = r7.length()
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r7 = "), or start > end!"
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r6 = r6.toString()
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r6 = r6.toString()
            r7.<init>(r6)
            throw r7
    }

    public final java.util.List<androidx.compose.ui.geometry.Rect> getPlaceholderRects() {
            r1 = this;
            java.util.List<androidx.compose.ui.geometry.Rect> r0 = r1.placeholderRects
            return r0
    }

    /* renamed from: getRangeForRect-8-6BmAI  reason: not valid java name */
    public final long m5651getRangeForRect86BmAI(androidx.compose.ui.geometry.Rect r12, int r13, androidx.compose.ui.text.TextInclusionStrategy r14) {
            r11 = this;
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r0 = r11.paragraphInfoList
            float r1 = r12.getTop()
            int r0 = androidx.compose.ui.text.MultiParagraphKt.findParagraphByY(r0, r1)
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r1 = r11.paragraphInfoList
            java.lang.Object r1 = r1.get(r0)
            androidx.compose.ui.text.ParagraphInfo r1 = (androidx.compose.ui.text.ParagraphInfo) r1
            float r1 = r1.getBottom()
            float r2 = r12.getBottom()
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 >= 0) goto Lc5
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r1 = r11.paragraphInfoList
            int r1 = kotlin.collections.CollectionsKt.getLastIndex(r1)
            if (r0 != r1) goto L28
            goto Lc5
        L28:
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r1 = r11.paragraphInfoList
            float r2 = r12.getBottom()
            int r1 = androidx.compose.ui.text.MultiParagraphKt.findParagraphByY(r1, r2)
            androidx.compose.ui.text.TextRange$Companion r2 = androidx.compose.ui.text.TextRange.Companion
            long r2 = r2.m5789getZerod9O1mEE()
        L38:
            androidx.compose.ui.text.TextRange$Companion r4 = androidx.compose.ui.text.TextRange.Companion
            long r4 = r4.m5789getZerod9O1mEE()
            boolean r4 = androidx.compose.ui.text.TextRange.m5777equalsimpl0(r2, r4)
            if (r4 == 0) goto L65
            if (r0 > r1) goto L65
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r2 = r11.paragraphInfoList
            java.lang.Object r2 = r2.get(r0)
            r3 = r2
            androidx.compose.ui.text.ParagraphInfo r3 = (androidx.compose.ui.text.ParagraphInfo) r3
            androidx.compose.ui.text.Paragraph r2 = r3.getParagraph()
            androidx.compose.ui.geometry.Rect r4 = r3.toLocal(r12)
            long r4 = r2.mo5618getRangeForRect86BmAI(r4, r13, r14)
            r7 = 1
            r8 = 0
            r6 = 0
            long r2 = androidx.compose.ui.text.ParagraphInfo.m5663toGlobalxdX6G0$default(r3, r4, r6, r7, r8)
            int r0 = r0 + 1
            goto L38
        L65:
            androidx.compose.ui.text.TextRange$Companion r4 = androidx.compose.ui.text.TextRange.Companion
            long r4 = r4.m5789getZerod9O1mEE()
            boolean r4 = androidx.compose.ui.text.TextRange.m5777equalsimpl0(r2, r4)
            if (r4 == 0) goto L78
            androidx.compose.ui.text.TextRange$Companion r12 = androidx.compose.ui.text.TextRange.Companion
            long r12 = r12.m5789getZerod9O1mEE()
            return r12
        L78:
            androidx.compose.ui.text.TextRange$Companion r4 = androidx.compose.ui.text.TextRange.Companion
            long r4 = r4.m5789getZerod9O1mEE()
        L7e:
            androidx.compose.ui.text.TextRange$Companion r6 = androidx.compose.ui.text.TextRange.Companion
            long r6 = r6.m5789getZerod9O1mEE()
            boolean r6 = androidx.compose.ui.text.TextRange.m5777equalsimpl0(r4, r6)
            if (r6 == 0) goto Lab
            if (r0 > r1) goto Lab
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r4 = r11.paragraphInfoList
            java.lang.Object r4 = r4.get(r1)
            r5 = r4
            androidx.compose.ui.text.ParagraphInfo r5 = (androidx.compose.ui.text.ParagraphInfo) r5
            androidx.compose.ui.text.Paragraph r4 = r5.getParagraph()
            androidx.compose.ui.geometry.Rect r6 = r5.toLocal(r12)
            long r6 = r4.mo5618getRangeForRect86BmAI(r6, r13, r14)
            r9 = 1
            r10 = 0
            r8 = 0
            long r4 = androidx.compose.ui.text.ParagraphInfo.m5663toGlobalxdX6G0$default(r5, r6, r8, r9, r10)
            int r1 = r1 + (-1)
            goto L7e
        Lab:
            androidx.compose.ui.text.TextRange$Companion r12 = androidx.compose.ui.text.TextRange.Companion
            long r12 = r12.m5789getZerod9O1mEE()
            boolean r12 = androidx.compose.ui.text.TextRange.m5777equalsimpl0(r4, r12)
            if (r12 == 0) goto Lb8
            return r2
        Lb8:
            int r12 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r2)
            int r13 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r4)
            long r12 = androidx.compose.ui.text.TextRangeKt.TextRange(r12, r13)
            return r12
        Lc5:
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r1 = r11.paragraphInfoList
            java.lang.Object r0 = r1.get(r0)
            r1 = r0
            androidx.compose.ui.text.ParagraphInfo r1 = (androidx.compose.ui.text.ParagraphInfo) r1
            androidx.compose.ui.text.Paragraph r0 = r1.getParagraph()
            androidx.compose.ui.geometry.Rect r12 = r1.toLocal(r12)
            long r2 = r0.mo5618getRangeForRect86BmAI(r12, r13, r14)
            r5 = 1
            r6 = 0
            r4 = 0
            long r12 = androidx.compose.ui.text.ParagraphInfo.m5663toGlobalxdX6G0$default(r1, r2, r4, r5, r6)
            return r12
    }

    public final float getWidth() {
            r1 = this;
            float r0 = r1.width
            return r0
    }

    /* renamed from: getWordBoundary--jx7JFs  reason: not valid java name */
    public final long m5652getWordBoundaryjx7JFs(int r4) {
            r3 = this;
            r3.requireIndexInRangeInclusiveEnd(r4)
            androidx.compose.ui.text.AnnotatedString r0 = r3.getAnnotatedString()
            int r0 = r0.length()
            if (r4 != r0) goto L14
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r0 = r3.paragraphInfoList
            int r0 = kotlin.collections.CollectionsKt.getLastIndex(r0)
            goto L1a
        L14:
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r0 = r3.paragraphInfoList
            int r0 = androidx.compose.ui.text.MultiParagraphKt.findParagraphByIndex(r0, r4)
        L1a:
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r1 = r3.paragraphInfoList
            java.lang.Object r0 = r1.get(r0)
            androidx.compose.ui.text.ParagraphInfo r0 = (androidx.compose.ui.text.ParagraphInfo) r0
            androidx.compose.ui.text.Paragraph r1 = r0.getParagraph()
            int r4 = r0.toLocalIndex(r4)
            long r1 = r1.mo5619getWordBoundaryjx7JFs(r4)
            r4 = 0
            long r0 = r0.m5664toGlobalxdX6G0(r1, r4)
            return r0
    }

    public final boolean isLineEllipsized(int r3) {
            r2 = this;
            r2.requireLineIndexInRange(r3)
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r0 = r2.paragraphInfoList
            int r0 = androidx.compose.ui.text.MultiParagraphKt.findParagraphByLineIndex(r0, r3)
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r1 = r2.paragraphInfoList
            java.lang.Object r0 = r1.get(r0)
            androidx.compose.ui.text.ParagraphInfo r0 = (androidx.compose.ui.text.ParagraphInfo) r0
            androidx.compose.ui.text.Paragraph r0 = r0.getParagraph()
            boolean r3 = r0.isLineEllipsized(r3)
            return r3
    }

    /* renamed from: paint-LG529CI  reason: not valid java name */
    public final void m5653paintLG529CI(androidx.compose.ui.graphics.Canvas r14, long r15, androidx.compose.ui.graphics.Shadow r17, androidx.compose.ui.text.style.TextDecoration r18, androidx.compose.ui.graphics.drawscope.DrawStyle r19, int r20) {
            r13 = this;
            r14.save()
            r0 = r13
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r1 = r0.paragraphInfoList
            int r2 = r1.size()
            r3 = 0
        Lb:
            if (r3 >= r2) goto L33
            java.lang.Object r4 = r1.get(r3)
            androidx.compose.ui.text.ParagraphInfo r4 = (androidx.compose.ui.text.ParagraphInfo) r4
            androidx.compose.ui.text.Paragraph r5 = r4.getParagraph()
            r6 = r14
            r7 = r15
            r9 = r17
            r10 = r18
            r11 = r19
            r12 = r20
            r5.mo5620paintLG529CI(r6, r7, r9, r10, r11, r12)
            androidx.compose.ui.text.Paragraph r4 = r4.getParagraph()
            float r4 = r4.getHeight()
            r5 = 0
            r14.translate(r5, r4)
            int r3 = r3 + 1
            goto Lb
        L33:
            r6 = r14
            r14.restore()
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Use the new paint function that takes canvas as the only required parameter.")
    /* renamed from: paint-RPmYEkk  reason: not valid java name */
    public final /* synthetic */ void m5654paintRPmYEkk(androidx.compose.ui.graphics.Canvas r11, long r12, androidx.compose.ui.graphics.Shadow r14, androidx.compose.ui.text.style.TextDecoration r15) {
            r10 = this;
            r11.save()
            java.util.List<androidx.compose.ui.text.ParagraphInfo> r0 = r10.paragraphInfoList
            int r1 = r0.size()
            r2 = 0
        La:
            if (r2 >= r1) goto L2c
            java.lang.Object r3 = r0.get(r2)
            androidx.compose.ui.text.ParagraphInfo r3 = (androidx.compose.ui.text.ParagraphInfo) r3
            androidx.compose.ui.text.Paragraph r4 = r3.getParagraph()
            r5 = r11
            r6 = r12
            r8 = r14
            r9 = r15
            r4.mo5621paintRPmYEkk(r5, r6, r8, r9)
            androidx.compose.ui.text.Paragraph r3 = r3.getParagraph()
            float r3 = r3.getHeight()
            r4 = 0
            r11.translate(r4, r3)
            int r2 = r2 + 1
            goto La
        L2c:
            r11.restore()
            return
    }

    /* renamed from: paint-hn5TExg  reason: not valid java name */
    public final void m5655painthn5TExg(androidx.compose.ui.graphics.Canvas r1, androidx.compose.ui.graphics.Brush r2, float r3, androidx.compose.ui.graphics.Shadow r4, androidx.compose.ui.text.style.TextDecoration r5, androidx.compose.ui.graphics.drawscope.DrawStyle r6, int r7) {
            r0 = this;
            androidx.compose.ui.text.platform.AndroidMultiParagraphDraw_androidKt.m6038drawMultiParagraph7AXcY_I(r0, r1, r2, r3, r4, r5, r6, r7)
            return
    }
}
