package androidx.compose.ui.text.android;
/* compiled from: TextLayout.android.kt */
@kotlin.Metadata(d1 = {"\u0000J\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001d\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0002\u0010\t\u001a\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0007H\u0000\u001a3\u0010\r\u001a\u0004\u0018\u00010\u000e*\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000b2\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014H\u0002¢\u0006\u0002\u0010\u0016\u001a\u0017\u0010\u0017\u001a\u00020\u0003*\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0002¢\u0006\u0002\u0010\u0018\u001a\u0019\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014*\u00020\u000fH\u0002¢\u0006\u0002\u0010\u001a\u001a\u0011\u0010\u001b\u001a\u00020\u0003*\u00020\u000fH\u0002¢\u0006\u0002\u0010\u001c\u001a\u0014\u0010\u001d\u001a\u00020\u001e*\u00020\u001f2\u0006\u0010 \u001a\u00020\u0007H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004¨\u0006!"}, d2 = {"SharedTextAndroidCanvas", "Landroidx/compose/ui/text/android/TextAndroidCanvas;", "ZeroVerticalPadding", "Landroidx/compose/ui/text/android/VerticalPaddings;", "J", "VerticalPaddings", "topPadding", "", "bottomPadding", "(II)J", "getTextDirectionHeuristic", "Landroid/text/TextDirectionHeuristic;", "textDirectionHeuristic", "getLastLineMetrics", "Landroid/graphics/Paint$FontMetricsInt;", "Landroidx/compose/ui/text/android/TextLayout;", "textPaint", "Landroid/text/TextPaint;", "frameworkTextDir", "lineHeightSpans", "", "Landroidx/compose/ui/text/android/style/LineHeightStyleSpan;", "(Landroidx/compose/ui/text/android/TextLayout;Landroid/text/TextPaint;Landroid/text/TextDirectionHeuristic;[Landroidx/compose/ui/text/android/style/LineHeightStyleSpan;)Landroid/graphics/Paint$FontMetricsInt;", "getLineHeightPaddings", "([Landroidx/compose/ui/text/android/style/LineHeightStyleSpan;)J", "getLineHeightSpans", "(Landroidx/compose/ui/text/android/TextLayout;)[Landroidx/compose/ui/text/android/style/LineHeightStyleSpan;", "getVerticalPaddings", "(Landroidx/compose/ui/text/android/TextLayout;)J", "isLineEllipsized", "", "Landroid/text/Layout;", "lineIndex", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextLayout_androidKt {
    private static final androidx.compose.ui.text.android.TextAndroidCanvas SharedTextAndroidCanvas = null;
    private static final long ZeroVerticalPadding = 0;

    static {
            androidx.compose.ui.text.android.TextAndroidCanvas r0 = new androidx.compose.ui.text.android.TextAndroidCanvas
            r0.<init>()
            androidx.compose.ui.text.android.TextLayout_androidKt.SharedTextAndroidCanvas = r0
            r0 = 0
            long r0 = VerticalPaddings(r0, r0)
            androidx.compose.ui.text.android.TextLayout_androidKt.ZeroVerticalPadding = r0
            return
    }

    public static final long VerticalPaddings(int r4, int r5) {
            long r0 = (long) r4
            r4 = 32
            long r0 = r0 << r4
            long r4 = (long) r5
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            long r4 = r4 | r0
            long r4 = androidx.compose.ui.text.android.VerticalPaddings.m5833constructorimpl(r4)
            return r4
    }

    public static final /* synthetic */ android.graphics.Paint.FontMetricsInt access$getLastLineMetrics(androidx.compose.ui.text.android.TextLayout r0, android.text.TextPaint r1, android.text.TextDirectionHeuristic r2, androidx.compose.ui.text.android.style.LineHeightStyleSpan[] r3) {
            android.graphics.Paint$FontMetricsInt r0 = getLastLineMetrics(r0, r1, r2, r3)
            return r0
    }

    public static final /* synthetic */ long access$getLineHeightPaddings(androidx.compose.ui.text.android.style.LineHeightStyleSpan[] r2) {
            long r0 = getLineHeightPaddings(r2)
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.text.android.style.LineHeightStyleSpan[] access$getLineHeightSpans(androidx.compose.ui.text.android.TextLayout r0) {
            androidx.compose.ui.text.android.style.LineHeightStyleSpan[] r0 = getLineHeightSpans(r0)
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.text.android.TextAndroidCanvas access$getSharedTextAndroidCanvas$p() {
            androidx.compose.ui.text.android.TextAndroidCanvas r0 = androidx.compose.ui.text.android.TextLayout_androidKt.SharedTextAndroidCanvas
            return r0
    }

    public static final /* synthetic */ long access$getVerticalPaddings(androidx.compose.ui.text.android.TextLayout r2) {
            long r0 = getVerticalPaddings(r2)
            return r0
    }

    public static final /* synthetic */ long access$getZeroVerticalPadding$p() {
            long r0 = androidx.compose.ui.text.android.TextLayout_androidKt.ZeroVerticalPadding
            return r0
    }

    private static final android.graphics.Paint.FontMetricsInt getLastLineMetrics(androidx.compose.ui.text.android.TextLayout r29, android.text.TextPaint r30, android.text.TextDirectionHeuristic r31, androidx.compose.ui.text.android.style.LineHeightStyleSpan[] r32) {
            r0 = r32
            int r1 = r29.getLineCount()
            int r1 = r1 + (-1)
            android.text.Layout r2 = r29.getLayout()
            int r2 = r2.getLineStart(r1)
            android.text.Layout r3 = r29.getLayout()
            int r3 = r3.getLineEnd(r1)
            if (r2 != r3) goto La7
            if (r0 == 0) goto La7
            int r2 = r0.length
            if (r2 != 0) goto L21
            goto La7
        L21:
            android.text.SpannableString r2 = new android.text.SpannableString
            java.lang.String r3 = "\u200b"
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            r2.<init>(r3)
            java.lang.Object r0 = kotlin.collections.ArraysKt.first(r32)
            androidx.compose.ui.text.android.style.LineHeightStyleSpan r0 = (androidx.compose.ui.text.android.style.LineHeightStyleSpan) r0
            int r3 = r2.length()
            r4 = 0
            if (r1 == 0) goto L40
            boolean r1 = r0.getTrimLastLineBottom()
            if (r1 == 0) goto L40
            r1 = r4
            goto L44
        L40:
            boolean r1 = r0.getTrimLastLineBottom()
        L44:
            androidx.compose.ui.text.android.style.LineHeightStyleSpan r0 = r0.copy$ui_text_release(r4, r3, r1)
            int r1 = r2.length()
            r3 = 33
            r2.setSpan(r0, r4, r1, r3)
            androidx.compose.ui.text.android.StaticLayoutFactory r5 = androidx.compose.ui.text.android.StaticLayoutFactory.INSTANCE
            r6 = r2
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            int r10 = r2.length()
            boolean r19 = r29.getIncludePadding()
            boolean r20 = r29.getFallbackLineSpacing()
            r27 = 2072512(0x1f9fc0, float:2.904208E-39)
            r28 = 0
            r8 = 2147483647(0x7fffffff, float:NaN)
            r9 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r7 = r30
            r11 = r31
            android.text.StaticLayout r0 = androidx.compose.ui.text.android.StaticLayoutFactory.create$default(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            android.graphics.Paint$FontMetricsInt r1 = new android.graphics.Paint$FontMetricsInt
            r1.<init>()
            int r2 = r0.getLineAscent(r4)
            r1.ascent = r2
            int r2 = r0.getLineDescent(r4)
            r1.descent = r2
            int r2 = r0.getLineTop(r4)
            r1.top = r2
            int r0 = r0.getLineBottom(r4)
            r1.bottom = r0
            return r1
        La7:
            r0 = 0
            return r0
    }

    private static final long getLineHeightPaddings(androidx.compose.ui.text.android.style.LineHeightStyleSpan[] r6) {
            int r0 = r6.length
            r1 = 0
            r2 = r1
            r3 = r2
        L4:
            if (r1 >= r0) goto L2f
            r4 = r6[r1]
            int r5 = r4.getFirstAscentDiff()
            if (r5 >= 0) goto L1a
            int r5 = r4.getFirstAscentDiff()
            int r5 = java.lang.Math.abs(r5)
            int r2 = java.lang.Math.max(r2, r5)
        L1a:
            int r5 = r4.getLastDescentDiff()
            if (r5 >= 0) goto L2c
            int r3 = r4.getLastDescentDiff()
            int r3 = java.lang.Math.abs(r3)
            int r3 = java.lang.Math.max(r2, r3)
        L2c:
            int r1 = r1 + 1
            goto L4
        L2f:
            if (r2 != 0) goto L36
            if (r3 != 0) goto L36
            long r0 = androidx.compose.ui.text.android.TextLayout_androidKt.ZeroVerticalPadding
            goto L3a
        L36:
            long r0 = VerticalPaddings(r2, r3)
        L3a:
            return r0
    }

    private static final androidx.compose.ui.text.android.style.LineHeightStyleSpan[] getLineHeightSpans(androidx.compose.ui.text.android.TextLayout r4) {
            java.lang.CharSequence r0 = r4.getText()
            boolean r0 = r0 instanceof android.text.Spanned
            r1 = 0
            if (r0 != 0) goto La
            return r1
        La:
            java.lang.CharSequence r0 = r4.getText()
            java.lang.String r2 = "null cannot be cast to non-null type android.text.Spanned"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r2)
            android.text.Spanned r0 = (android.text.Spanned) r0
            java.lang.Class<androidx.compose.ui.text.android.style.LineHeightStyleSpan> r3 = androidx.compose.ui.text.android.style.LineHeightStyleSpan.class
            boolean r0 = androidx.compose.ui.text.android.SpannedExtensions_androidKt.hasSpan(r0, r3)
            if (r0 != 0) goto L28
            java.lang.CharSequence r0 = r4.getText()
            int r0 = r0.length()
            if (r0 <= 0) goto L28
            return r1
        L28:
            java.lang.CharSequence r0 = r4.getText()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r2)
            android.text.Spanned r0 = (android.text.Spanned) r0
            java.lang.CharSequence r4 = r4.getText()
            int r4 = r4.length()
            java.lang.Class<androidx.compose.ui.text.android.style.LineHeightStyleSpan> r1 = androidx.compose.ui.text.android.style.LineHeightStyleSpan.class
            r2 = 0
            java.lang.Object[] r4 = r0.getSpans(r2, r4, r1)
            androidx.compose.ui.text.android.style.LineHeightStyleSpan[] r4 = (androidx.compose.ui.text.android.style.LineHeightStyleSpan[]) r4
            return r4
    }

    public static final android.text.TextDirectionHeuristic getTextDirectionHeuristic(int r1) {
            if (r1 == 0) goto L23
            r0 = 1
            if (r1 == r0) goto L20
            r0 = 2
            if (r1 == r0) goto L1d
            r0 = 3
            if (r1 == r0) goto L1a
            r0 = 4
            if (r1 == r0) goto L17
            r0 = 5
            if (r1 == r0) goto L14
            android.text.TextDirectionHeuristic r1 = android.text.TextDirectionHeuristics.FIRSTSTRONG_LTR
            goto L25
        L14:
            android.text.TextDirectionHeuristic r1 = android.text.TextDirectionHeuristics.LOCALE
            goto L25
        L17:
            android.text.TextDirectionHeuristic r1 = android.text.TextDirectionHeuristics.ANYRTL_LTR
            goto L25
        L1a:
            android.text.TextDirectionHeuristic r1 = android.text.TextDirectionHeuristics.FIRSTSTRONG_RTL
            goto L25
        L1d:
            android.text.TextDirectionHeuristic r1 = android.text.TextDirectionHeuristics.FIRSTSTRONG_LTR
            goto L25
        L20:
            android.text.TextDirectionHeuristic r1 = android.text.TextDirectionHeuristics.RTL
            goto L25
        L23:
            android.text.TextDirectionHeuristic r1 = android.text.TextDirectionHeuristics.LTR
        L25:
            return r1
    }

    private static final long getVerticalPaddings(androidx.compose.ui.text.android.TextLayout r7) {
            boolean r0 = r7.getIncludePadding()
            if (r0 != 0) goto L95
            boolean r0 = r7.isFallbackLinespacingApplied$ui_text_release()
            if (r0 == 0) goto Le
            goto L95
        Le:
            android.text.Layout r0 = r7.getLayout()
            android.text.TextPaint r0 = r0.getPaint()
            android.text.Layout r1 = r7.getLayout()
            java.lang.CharSequence r1 = r1.getText()
            android.text.Layout r2 = r7.getLayout()
            r3 = 0
            int r2 = r2.getLineStart(r3)
            android.text.Layout r4 = r7.getLayout()
            int r4 = r4.getLineEnd(r3)
            android.graphics.Rect r2 = androidx.compose.ui.text.android.PaintExtensions_androidKt.getCharSequenceBounds(r0, r1, r2, r4)
            android.text.Layout r4 = r7.getLayout()
            int r3 = r4.getLineAscent(r3)
            int r4 = r2.top
            if (r4 >= r3) goto L43
            int r4 = r2.top
            int r3 = r3 - r4
            goto L4b
        L43:
            android.text.Layout r3 = r7.getLayout()
            int r3 = r3.getTopPadding()
        L4b:
            int r4 = r7.getLineCount()
            r5 = 1
            if (r4 != r5) goto L53
            goto L6c
        L53:
            int r2 = r7.getLineCount()
            int r2 = r2 - r5
            android.text.Layout r4 = r7.getLayout()
            int r4 = r4.getLineStart(r2)
            android.text.Layout r6 = r7.getLayout()
            int r2 = r6.getLineEnd(r2)
            android.graphics.Rect r2 = androidx.compose.ui.text.android.PaintExtensions_androidKt.getCharSequenceBounds(r0, r1, r4, r2)
        L6c:
            android.text.Layout r0 = r7.getLayout()
            int r1 = r7.getLineCount()
            int r1 = r1 - r5
            int r0 = r0.getLineDescent(r1)
            int r1 = r2.bottom
            if (r1 <= r0) goto L81
            int r7 = r2.bottom
            int r7 = r7 - r0
            goto L89
        L81:
            android.text.Layout r7 = r7.getLayout()
            int r7 = r7.getBottomPadding()
        L89:
            if (r3 != 0) goto L90
            if (r7 != 0) goto L90
            long r0 = androidx.compose.ui.text.android.TextLayout_androidKt.ZeroVerticalPadding
            goto L94
        L90:
            long r0 = VerticalPaddings(r3, r7)
        L94:
            return r0
        L95:
            long r0 = androidx.compose.ui.text.android.TextLayout_androidKt.ZeroVerticalPadding
            return r0
    }

    public static final boolean isLineEllipsized(android.text.Layout r0, int r1) {
            int r0 = r0.getEllipsisCount(r1)
            if (r0 <= 0) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            return r0
    }
}
