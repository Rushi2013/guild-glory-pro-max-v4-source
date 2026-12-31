package androidx.compose.ui.text.android;
/* compiled from: TextLayout.android.kt */
@kotlin.Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001BÃ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\t\u0012\b\b\u0002\u0010\u0013\u001a\u00020\t\u0012\b\b\u0002\u0010\u0014\u001a\u00020\t\u0012\b\b\u0002\u0010\u0015\u001a\u00020\t\u0012\b\b\u0002\u0010\u0016\u001a\u00020\t\u0012\b\b\u0002\u0010\u0017\u001a\u00020\t\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001c¢\u0006\u0002\u0010\u001dJ&\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020\t2\u0006\u0010Y\u001a\u00020\t2\u0006\u0010Z\u001a\u00020[2\u0006\u0010\\\u001a\u00020\tJ\u001d\u0010]\u001a\u00020W2\u0006\u0010^\u001a\u00020\t2\u0006\u0010Z\u001a\u00020[H\u0000¢\u0006\u0002\b_J\u000e\u0010`\u001a\u00020a2\u0006\u0010b\u001a\u00020\tJ\u0010\u0010c\u001a\u00020\u00052\u0006\u0010d\u001a\u00020\tH\u0002J\u000e\u0010e\u001a\u00020\u00052\u0006\u0010d\u001a\u00020\tJ\u000e\u0010f\u001a\u00020\u00052\u0006\u0010d\u001a\u00020\tJ\u000e\u0010g\u001a\u00020\u00052\u0006\u0010d\u001a\u00020\tJ\u000e\u0010h\u001a\u00020\u00052\u0006\u0010d\u001a\u00020\tJ\u000e\u0010i\u001a\u00020\t2\u0006\u0010^\u001a\u00020\tJ\u000e\u0010j\u001a\u00020\t2\u0006\u0010^\u001a\u00020\tJ\u000e\u0010k\u001a\u00020\t2\u0006\u0010^\u001a\u00020\tJ\u000e\u0010l\u001a\u00020\t2\u0006\u0010b\u001a\u00020\tJ\u000e\u0010m\u001a\u00020\t2\u0006\u0010n\u001a\u00020\tJ\u000e\u0010o\u001a\u00020\u00052\u0006\u0010^\u001a\u00020\tJ\u000e\u0010p\u001a\u00020\u00052\u0006\u0010^\u001a\u00020\tJ\u000e\u0010q\u001a\u00020\u00052\u0006\u0010^\u001a\u00020\tJ\u000e\u0010r\u001a\u00020\t2\u0006\u0010^\u001a\u00020\tJ\u000e\u0010s\u001a\u00020\u00052\u0006\u0010d\u001a\u00020\tJ\u000e\u0010t\u001a\u00020\t2\u0006\u0010^\u001a\u00020\tJ\u000e\u0010u\u001a\u00020\u00052\u0006\u0010^\u001a\u00020\tJ\u0016\u0010v\u001a\u00020\t2\u0006\u0010d\u001a\u00020\t2\u0006\u0010w\u001a\u00020\u0005J\u000e\u0010x\u001a\u00020\t2\u0006\u0010d\u001a\u00020\tJ\u0018\u0010y\u001a\u00020\u00052\u0006\u0010b\u001a\u00020\t2\b\b\u0002\u0010z\u001a\u00020\u0010J2\u0010{\u001a\u0004\u0018\u00010\u00192\u0006\u0010H\u001a\u00020a2\u0006\u0010|\u001a\u00020\t2\u0018\u0010}\u001a\u0014\u0012\u0004\u0012\u00020a\u0012\u0004\u0012\u00020a\u0012\u0004\u0012\u00020\u00100~J\u0018\u0010\u007f\u001a\u00020\u00052\u0006\u0010b\u001a\u00020\t2\b\b\u0002\u0010z\u001a\u00020\u0010J#\u0010\u0080\u0001\u001a\u00020W2\u0007\u0010\u0081\u0001\u001a\u00020\t2\u0007\u0010\u0082\u0001\u001a\u00020\t2\b\u0010\u0083\u0001\u001a\u00030\u0084\u0001J\u000f\u0010\u0085\u0001\u001a\u00020\u0010H\u0000¢\u0006\u0003\b\u0086\u0001J\u000f\u0010\u0087\u0001\u001a\u00020\u00102\u0006\u0010^\u001a\u00020\tJ\u000f\u0010\u0088\u0001\u001a\u00020\u00102\u0006\u0010b\u001a\u00020\tJ\u0011\u0010\u0089\u0001\u001a\u00020W2\b\u0010\u008a\u0001\u001a\u00030\u008b\u0001R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\"\u001a\u00020\t8\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0011\u0010'\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u0011\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b*\u0010)R\u0011\u0010+\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b,\u0010&R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b-\u0010)R\u000e\u0010.\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00100\u001a\u0004\u0018\u000101X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u00102\u001a\u0002038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b4\u0010$\u001a\u0004\b5\u00106R\u0014\u00107\u001a\u00020\u001f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b8\u00109R\u0011\u0010\u001b\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u000e\u0010<\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010=\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b>\u0010&R\u0018\u0010?\u001a\n\u0012\u0004\u0012\u00020A\u0018\u00010@X\u0082\u0004¢\u0006\u0004\n\u0002\u0010BR\u0011\u0010C\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bD\u0010ER\u0011\u0010F\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bG\u0010ER\u000e\u0010H\u001a\u00020IX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010K\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\bL\u0010MR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\bN\u0010OR\u001c\u0010P\u001a\u00020\t8\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bQ\u0010$\u001a\u0004\bR\u0010&R\u0011\u0010S\u001a\u00020!8F¢\u0006\u0006\u001a\u0004\bT\u0010U¨\u0006\u008c\u0001"}, d2 = {"Landroidx/compose/ui/text/android/TextLayout;", "", "charSequence", "", "width", "", "textPaint", "Landroid/text/TextPaint;", "alignment", "", "ellipsize", "Landroid/text/TextUtils$TruncateAt;", "textDirectionHeuristic", "lineSpacingMultiplier", "lineSpacingExtra", "includePadding", "", "fallbackLineSpacing", "maxLines", "breakStrategy", "lineBreakStyle", "lineBreakWordStyle", "hyphenationFrequency", "justificationMode", "leftIndents", "", "rightIndents", "layoutIntrinsics", "Landroidx/compose/ui/text/android/LayoutIntrinsics;", "(Ljava/lang/CharSequence;FLandroid/text/TextPaint;ILandroid/text/TextUtils$TruncateAt;IFFZZIIIIII[I[ILandroidx/compose/ui/text/android/LayoutIntrinsics;)V", "backingLayoutHelper", "Landroidx/compose/ui/text/android/LayoutHelper;", "backingWordIterator", "Landroidx/compose/ui/text/android/selection/WordIterator;", "bottomPadding", "getBottomPadding$ui_text_release$annotations", "()V", "getBottomPadding$ui_text_release", "()I", "didExceedMaxLines", "getDidExceedMaxLines", "()Z", "getFallbackLineSpacing", "height", "getHeight", "getIncludePadding", "isBoringLayout", "lastLineExtra", "lastLineFontMetrics", "Landroid/graphics/Paint$FontMetricsInt;", "layout", "Landroid/text/Layout;", "getLayout$annotations", "getLayout", "()Landroid/text/Layout;", "layoutHelper", "getLayoutHelper", "()Landroidx/compose/ui/text/android/LayoutHelper;", "getLayoutIntrinsics", "()Landroidx/compose/ui/text/android/LayoutIntrinsics;", "leftPadding", "lineCount", "getLineCount", "lineHeightSpans", "", "Landroidx/compose/ui/text/android/style/LineHeightStyleSpan;", "[Landroidx/compose/ui/text/android/style/LineHeightStyleSpan;", "maxIntrinsicWidth", "getMaxIntrinsicWidth", "()F", "minIntrinsicWidth", "getMinIntrinsicWidth", "rect", "Landroid/graphics/Rect;", "rightPadding", "text", "getText", "()Ljava/lang/CharSequence;", "getTextPaint", "()Landroid/text/TextPaint;", "topPadding", "getTopPadding$ui_text_release$annotations", "getTopPadding$ui_text_release", "wordIterator", "getWordIterator", "()Landroidx/compose/ui/text/android/selection/WordIterator;", "fillBoundingBoxes", "", "startOffset", "endOffset", "array", "", "arrayStart", "fillLineHorizontalBounds", "lineIndex", "fillLineHorizontalBounds$ui_text_release", "getBoundingBox", "Landroid/graphics/RectF;", "offset", "getHorizontalPadding", "line", "getLineAscent", "getLineBaseline", "getLineBottom", "getLineDescent", "getLineEllipsisCount", "getLineEllipsisOffset", "getLineEnd", "getLineForOffset", "getLineForVertical", "vertical", "getLineHeight", "getLineLeft", "getLineRight", "getLineStart", "getLineTop", "getLineVisibleEnd", "getLineWidth", "getOffsetForHorizontal", "horizontal", "getParagraphDirection", "getPrimaryHorizontal", "upstream", "getRangeForRect", "granularity", "inclusionStrategy", "Lkotlin/Function2;", "getSecondaryHorizontal", "getSelectionPath", "start", "end", "dest", "Landroid/graphics/Path;", "isFallbackLinespacingApplied", "isFallbackLinespacingApplied$ui_text_release", "isLineEllipsized", "isRtlCharAt", "paint", "canvas", "Landroid/graphics/Canvas;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextLayout {
    public static final int $stable = 8;
    private androidx.compose.ui.text.android.LayoutHelper backingLayoutHelper;
    private androidx.compose.ui.text.android.selection.WordIterator backingWordIterator;
    private final int bottomPadding;
    private final boolean didExceedMaxLines;
    private final boolean fallbackLineSpacing;
    private final boolean includePadding;
    private final boolean isBoringLayout;
    private final int lastLineExtra;
    private final android.graphics.Paint.FontMetricsInt lastLineFontMetrics;
    private final android.text.Layout layout;
    private final androidx.compose.ui.text.android.LayoutIntrinsics layoutIntrinsics;
    private final float leftPadding;
    private final int lineCount;
    private final androidx.compose.ui.text.android.style.LineHeightStyleSpan[] lineHeightSpans;
    private final android.graphics.Rect rect;
    private final float rightPadding;
    private final android.text.TextPaint textPaint;
    private final int topPadding;

    static {
            return
    }

    public TextLayout(java.lang.CharSequence r28, float r29, android.text.TextPaint r30, int r31, android.text.TextUtils.TruncateAt r32, int r33, float r34, float r35, boolean r36, boolean r37, int r38, int r39, int r40, int r41, int r42, int r43, int[] r44, int[] r45, androidx.compose.ui.text.android.LayoutIntrinsics r46) {
            r27 = this;
            r1 = r27
            r0 = r28
            r2 = r29
            r15 = r30
            r14 = r38
            r27.<init>()
            r1.textPaint = r15
            r13 = r36
            r1.includePadding = r13
            r12 = r37
            r1.fallbackLineSpacing = r12
            r3 = r46
            r1.layoutIntrinsics = r3
            android.graphics.Rect r4 = new android.graphics.Rect
            r4.<init>()
            r1.rect = r4
            int r4 = r28.length()
            android.text.TextDirectionHeuristic r11 = androidx.compose.ui.text.android.TextLayout_androidKt.getTextDirectionHeuristic(r33)
            androidx.compose.ui.text.android.TextAlignmentAdapter r5 = androidx.compose.ui.text.android.TextAlignmentAdapter.INSTANCE
            r6 = r31
            android.text.Layout$Alignment r9 = r5.get(r6)
            boolean r5 = r0 instanceof android.text.Spanned
            if (r5 == 0) goto L44
            r5 = r0
            android.text.Spanned r5 = (android.text.Spanned) r5
            r6 = -1
            java.lang.Class<androidx.compose.ui.text.android.style.BaselineShiftSpan> r7 = androidx.compose.ui.text.android.style.BaselineShiftSpan.class
            int r5 = r5.nextSpanTransition(r6, r4, r7)
            if (r5 >= r4) goto L44
            r4 = 1
            goto L45
        L44:
            r4 = 0
        L45:
            java.lang.String r5 = "TextLayout:initLayout"
            android.os.Trace.beginSection(r5)
            android.text.BoringLayout$Metrics r6 = r46.getBoringMetrics()     // Catch: java.lang.Throwable -> L155
            r31 = r9
            double r8 = (double) r2     // Catch: java.lang.Throwable -> L155
            r16 = r11
            double r10 = java.lang.Math.ceil(r8)     // Catch: java.lang.Throwable -> L155
            float r5 = (float) r10     // Catch: java.lang.Throwable -> L155
            int r11 = (int) r5     // Catch: java.lang.Throwable -> L155
            if (r6 == 0) goto L88
            float r3 = r46.getMaxIntrinsicWidth()     // Catch: java.lang.Throwable -> L155
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 > 0) goto L88
            if (r4 != 0) goto L88
            r10 = 1
            r1.isBoringLayout = r10     // Catch: java.lang.Throwable -> L155
            androidx.compose.ui.text.android.BoringLayoutFactory r2 = androidx.compose.ui.text.android.BoringLayoutFactory.INSTANCE     // Catch: java.lang.Throwable -> L155
            r3 = r28
            r4 = r30
            r5 = r11
            r7 = r31
            r9 = 0
            r8 = r36
            r13 = r9
            r9 = r37
            r24 = r10
            r10 = r32
            r12 = r16
            android.text.BoringLayout r2 = r2.create(r3, r4, r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L155
            android.text.Layout r2 = (android.text.Layout) r2     // Catch: java.lang.Throwable -> L155
            r26 = r12
            r25 = r13
            goto Lcf
        L88:
            r10 = r16
            r7 = 0
            r24 = 1
            r1.isBoringLayout = r7     // Catch: java.lang.Throwable -> L155
            androidx.compose.ui.text.android.StaticLayoutFactory r2 = androidx.compose.ui.text.android.StaticLayoutFactory.INSTANCE     // Catch: java.lang.Throwable -> L155
            int r16 = r28.length()     // Catch: java.lang.Throwable -> L155
            double r3 = java.lang.Math.ceil(r8)     // Catch: java.lang.Throwable -> L155
            float r3 = (float) r3     // Catch: java.lang.Throwable -> L155
            int r9 = (int) r3     // Catch: java.lang.Throwable -> L155
            r6 = 0
            r3 = r28
            r4 = r30
            r5 = r11
            r25 = r7
            r7 = r16
            r8 = r10
            r16 = r9
            r9 = r31
            r11 = r10
            r10 = r38
            r26 = r11
            r11 = r32
            r12 = r16
            r13 = r34
            r14 = r35
            r15 = r43
            r16 = r36
            r17 = r37
            r18 = r39
            r19 = r40
            r20 = r41
            r21 = r42
            r22 = r44
            r23 = r45
            android.text.StaticLayout r2 = r2.create(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)     // Catch: java.lang.Throwable -> L155
            android.text.Layout r2 = (android.text.Layout) r2     // Catch: java.lang.Throwable -> L155
        Lcf:
            r1.layout = r2     // Catch: java.lang.Throwable -> L155
            android.os.Trace.endSection()
            int r3 = r2.getLineCount()
            r4 = r38
            int r3 = java.lang.Math.min(r3, r4)
            r1.lineCount = r3
            int r5 = r3 + (-1)
            if (r3 >= r4) goto Le7
        Le4:
            r10 = r25
            goto Lf9
        Le7:
            int r3 = r2.getEllipsisCount(r5)
            if (r3 > 0) goto Lf7
            int r3 = r2.getLineEnd(r5)
            int r0 = r28.length()
            if (r3 == r0) goto Le4
        Lf7:
            r10 = r24
        Lf9:
            r1.didExceedMaxLines = r10
            long r3 = androidx.compose.ui.text.android.TextLayout_androidKt.access$getVerticalPaddings(r27)
            androidx.compose.ui.text.android.style.LineHeightStyleSpan[] r0 = androidx.compose.ui.text.android.TextLayout_androidKt.access$getLineHeightSpans(r27)
            r1.lineHeightSpans = r0
            if (r0 == 0) goto L10c
            long r6 = androidx.compose.ui.text.android.TextLayout_androidKt.access$getLineHeightPaddings(r0)
            goto L110
        L10c:
            long r6 = androidx.compose.ui.text.android.TextLayout_androidKt.access$getZeroVerticalPadding$p()
        L110:
            int r8 = androidx.compose.ui.text.android.VerticalPaddings.m5837getTopPaddingimpl(r3)
            int r9 = androidx.compose.ui.text.android.VerticalPaddings.m5837getTopPaddingimpl(r6)
            int r8 = java.lang.Math.max(r8, r9)
            r1.topPadding = r8
            int r3 = androidx.compose.ui.text.android.VerticalPaddings.m5836getBottomPaddingimpl(r3)
            int r4 = androidx.compose.ui.text.android.VerticalPaddings.m5836getBottomPaddingimpl(r6)
            int r3 = java.lang.Math.max(r3, r4)
            r1.bottomPadding = r3
            r3 = r30
            r4 = r26
            android.graphics.Paint$FontMetricsInt r0 = androidx.compose.ui.text.android.TextLayout_androidKt.access$getLastLineMetrics(r1, r3, r4, r0)
            if (r0 == 0) goto L140
            int r3 = r0.bottom
            float r4 = r1.getLineHeight(r5)
            int r4 = (int) r4
            int r8 = r3 - r4
            goto L142
        L140:
            r8 = r25
        L142:
            r1.lastLineExtra = r8
            r1.lastLineFontMetrics = r0
            r0 = 0
            r3 = 2
            float r4 = androidx.compose.ui.text.android.style.IndentationFixSpan_androidKt.getEllipsizedLeftPadding$default(r2, r5, r0, r3, r0)
            r1.leftPadding = r4
            float r0 = androidx.compose.ui.text.android.style.IndentationFixSpan_androidKt.getEllipsizedRightPadding$default(r2, r5, r0, r3, r0)
            r1.rightPadding = r0
            return
        L155:
            r0 = move-exception
            android.os.Trace.endSection()
            throw r0
    }

    public /* synthetic */ TextLayout(java.lang.CharSequence r24, float r25, android.text.TextPaint r26, int r27, android.text.TextUtils.TruncateAt r28, int r29, float r30, float r31, boolean r32, boolean r33, int r34, int r35, int r36, int r37, int r38, int r39, int[] r40, int[] r41, androidx.compose.ui.text.android.LayoutIntrinsics r42, int r43, kotlin.jvm.internal.DefaultConstructorMarker r44) {
            r23 = this;
            r0 = r43
            r1 = r0 & 8
            r2 = 0
            if (r1 == 0) goto L9
            r7 = r2
            goto Lb
        L9:
            r7 = r27
        Lb:
            r1 = r0 & 16
            r3 = 0
            if (r1 == 0) goto L12
            r8 = r3
            goto L14
        L12:
            r8 = r28
        L14:
            r1 = r0 & 32
            if (r1 == 0) goto L1b
            r1 = 2
            r9 = r1
            goto L1d
        L1b:
            r9 = r29
        L1d:
            r1 = r0 & 64
            if (r1 == 0) goto L25
            r1 = 1065353216(0x3f800000, float:1.0)
            r10 = r1
            goto L27
        L25:
            r10 = r30
        L27:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L2e
            r1 = 0
            r11 = r1
            goto L30
        L2e:
            r11 = r31
        L30:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L36
            r12 = r2
            goto L38
        L36:
            r12 = r32
        L38:
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L3f
            r1 = 1
            r13 = r1
            goto L41
        L3f:
            r13 = r33
        L41:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L4a
            r1 = 2147483647(0x7fffffff, float:NaN)
            r14 = r1
            goto L4c
        L4a:
            r14 = r34
        L4c:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L52
            r15 = r2
            goto L54
        L52:
            r15 = r35
        L54:
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L5b
            r16 = r2
            goto L5d
        L5b:
            r16 = r36
        L5d:
            r1 = r0 & 8192(0x2000, float:1.148E-41)
            if (r1 == 0) goto L64
            r17 = r2
            goto L66
        L64:
            r17 = r37
        L66:
            r1 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto L6d
            r18 = r2
            goto L6f
        L6d:
            r18 = r38
        L6f:
            r1 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L78
            r19 = r2
            goto L7a
        L78:
            r19 = r39
        L7a:
            r1 = 65536(0x10000, float:9.1835E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L82
            r20 = r3
            goto L84
        L82:
            r20 = r40
        L84:
            r1 = 131072(0x20000, float:1.83671E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L8c
            r21 = r3
            goto L8e
        L8c:
            r21 = r41
        L8e:
            r1 = 262144(0x40000, float:3.67342E-40)
            r0 = r0 & r1
            if (r0 == 0) goto L9f
            androidx.compose.ui.text.android.LayoutIntrinsics r0 = new androidx.compose.ui.text.android.LayoutIntrinsics
            r1 = r24
            r2 = r26
            r0.<init>(r1, r2, r9)
            r22 = r0
            goto La5
        L9f:
            r1 = r24
            r2 = r26
            r22 = r42
        La5:
            r3 = r23
            r4 = r24
            r5 = r25
            r6 = r26
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            return
    }

    public static /* synthetic */ void getBottomPadding$ui_text_release$annotations() {
            return
    }

    private final float getHorizontalPadding(int r2) {
            r1 = this;
            int r0 = r1.lineCount
            int r0 = r0 + (-1)
            if (r2 != r0) goto Lc
            float r2 = r1.leftPadding
            float r0 = r1.rightPadding
            float r2 = r2 + r0
            goto Ld
        Lc:
            r2 = 0
        Ld:
            return r2
    }

    public static /* synthetic */ void getLayout$annotations() {
            return
    }

    private final androidx.compose.ui.text.android.LayoutHelper getLayoutHelper() {
            r2 = this;
            androidx.compose.ui.text.android.LayoutHelper r0 = r2.backingLayoutHelper
            if (r0 != 0) goto Le
            androidx.compose.ui.text.android.LayoutHelper r0 = new androidx.compose.ui.text.android.LayoutHelper
            android.text.Layout r1 = r2.layout
            r0.<init>(r1)
            r2.backingLayoutHelper = r0
            return r0
        Le:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            return r0
    }

    public static /* synthetic */ float getPrimaryHorizontal$default(androidx.compose.ui.text.android.TextLayout r0, int r1, boolean r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            float r0 = r0.getPrimaryHorizontal(r1, r2)
            return r0
    }

    public static /* synthetic */ float getSecondaryHorizontal$default(androidx.compose.ui.text.android.TextLayout r0, int r1, boolean r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            float r0 = r0.getSecondaryHorizontal(r1, r2)
            return r0
    }

    public static /* synthetic */ void getTopPadding$ui_text_release$annotations() {
            return
    }

    public final void fillBoundingBoxes(int r11, int r12, float[] r13, int r14) {
            r10 = this;
            java.lang.CharSequence r0 = r10.getText()
            int r0 = r0.length()
            if (r11 < 0) goto Ld1
            if (r11 >= r0) goto Lc4
            if (r12 <= r11) goto Lb8
            if (r12 > r0) goto Lac
            int r0 = r12 - r11
            int r0 = r0 * 4
            int r1 = r13.length
            int r1 = r1 - r14
            if (r1 < r0) goto La0
            int r0 = r10.getLineForOffset(r11)
            int r1 = r12 + (-1)
            int r1 = r10.getLineForOffset(r1)
            androidx.compose.ui.text.android.HorizontalPositionCache r2 = new androidx.compose.ui.text.android.HorizontalPositionCache
            r2.<init>(r10)
            if (r0 > r1) goto L9f
        L29:
            int r3 = r10.getLineStart(r0)
            int r4 = r10.getLineEnd(r0)
            int r3 = java.lang.Math.max(r11, r3)
            int r4 = java.lang.Math.min(r12, r4)
            float r5 = r10.getLineTop(r0)
            float r6 = r10.getLineBottom(r0)
            int r7 = r10.getParagraphDirection(r0)
            r8 = 1
            if (r7 != r8) goto L49
            goto L4a
        L49:
            r8 = 0
        L4a:
            if (r3 >= r4) goto L9a
            boolean r7 = r10.isRtlCharAt(r3)
            if (r8 == 0) goto L5f
            if (r7 != 0) goto L5f
            float r7 = r2.getPrimaryDownstream(r3)
            int r9 = r3 + 1
            float r9 = r2.getPrimaryUpstream(r9)
            goto L87
        L5f:
            if (r8 == 0) goto L6e
            if (r7 == 0) goto L6e
            float r9 = r2.getSecondaryDownstream(r3)
            int r7 = r3 + 1
            float r7 = r2.getSecondaryUpstream(r7)
            goto L87
        L6e:
            if (r8 != 0) goto L7d
            if (r7 == 0) goto L7d
            float r9 = r2.getPrimaryDownstream(r3)
            int r7 = r3 + 1
            float r7 = r2.getPrimaryUpstream(r7)
            goto L87
        L7d:
            float r7 = r2.getSecondaryDownstream(r3)
            int r9 = r3 + 1
            float r9 = r2.getSecondaryUpstream(r9)
        L87:
            r13[r14] = r7
            int r7 = r14 + 1
            r13[r7] = r5
            int r7 = r14 + 2
            r13[r7] = r9
            int r7 = r14 + 3
            r13[r7] = r6
            int r14 = r14 + 4
            int r3 = r3 + 1
            goto L4a
        L9a:
            if (r0 == r1) goto L9f
            int r0 = r0 + 1
            goto L29
        L9f:
            return
        La0:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.String r12 = "array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 4"
            java.lang.String r12 = r12.toString()
            r11.<init>(r12)
            throw r11
        Lac:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.String r12 = "endOffset must be smaller or equal to text length"
            java.lang.String r12 = r12.toString()
            r11.<init>(r12)
            throw r11
        Lb8:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.String r12 = "endOffset must be greater than startOffset"
            java.lang.String r12 = r12.toString()
            r11.<init>(r12)
            throw r11
        Lc4:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.String r12 = "startOffset must be less than text length"
            java.lang.String r12 = r12.toString()
            r11.<init>(r12)
            throw r11
        Ld1:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.String r12 = "startOffset must be > 0"
            java.lang.String r12 = r12.toString()
            r11.<init>(r12)
            throw r11
    }

    public final void fillLineHorizontalBounds$ui_text_release(int r7, float[] r8) {
            r6 = this;
            int r0 = r6.getLineStart(r7)
            int r1 = r6.getLineEnd(r7)
            int r2 = r1 - r0
            int r2 = r2 * 2
            int r3 = r8.length
            if (r3 < r2) goto L65
            androidx.compose.ui.text.android.HorizontalPositionCache r2 = new androidx.compose.ui.text.android.HorizontalPositionCache
            r2.<init>(r6)
            int r7 = r6.getParagraphDirection(r7)
            r3 = 0
            r4 = 1
            if (r7 != r4) goto L1d
            goto L1e
        L1d:
            r4 = r3
        L1e:
            if (r0 >= r1) goto L64
            boolean r7 = r6.isRtlCharAt(r0)
            if (r4 == 0) goto L33
            if (r7 != 0) goto L33
            float r7 = r2.getPrimaryDownstream(r0)
            int r5 = r0 + 1
            float r5 = r2.getPrimaryUpstream(r5)
            goto L59
        L33:
            if (r4 == 0) goto L42
            if (r7 == 0) goto L42
            float r5 = r2.getSecondaryDownstream(r0)
            int r7 = r0 + 1
            float r7 = r2.getSecondaryUpstream(r7)
            goto L59
        L42:
            if (r7 == 0) goto L4f
            float r5 = r2.getPrimaryDownstream(r0)
            int r7 = r0 + 1
            float r7 = r2.getPrimaryUpstream(r7)
            goto L59
        L4f:
            float r7 = r2.getSecondaryDownstream(r0)
            int r5 = r0 + 1
            float r5 = r2.getSecondaryUpstream(r5)
        L59:
            r8[r3] = r7
            int r7 = r3 + 1
            r8[r7] = r5
            int r3 = r3 + 2
            int r0 = r0 + 1
            goto L1e
        L64:
            return
        L65:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 2"
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
    }

    public final int getBottomPadding$ui_text_release() {
            r1 = this;
            int r0 = r1.bottomPadding
            return r0
    }

    public final android.graphics.RectF getBoundingBox(int r8) {
            r7 = this;
            int r0 = r7.getLineForOffset(r8)
            float r1 = r7.getLineTop(r0)
            float r2 = r7.getLineBottom(r0)
            int r0 = r7.getParagraphDirection(r0)
            r3 = 0
            r4 = 1
            if (r0 != r4) goto L16
            r0 = r4
            goto L17
        L16:
            r0 = r3
        L17:
            android.text.Layout r5 = r7.layout
            boolean r5 = r5.isRtlCharAt(r8)
            if (r0 == 0) goto L2b
            if (r5 != 0) goto L2b
            float r0 = r7.getPrimaryHorizontal(r8, r3)
            int r8 = r8 + r4
            float r8 = r7.getPrimaryHorizontal(r8, r4)
            goto L51
        L2b:
            if (r0 == 0) goto L39
            if (r5 == 0) goto L39
            float r0 = r7.getSecondaryHorizontal(r8, r3)
            int r8 = r8 + r4
            float r8 = r7.getSecondaryHorizontal(r8, r4)
            goto L44
        L39:
            if (r5 == 0) goto L48
            float r0 = r7.getPrimaryHorizontal(r8, r3)
            int r8 = r8 + r4
            float r8 = r7.getPrimaryHorizontal(r8, r4)
        L44:
            r6 = r0
            r0 = r8
            r8 = r6
            goto L51
        L48:
            float r0 = r7.getSecondaryHorizontal(r8, r3)
            int r8 = r8 + r4
            float r8 = r7.getSecondaryHorizontal(r8, r4)
        L51:
            android.graphics.RectF r3 = new android.graphics.RectF
            r3.<init>(r0, r1, r8, r2)
            return r3
    }

    public final boolean getDidExceedMaxLines() {
            r1 = this;
            boolean r0 = r1.didExceedMaxLines
            return r0
    }

    public final boolean getFallbackLineSpacing() {
            r1 = this;
            boolean r0 = r1.fallbackLineSpacing
            return r0
    }

    public final int getHeight() {
            r2 = this;
            boolean r0 = r2.didExceedMaxLines
            if (r0 == 0) goto Lf
            android.text.Layout r0 = r2.layout
            int r1 = r2.lineCount
            int r1 = r1 + (-1)
            int r0 = r0.getLineBottom(r1)
            goto L15
        Lf:
            android.text.Layout r0 = r2.layout
            int r0 = r0.getHeight()
        L15:
            int r1 = r2.topPadding
            int r0 = r0 + r1
            int r1 = r2.bottomPadding
            int r0 = r0 + r1
            int r1 = r2.lastLineExtra
            int r0 = r0 + r1
            return r0
    }

    public final boolean getIncludePadding() {
            r1 = this;
            boolean r0 = r1.includePadding
            return r0
    }

    public final android.text.Layout getLayout() {
            r1 = this;
            android.text.Layout r0 = r1.layout
            return r0
    }

    public final androidx.compose.ui.text.android.LayoutIntrinsics getLayoutIntrinsics() {
            r1 = this;
            androidx.compose.ui.text.android.LayoutIntrinsics r0 = r1.layoutIntrinsics
            return r0
    }

    public final float getLineAscent(int r2) {
            r1 = this;
            int r0 = r1.lineCount
            int r0 = r0 + (-1)
            if (r2 != r0) goto Ld
            android.graphics.Paint$FontMetricsInt r0 = r1.lastLineFontMetrics
            if (r0 == 0) goto Ld
            int r2 = r0.ascent
            goto L13
        Ld:
            android.text.Layout r0 = r1.layout
            int r2 = r0.getLineAscent(r2)
        L13:
            float r2 = (float) r2
            return r2
    }

    public final float getLineBaseline(int r3) {
            r2 = this;
            int r0 = r2.topPadding
            float r0 = (float) r0
            int r1 = r2.lineCount
            int r1 = r1 + (-1)
            if (r3 != r1) goto L18
            android.graphics.Paint$FontMetricsInt r1 = r2.lastLineFontMetrics
            if (r1 == 0) goto L18
            float r3 = r2.getLineTop(r3)
            android.graphics.Paint$FontMetricsInt r1 = r2.lastLineFontMetrics
            int r1 = r1.ascent
            float r1 = (float) r1
            float r3 = r3 - r1
            goto L1f
        L18:
            android.text.Layout r1 = r2.layout
            int r3 = r1.getLineBaseline(r3)
            float r3 = (float) r3
        L1f:
            float r0 = r0 + r3
            return r0
    }

    public final float getLineBottom(int r3) {
            r2 = this;
            int r0 = r2.lineCount
            int r0 = r0 + (-1)
            if (r3 != r0) goto L1a
            android.graphics.Paint$FontMetricsInt r0 = r2.lastLineFontMetrics
            if (r0 == 0) goto L1a
            android.text.Layout r0 = r2.layout
            int r3 = r3 + (-1)
            int r3 = r0.getLineBottom(r3)
            float r3 = (float) r3
            android.graphics.Paint$FontMetricsInt r0 = r2.lastLineFontMetrics
            int r0 = r0.bottom
            float r0 = (float) r0
            float r3 = r3 + r0
            return r3
        L1a:
            int r0 = r2.topPadding
            float r0 = (float) r0
            android.text.Layout r1 = r2.layout
            int r1 = r1.getLineBottom(r3)
            float r1 = (float) r1
            float r0 = r0 + r1
            int r1 = r2.lineCount
            int r1 = r1 + (-1)
            if (r3 != r1) goto L2e
            int r3 = r2.bottomPadding
            goto L2f
        L2e:
            r3 = 0
        L2f:
            float r3 = (float) r3
            float r0 = r0 + r3
            return r0
    }

    public final int getLineCount() {
            r1 = this;
            int r0 = r1.lineCount
            return r0
    }

    public final float getLineDescent(int r2) {
            r1 = this;
            int r0 = r1.lineCount
            int r0 = r0 + (-1)
            if (r2 != r0) goto Ld
            android.graphics.Paint$FontMetricsInt r0 = r1.lastLineFontMetrics
            if (r0 == 0) goto Ld
            int r2 = r0.descent
            goto L13
        Ld:
            android.text.Layout r0 = r1.layout
            int r2 = r0.getLineDescent(r2)
        L13:
            float r2 = (float) r2
            return r2
    }

    public final int getLineEllipsisCount(int r2) {
            r1 = this;
            android.text.Layout r0 = r1.layout
            int r2 = r0.getEllipsisCount(r2)
            return r2
    }

    public final int getLineEllipsisOffset(int r2) {
            r1 = this;
            android.text.Layout r0 = r1.layout
            int r2 = r0.getEllipsisStart(r2)
            return r2
    }

    public final int getLineEnd(int r2) {
            r1 = this;
            android.text.Layout r0 = r1.layout
            int r0 = r0.getEllipsisStart(r2)
            if (r0 != 0) goto Lf
            android.text.Layout r0 = r1.layout
            int r2 = r0.getLineEnd(r2)
            goto L19
        Lf:
            android.text.Layout r2 = r1.layout
            java.lang.CharSequence r2 = r2.getText()
            int r2 = r2.length()
        L19:
            return r2
    }

    public final int getLineForOffset(int r2) {
            r1 = this;
            android.text.Layout r0 = r1.layout
            int r2 = r0.getLineForOffset(r2)
            return r2
    }

    public final int getLineForVertical(int r3) {
            r2 = this;
            android.text.Layout r0 = r2.layout
            int r1 = r2.topPadding
            int r3 = r3 - r1
            int r3 = r0.getLineForVertical(r3)
            return r3
    }

    public final float getLineHeight(int r2) {
            r1 = this;
            float r0 = r1.getLineBottom(r2)
            float r2 = r1.getLineTop(r2)
            float r0 = r0 - r2
            return r0
    }

    public final float getLineLeft(int r3) {
            r2 = this;
            android.text.Layout r0 = r2.layout
            float r0 = r0.getLineLeft(r3)
            int r1 = r2.lineCount
            int r1 = r1 + (-1)
            if (r3 != r1) goto Lf
            float r3 = r2.leftPadding
            goto L10
        Lf:
            r3 = 0
        L10:
            float r0 = r0 + r3
            return r0
    }

    public final float getLineRight(int r3) {
            r2 = this;
            android.text.Layout r0 = r2.layout
            float r0 = r0.getLineRight(r3)
            int r1 = r2.lineCount
            int r1 = r1 + (-1)
            if (r3 != r1) goto Lf
            float r3 = r2.rightPadding
            goto L10
        Lf:
            r3 = 0
        L10:
            float r0 = r0 + r3
            return r0
    }

    public final int getLineStart(int r2) {
            r1 = this;
            android.text.Layout r0 = r1.layout
            int r2 = r0.getLineStart(r2)
            return r2
    }

    public final float getLineTop(int r2) {
            r1 = this;
            android.text.Layout r0 = r1.layout
            int r0 = r0.getLineTop(r2)
            float r0 = (float) r0
            if (r2 != 0) goto Lb
            r2 = 0
            goto Ld
        Lb:
            int r2 = r1.topPadding
        Ld:
            float r2 = (float) r2
            float r0 = r0 + r2
            return r0
    }

    public final int getLineVisibleEnd(int r3) {
            r2 = this;
            android.text.Layout r0 = r2.layout
            int r0 = r0.getEllipsisStart(r3)
            if (r0 != 0) goto L11
            androidx.compose.ui.text.android.LayoutHelper r0 = r2.getLayoutHelper()
            int r3 = r0.getLineVisibleEnd(r3)
            goto L1e
        L11:
            android.text.Layout r0 = r2.layout
            int r0 = r0.getLineStart(r3)
            android.text.Layout r1 = r2.layout
            int r3 = r1.getEllipsisStart(r3)
            int r3 = r3 + r0
        L1e:
            return r3
    }

    public final float getLineWidth(int r2) {
            r1 = this;
            android.text.Layout r0 = r1.layout
            float r2 = r0.getLineWidth(r2)
            return r2
    }

    public final float getMaxIntrinsicWidth() {
            r1 = this;
            androidx.compose.ui.text.android.LayoutIntrinsics r0 = r1.layoutIntrinsics
            float r0 = r0.getMaxIntrinsicWidth()
            return r0
    }

    public final float getMinIntrinsicWidth() {
            r1 = this;
            androidx.compose.ui.text.android.LayoutIntrinsics r0 = r1.layoutIntrinsics
            float r0 = r0.getMinIntrinsicWidth()
            return r0
    }

    public final int getOffsetForHorizontal(int r4, float r5) {
            r3 = this;
            android.text.Layout r0 = r3.layout
            r1 = -1
            float r1 = (float) r1
            float r2 = r3.getHorizontalPadding(r4)
            float r1 = r1 * r2
            float r5 = r5 + r1
            int r4 = r0.getOffsetForHorizontal(r4, r5)
            return r4
    }

    public final int getParagraphDirection(int r2) {
            r1 = this;
            android.text.Layout r0 = r1.layout
            int r2 = r0.getParagraphDirection(r2)
            return r2
    }

    public final float getPrimaryHorizontal(int r3, boolean r4) {
            r2 = this;
            androidx.compose.ui.text.android.LayoutHelper r0 = r2.getLayoutHelper()
            r1 = 1
            float r4 = r0.getHorizontalPosition(r3, r1, r4)
            int r3 = r2.getLineForOffset(r3)
            float r3 = r2.getHorizontalPadding(r3)
            float r4 = r4 + r3
            return r4
    }

    public final int[] getRangeForRect(android.graphics.RectF r7, int r8, kotlin.jvm.functions.Function2<? super android.graphics.RectF, ? super android.graphics.RectF, java.lang.Boolean> r9) {
            r6 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto Ld
            androidx.compose.ui.text.android.AndroidLayoutApi34 r0 = androidx.compose.ui.text.android.AndroidLayoutApi34.INSTANCE
            int[] r7 = r0.getRangeForRect$ui_text_release(r6, r7, r8, r9)
            return r7
        Ld:
            android.text.Layout r1 = r6.layout
            androidx.compose.ui.text.android.LayoutHelper r2 = r6.getLayoutHelper()
            r0 = r6
            r3 = r7
            r4 = r8
            r5 = r9
            int[] r7 = androidx.compose.ui.text.android.TextLayoutGetRangeForRectExtensions_androidKt.getRangeForRect(r0, r1, r2, r3, r4, r5)
            return r7
    }

    public final float getSecondaryHorizontal(int r3, boolean r4) {
            r2 = this;
            androidx.compose.ui.text.android.LayoutHelper r0 = r2.getLayoutHelper()
            r1 = 0
            float r4 = r0.getHorizontalPosition(r3, r1, r4)
            int r3 = r2.getLineForOffset(r3)
            float r3 = r2.getHorizontalPadding(r3)
            float r4 = r4 + r3
            return r4
    }

    public final void getSelectionPath(int r2, int r3, android.graphics.Path r4) {
            r1 = this;
            android.text.Layout r0 = r1.layout
            r0.getSelectionPath(r2, r3, r4)
            int r2 = r1.topPadding
            if (r2 == 0) goto L16
            boolean r2 = r4.isEmpty()
            if (r2 != 0) goto L16
            int r2 = r1.topPadding
            float r2 = (float) r2
            r3 = 0
            r4.offset(r3, r2)
        L16:
            return
    }

    public final java.lang.CharSequence getText() {
            r1 = this;
            android.text.Layout r0 = r1.layout
            java.lang.CharSequence r0 = r0.getText()
            return r0
    }

    public final android.text.TextPaint getTextPaint() {
            r1 = this;
            android.text.TextPaint r0 = r1.textPaint
            return r0
    }

    public final int getTopPadding$ui_text_release() {
            r1 = this;
            int r0 = r1.topPadding
            return r0
    }

    public final androidx.compose.ui.text.android.selection.WordIterator getWordIterator() {
            r5 = this;
            androidx.compose.ui.text.android.selection.WordIterator r0 = r5.backingWordIterator
            if (r0 == 0) goto L5
            return r0
        L5:
            androidx.compose.ui.text.android.selection.WordIterator r0 = new androidx.compose.ui.text.android.selection.WordIterator
            android.text.Layout r1 = r5.layout
            java.lang.CharSequence r1 = r1.getText()
            android.text.Layout r2 = r5.layout
            java.lang.CharSequence r2 = r2.getText()
            int r2 = r2.length()
            android.text.TextPaint r3 = r5.textPaint
            java.util.Locale r3 = r3.getTextLocale()
            r4 = 0
            r0.<init>(r1, r4, r2, r3)
            r5.backingWordIterator = r0
            return r0
    }

    public final boolean isFallbackLinespacingApplied$ui_text_release() {
            r3 = this;
            boolean r0 = r3.isBoringLayout
            if (r0 == 0) goto L14
            androidx.compose.ui.text.android.BoringLayoutFactory r0 = androidx.compose.ui.text.android.BoringLayoutFactory.INSTANCE
            android.text.Layout r1 = r3.layout
            java.lang.String r2 = "null cannot be cast to non-null type android.text.BoringLayout"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
            android.text.BoringLayout r1 = (android.text.BoringLayout) r1
            boolean r0 = r0.isFallbackLineSpacingEnabled(r1)
            goto L25
        L14:
            androidx.compose.ui.text.android.StaticLayoutFactory r0 = androidx.compose.ui.text.android.StaticLayoutFactory.INSTANCE
            android.text.Layout r1 = r3.layout
            java.lang.String r2 = "null cannot be cast to non-null type android.text.StaticLayout"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
            android.text.StaticLayout r1 = (android.text.StaticLayout) r1
            boolean r2 = r3.fallbackLineSpacing
            boolean r0 = r0.isFallbackLineSpacingEnabled(r1, r2)
        L25:
            return r0
    }

    public final boolean isLineEllipsized(int r2) {
            r1 = this;
            android.text.Layout r0 = r1.layout
            boolean r2 = androidx.compose.ui.text.android.TextLayout_androidKt.isLineEllipsized(r0, r2)
            return r2
    }

    public final boolean isRtlCharAt(int r2) {
            r1 = this;
            android.text.Layout r0 = r1.layout
            boolean r2 = r0.isRtlCharAt(r2)
            return r2
    }

    public final void paint(android.graphics.Canvas r4) {
            r3 = this;
            android.graphics.Rect r0 = r3.rect
            boolean r0 = r4.getClipBounds(r0)
            if (r0 != 0) goto L9
            return
        L9:
            int r0 = r3.topPadding
            r1 = 0
            if (r0 == 0) goto L12
            float r0 = (float) r0
            r4.translate(r1, r0)
        L12:
            androidx.compose.ui.text.android.TextAndroidCanvas r0 = androidx.compose.ui.text.android.TextLayout_androidKt.access$getSharedTextAndroidCanvas$p()
            r0.setCanvas(r4)
            android.text.Layout r2 = r3.layout
            android.graphics.Canvas r0 = (android.graphics.Canvas) r0
            r2.draw(r0)
            int r0 = r3.topPadding
            if (r0 == 0) goto L2b
            r2 = -1
            float r2 = (float) r2
            float r0 = (float) r0
            float r2 = r2 * r0
            r4.translate(r1, r2)
        L2b:
            return
    }
}
