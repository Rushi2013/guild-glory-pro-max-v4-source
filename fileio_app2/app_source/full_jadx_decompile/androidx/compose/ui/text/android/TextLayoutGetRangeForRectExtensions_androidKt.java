package androidx.compose.ui.text.android;
/* compiled from: TextLayoutGetRangeForRectExtensions.android.kt */
@kotlin.Metadata(d1 = {"\u0000N\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0015\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u001a \u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0002\u001a \u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0002\u001af\u0010\b\u001a\u00020\u0003*\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00112\u0018\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002\u001aH\u0010\u0015\u001a\u0004\u0018\u00010\u0016*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00032\u0018\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00140\u0013H\u0000\u001af\u0010\u001d\u001a\u00020\u0003*\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00112\u0018\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002\u001aV\u0010\u001e\u001a\u00020\u0003*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\u0018\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010 \u001a\u00020\u0014H\u0002\u001a\u001c\u0010!\u001a\u00020\u0014*\u00020\u000b2\u0006\u0010\"\u001a\u00020\u00012\u0006\u0010#\u001a\u00020\u0001H\u0002¨\u0006$"}, d2 = {"getCharacterLeftBounds", "", "offset", "", "lineStart", "horizontalBounds", "", "getCharacterRightBounds", "getEndOffsetForRectWithinRun", "Landroidx/compose/ui/text/android/LayoutHelper$BidiRun;", "rect", "Landroid/graphics/RectF;", "lineTop", "lineBottom", "runLeft", "runRight", "segmentFinder", "Landroidx/compose/ui/text/android/selection/SegmentFinder;", "inclusionStrategy", "Lkotlin/Function2;", "", "getRangeForRect", "", "Landroidx/compose/ui/text/android/TextLayout;", "layout", "Landroid/text/Layout;", "layoutHelper", "Landroidx/compose/ui/text/android/LayoutHelper;", "granularity", "getStartOffsetForRectWithinRun", "getStartOrEndOffsetForRectWithinLine", "lineIndex", "getStart", "horizontalOverlap", "left", "right", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextLayoutGetRangeForRectExtensions_androidKt {
    private static final float getCharacterLeftBounds(int r0, int r1, float[] r2) {
            int r0 = r0 - r1
            int r0 = r0 * 2
            r0 = r2[r0]
            return r0
    }

    private static final float getCharacterRightBounds(int r0, int r1, float[] r2) {
            int r0 = r0 - r1
            int r0 = r0 * 2
            int r0 = r0 + 1
            r0 = r2[r0]
            return r0
    }

    private static final int getEndOffsetForRectWithinRun(androidx.compose.ui.text.android.LayoutHelper.BidiRun r5, android.graphics.RectF r6, int r7, int r8, int r9, float r10, float r11, float[] r12, androidx.compose.ui.text.android.selection.SegmentFinder r13, kotlin.jvm.functions.Function2<? super android.graphics.RectF, ? super android.graphics.RectF, java.lang.Boolean> r14) {
            boolean r0 = horizontalOverlap(r6, r10, r11)
            r1 = -1
            if (r0 != 0) goto L8
            return r1
        L8:
            boolean r0 = r5.isRtl()
            r2 = 1
            if (r0 != 0) goto L15
            float r0 = r6.right
            int r11 = (r0 > r11 ? 1 : (r0 == r11 ? 0 : -1))
            if (r11 >= 0) goto L21
        L15:
            boolean r11 = r5.isRtl()
            if (r11 == 0) goto L27
            float r11 = r6.left
            int r10 = (r11 > r10 ? 1 : (r11 == r10 ? 0 : -1))
            if (r10 > 0) goto L27
        L21:
            int r10 = r5.getEnd()
            int r10 = r10 - r2
            goto L5e
        L27:
            int r10 = r5.getStart()
            int r11 = r5.getEnd()
        L2f:
            int r0 = r11 - r10
            if (r0 <= r2) goto L57
            int r0 = r11 + r10
            int r0 = r0 / 2
            float r3 = getCharacterLeftBounds(r0, r7, r12)
            boolean r4 = r5.isRtl()
            if (r4 != 0) goto L47
            float r4 = r6.right
            int r4 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r4 > 0) goto L53
        L47:
            boolean r4 = r5.isRtl()
            if (r4 == 0) goto L55
            float r4 = r6.left
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 >= 0) goto L55
        L53:
            r11 = r0
            goto L2f
        L55:
            r10 = r0
            goto L2f
        L57:
            boolean r0 = r5.isRtl()
            if (r0 == 0) goto L5e
            r10 = r11
        L5e:
            int r10 = r10 + r2
            int r10 = r13.previousStartBoundary(r10)
            if (r10 != r1) goto L66
            return r1
        L66:
            int r11 = r13.nextEndBoundary(r10)
            int r0 = r5.getStart()
            if (r11 > r0) goto L71
            return r1
        L71:
            int r0 = r5.getStart()
            int r10 = kotlin.ranges.RangesKt.coerceAtLeast(r10, r0)
            int r0 = r5.getEnd()
            int r11 = kotlin.ranges.RangesKt.coerceAtMost(r11, r0)
            android.graphics.RectF r0 = new android.graphics.RectF
            float r8 = (float) r8
            float r9 = (float) r9
            r2 = 0
            r0.<init>(r2, r8, r2, r9)
        L89:
            boolean r8 = r5.isRtl()
            if (r8 == 0) goto L96
            int r8 = r11 + (-1)
            float r8 = getCharacterLeftBounds(r8, r7, r12)
            goto L9a
        L96:
            float r8 = getCharacterLeftBounds(r10, r7, r12)
        L9a:
            r0.left = r8
            boolean r8 = r5.isRtl()
            if (r8 == 0) goto La7
            float r8 = getCharacterRightBounds(r10, r7, r12)
            goto Lad
        La7:
            int r8 = r11 + (-1)
            float r8 = getCharacterRightBounds(r8, r7, r12)
        Lad:
            r0.right = r8
            java.lang.Object r8 = r14.invoke(r0, r6)
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto Lbc
            return r11
        Lbc:
            int r11 = r13.previousEndBoundary(r11)
            if (r11 == r1) goto Ld6
            int r8 = r5.getStart()
            if (r11 > r8) goto Lc9
            goto Ld6
        Lc9:
            int r8 = r13.previousStartBoundary(r11)
            int r9 = r5.getStart()
            int r10 = kotlin.ranges.RangesKt.coerceAtLeast(r8, r9)
            goto L89
        Ld6:
            return r1
    }

    public static final int[] getRangeForRect(androidx.compose.ui.text.android.TextLayout r17, android.text.Layout r18, androidx.compose.ui.text.android.LayoutHelper r19, android.graphics.RectF r20, int r21, kotlin.jvm.functions.Function2<? super android.graphics.RectF, ? super android.graphics.RectF, java.lang.Boolean> r22) {
            r8 = r17
            r9 = r18
            r10 = r20
            r11 = 1
            r0 = r21
            if (r0 != r11) goto L1b
            androidx.compose.ui.text.android.selection.WordSegmentFinder r0 = new androidx.compose.ui.text.android.selection.WordSegmentFinder
            java.lang.CharSequence r1 = r17.getText()
            androidx.compose.ui.text.android.selection.WordIterator r2 = r17.getWordIterator()
            r0.<init>(r1, r2)
            androidx.compose.ui.text.android.selection.SegmentFinder r0 = (androidx.compose.ui.text.android.selection.SegmentFinder) r0
            goto L27
        L1b:
            java.lang.CharSequence r0 = r17.getText()
            android.text.TextPaint r1 = r17.getTextPaint()
            androidx.compose.ui.text.android.selection.SegmentFinder r0 = androidx.compose.ui.text.android.selection.SegmentFinder_androidKt.createGraphemeClusterSegmentFinder(r0, r1)
        L27:
            r12 = r0
            float r0 = r10.top
            int r0 = (int) r0
            int r0 = r9.getLineForVertical(r0)
            float r1 = r10.top
            float r2 = r8.getLineBottom(r0)
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            r13 = 0
            if (r1 <= 0) goto L43
            int r0 = r0 + 1
            int r1 = r17.getLineCount()
            if (r0 < r1) goto L43
            return r13
        L43:
            r14 = r0
            float r0 = r10.bottom
            int r0 = (int) r0
            int r15 = r9.getLineForVertical(r0)
            if (r15 != 0) goto L59
            float r0 = r10.bottom
            r1 = 0
            float r1 = r8.getLineTop(r1)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto L59
            return r13
        L59:
            r7 = 1
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = r14
            r4 = r20
            r5 = r12
            r6 = r22
            int r0 = getStartOrEndOffsetForRectWithinLine(r0, r1, r2, r3, r4, r5, r6, r7)
        L6a:
            r7 = r14
            r14 = r0
            r6 = -1
            if (r14 != r6) goto L85
            if (r7 >= r15) goto L85
            int r14 = r7 + 1
            r7 = 1
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = r14
            r4 = r20
            r5 = r12
            r6 = r22
            int r0 = getStartOrEndOffsetForRectWithinLine(r0, r1, r2, r3, r4, r5, r6, r7)
            goto L6a
        L85:
            if (r14 != r6) goto L88
            return r13
        L88:
            r16 = 0
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = r15
            r4 = r20
            r5 = r12
            r11 = r6
            r6 = r22
            r13 = r7
            r7 = r16
            int r0 = getStartOrEndOffsetForRectWithinLine(r0, r1, r2, r3, r4, r5, r6, r7)
        L9e:
            if (r0 != r11) goto Lb6
            if (r13 >= r15) goto Lb6
            int r15 = r15 + (-1)
            r7 = 0
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = r15
            r4 = r20
            r5 = r12
            r6 = r22
            int r0 = getStartOrEndOffsetForRectWithinLine(r0, r1, r2, r3, r4, r5, r6, r7)
            goto L9e
        Lb6:
            if (r0 != r11) goto Lba
            r1 = 0
            return r1
        Lba:
            r1 = 1
            int r14 = r14 + r1
            int r2 = r12.previousStartBoundary(r14)
            int r0 = r0 - r1
            int r0 = r12.nextEndBoundary(r0)
            int[] r0 = new int[]{r2, r0}
            return r0
    }

    private static final int getStartOffsetForRectWithinRun(androidx.compose.ui.text.android.LayoutHelper.BidiRun r4, android.graphics.RectF r5, int r6, int r7, int r8, float r9, float r10, float[] r11, androidx.compose.ui.text.android.selection.SegmentFinder r12, kotlin.jvm.functions.Function2<? super android.graphics.RectF, ? super android.graphics.RectF, java.lang.Boolean> r13) {
            boolean r0 = horizontalOverlap(r5, r9, r10)
            r1 = -1
            if (r0 != 0) goto L8
            return r1
        L8:
            boolean r0 = r4.isRtl()
            if (r0 != 0) goto L14
            float r0 = r5.left
            int r9 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r9 <= 0) goto L20
        L14:
            boolean r9 = r4.isRtl()
            if (r9 == 0) goto L25
            float r9 = r5.right
            int r9 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            if (r9 < 0) goto L25
        L20:
            int r9 = r4.getStart()
            goto L5d
        L25:
            int r9 = r4.getStart()
            int r10 = r4.getEnd()
        L2d:
            int r0 = r10 - r9
            r2 = 1
            if (r0 <= r2) goto L56
            int r0 = r10 + r9
            int r0 = r0 / 2
            float r2 = getCharacterLeftBounds(r0, r6, r11)
            boolean r3 = r4.isRtl()
            if (r3 != 0) goto L46
            float r3 = r5.left
            int r3 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r3 > 0) goto L52
        L46:
            boolean r3 = r4.isRtl()
            if (r3 == 0) goto L54
            float r3 = r5.right
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 >= 0) goto L54
        L52:
            r10 = r0
            goto L2d
        L54:
            r9 = r0
            goto L2d
        L56:
            boolean r0 = r4.isRtl()
            if (r0 == 0) goto L5d
            r9 = r10
        L5d:
            int r9 = r12.nextEndBoundary(r9)
            if (r9 != r1) goto L64
            return r1
        L64:
            int r10 = r12.previousStartBoundary(r9)
            int r0 = r4.getEnd()
            if (r10 < r0) goto L6f
            return r1
        L6f:
            int r0 = r4.getStart()
            int r10 = kotlin.ranges.RangesKt.coerceAtLeast(r10, r0)
            int r0 = r4.getEnd()
            int r9 = kotlin.ranges.RangesKt.coerceAtMost(r9, r0)
            android.graphics.RectF r0 = new android.graphics.RectF
            float r7 = (float) r7
            float r8 = (float) r8
            r2 = 0
            r0.<init>(r2, r7, r2, r8)
        L87:
            boolean r7 = r4.isRtl()
            if (r7 == 0) goto L94
            int r7 = r9 + (-1)
            float r7 = getCharacterLeftBounds(r7, r6, r11)
            goto L98
        L94:
            float r7 = getCharacterLeftBounds(r10, r6, r11)
        L98:
            r0.left = r7
            boolean r7 = r4.isRtl()
            if (r7 == 0) goto La5
            float r7 = getCharacterRightBounds(r10, r6, r11)
            goto Lab
        La5:
            int r9 = r9 + (-1)
            float r7 = getCharacterRightBounds(r9, r6, r11)
        Lab:
            r0.right = r7
            java.lang.Object r7 = r13.invoke(r0, r5)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto Lba
            return r10
        Lba:
            int r10 = r12.nextStartBoundary(r10)
            if (r10 == r1) goto Ld4
            int r7 = r4.getEnd()
            if (r10 < r7) goto Lc7
            goto Ld4
        Lc7:
            int r7 = r12.nextEndBoundary(r10)
            int r8 = r4.getEnd()
            int r9 = kotlin.ranges.RangesKt.coerceAtMost(r7, r8)
            goto L87
        Ld4:
            return r1
    }

    private static final int getStartOrEndOffsetForRectWithinLine(androidx.compose.ui.text.android.TextLayout r17, android.text.Layout r18, androidx.compose.ui.text.android.LayoutHelper r19, int r20, android.graphics.RectF r21, androidx.compose.ui.text.android.selection.SegmentFinder r22, kotlin.jvm.functions.Function2<? super android.graphics.RectF, ? super android.graphics.RectF, java.lang.Boolean> r23, boolean r24) {
            r0 = r18
            r1 = r20
            int r10 = r0.getLineTop(r1)
            int r11 = r0.getLineBottom(r1)
            int r12 = r0.getLineStart(r1)
            int r0 = r0.getLineEnd(r1)
            r13 = -1
            if (r12 != r0) goto L18
            return r13
        L18:
            int r0 = r0 - r12
            int r0 = r0 * 2
            float[] r14 = new float[r0]
            r0 = r17
            r0.fillLineHorizontalBounds$ui_text_release(r1, r14)
            androidx.compose.ui.text.android.LayoutHelper$BidiRun[] r15 = r19.getLineBidiRuns$ui_text_release(r20)
            if (r24 == 0) goto L2f
            kotlin.ranges.IntRange r0 = kotlin.collections.ArraysKt.getIndices(r15)
            kotlin.ranges.IntProgression r0 = (kotlin.ranges.IntProgression) r0
            goto L38
        L2f:
            int r0 = kotlin.collections.ArraysKt.getLastIndex(r15)
            r1 = 0
            kotlin.ranges.IntProgression r0 = kotlin.ranges.RangesKt.downTo(r0, r1)
        L38:
            int r1 = r0.getFirst()
            int r9 = r0.getLast()
            int r16 = r0.getStep()
            if (r16 <= 0) goto L48
            if (r1 <= r9) goto L4c
        L48:
            if (r16 >= 0) goto Lb8
            if (r9 > r1) goto Lb8
        L4c:
            r8 = r1
        L4d:
            r0 = r15[r8]
            boolean r1 = r0.isRtl()
            if (r1 == 0) goto L60
            int r1 = r0.getEnd()
            int r1 = r1 + (-1)
            float r1 = getCharacterLeftBounds(r1, r12, r14)
            goto L68
        L60:
            int r1 = r0.getStart()
            float r1 = getCharacterLeftBounds(r1, r12, r14)
        L68:
            r5 = r1
            boolean r1 = r0.isRtl()
            if (r1 == 0) goto L78
            int r1 = r0.getStart()
            float r1 = getCharacterRightBounds(r1, r12, r14)
            goto L82
        L78:
            int r1 = r0.getEnd()
            int r1 = r1 + (-1)
            float r1 = getCharacterRightBounds(r1, r12, r14)
        L82:
            r6 = r1
            if (r24 == 0) goto L98
            r1 = r21
            r2 = r12
            r3 = r10
            r4 = r11
            r7 = r14
            r13 = r8
            r8 = r22
            r17 = r15
            r15 = r9
            r9 = r23
            int r0 = getStartOffsetForRectWithinRun(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            goto Laa
        L98:
            r13 = r8
            r17 = r15
            r15 = r9
            r1 = r21
            r2 = r12
            r3 = r10
            r4 = r11
            r7 = r14
            r8 = r22
            r9 = r23
            int r0 = getEndOffsetForRectWithinRun(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
        Laa:
            if (r0 < 0) goto Lad
            return r0
        Lad:
            if (r13 == r15) goto Lb6
            int r8 = r13 + r16
            r9 = r15
            r13 = -1
            r15 = r17
            goto L4d
        Lb6:
            r0 = -1
            goto Lb9
        Lb8:
            r0 = r13
        Lb9:
            return r0
    }

    private static final boolean horizontalOverlap(android.graphics.RectF r1, float r2, float r3) {
            float r0 = r1.left
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 < 0) goto Le
            float r1 = r1.right
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r1 > 0) goto Le
            r1 = 1
            goto Lf
        Le:
            r1 = 0
        Lf:
            return r1
    }
}
