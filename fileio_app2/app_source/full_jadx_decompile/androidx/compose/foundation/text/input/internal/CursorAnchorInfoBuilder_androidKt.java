package androidx.compose.foundation.text.input.internal;
/* compiled from: CursorAnchorInfoBuilder.android.kt */
@kotlin.Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\u001a,\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001ax\u0010\t\u001a\u00020\n*\u00020\u00012\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b2\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u0014H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a$\u0010\u001a\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001c"}, d2 = {"addCharacterBounds", "Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "startOffset", "", "endOffset", "textLayoutResult", "Landroidx/compose/ui/text/TextLayoutResult;", "innerTextFieldBounds", "Landroidx/compose/ui/geometry/Rect;", "build", "Landroid/view/inputmethod/CursorAnchorInfo;", "text", "", "selection", "Landroidx/compose/ui/text/TextRange;", "composition", "matrix", "Landroid/graphics/Matrix;", "decorationBoxBounds", "includeInsertionMarker", "", "includeCharacterBounds", "includeEditorBounds", "includeLineBounds", "build-vxqZcH0", "(Landroid/view/inputmethod/CursorAnchorInfo$Builder;Ljava/lang/CharSequence;JLandroidx/compose/ui/text/TextRange;Landroidx/compose/ui/text/TextLayoutResult;Landroid/graphics/Matrix;Landroidx/compose/ui/geometry/Rect;Landroidx/compose/ui/geometry/Rect;ZZZZ)Landroid/view/inputmethod/CursorAnchorInfo;", "setInsertionMarker", "selectionStart", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CursorAnchorInfoBuilder_androidKt {
    private static final android.view.inputmethod.CursorAnchorInfo.Builder addCharacterBounds(android.view.inputmethod.CursorAnchorInfo.Builder r14, int r15, int r16, androidx.compose.ui.text.TextLayoutResult r17, androidx.compose.ui.geometry.Rect r18) {
            r0 = r16
            r1 = r18
            int r2 = r0 - r15
            int r2 = r2 * 4
            float[] r2 = new float[r2]
            androidx.compose.ui.text.MultiParagraph r3 = r17.getMultiParagraph()
            long r4 = androidx.compose.ui.text.TextRangeKt.TextRange(r15, r16)
            r6 = 0
            r3.m5649fillBoundingBoxes8ffj60Q(r4, r2, r6)
            r3 = r15
        L17:
            if (r3 >= r0) goto L77
            int r4 = r3 - r15
            int r4 = r4 * 4
            androidx.compose.ui.geometry.Rect r5 = new androidx.compose.ui.geometry.Rect
            r6 = r2[r4]
            int r7 = r4 + 1
            r7 = r2[r7]
            int r8 = r4 + 2
            r8 = r2[r8]
            int r4 = r4 + 3
            r4 = r2[r4]
            r5.<init>(r6, r7, r8, r4)
            boolean r4 = r1.overlaps(r5)
            float r6 = r5.getLeft()
            float r7 = r5.getTop()
            boolean r6 = androidx.compose.foundation.text.input.internal.LegacyCursorAnchorInfoBuilder_androidKt.containsInclusive(r1, r6, r7)
            if (r6 == 0) goto L50
            float r6 = r5.getRight()
            float r7 = r5.getBottom()
            boolean r6 = androidx.compose.foundation.text.input.internal.LegacyCursorAnchorInfoBuilder_androidKt.containsInclusive(r1, r6, r7)
            if (r6 != 0) goto L52
        L50:
            r4 = r4 | 2
        L52:
            r6 = r17
            androidx.compose.ui.text.style.ResolvedTextDirection r7 = r6.getBidiRunDirection(r3)
            androidx.compose.ui.text.style.ResolvedTextDirection r8 = androidx.compose.ui.text.style.ResolvedTextDirection.Rtl
            if (r7 != r8) goto L5e
            r4 = r4 | 4
        L5e:
            r13 = r4
            float r9 = r5.getLeft()
            float r10 = r5.getTop()
            float r11 = r5.getRight()
            float r12 = r5.getBottom()
            r7 = r14
            r8 = r3
            r7.addCharacterBounds(r8, r9, r10, r11, r12, r13)
            int r3 = r3 + 1
            goto L17
        L77:
            return r14
    }

    /* renamed from: build-vxqZcH0  reason: not valid java name */
    public static final android.view.inputmethod.CursorAnchorInfo m1139buildvxqZcH0(android.view.inputmethod.CursorAnchorInfo.Builder r0, java.lang.CharSequence r1, long r2, androidx.compose.ui.text.TextRange r4, androidx.compose.ui.text.TextLayoutResult r5, android.graphics.Matrix r6, androidx.compose.ui.geometry.Rect r7, androidx.compose.ui.geometry.Rect r8, boolean r9, boolean r10, boolean r11, boolean r12) {
            r0.reset()
            r0.setMatrix(r6)
            int r6 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r2)
            int r2 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r2)
            r0.setSelectionRange(r6, r2)
            if (r9 == 0) goto L16
            setInsertionMarker(r0, r6, r5, r7)
        L16:
            if (r10 == 0) goto L3d
            r2 = -1
            if (r4 == 0) goto L24
            long r9 = r4.m5788unboximpl()
            int r3 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r9)
            goto L25
        L24:
            r3 = r2
        L25:
            if (r4 == 0) goto L2f
            long r9 = r4.m5788unboximpl()
            int r2 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r9)
        L2f:
            if (r3 < 0) goto L3d
            if (r3 >= r2) goto L3d
            java.lang.CharSequence r1 = r1.subSequence(r3, r2)
            r0.setComposingText(r3, r1)
            addCharacterBounds(r0, r3, r2, r5, r7)
        L3d:
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 33
            if (r1 < r2) goto L48
            if (r11 == 0) goto L48
            androidx.compose.foundation.text.input.internal.CursorAnchorInfoApi33Helper.setEditorBoundsInfo(r0, r8)
        L48:
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 34
            if (r1 < r2) goto L53
            if (r12 == 0) goto L53
            androidx.compose.foundation.text.input.internal.CursorAnchorInfoApi34Helper.addVisibleLineBounds(r0, r5, r7)
        L53:
            android.view.inputmethod.CursorAnchorInfo r0 = r0.build()
            return r0
    }

    /* renamed from: build-vxqZcH0$default  reason: not valid java name */
    public static /* synthetic */ android.view.inputmethod.CursorAnchorInfo m1140buildvxqZcH0$default(android.view.inputmethod.CursorAnchorInfo.Builder r16, java.lang.CharSequence r17, long r18, androidx.compose.ui.text.TextRange r20, androidx.compose.ui.text.TextLayoutResult r21, android.graphics.Matrix r22, androidx.compose.ui.geometry.Rect r23, androidx.compose.ui.geometry.Rect r24, boolean r25, boolean r26, boolean r27, boolean r28, int r29, java.lang.Object r30) {
            r0 = r29
            r1 = r0 & 128(0x80, float:1.8E-43)
            r2 = 1
            if (r1 == 0) goto L9
            r12 = r2
            goto Lb
        L9:
            r12 = r25
        Lb:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L11
            r13 = r2
            goto L13
        L11:
            r13 = r26
        L13:
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L19
            r14 = r2
            goto L1b
        L19:
            r14 = r27
        L1b:
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L21
            r15 = r2
            goto L23
        L21:
            r15 = r28
        L23:
            r3 = r16
            r4 = r17
            r5 = r18
            r7 = r20
            r8 = r21
            r9 = r22
            r10 = r23
            r11 = r24
            android.view.inputmethod.CursorAnchorInfo r0 = m1139buildvxqZcH0(r3, r4, r5, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return r0
    }

    private static final android.view.inputmethod.CursorAnchorInfo.Builder setInsertionMarker(android.view.inputmethod.CursorAnchorInfo.Builder r10, int r11, androidx.compose.ui.text.TextLayoutResult r12, androidx.compose.ui.geometry.Rect r13) {
            if (r11 >= 0) goto L3
            return r10
        L3:
            androidx.compose.ui.geometry.Rect r0 = r12.getCursorRect(r11)
            float r1 = r0.getLeft()
            long r2 = r12.m5757getSizeYbymL2g()
            int r2 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r2)
            float r2 = (float) r2
            r3 = 0
            float r5 = kotlin.ranges.RangesKt.coerceIn(r1, r3, r2)
            float r1 = r0.getTop()
            boolean r1 = androidx.compose.foundation.text.input.internal.LegacyCursorAnchorInfoBuilder_androidKt.containsInclusive(r13, r5, r1)
            float r2 = r0.getBottom()
            boolean r13 = androidx.compose.foundation.text.input.internal.LegacyCursorAnchorInfoBuilder_androidKt.containsInclusive(r13, r5, r2)
            androidx.compose.ui.text.style.ResolvedTextDirection r11 = r12.getBidiRunDirection(r11)
            androidx.compose.ui.text.style.ResolvedTextDirection r12 = androidx.compose.ui.text.style.ResolvedTextDirection.Rtl
            r2 = 1
            r3 = 0
            if (r11 != r12) goto L35
            r11 = r2
            goto L36
        L35:
            r11 = r3
        L36:
            if (r1 != 0) goto L3c
            if (r13 == 0) goto L3b
            goto L3c
        L3b:
            r2 = r3
        L3c:
            if (r1 == 0) goto L40
            if (r13 != 0) goto L42
        L40:
            r2 = r2 | 2
        L42:
            if (r11 == 0) goto L48
            r11 = r2 | 4
            r9 = r11
            goto L49
        L48:
            r9 = r2
        L49:
            float r6 = r0.getTop()
            float r7 = r0.getBottom()
            float r8 = r0.getBottom()
            r4 = r10
            r4.setInsertionMarkerLocation(r5, r6, r7, r8, r9)
            return r10
    }
}
