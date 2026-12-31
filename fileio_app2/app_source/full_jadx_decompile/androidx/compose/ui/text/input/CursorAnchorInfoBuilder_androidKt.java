package androidx.compose.ui.text.input;
/* compiled from: CursorAnchorInfoBuilder.android.kt */
@kotlin.Metadata(d1 = {"\u0000F\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a4\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002\u001ad\u0010\u000b\u001a\u00020\f*\u00020\u00012\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n2\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0013H\u0001\u001a\u001c\u0010\u0017\u001a\u00020\u0013*\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0002\u001a,\u0010\u001b\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002¨\u0006\u001d"}, d2 = {"addCharacterBounds", "Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "startOffset", "", "endOffset", "offsetMapping", "Landroidx/compose/ui/text/input/OffsetMapping;", "textLayoutResult", "Landroidx/compose/ui/text/TextLayoutResult;", "innerTextFieldBounds", "Landroidx/compose/ui/geometry/Rect;", "build", "Landroid/view/inputmethod/CursorAnchorInfo;", "textFieldValue", "Landroidx/compose/ui/text/input/TextFieldValue;", "matrix", "Landroid/graphics/Matrix;", "decorationBoxBounds", "includeInsertionMarker", "", "includeCharacterBounds", "includeEditorBounds", "includeLineBounds", "containsInclusive", "x", "", "y", "setInsertionMarker", "selectionStart", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CursorAnchorInfoBuilder_androidKt {
    private static final android.view.inputmethod.CursorAnchorInfo.Builder addCharacterBounds(android.view.inputmethod.CursorAnchorInfo.Builder r17, int r18, int r19, androidx.compose.ui.text.input.OffsetMapping r20, androidx.compose.ui.text.TextLayoutResult r21, androidx.compose.ui.geometry.Rect r22) {
            r0 = r19
            r1 = r20
            r2 = r18
            r3 = r22
            int r4 = r1.originalToTransformed(r2)
            int r5 = r1.originalToTransformed(r0)
            int r6 = r5 - r4
            int r6 = r6 * 4
            float[] r6 = new float[r6]
            androidx.compose.ui.text.MultiParagraph r7 = r21.getMultiParagraph()
            long r8 = androidx.compose.ui.text.TextRangeKt.TextRange(r4, r5)
            r5 = 0
            r7.m5649fillBoundingBoxes8ffj60Q(r8, r6, r5)
        L22:
            if (r2 >= r0) goto L8b
            int r5 = r1.originalToTransformed(r2)
            int r7 = r5 - r4
            int r7 = r7 * 4
            androidx.compose.ui.geometry.Rect r8 = new androidx.compose.ui.geometry.Rect
            r9 = r6[r7]
            int r10 = r7 + 1
            r10 = r6[r10]
            int r11 = r7 + 2
            r11 = r6[r11]
            int r7 = r7 + 3
            r7 = r6[r7]
            r8.<init>(r9, r10, r11, r7)
            boolean r7 = r3.overlaps(r8)
            float r9 = r8.getLeft()
            float r10 = r8.getTop()
            boolean r9 = containsInclusive(r3, r9, r10)
            if (r9 == 0) goto L5f
            float r9 = r8.getRight()
            float r10 = r8.getBottom()
            boolean r9 = containsInclusive(r3, r9, r10)
            if (r9 != 0) goto L61
        L5f:
            r7 = r7 | 2
        L61:
            r9 = r21
            androidx.compose.ui.text.style.ResolvedTextDirection r5 = r9.getBidiRunDirection(r5)
            androidx.compose.ui.text.style.ResolvedTextDirection r10 = androidx.compose.ui.text.style.ResolvedTextDirection.Rtl
            if (r5 != r10) goto L70
            r5 = r7 | 4
            r16 = r5
            goto L72
        L70:
            r16 = r7
        L72:
            float r12 = r8.getLeft()
            float r13 = r8.getTop()
            float r14 = r8.getRight()
            float r15 = r8.getBottom()
            r10 = r17
            r11 = r2
            r10.addCharacterBounds(r11, r12, r13, r14, r15, r16)
            int r2 = r2 + 1
            goto L22
        L8b:
            return r17
    }

    @kotlin.Deprecated(message = "Only exists to support the legacy TextInputService APIs. It is not used by any Compose code. A copy of this function in foundation is used by the legacy BasicTextField.")
    public static final android.view.inputmethod.CursorAnchorInfo build(android.view.inputmethod.CursorAnchorInfo.Builder r9, androidx.compose.ui.text.input.TextFieldValue r10, androidx.compose.ui.text.input.OffsetMapping r11, androidx.compose.ui.text.TextLayoutResult r12, android.graphics.Matrix r13, androidx.compose.ui.geometry.Rect r14, androidx.compose.ui.geometry.Rect r15, boolean r16, boolean r17, boolean r18, boolean r19) {
            r6 = r9
            r7 = r12
            r8 = r14
            r9.reset()
            r0 = r13
            r9.setMatrix(r13)
            long r0 = r10.m6031getSelectiond9O1mEE()
            int r0 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r0)
            long r1 = r10.m6031getSelectiond9O1mEE()
            int r1 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r1)
            r9.setSelectionRange(r0, r1)
            r3 = r11
            if (r16 == 0) goto L23
            setInsertionMarker(r9, r0, r11, r12, r14)
        L23:
            if (r17 == 0) goto L60
            androidx.compose.ui.text.TextRange r0 = r10.m6030getCompositionMzsxiRA()
            r1 = -1
            if (r0 == 0) goto L36
            long r4 = r0.m5788unboximpl()
            int r0 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r4)
            r2 = r0
            goto L37
        L36:
            r2 = r1
        L37:
            androidx.compose.ui.text.TextRange r0 = r10.m6030getCompositionMzsxiRA()
            if (r0 == 0) goto L47
            long r0 = r0.m5788unboximpl()
            int r0 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r0)
            r4 = r0
            goto L48
        L47:
            r4 = r1
        L48:
            if (r2 < 0) goto L60
            if (r2 >= r4) goto L60
            java.lang.String r0 = r10.getText()
            java.lang.CharSequence r0 = r0.subSequence(r2, r4)
            r9.setComposingText(r2, r0)
            r0 = r9
            r1 = r2
            r2 = r4
            r3 = r11
            r4 = r12
            r5 = r14
            addCharacterBounds(r0, r1, r2, r3, r4, r5)
        L60:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            if (r0 < r1) goto L6c
            if (r18 == 0) goto L6c
            r0 = r15
            androidx.compose.ui.text.input.CursorAnchorInfoApi33Helper.setEditorBoundsInfo(r9, r15)
        L6c:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto L77
            if (r19 == 0) goto L77
            androidx.compose.ui.text.input.CursorAnchorInfoApi34Helper.addVisibleLineBounds(r9, r12, r14)
        L77:
            android.view.inputmethod.CursorAnchorInfo r0 = r9.build()
            return r0
    }

    public static /* synthetic */ android.view.inputmethod.CursorAnchorInfo build$default(android.view.inputmethod.CursorAnchorInfo.Builder r14, androidx.compose.ui.text.input.TextFieldValue r15, androidx.compose.ui.text.input.OffsetMapping r16, androidx.compose.ui.text.TextLayoutResult r17, android.graphics.Matrix r18, androidx.compose.ui.geometry.Rect r19, androidx.compose.ui.geometry.Rect r20, boolean r21, boolean r22, boolean r23, boolean r24, int r25, java.lang.Object r26) {
            r0 = r25
            r1 = r0 & 64
            r2 = 1
            if (r1 == 0) goto L9
            r10 = r2
            goto Lb
        L9:
            r10 = r21
        Lb:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L11
            r11 = r2
            goto L13
        L11:
            r11 = r22
        L13:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L19
            r12 = r2
            goto L1b
        L19:
            r12 = r23
        L1b:
            r0 = r0 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L21
            r13 = r2
            goto L23
        L21:
            r13 = r24
        L23:
            r3 = r14
            r4 = r15
            r5 = r16
            r6 = r17
            r7 = r18
            r8 = r19
            r9 = r20
            android.view.inputmethod.CursorAnchorInfo r0 = build(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return r0
    }

    private static final boolean containsInclusive(androidx.compose.ui.geometry.Rect r2, float r3, float r4) {
            float r0 = r2.getLeft()
            float r1 = r2.getRight()
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 > 0) goto L22
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 > 0) goto L22
            float r3 = r2.getTop()
            float r2 = r2.getBottom()
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 > 0) goto L22
            int r2 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r2 > 0) goto L22
            r2 = 1
            goto L23
        L22:
            r2 = 0
        L23:
            return r2
    }

    private static final android.view.inputmethod.CursorAnchorInfo.Builder setInsertionMarker(android.view.inputmethod.CursorAnchorInfo.Builder r9, int r10, androidx.compose.ui.text.input.OffsetMapping r11, androidx.compose.ui.text.TextLayoutResult r12, androidx.compose.ui.geometry.Rect r13) {
            if (r10 >= 0) goto L3
            return r9
        L3:
            int r10 = r11.originalToTransformed(r10)
            androidx.compose.ui.geometry.Rect r11 = r12.getCursorRect(r10)
            float r0 = r11.getLeft()
            long r1 = r12.m5757getSizeYbymL2g()
            int r1 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r1)
            float r1 = (float) r1
            r2 = 0
            float r4 = kotlin.ranges.RangesKt.coerceIn(r0, r2, r1)
            float r0 = r11.getTop()
            boolean r0 = containsInclusive(r13, r4, r0)
            float r1 = r11.getBottom()
            boolean r13 = containsInclusive(r13, r4, r1)
            androidx.compose.ui.text.style.ResolvedTextDirection r10 = r12.getBidiRunDirection(r10)
            androidx.compose.ui.text.style.ResolvedTextDirection r12 = androidx.compose.ui.text.style.ResolvedTextDirection.Rtl
            r1 = 1
            r2 = 0
            if (r10 != r12) goto L39
            r10 = r1
            goto L3a
        L39:
            r10 = r2
        L3a:
            if (r0 != 0) goto L40
            if (r13 == 0) goto L3f
            goto L40
        L3f:
            r1 = r2
        L40:
            if (r0 == 0) goto L44
            if (r13 != 0) goto L46
        L44:
            r1 = r1 | 2
        L46:
            if (r10 == 0) goto L4c
            r10 = r1 | 4
            r8 = r10
            goto L4d
        L4c:
            r8 = r1
        L4d:
            float r5 = r11.getTop()
            float r6 = r11.getBottom()
            float r7 = r11.getBottom()
            r3 = r9
            r3.setInsertionMarkerLocation(r4, r5, r6, r7, r8)
            return r9
    }
}
