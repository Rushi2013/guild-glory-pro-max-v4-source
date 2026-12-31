package androidx.compose.ui.text;
/* compiled from: AndroidParagraph.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u008c\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001Bg\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007\u0012\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\b0\u0007\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015¢\u0006\u0002\u0010\u0016B%\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0002\u0010\u0019JJ\u0010K\u001a\u0002002\u0006\u0010L\u001a\u00020\r2\u0006\u0010M\u001a\u00020\r2\b\u0010N\u001a\u0004\u0018\u00010O2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010P\u001a\u00020\r2\u0006\u0010Q\u001a\u00020\r2\u0006\u0010R\u001a\u00020\r2\u0006\u0010S\u001a\u00020\rH\u0002J,\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020Y2\b\b\u0001\u0010Z\u001a\u00020\rH\u0016ø\u0001\u0000¢\u0006\u0004\b[\u0010\\J\u0010\u0010]\u001a\u00020^2\u0006\u0010_\u001a\u00020\rH\u0016J\u0010\u0010`\u001a\u00020<2\u0006\u0010_\u001a\u00020\rH\u0016J\u0010\u0010a\u001a\u00020<2\u0006\u0010_\u001a\u00020\rH\u0016J\u0018\u0010b\u001a\u00020(2\u0006\u0010_\u001a\u00020\r2\u0006\u0010c\u001a\u00020\u000fH\u0016J\u0015\u0010d\u001a\u00020(2\u0006\u0010e\u001a\u00020\rH\u0000¢\u0006\u0002\bfJ\u0010\u0010g\u001a\u00020(2\u0006\u0010e\u001a\u00020\rH\u0016J\u0010\u0010h\u001a\u00020(2\u0006\u0010e\u001a\u00020\rH\u0016J\u0015\u0010i\u001a\u00020(2\u0006\u0010e\u001a\u00020\rH\u0000¢\u0006\u0002\bjJ\u0018\u0010k\u001a\u00020\r2\u0006\u0010e\u001a\u00020\r2\u0006\u0010l\u001a\u00020\u000fH\u0016J\u0010\u0010m\u001a\u00020\r2\u0006\u0010_\u001a\u00020\rH\u0016J\u0010\u0010n\u001a\u00020\r2\u0006\u0010o\u001a\u00020(H\u0016J\u0010\u0010p\u001a\u00020(2\u0006\u0010e\u001a\u00020\rH\u0016J\u0010\u0010q\u001a\u00020(2\u0006\u0010e\u001a\u00020\rH\u0016J\u0010\u0010r\u001a\u00020(2\u0006\u0010e\u001a\u00020\rH\u0016J\u0010\u0010s\u001a\u00020\r2\u0006\u0010e\u001a\u00020\rH\u0016J\u0010\u0010t\u001a\u00020(2\u0006\u0010e\u001a\u00020\rH\u0016J\u0010\u0010u\u001a\u00020(2\u0006\u0010e\u001a\u00020\rH\u0016J\u001a\u0010v\u001a\u00020\r2\u0006\u0010w\u001a\u00020xH\u0016ø\u0001\u0000¢\u0006\u0004\by\u0010zJ\u0010\u0010{\u001a\u00020^2\u0006\u0010_\u001a\u00020\rH\u0016J\u0018\u0010|\u001a\u00020}2\u0006\u0010~\u001a\u00020\r2\u0006\u0010\u007f\u001a\u00020\rH\u0016J2\u0010\u0080\u0001\u001a\u00020W2\u0007\u0010\u0081\u0001\u001a\u00020<2\b\u0010\u0082\u0001\u001a\u00030\u0083\u00012\b\u0010\u0084\u0001\u001a\u00030\u0085\u0001H\u0016ø\u0001\u0000¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J \u0010\u0088\u0001\u001a\u00020W2\u0006\u0010_\u001a\u00020\rH\u0016ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u0011\u0010\u008b\u0001\u001a\u00020\u000f2\u0006\u0010e\u001a\u00020\rH\u0016J\u0013\u0010\u008c\u0001\u001a\u00020U2\b\u0010\u008d\u0001\u001a\u00030\u008e\u0001H\u0002J`\u0010\u008c\u0001\u001a\u00020U2\b\u0010\u008d\u0001\u001a\u00030\u008e\u00012\b\u0010\u008f\u0001\u001a\u00030\u0090\u00012\u0007\u0010\u0091\u0001\u001a\u00020(2\n\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0093\u00012\n\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0095\u00012\n\u0010\u0096\u0001\u001a\u0005\u0018\u00010\u0097\u00012\b\u0010\u0098\u0001\u001a\u00030\u0099\u0001H\u0016ø\u0001\u0000¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001JA\u0010\u008c\u0001\u001a\u00020U2\b\u0010\u008d\u0001\u001a\u00030\u008e\u00012\b\u0010\u009c\u0001\u001a\u00030\u009d\u00012\n\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0093\u00012\n\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0095\u0001H\u0016ø\u0001\u0000¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001JW\u0010\u008c\u0001\u001a\u00020U2\b\u0010\u008d\u0001\u001a\u00030\u008e\u00012\b\u0010\u009c\u0001\u001a\u00030\u009d\u00012\n\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0093\u00012\n\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0095\u00012\n\u0010\u0096\u0001\u001a\u0005\u0018\u00010\u0097\u00012\b\u0010\u0098\u0001\u001a\u00030\u0099\u0001H\u0016ø\u0001\u0000¢\u0006\u0006\b \u0001\u0010¡\u0001J\u001d\u0010¢\u0001\u001a\f\u0012\u0005\u0012\u00030¤\u0001\u0018\u00010£\u0001*\u000200H\u0002¢\u0006\u0003\u0010¥\u0001J\u001c\u0010¦\u0001\u001a\u00020\u000f*\u00030§\u00012\f\u0010¨\u0001\u001a\u0007\u0012\u0002\b\u00030©\u0001H\u0002R\u001c\u0010\u001a\u001a\u00020\u001b8\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0010\u001a\u00020\u0011ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!R\u0014\u0010#\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0014\u0010'\u001a\u00020(8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0014\u0010+\u001a\u00020(8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010*R\u0014\u0010-\u001a\u00020(8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010*R\u000e\u0010/\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00101\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u00103R\u0014\u00104\u001a\u00020(8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u0010*R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b6\u00103R\u0014\u00107\u001a\u00020(8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u0010*R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u001c\u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010<0\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u001a\u0010?\u001a\u00020@8@X\u0081\u0004¢\u0006\f\u0012\u0004\bA\u0010\u001d\u001a\u0004\bB\u0010CR\u001a\u0010D\u001a\u00020E8@X\u0081\u0004¢\u0006\f\u0012\u0004\bF\u0010\u001d\u001a\u0004\bG\u0010HR\u0014\u0010I\u001a\u00020(8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010*\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006ª\u0001"}, d2 = {"Landroidx/compose/ui/text/AndroidParagraph;", "Landroidx/compose/ui/text/Paragraph;", "text", "", "style", "Landroidx/compose/ui/text/TextStyle;", "spanStyles", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/SpanStyle;", "placeholders", "Landroidx/compose/ui/text/Placeholder;", "maxLines", "", "ellipsis", "", "constraints", "Landroidx/compose/ui/unit/Constraints;", "fontFamilyResolver", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "density", "Landroidx/compose/ui/unit/Density;", "(Ljava/lang/String;Landroidx/compose/ui/text/TextStyle;Ljava/util/List;Ljava/util/List;IZJLandroidx/compose/ui/text/font/FontFamily$Resolver;Landroidx/compose/ui/unit/Density;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "paragraphIntrinsics", "Landroidx/compose/ui/text/platform/AndroidParagraphIntrinsics;", "(Landroidx/compose/ui/text/platform/AndroidParagraphIntrinsics;IZJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "charSequence", "", "getCharSequence$ui_text_release$annotations", "()V", "getCharSequence$ui_text_release", "()Ljava/lang/CharSequence;", "getConstraints-msEJaDk", "()J", "J", "didExceedMaxLines", "getDidExceedMaxLines", "()Z", "getEllipsis", "firstBaseline", "", "getFirstBaseline", "()F", "height", "getHeight", "lastBaseline", "getLastBaseline", "layout", "Landroidx/compose/ui/text/android/TextLayout;", "lineCount", "getLineCount", "()I", "maxIntrinsicWidth", "getMaxIntrinsicWidth", "getMaxLines", "minIntrinsicWidth", "getMinIntrinsicWidth", "getParagraphIntrinsics", "()Landroidx/compose/ui/text/platform/AndroidParagraphIntrinsics;", "placeholderRects", "Landroidx/compose/ui/geometry/Rect;", "getPlaceholderRects", "()Ljava/util/List;", "textLocale", "Ljava/util/Locale;", "getTextLocale$ui_text_release$annotations", "getTextLocale$ui_text_release", "()Ljava/util/Locale;", "textPaint", "Landroidx/compose/ui/text/platform/AndroidTextPaint;", "getTextPaint$ui_text_release$annotations", "getTextPaint$ui_text_release", "()Landroidx/compose/ui/text/platform/AndroidTextPaint;", "width", "getWidth", "constructTextLayout", "alignment", "justificationMode", "ellipsize", "Landroid/text/TextUtils$TruncateAt;", "hyphens", "breakStrategy", "lineBreakStyle", "lineBreakWordStyle", "fillBoundingBoxes", "", "range", "Landroidx/compose/ui/text/TextRange;", "array", "", "arrayStart", "fillBoundingBoxes-8ffj60Q", "(J[FI)V", "getBidiRunDirection", "Landroidx/compose/ui/text/style/ResolvedTextDirection;", "offset", "getBoundingBox", "getCursorRect", "getHorizontalPosition", "usePrimaryDirection", "getLineAscent", "lineIndex", "getLineAscent$ui_text_release", "getLineBaseline", "getLineBottom", "getLineDescent", "getLineDescent$ui_text_release", "getLineEnd", "visibleEnd", "getLineForOffset", "getLineForVerticalPosition", "vertical", "getLineHeight", "getLineLeft", "getLineRight", "getLineStart", "getLineTop", "getLineWidth", "getOffsetForPosition", "position", "Landroidx/compose/ui/geometry/Offset;", "getOffsetForPosition-k-4lQ0M", "(J)I", "getParagraphDirection", "getPathForRange", "Landroidx/compose/ui/graphics/Path;", "start", "end", "getRangeForRect", "rect", "granularity", "Landroidx/compose/ui/text/TextGranularity;", "inclusionStrategy", "Landroidx/compose/ui/text/TextInclusionStrategy;", "getRangeForRect-8-6BmAI", "(Landroidx/compose/ui/geometry/Rect;ILandroidx/compose/ui/text/TextInclusionStrategy;)J", "getWordBoundary", "getWordBoundary--jx7JFs", "(I)J", "isLineEllipsized", "paint", "canvas", "Landroidx/compose/ui/graphics/Canvas;", "brush", "Landroidx/compose/ui/graphics/Brush;", "alpha", "shadow", "Landroidx/compose/ui/graphics/Shadow;", "textDecoration", "Landroidx/compose/ui/text/style/TextDecoration;", "drawStyle", "Landroidx/compose/ui/graphics/drawscope/DrawStyle;", "blendMode", "Landroidx/compose/ui/graphics/BlendMode;", "paint-hn5TExg", "(Landroidx/compose/ui/graphics/Canvas;Landroidx/compose/ui/graphics/Brush;FLandroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/drawscope/DrawStyle;I)V", "color", "Landroidx/compose/ui/graphics/Color;", "paint-RPmYEkk", "(Landroidx/compose/ui/graphics/Canvas;JLandroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/text/style/TextDecoration;)V", "paint-LG529CI", "(Landroidx/compose/ui/graphics/Canvas;JLandroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/drawscope/DrawStyle;I)V", "getShaderBrushSpans", "", "Landroidx/compose/ui/text/platform/style/ShaderBrushSpan;", "(Landroidx/compose/ui/text/android/TextLayout;)[Landroidx/compose/ui/text/platform/style/ShaderBrushSpan;", "hasSpan", "Landroid/text/Spanned;", "clazz", "Ljava/lang/Class;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidParagraph implements androidx.compose.ui.text.Paragraph {
    public static final int $stable = 8;
    private final java.lang.CharSequence charSequence;
    private final long constraints;
    private final boolean ellipsis;
    private final androidx.compose.ui.text.android.TextLayout layout;
    private final int maxLines;
    private final androidx.compose.ui.text.platform.AndroidParagraphIntrinsics paragraphIntrinsics;
    private final java.util.List<androidx.compose.ui.geometry.Rect> placeholderRects;

    /* compiled from: AndroidParagraph.android.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                androidx.compose.ui.text.style.ResolvedTextDirection[] r0 = androidx.compose.ui.text.style.ResolvedTextDirection.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.compose.ui.text.style.ResolvedTextDirection r1 = androidx.compose.ui.text.style.ResolvedTextDirection.Ltr     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.compose.ui.text.style.ResolvedTextDirection r1 = androidx.compose.ui.text.style.ResolvedTextDirection.Rtl     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.compose.ui.text.AndroidParagraph.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    static {
            return
    }

    private AndroidParagraph(androidx.compose.ui.text.platform.AndroidParagraphIntrinsics r25, int r26, boolean r27, long r28) {
            r24 = this;
            r9 = r24
            r10 = r26
            r11 = r27
            r24.<init>()
            r0 = r25
            r9.paragraphIntrinsics = r0
            r9.maxLines = r10
            r9.ellipsis = r11
            r12 = r28
            r9.constraints = r12
            int r1 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r28)
            if (r1 != 0) goto L249
            int r1 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r28)
            if (r1 != 0) goto L249
            r14 = 1
            if (r10 < r14) goto L23d
            androidx.compose.ui.text.TextStyle r15 = r25.getStyle()
            boolean r1 = androidx.compose.ui.text.AndroidParagraph_androidKt.access$shouldAttachIndentationFixSpan(r15, r11)
            if (r1 == 0) goto L37
            java.lang.CharSequence r0 = r25.getCharSequence$ui_text_release()
            java.lang.CharSequence r0 = androidx.compose.ui.text.AndroidParagraph_androidKt.access$attachIndentationFixSpan(r0)
            goto L3b
        L37:
            java.lang.CharSequence r0 = r25.getCharSequence$ui_text_release()
        L3b:
            r9.charSequence = r0
            int r0 = r15.m5825getTextAligne0LSkKk()
            int r16 = androidx.compose.ui.text.AndroidParagraph_androidKt.m5623access$toLayoutAlignaXe7zB0(r0)
            int r0 = r15.m5825getTextAligne0LSkKk()
            androidx.compose.ui.text.style.TextAlign$Companion r1 = androidx.compose.ui.text.style.TextAlign.Companion
            int r1 = r1.m6190getJustifye0LSkKk()
            boolean r17 = androidx.compose.ui.text.style.TextAlign.m6184equalsimpl0(r0, r1)
            androidx.compose.ui.text.ParagraphStyle r0 = r15.getParagraphStyle$ui_text_release()
            int r0 = r0.m5685getHyphensvmbZdU8()
            int r18 = androidx.compose.ui.text.AndroidParagraph_androidKt.m5625access$toLayoutHyphenationFrequency3fSNIE(r0)
            int r0 = r15.m5822getLineBreakrAG3T2k()
            int r0 = androidx.compose.ui.text.style.LineBreak.m6108getStrategyfcGXIks(r0)
            int r19 = androidx.compose.ui.text.AndroidParagraph_androidKt.m5624access$toLayoutBreakStrategyxImikfE(r0)
            int r0 = r15.m5822getLineBreakrAG3T2k()
            int r0 = androidx.compose.ui.text.style.LineBreak.m6109getStrictnessusljTpc(r0)
            int r20 = androidx.compose.ui.text.AndroidParagraph_androidKt.m5626access$toLayoutLineBreakStylehpcqdu8(r0)
            int r0 = r15.m5822getLineBreakrAG3T2k()
            int r0 = androidx.compose.ui.text.style.LineBreak.m6110getWordBreakjp8hJ3c(r0)
            int r21 = androidx.compose.ui.text.AndroidParagraph_androidKt.m5627access$toLayoutLineBreakWordStylewPN0Rpw(r0)
            r22 = 0
            if (r11 == 0) goto L8c
            android.text.TextUtils$TruncateAt r0 = android.text.TextUtils.TruncateAt.END
            r23 = r0
            goto L8e
        L8c:
            r23 = r22
        L8e:
            r0 = r24
            r1 = r16
            r2 = r17
            r3 = r23
            r4 = r26
            r5 = r18
            r6 = r19
            r7 = r20
            r8 = r21
            androidx.compose.ui.text.android.TextLayout r0 = r0.constructTextLayout(r1, r2, r3, r4, r5, r6, r7, r8)
            if (r11 == 0) goto Ld9
            int r1 = r0.getHeight()
            int r2 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r28)
            if (r1 <= r2) goto Ld9
            if (r10 <= r14) goto Ld9
            int r1 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r28)
            int r1 = androidx.compose.ui.text.AndroidParagraph_androidKt.access$numberOfLinesThatFitMaxHeight(r0, r1)
            if (r1 < 0) goto Ld6
            if (r1 == r10) goto Ld6
            int r4 = kotlin.ranges.RangesKt.coerceAtLeast(r1, r14)
            r0 = r24
            r1 = r16
            r2 = r17
            r3 = r23
            r5 = r18
            r6 = r19
            r7 = r20
            r8 = r21
            androidx.compose.ui.text.android.TextLayout r0 = r0.constructTextLayout(r1, r2, r3, r4, r5, r6, r7, r8)
        Ld6:
            r9.layout = r0
            goto Ldb
        Ld9:
            r9.layout = r0
        Ldb:
            androidx.compose.ui.text.platform.AndroidTextPaint r0 = r24.getTextPaint$ui_text_release()
            androidx.compose.ui.graphics.Brush r1 = r15.getBrush()
            float r2 = r24.getWidth()
            float r3 = r24.getHeight()
            long r2 = androidx.compose.ui.geometry.SizeKt.Size(r2, r3)
            float r4 = r15.getAlpha()
            r0.m6051setBrush12SF9DM(r1, r2, r4)
            androidx.compose.ui.text.android.TextLayout r0 = r9.layout
            androidx.compose.ui.text.platform.style.ShaderBrushSpan[] r0 = r9.getShaderBrushSpans(r0)
            if (r0 == 0) goto L11e
            java.util.Iterator r0 = kotlin.jvm.internal.ArrayIteratorKt.iterator(r0)
        L102:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L11e
            java.lang.Object r1 = r0.next()
            androidx.compose.ui.text.platform.style.ShaderBrushSpan r1 = (androidx.compose.ui.text.platform.style.ShaderBrushSpan) r1
            float r2 = r24.getWidth()
            float r3 = r24.getHeight()
            long r2 = androidx.compose.ui.geometry.SizeKt.Size(r2, r3)
            r1.m6071setSizeuvyYCjk(r2)
            goto L102
        L11e:
            java.lang.CharSequence r0 = r9.charSequence
            boolean r1 = r0 instanceof android.text.Spanned
            if (r1 != 0) goto L12a
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            goto L23a
        L12a:
            r1 = r0
            android.text.Spanned r1 = (android.text.Spanned) r1
            int r0 = r0.length()
            java.lang.Class<androidx.compose.ui.text.android.style.PlaceholderSpan> r2 = androidx.compose.ui.text.android.style.PlaceholderSpan.class
            r3 = 0
            java.lang.Object[] r0 = r1.getSpans(r3, r0, r2)
            java.util.ArrayList r2 = new java.util.ArrayList
            int r4 = r0.length
            r2.<init>(r4)
            java.util.Collection r2 = (java.util.Collection) r2
            int r4 = r0.length
            r5 = r3
        L142:
            if (r5 >= r4) goto L237
            r6 = r0[r5]
            androidx.compose.ui.text.android.style.PlaceholderSpan r6 = (androidx.compose.ui.text.android.style.PlaceholderSpan) r6
            int r7 = r1.getSpanStart(r6)
            int r8 = r1.getSpanEnd(r6)
            androidx.compose.ui.text.android.TextLayout r10 = r9.layout
            int r10 = r10.getLineForOffset(r7)
            int r11 = r9.maxLines
            if (r10 < r11) goto L15c
            r11 = r14
            goto L15d
        L15c:
            r11 = r3
        L15d:
            androidx.compose.ui.text.android.TextLayout r12 = r9.layout
            int r12 = r12.getLineEllipsisCount(r10)
            if (r12 <= 0) goto L16f
            androidx.compose.ui.text.android.TextLayout r12 = r9.layout
            int r12 = r12.getLineEllipsisOffset(r10)
            if (r8 <= r12) goto L16f
            r12 = r14
            goto L170
        L16f:
            r12 = r3
        L170:
            androidx.compose.ui.text.android.TextLayout r13 = r9.layout
            int r13 = r13.getLineEnd(r10)
            if (r8 <= r13) goto L17a
            r8 = r14
            goto L17b
        L17a:
            r8 = r3
        L17b:
            if (r12 != 0) goto L22e
            if (r8 != 0) goto L22e
            if (r11 == 0) goto L183
            goto L22e
        L183:
            androidx.compose.ui.text.style.ResolvedTextDirection r8 = r9.getBidiRunDirection(r7)
            int[] r11 = androidx.compose.ui.text.AndroidParagraph.WhenMappings.$EnumSwitchMapping$0
            int r8 = r8.ordinal()
            r8 = r11[r8]
            r11 = 2
            if (r8 == r14) goto L1a5
            if (r8 != r11) goto L19f
            float r7 = r9.getHorizontalPosition(r7, r14)
            int r8 = r6.getWidthPx()
            float r8 = (float) r8
            float r7 = r7 - r8
            goto L1a9
        L19f:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        L1a5:
            float r7 = r9.getHorizontalPosition(r7, r14)
        L1a9:
            int r8 = r6.getWidthPx()
            float r8 = (float) r8
            float r8 = r8 + r7
            androidx.compose.ui.text.android.TextLayout r12 = r9.layout
            int r13 = r6.getVerticalAlign()
            switch(r13) {
                case 0: goto L217;
                case 1: goto L212;
                case 2: goto L209;
                case 3: goto L1f6;
                case 4: goto L1e9;
                case 5: goto L1d6;
                case 6: goto L1c1;
                default: goto L1b8;
            }
        L1b8:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "unexpected verticalAlignment"
            r0.<init>(r1)
            throw r0
        L1c1:
            android.graphics.Paint$FontMetricsInt r13 = r6.getFontMetrics()
            int r15 = r13.ascent
            int r13 = r13.descent
            int r15 = r15 + r13
            int r13 = r6.getHeightPx()
            int r15 = r15 - r13
            int r15 = r15 / r11
            float r11 = (float) r15
            float r10 = r12.getLineBaseline(r10)
            goto L1f4
        L1d6:
            android.graphics.Paint$FontMetricsInt r11 = r6.getFontMetrics()
            int r11 = r11.descent
            float r11 = (float) r11
            float r10 = r12.getLineBaseline(r10)
            float r11 = r11 + r10
            int r10 = r6.getHeightPx()
            float r10 = (float) r10
            float r11 = r11 - r10
            goto L222
        L1e9:
            android.graphics.Paint$FontMetricsInt r11 = r6.getFontMetrics()
            int r11 = r11.ascent
            float r11 = (float) r11
            float r10 = r12.getLineBaseline(r10)
        L1f4:
            float r11 = r11 + r10
            goto L222
        L1f6:
            float r13 = r12.getLineTop(r10)
            float r10 = r12.getLineBottom(r10)
            float r13 = r13 + r10
            int r10 = r6.getHeightPx()
            float r10 = (float) r10
            float r13 = r13 - r10
            float r10 = (float) r11
            float r11 = r13 / r10
            goto L222
        L209:
            float r10 = r12.getLineBottom(r10)
            int r11 = r6.getHeightPx()
            goto L21f
        L212:
            float r11 = r12.getLineTop(r10)
            goto L222
        L217:
            float r10 = r12.getLineBaseline(r10)
            int r11 = r6.getHeightPx()
        L21f:
            float r11 = (float) r11
            float r11 = r10 - r11
        L222:
            int r6 = r6.getHeightPx()
            float r6 = (float) r6
            float r6 = r6 + r11
            androidx.compose.ui.geometry.Rect r10 = new androidx.compose.ui.geometry.Rect
            r10.<init>(r7, r11, r8, r6)
            goto L230
        L22e:
            r10 = r22
        L230:
            r2.add(r10)
            int r5 = r5 + 1
            goto L142
        L237:
            r0 = r2
            java.util.List r0 = (java.util.List) r0
        L23a:
            r9.placeholderRects = r0
            return
        L23d:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "maxLines should be greater than 0"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L249:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead."
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    public /* synthetic */ AndroidParagraph(androidx.compose.ui.text.platform.AndroidParagraphIntrinsics r1, int r2, boolean r3, long r4, kotlin.jvm.internal.DefaultConstructorMarker r6) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4)
            return
    }

    private AndroidParagraph(java.lang.String r9, androidx.compose.ui.text.TextStyle r10, java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.SpanStyle>> r11, java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.Placeholder>> r12, int r13, boolean r14, long r15, androidx.compose.ui.text.font.FontFamily.Resolver r17, androidx.compose.ui.unit.Density r18) {
            r8 = this;
            androidx.compose.ui.text.platform.AndroidParagraphIntrinsics r7 = new androidx.compose.ui.text.platform.AndroidParagraphIntrinsics
            r0 = r7
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r17
            r6 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r6 = 0
            r0 = r8
            r1 = r7
            r2 = r13
            r3 = r14
            r4 = r15
            r0.<init>(r1, r2, r3, r4, r6)
            return
    }

    public /* synthetic */ AndroidParagraph(java.lang.String r1, androidx.compose.ui.text.TextStyle r2, java.util.List r3, java.util.List r4, int r5, boolean r6, long r7, androidx.compose.ui.text.font.FontFamily.Resolver r9, androidx.compose.ui.unit.Density r10, kotlin.jvm.internal.DefaultConstructorMarker r11) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r9, r10)
            return
    }

    private final androidx.compose.ui.text.android.TextLayout constructTextLayout(int r25, int r26, android.text.TextUtils.TruncateAt r27, int r28, int r29, int r30, int r31, int r32) {
            r24 = this;
            r0 = r24
            r5 = r25
            r17 = r26
            r6 = r27
            r12 = r28
            r16 = r29
            r13 = r30
            r14 = r31
            r15 = r32
            java.lang.CharSequence r2 = r0.charSequence
            float r3 = r24.getWidth()
            androidx.compose.ui.text.platform.AndroidTextPaint r4 = r24.getTextPaint$ui_text_release()
            androidx.compose.ui.text.platform.AndroidParagraphIntrinsics r1 = r0.paragraphIntrinsics
            int r7 = r1.getTextDirectionHeuristic$ui_text_release()
            androidx.compose.ui.text.platform.AndroidParagraphIntrinsics r1 = r0.paragraphIntrinsics
            androidx.compose.ui.text.android.LayoutIntrinsics r20 = r1.getLayoutIntrinsics$ui_text_release()
            androidx.compose.ui.text.platform.AndroidParagraphIntrinsics r1 = r0.paragraphIntrinsics
            androidx.compose.ui.text.TextStyle r1 = r1.getStyle()
            boolean r10 = androidx.compose.ui.text.platform.AndroidParagraphHelper_androidKt.isIncludeFontPaddingEnabled(r1)
            androidx.compose.ui.text.android.TextLayout r23 = new androidx.compose.ui.text.android.TextLayout
            r1 = r23
            android.text.TextPaint r4 = (android.text.TextPaint) r4
            r21 = 196736(0x30080, float:2.75686E-40)
            r22 = 0
            r8 = 1065353216(0x3f800000, float:1.0)
            r9 = 0
            r11 = 1
            r18 = 0
            r19 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            return r23
    }

    public static /* synthetic */ void getCharSequence$ui_text_release$annotations() {
            return
    }

    private final androidx.compose.ui.text.platform.style.ShaderBrushSpan[] getShaderBrushSpans(androidx.compose.ui.text.android.TextLayout r5) {
            r4 = this;
            java.lang.CharSequence r0 = r5.getText()
            boolean r0 = r0 instanceof android.text.Spanned
            r1 = 0
            if (r0 != 0) goto La
            return r1
        La:
            java.lang.CharSequence r0 = r5.getText()
            java.lang.String r2 = "null cannot be cast to non-null type android.text.Spanned"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r2)
            android.text.Spanned r0 = (android.text.Spanned) r0
            java.lang.Class<androidx.compose.ui.text.platform.style.ShaderBrushSpan> r3 = androidx.compose.ui.text.platform.style.ShaderBrushSpan.class
            boolean r0 = r4.hasSpan(r0, r3)
            if (r0 != 0) goto L1e
            return r1
        L1e:
            java.lang.CharSequence r0 = r5.getText()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r2)
            android.text.Spanned r0 = (android.text.Spanned) r0
            java.lang.CharSequence r5 = r5.getText()
            int r5 = r5.length()
            java.lang.Class<androidx.compose.ui.text.platform.style.ShaderBrushSpan> r1 = androidx.compose.ui.text.platform.style.ShaderBrushSpan.class
            r2 = 0
            java.lang.Object[] r5 = r0.getSpans(r2, r5, r1)
            androidx.compose.ui.text.platform.style.ShaderBrushSpan[] r5 = (androidx.compose.ui.text.platform.style.ShaderBrushSpan[]) r5
            return r5
    }

    public static /* synthetic */ void getTextLocale$ui_text_release$annotations() {
            return
    }

    public static /* synthetic */ void getTextPaint$ui_text_release$annotations() {
            return
    }

    private final boolean hasSpan(android.text.Spanned r3, java.lang.Class<?> r4) {
            r2 = this;
            r0 = -1
            int r1 = r3.length()
            int r4 = r3.nextSpanTransition(r0, r1, r4)
            int r3 = r3.length()
            if (r4 == r3) goto L11
            r3 = 1
            goto L12
        L11:
            r3 = 0
        L12:
            return r3
    }

    private final void paint(androidx.compose.ui.graphics.Canvas r4) {
            r3 = this;
            android.graphics.Canvas r4 = androidx.compose.ui.graphics.AndroidCanvas_androidKt.getNativeCanvas(r4)
            boolean r0 = r3.getDidExceedMaxLines()
            if (r0 == 0) goto L19
            r4.save()
            float r0 = r3.getWidth()
            float r1 = r3.getHeight()
            r2 = 0
            r4.clipRect(r2, r2, r0, r1)
        L19:
            androidx.compose.ui.text.android.TextLayout r0 = r3.layout
            r0.paint(r4)
            boolean r0 = r3.getDidExceedMaxLines()
            if (r0 == 0) goto L27
            r4.restore()
        L27:
            return
    }

    @Override // androidx.compose.ui.text.Paragraph
    /* renamed from: fillBoundingBoxes-8ffj60Q  reason: not valid java name */
    public void mo5615fillBoundingBoxes8ffj60Q(long r3, float[] r5, int r6) {
            r2 = this;
            androidx.compose.ui.text.android.TextLayout r0 = r2.layout
            int r1 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r3)
            int r3 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r3)
            r0.fillBoundingBoxes(r1, r3, r5, r6)
            return
    }

    @Override // androidx.compose.ui.text.Paragraph
    public androidx.compose.ui.text.style.ResolvedTextDirection getBidiRunDirection(int r2) {
            r1 = this;
            androidx.compose.ui.text.android.TextLayout r0 = r1.layout
            boolean r2 = r0.isRtlCharAt(r2)
            if (r2 == 0) goto Lb
            androidx.compose.ui.text.style.ResolvedTextDirection r2 = androidx.compose.ui.text.style.ResolvedTextDirection.Rtl
            goto Ld
        Lb:
            androidx.compose.ui.text.style.ResolvedTextDirection r2 = androidx.compose.ui.text.style.ResolvedTextDirection.Ltr
        Ld:
            return r2
    }

    @Override // androidx.compose.ui.text.Paragraph
    public androidx.compose.ui.geometry.Rect getBoundingBox(int r5) {
            r4 = this;
            if (r5 < 0) goto L1e
            java.lang.CharSequence r0 = r4.charSequence
            int r0 = r0.length()
            if (r5 >= r0) goto L1e
            androidx.compose.ui.text.android.TextLayout r0 = r4.layout
            android.graphics.RectF r5 = r0.getBoundingBox(r5)
            androidx.compose.ui.geometry.Rect r0 = new androidx.compose.ui.geometry.Rect
            float r1 = r5.left
            float r2 = r5.top
            float r3 = r5.right
            float r5 = r5.bottom
            r0.<init>(r1, r2, r3, r5)
            return r0
        L1e:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "offset("
            r0.<init>(r1)
            java.lang.StringBuilder r5 = r0.append(r5)
            java.lang.String r0 = ") is out of bounds [0,"
            java.lang.StringBuilder r5 = r5.append(r0)
            java.lang.CharSequence r0 = r4.charSequence
            int r0 = r0.length()
            java.lang.StringBuilder r5 = r5.append(r0)
            r0 = 41
            java.lang.StringBuilder r5 = r5.append(r0)
            java.lang.String r5 = r5.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r5 = r5.toString()
            r0.<init>(r5)
            throw r0
    }

    public final java.lang.CharSequence getCharSequence$ui_text_release() {
            r1 = this;
            java.lang.CharSequence r0 = r1.charSequence
            return r0
    }

    /* renamed from: getConstraints-msEJaDk  reason: not valid java name */
    public final long m5616getConstraintsmsEJaDk() {
            r2 = this;
            long r0 = r2.constraints
            return r0
    }

    @Override // androidx.compose.ui.text.Paragraph
    public androidx.compose.ui.geometry.Rect getCursorRect(int r5) {
            r4 = this;
            if (r5 < 0) goto L2b
            java.lang.CharSequence r0 = r4.charSequence
            int r0 = r0.length()
            if (r5 > r0) goto L2b
            androidx.compose.ui.text.android.TextLayout r0 = r4.layout
            r1 = 2
            r2 = 0
            r3 = 0
            float r0 = androidx.compose.ui.text.android.TextLayout.getPrimaryHorizontal$default(r0, r5, r3, r1, r2)
            androidx.compose.ui.text.android.TextLayout r1 = r4.layout
            int r5 = r1.getLineForOffset(r5)
            androidx.compose.ui.geometry.Rect r1 = new androidx.compose.ui.geometry.Rect
            androidx.compose.ui.text.android.TextLayout r2 = r4.layout
            float r2 = r2.getLineTop(r5)
            androidx.compose.ui.text.android.TextLayout r3 = r4.layout
            float r5 = r3.getLineBottom(r5)
            r1.<init>(r0, r2, r0, r5)
            return r1
        L2b:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "offset("
            r0.<init>(r1)
            java.lang.StringBuilder r5 = r0.append(r5)
            java.lang.String r0 = ") is out of bounds [0,"
            java.lang.StringBuilder r5 = r5.append(r0)
            java.lang.CharSequence r0 = r4.charSequence
            int r0 = r0.length()
            java.lang.StringBuilder r5 = r5.append(r0)
            r0 = 93
            java.lang.StringBuilder r5 = r5.append(r0)
            java.lang.String r5 = r5.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r5 = r5.toString()
            r0.<init>(r5)
            throw r0
    }

    @Override // androidx.compose.ui.text.Paragraph
    public boolean getDidExceedMaxLines() {
            r1 = this;
            androidx.compose.ui.text.android.TextLayout r0 = r1.layout
            boolean r0 = r0.getDidExceedMaxLines()
            return r0
    }

    public final boolean getEllipsis() {
            r1 = this;
            boolean r0 = r1.ellipsis
            return r0
    }

    @Override // androidx.compose.ui.text.Paragraph
    public float getFirstBaseline() {
            r1 = this;
            r0 = 0
            float r0 = r1.getLineBaseline(r0)
            return r0
    }

    @Override // androidx.compose.ui.text.Paragraph
    public float getHeight() {
            r1 = this;
            androidx.compose.ui.text.android.TextLayout r0 = r1.layout
            int r0 = r0.getHeight()
            float r0 = (float) r0
            return r0
    }

    @Override // androidx.compose.ui.text.Paragraph
    public float getHorizontalPosition(int r4, boolean r5) {
            r3 = this;
            r0 = 0
            r1 = 2
            r2 = 0
            if (r5 == 0) goto Lc
            androidx.compose.ui.text.android.TextLayout r5 = r3.layout
            float r4 = androidx.compose.ui.text.android.TextLayout.getPrimaryHorizontal$default(r5, r4, r2, r1, r0)
            goto L12
        Lc:
            androidx.compose.ui.text.android.TextLayout r5 = r3.layout
            float r4 = androidx.compose.ui.text.android.TextLayout.getSecondaryHorizontal$default(r5, r4, r2, r1, r0)
        L12:
            return r4
    }

    @Override // androidx.compose.ui.text.Paragraph
    public float getLastBaseline() {
            r1 = this;
            int r0 = r1.getLineCount()
            int r0 = r0 + (-1)
            float r0 = r1.getLineBaseline(r0)
            return r0
    }

    public final float getLineAscent$ui_text_release(int r2) {
            r1 = this;
            androidx.compose.ui.text.android.TextLayout r0 = r1.layout
            float r2 = r0.getLineAscent(r2)
            return r2
    }

    @Override // androidx.compose.ui.text.Paragraph
    public float getLineBaseline(int r2) {
            r1 = this;
            androidx.compose.ui.text.android.TextLayout r0 = r1.layout
            float r2 = r0.getLineBaseline(r2)
            return r2
    }

    @Override // androidx.compose.ui.text.Paragraph
    public float getLineBottom(int r2) {
            r1 = this;
            androidx.compose.ui.text.android.TextLayout r0 = r1.layout
            float r2 = r0.getLineBottom(r2)
            return r2
    }

    @Override // androidx.compose.ui.text.Paragraph
    public int getLineCount() {
            r1 = this;
            androidx.compose.ui.text.android.TextLayout r0 = r1.layout
            int r0 = r0.getLineCount()
            return r0
    }

    public final float getLineDescent$ui_text_release(int r2) {
            r1 = this;
            androidx.compose.ui.text.android.TextLayout r0 = r1.layout
            float r2 = r0.getLineDescent(r2)
            return r2
    }

    @Override // androidx.compose.ui.text.Paragraph
    public int getLineEnd(int r1, boolean r2) {
            r0 = this;
            if (r2 == 0) goto L9
            androidx.compose.ui.text.android.TextLayout r2 = r0.layout
            int r1 = r2.getLineVisibleEnd(r1)
            goto Lf
        L9:
            androidx.compose.ui.text.android.TextLayout r2 = r0.layout
            int r1 = r2.getLineEnd(r1)
        Lf:
            return r1
    }

    @Override // androidx.compose.ui.text.Paragraph
    public int getLineForOffset(int r2) {
            r1 = this;
            androidx.compose.ui.text.android.TextLayout r0 = r1.layout
            int r2 = r0.getLineForOffset(r2)
            return r2
    }

    @Override // androidx.compose.ui.text.Paragraph
    public int getLineForVerticalPosition(float r2) {
            r1 = this;
            androidx.compose.ui.text.android.TextLayout r0 = r1.layout
            int r2 = (int) r2
            int r2 = r0.getLineForVertical(r2)
            return r2
    }

    @Override // androidx.compose.ui.text.Paragraph
    public float getLineHeight(int r2) {
            r1 = this;
            androidx.compose.ui.text.android.TextLayout r0 = r1.layout
            float r2 = r0.getLineHeight(r2)
            return r2
    }

    @Override // androidx.compose.ui.text.Paragraph
    public float getLineLeft(int r2) {
            r1 = this;
            androidx.compose.ui.text.android.TextLayout r0 = r1.layout
            float r2 = r0.getLineLeft(r2)
            return r2
    }

    @Override // androidx.compose.ui.text.Paragraph
    public float getLineRight(int r2) {
            r1 = this;
            androidx.compose.ui.text.android.TextLayout r0 = r1.layout
            float r2 = r0.getLineRight(r2)
            return r2
    }

    @Override // androidx.compose.ui.text.Paragraph
    public int getLineStart(int r2) {
            r1 = this;
            androidx.compose.ui.text.android.TextLayout r0 = r1.layout
            int r2 = r0.getLineStart(r2)
            return r2
    }

    @Override // androidx.compose.ui.text.Paragraph
    public float getLineTop(int r2) {
            r1 = this;
            androidx.compose.ui.text.android.TextLayout r0 = r1.layout
            float r2 = r0.getLineTop(r2)
            return r2
    }

    @Override // androidx.compose.ui.text.Paragraph
    public float getLineWidth(int r2) {
            r1 = this;
            androidx.compose.ui.text.android.TextLayout r0 = r1.layout
            float r2 = r0.getLineWidth(r2)
            return r2
    }

    @Override // androidx.compose.ui.text.Paragraph
    public float getMaxIntrinsicWidth() {
            r1 = this;
            androidx.compose.ui.text.platform.AndroidParagraphIntrinsics r0 = r1.paragraphIntrinsics
            float r0 = r0.getMaxIntrinsicWidth()
            return r0
    }

    public final int getMaxLines() {
            r1 = this;
            int r0 = r1.maxLines
            return r0
    }

    @Override // androidx.compose.ui.text.Paragraph
    public float getMinIntrinsicWidth() {
            r1 = this;
            androidx.compose.ui.text.platform.AndroidParagraphIntrinsics r0 = r1.paragraphIntrinsics
            float r0 = r0.getMinIntrinsicWidth()
            return r0
    }

    @Override // androidx.compose.ui.text.Paragraph
    /* renamed from: getOffsetForPosition-k-4lQ0M  reason: not valid java name */
    public int mo5617getOffsetForPositionk4lQ0M(long r3) {
            r2 = this;
            androidx.compose.ui.text.android.TextLayout r0 = r2.layout
            float r1 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r3)
            int r1 = (int) r1
            int r0 = r0.getLineForVertical(r1)
            androidx.compose.ui.text.android.TextLayout r1 = r2.layout
            float r3 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r3)
            int r3 = r1.getOffsetForHorizontal(r0, r3)
            return r3
    }

    @Override // androidx.compose.ui.text.Paragraph
    public androidx.compose.ui.text.style.ResolvedTextDirection getParagraphDirection(int r2) {
            r1 = this;
            androidx.compose.ui.text.android.TextLayout r0 = r1.layout
            int r2 = r0.getLineForOffset(r2)
            androidx.compose.ui.text.android.TextLayout r0 = r1.layout
            int r2 = r0.getParagraphDirection(r2)
            r0 = 1
            if (r2 != r0) goto L12
            androidx.compose.ui.text.style.ResolvedTextDirection r2 = androidx.compose.ui.text.style.ResolvedTextDirection.Ltr
            goto L14
        L12:
            androidx.compose.ui.text.style.ResolvedTextDirection r2 = androidx.compose.ui.text.style.ResolvedTextDirection.Rtl
        L14:
            return r2
    }

    public final androidx.compose.ui.text.platform.AndroidParagraphIntrinsics getParagraphIntrinsics() {
            r1 = this;
            androidx.compose.ui.text.platform.AndroidParagraphIntrinsics r0 = r1.paragraphIntrinsics
            return r0
    }

    @Override // androidx.compose.ui.text.Paragraph
    public androidx.compose.ui.graphics.Path getPathForRange(int r3, int r4) {
            r2 = this;
            if (r3 < 0) goto L1b
            if (r3 > r4) goto L1b
            java.lang.CharSequence r0 = r2.charSequence
            int r0 = r0.length()
            if (r4 > r0) goto L1b
            android.graphics.Path r0 = new android.graphics.Path
            r0.<init>()
            androidx.compose.ui.text.android.TextLayout r1 = r2.layout
            r1.getSelectionPath(r3, r4, r0)
            androidx.compose.ui.graphics.Path r3 = androidx.compose.ui.graphics.AndroidPath_androidKt.asComposePath(r0)
            return r3
        L1b:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "start("
            r0.<init>(r1)
            java.lang.StringBuilder r3 = r0.append(r3)
            java.lang.String r0 = ") or end("
            java.lang.StringBuilder r3 = r3.append(r0)
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r4 = ") is out of range [0.."
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.CharSequence r4 = r2.charSequence
            int r4 = r4.length()
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r4 = "], or start > end!"
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
    }

    @Override // androidx.compose.ui.text.Paragraph
    public java.util.List<androidx.compose.ui.geometry.Rect> getPlaceholderRects() {
            r1 = this;
            java.util.List<androidx.compose.ui.geometry.Rect> r0 = r1.placeholderRects
            return r0
    }

    @Override // androidx.compose.ui.text.Paragraph
    /* renamed from: getRangeForRect-8-6BmAI  reason: not valid java name */
    public long mo5618getRangeForRect86BmAI(androidx.compose.ui.geometry.Rect r3, int r4, androidx.compose.ui.text.TextInclusionStrategy r5) {
            r2 = this;
            androidx.compose.ui.text.android.TextLayout r0 = r2.layout
            android.graphics.RectF r3 = androidx.compose.ui.graphics.RectHelper_androidKt.toAndroidRectF(r3)
            int r4 = androidx.compose.ui.text.AndroidParagraph_androidKt.m5628access$toLayoutTextGranularityduNsdkg(r4)
            androidx.compose.ui.text.AndroidParagraph$getRangeForRect$range$1 r1 = new androidx.compose.ui.text.AndroidParagraph$getRangeForRect$range$1
            r1.<init>(r5)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            int[] r3 = r0.getRangeForRect(r3, r4, r1)
            if (r3 != 0) goto L1e
            androidx.compose.ui.text.TextRange$Companion r3 = androidx.compose.ui.text.TextRange.Companion
            long r3 = r3.m5789getZerod9O1mEE()
            return r3
        L1e:
            r4 = 0
            r4 = r3[r4]
            r5 = 1
            r3 = r3[r5]
            long r3 = androidx.compose.ui.text.TextRangeKt.TextRange(r4, r3)
            return r3
    }

    public final java.util.Locale getTextLocale$ui_text_release() {
            r1 = this;
            androidx.compose.ui.text.platform.AndroidParagraphIntrinsics r0 = r1.paragraphIntrinsics
            androidx.compose.ui.text.platform.AndroidTextPaint r0 = r0.getTextPaint$ui_text_release()
            java.util.Locale r0 = r0.getTextLocale()
            return r0
    }

    public final androidx.compose.ui.text.platform.AndroidTextPaint getTextPaint$ui_text_release() {
            r1 = this;
            androidx.compose.ui.text.platform.AndroidParagraphIntrinsics r0 = r1.paragraphIntrinsics
            androidx.compose.ui.text.platform.AndroidTextPaint r0 = r0.getTextPaint$ui_text_release()
            return r0
    }

    @Override // androidx.compose.ui.text.Paragraph
    public float getWidth() {
            r2 = this;
            long r0 = r2.constraints
            int r0 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r0)
            float r0 = (float) r0
            return r0
    }

    @Override // androidx.compose.ui.text.Paragraph
    /* renamed from: getWordBoundary--jx7JFs  reason: not valid java name */
    public long mo5619getWordBoundaryjx7JFs(int r3) {
            r2 = this;
            androidx.compose.ui.text.android.TextLayout r0 = r2.layout
            androidx.compose.ui.text.android.selection.WordIterator r0 = r0.getWordIterator()
            int r1 = androidx.compose.ui.text.android.selection.WordBoundary_androidKt.getWordStart(r0, r3)
            int r3 = androidx.compose.ui.text.android.selection.WordBoundary_androidKt.getWordEnd(r0, r3)
            long r0 = androidx.compose.ui.text.TextRangeKt.TextRange(r1, r3)
            return r0
    }

    @Override // androidx.compose.ui.text.Paragraph
    public boolean isLineEllipsized(int r2) {
            r1 = this;
            androidx.compose.ui.text.android.TextLayout r0 = r1.layout
            boolean r2 = r0.isLineEllipsized(r2)
            return r2
    }

    @Override // androidx.compose.ui.text.Paragraph
    /* renamed from: paint-LG529CI  reason: not valid java name */
    public void mo5620paintLG529CI(androidx.compose.ui.graphics.Canvas r3, long r4, androidx.compose.ui.graphics.Shadow r6, androidx.compose.ui.text.style.TextDecoration r7, androidx.compose.ui.graphics.drawscope.DrawStyle r8, int r9) {
            r2 = this;
            androidx.compose.ui.text.platform.AndroidTextPaint r0 = r2.getTextPaint$ui_text_release()
            int r0 = r0.m6048getBlendMode0nO6VwU()
            androidx.compose.ui.text.platform.AndroidTextPaint r1 = r2.getTextPaint$ui_text_release()
            r1.m6053setColor8_81llA(r4)
            r1.setShadow(r6)
            r1.setTextDecoration(r7)
            r1.setDrawStyle(r8)
            r1.m6050setBlendModes9anfk8(r9)
            r2.paint(r3)
            androidx.compose.ui.text.platform.AndroidTextPaint r3 = r2.getTextPaint$ui_text_release()
            r3.m6050setBlendModes9anfk8(r0)
            return
    }

    @Override // androidx.compose.ui.text.Paragraph
    /* renamed from: paint-RPmYEkk  reason: not valid java name */
    public void mo5621paintRPmYEkk(androidx.compose.ui.graphics.Canvas r2, long r3, androidx.compose.ui.graphics.Shadow r5, androidx.compose.ui.text.style.TextDecoration r6) {
            r1 = this;
            androidx.compose.ui.text.platform.AndroidTextPaint r0 = r1.getTextPaint$ui_text_release()
            r0.m6053setColor8_81llA(r3)
            r0.setShadow(r5)
            r0.setTextDecoration(r6)
            r1.paint(r2)
            return
    }

    @Override // androidx.compose.ui.text.Paragraph
    /* renamed from: paint-hn5TExg  reason: not valid java name */
    public void mo5622painthn5TExg(androidx.compose.ui.graphics.Canvas r5, androidx.compose.ui.graphics.Brush r6, float r7, androidx.compose.ui.graphics.Shadow r8, androidx.compose.ui.text.style.TextDecoration r9, androidx.compose.ui.graphics.drawscope.DrawStyle r10, int r11) {
            r4 = this;
            androidx.compose.ui.text.platform.AndroidTextPaint r0 = r4.getTextPaint$ui_text_release()
            int r0 = r0.m6048getBlendMode0nO6VwU()
            androidx.compose.ui.text.platform.AndroidTextPaint r1 = r4.getTextPaint$ui_text_release()
            float r2 = r4.getWidth()
            float r3 = r4.getHeight()
            long r2 = androidx.compose.ui.geometry.SizeKt.Size(r2, r3)
            r1.m6051setBrush12SF9DM(r6, r2, r7)
            r1.setShadow(r8)
            r1.setTextDecoration(r9)
            r1.setDrawStyle(r10)
            r1.m6050setBlendModes9anfk8(r11)
            r4.paint(r5)
            androidx.compose.ui.text.platform.AndroidTextPaint r5 = r4.getTextPaint$ui_text_release()
            r5.m6050setBlendModes9anfk8(r0)
            return
    }
}
