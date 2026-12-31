package androidx.compose.foundation.text;
/* compiled from: TextFieldDelegate.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Landroidx/compose/foundation/text/TextFieldDelegate;", "", "()V", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextFieldDelegate {
    public static final int $stable = 0;
    public static final androidx.compose.foundation.text.TextFieldDelegate.Companion Companion = null;

    /* compiled from: TextFieldDelegate.kt */
    @kotlin.Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJR\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0001ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ:\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u0017H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 JH\u0010!\u001a\u0014\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u00150\"2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0015H\u0001ø\u0001\u0000¢\u0006\u0004\b+\u0010,JE\u0010-\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020%2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u0002032\u0006\u0010\u0012\u001a\u00020\u0013H\u0001¢\u0006\u0002\b4J1\u00105\u001a\u00020\u000b2\u0006\u00100\u001a\u0002012\u0006\u00106\u001a\u0002072\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b09H\u0001¢\u0006\u0002\b:JA\u0010;\u001a\u00020\u000b2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020>0=2\u0006\u00106\u001a\u0002072\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b092\b\u0010?\u001a\u0004\u0018\u000101H\u0001¢\u0006\u0002\b@JU\u0010A\u001a\u0002012\u0006\u0010B\u001a\u00020C2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u00106\u001a\u0002072\u0006\u0010D\u001a\u00020E2\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b092\u0012\u0010F\u001a\u000e\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020\u000b09H\u0001¢\u0006\u0002\bHJU\u0010I\u001a\u0002012\u0006\u0010B\u001a\u00020C2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u00106\u001a\u0002072\u0006\u0010D\u001a\u00020E2\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b092\u0012\u0010F\u001a\u000e\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020\u000b09H\u0001¢\u0006\u0002\bJJF\u0010K\u001a\u00020\u000b2\u0006\u0010L\u001a\u00020M2\u0006\u0010\u0014\u001a\u00020N2\u0006\u00106\u001a\u0002072\u0006\u0010\u0012\u001a\u00020\u00132\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b09H\u0001ø\u0001\u0000¢\u0006\u0004\bO\u0010PJ-\u0010Q\u001a\u00020\u000b2\u0006\u00100\u001a\u0002012\u0006\u0010R\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020NH\u0001¢\u0006\u0002\bS\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006T"}, d2 = {"Landroidx/compose/foundation/text/TextFieldDelegate$Companion;", "", "()V", "applyCompositionDecoration", "Landroidx/compose/ui/text/input/TransformedText;", "compositionRange", "Landroidx/compose/ui/text/TextRange;", "transformed", "applyCompositionDecoration-72CqOWE", "(JLandroidx/compose/ui/text/input/TransformedText;)Landroidx/compose/ui/text/input/TransformedText;", "draw", "", "canvas", "Landroidx/compose/ui/graphics/Canvas;", "value", "Landroidx/compose/ui/text/input/TextFieldValue;", "selectionPreviewHighlightRange", "deletionPreviewHighlightRange", "offsetMapping", "Landroidx/compose/ui/text/input/OffsetMapping;", "textLayoutResult", "Landroidx/compose/ui/text/TextLayoutResult;", "highlightPaint", "Landroidx/compose/ui/graphics/Paint;", "selectionBackgroundColor", "Landroidx/compose/ui/graphics/Color;", "draw-Q1vqE60$foundation_release", "(Landroidx/compose/ui/graphics/Canvas;Landroidx/compose/ui/text/input/TextFieldValue;JJLandroidx/compose/ui/text/input/OffsetMapping;Landroidx/compose/ui/text/TextLayoutResult;Landroidx/compose/ui/graphics/Paint;J)V", "drawHighlight", "range", "paint", "drawHighlight-Le-punE", "(Landroidx/compose/ui/graphics/Canvas;JLandroidx/compose/ui/text/input/OffsetMapping;Landroidx/compose/ui/text/TextLayoutResult;Landroidx/compose/ui/graphics/Paint;)V", "layout", "Lkotlin/Triple;", "", "textDelegate", "Landroidx/compose/foundation/text/TextDelegate;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "prevResultText", "layout-_EkL_-Y$foundation_release", "(Landroidx/compose/foundation/text/TextDelegate;JLandroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/text/TextLayoutResult;)Lkotlin/Triple;", "notifyFocusedRect", "layoutCoordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "textInputSession", "Landroidx/compose/ui/text/input/TextInputSession;", "hasFocus", "", "notifyFocusedRect$foundation_release", "onBlur", "editProcessor", "Landroidx/compose/ui/text/input/EditProcessor;", "onValueChange", "Lkotlin/Function1;", "onBlur$foundation_release", "onEditCommand", "ops", "", "Landroidx/compose/ui/text/input/EditCommand;", "session", "onEditCommand$foundation_release", "onFocus", "textInputService", "Landroidx/compose/ui/text/input/TextInputService;", "imeOptions", "Landroidx/compose/ui/text/input/ImeOptions;", "onImeActionPerformed", "Landroidx/compose/ui/text/input/ImeAction;", "onFocus$foundation_release", "restartInput", "restartInput$foundation_release", "setCursorOffset", "position", "Landroidx/compose/ui/geometry/Offset;", "Landroidx/compose/foundation/text/TextLayoutResultProxy;", "setCursorOffset-ULxng0E$foundation_release", "(JLandroidx/compose/foundation/text/TextLayoutResultProxy;Landroidx/compose/ui/text/input/EditProcessor;Landroidx/compose/ui/text/input/OffsetMapping;Lkotlin/jvm/functions/Function1;)V", "updateTextLayoutResult", "textFieldValue", "updateTextLayoutResult$foundation_release", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        /* renamed from: drawHighlight-Le-punE  reason: not valid java name */
        private final void m1064drawHighlightLepunE(androidx.compose.ui.graphics.Canvas r2, long r3, androidx.compose.ui.text.input.OffsetMapping r5, androidx.compose.ui.text.TextLayoutResult r6, androidx.compose.ui.graphics.Paint r7) {
                r1 = this;
                int r0 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r3)
                int r0 = r5.originalToTransformed(r0)
                int r3 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r3)
                int r3 = r5.originalToTransformed(r3)
                if (r0 == r3) goto L19
                androidx.compose.ui.graphics.Path r3 = r6.getPathForRange(r0, r3)
                r2.drawPath(r3, r7)
            L19:
                return
        }

        /* renamed from: layout-_EkL_-Y$foundation_release$default  reason: not valid java name */
        public static /* synthetic */ kotlin.Triple m1065layout_EkL_Y$foundation_release$default(androidx.compose.foundation.text.TextFieldDelegate.Companion r6, androidx.compose.foundation.text.TextDelegate r7, long r8, androidx.compose.ui.unit.LayoutDirection r10, androidx.compose.ui.text.TextLayoutResult r11, int r12, java.lang.Object r13) {
                r12 = r12 & 8
                if (r12 == 0) goto L5
                r11 = 0
            L5:
                r5 = r11
                r0 = r6
                r1 = r7
                r2 = r8
                r4 = r10
                kotlin.Triple r6 = r0.m1068layout_EkL_Y$foundation_release(r1, r2, r4, r5)
                return r6
        }

        /* renamed from: applyCompositionDecoration-72CqOWE  reason: not valid java name */
        public final androidx.compose.ui.text.input.TransformedText m1066applyCompositionDecoration72CqOWE(long r28, androidx.compose.ui.text.input.TransformedText r30) {
                r27 = this;
                androidx.compose.ui.text.input.OffsetMapping r0 = r30.getOffsetMapping()
                int r1 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r28)
                int r0 = r0.originalToTransformed(r1)
                androidx.compose.ui.text.input.OffsetMapping r1 = r30.getOffsetMapping()
                int r2 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r28)
                int r1 = r1.originalToTransformed(r2)
                int r2 = java.lang.Math.min(r0, r1)
                int r0 = java.lang.Math.max(r0, r1)
                androidx.compose.ui.text.AnnotatedString$Builder r1 = new androidx.compose.ui.text.AnnotatedString$Builder
                androidx.compose.ui.text.AnnotatedString r3 = r30.getText()
                r1.<init>(r3)
                androidx.compose.ui.text.SpanStyle r3 = new androidx.compose.ui.text.SpanStyle
                r4 = r3
                androidx.compose.ui.text.style.TextDecoration$Companion r5 = androidx.compose.ui.text.style.TextDecoration.Companion
                androidx.compose.ui.text.style.TextDecoration r21 = r5.getUnderline()
                r25 = 61439(0xefff, float:8.6094E-41)
                r26 = 0
                r5 = 0
                r7 = 0
                r9 = 0
                r10 = 0
                r11 = 0
                r12 = 0
                r13 = 0
                r14 = 0
                r16 = 0
                r17 = 0
                r18 = 0
                r19 = 0
                r22 = 0
                r23 = 0
                r24 = 0
                r4.<init>(r5, r7, r9, r10, r11, r12, r13, r14, r16, r17, r18, r19, r21, r22, r23, r24, r25, r26)
                r1.addStyle(r3, r2, r0)
                androidx.compose.ui.text.AnnotatedString r0 = r1.toAnnotatedString()
                androidx.compose.ui.text.input.OffsetMapping r1 = r30.getOffsetMapping()
                androidx.compose.ui.text.input.TransformedText r2 = new androidx.compose.ui.text.input.TransformedText
                r2.<init>(r0, r1)
                return r2
        }

        @kotlin.jvm.JvmStatic
        /* renamed from: draw-Q1vqE60$foundation_release  reason: not valid java name */
        public final void m1067drawQ1vqE60$foundation_release(androidx.compose.ui.graphics.Canvas r11, androidx.compose.ui.text.input.TextFieldValue r12, long r13, long r15, androidx.compose.ui.text.input.OffsetMapping r17, androidx.compose.ui.text.TextLayoutResult r18, androidx.compose.ui.graphics.Paint r19, long r20) {
                r10 = this;
                boolean r0 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r13)
                if (r0 != 0) goto L17
                r19.mo3719setColor8_81llA(r20)
                r0 = r10
                r1 = r11
                r2 = r13
                r4 = r17
                r5 = r18
                r6 = r19
                r0.m1064drawHighlightLepunE(r1, r2, r4, r5, r6)
                goto L87
            L17:
                boolean r0 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r15)
                if (r0 != 0) goto L69
                androidx.compose.ui.text.TextLayoutInput r0 = r18.getLayoutInput()
                androidx.compose.ui.text.TextStyle r0 = r0.getStyle()
                long r0 = r0.m5814getColor0d7_KjU()
                androidx.compose.ui.graphics.Color r0 = androidx.compose.ui.graphics.Color.m3830boximpl(r0)
                long r1 = r0.m3850unboximpl()
                r3 = 16
                int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r1 != 0) goto L38
                r0 = 0
            L38:
                if (r0 == 0) goto L3f
                long r0 = r0.m3850unboximpl()
                goto L45
            L3f:
                androidx.compose.ui.graphics.Color$Companion r0 = androidx.compose.ui.graphics.Color.Companion
                long r0 = r0.m3866getBlack0d7_KjU()
            L45:
                r2 = r0
                float r0 = androidx.compose.ui.graphics.Color.m3842getAlphaimpl(r2)
                r1 = 1045220557(0x3e4ccccd, float:0.2)
                float r4 = r0 * r1
                r8 = 14
                r9 = 0
                r5 = 0
                r6 = 0
                r7 = 0
                long r0 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r2, r4, r5, r6, r7, r8, r9)
                r8 = r19
                r8.mo3719setColor8_81llA(r0)
                r2 = r10
                r3 = r11
                r4 = r15
                r6 = r17
                r7 = r18
                r2.m1064drawHighlightLepunE(r3, r4, r6, r7, r8)
                goto L87
            L69:
                r8 = r19
                long r0 = r12.m6031getSelectiond9O1mEE()
                boolean r0 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r0)
                if (r0 != 0) goto L87
                r19.mo3719setColor8_81llA(r20)
                long r4 = r12.m6031getSelectiond9O1mEE()
                r2 = r10
                r3 = r11
                r6 = r17
                r7 = r18
                r8 = r19
                r2.m1064drawHighlightLepunE(r3, r4, r6, r7, r8)
            L87:
                androidx.compose.ui.text.TextPainter r0 = androidx.compose.ui.text.TextPainter.INSTANCE
                r1 = r11
                r2 = r18
                r0.paint(r11, r2)
                return
        }

        @kotlin.jvm.JvmStatic
        /* renamed from: layout-_EkL_-Y$foundation_release  reason: not valid java name */
        public final kotlin.Triple<java.lang.Integer, java.lang.Integer, androidx.compose.ui.text.TextLayoutResult> m1068layout_EkL_Y$foundation_release(androidx.compose.foundation.text.TextDelegate r1, long r2, androidx.compose.ui.unit.LayoutDirection r4, androidx.compose.ui.text.TextLayoutResult r5) {
                r0 = this;
                androidx.compose.ui.text.TextLayoutResult r1 = r1.m1055layoutNN6EwU(r2, r4, r5)
                kotlin.Triple r2 = new kotlin.Triple
                long r3 = r1.m5757getSizeYbymL2g()
                int r3 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r3)
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                long r4 = r1.m5757getSizeYbymL2g()
                int r4 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r4)
                java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
                r2.<init>(r3, r4, r1)
                return r2
        }

        @kotlin.jvm.JvmStatic
        public final void notifyFocusedRect$foundation_release(androidx.compose.ui.text.input.TextFieldValue r8, androidx.compose.foundation.text.TextDelegate r9, androidx.compose.ui.text.TextLayoutResult r10, androidx.compose.ui.layout.LayoutCoordinates r11, androidx.compose.ui.text.input.TextInputSession r12, boolean r13, androidx.compose.ui.text.input.OffsetMapping r14) {
                r7 = this;
                if (r13 != 0) goto L3
                return
            L3:
                long r0 = r8.m6031getSelectiond9O1mEE()
                int r8 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r0)
                int r8 = r14.originalToTransformed(r8)
                androidx.compose.ui.text.TextLayoutInput r13 = r10.getLayoutInput()
                androidx.compose.ui.text.AnnotatedString r13 = r13.getText()
                int r13 = r13.length()
                if (r8 >= r13) goto L22
                androidx.compose.ui.geometry.Rect r8 = r10.getBoundingBox(r8)
                goto L4e
            L22:
                if (r8 == 0) goto L2b
                int r8 = r8 + (-1)
                androidx.compose.ui.geometry.Rect r8 = r10.getBoundingBox(r8)
                goto L4e
            L2b:
                androidx.compose.ui.text.TextStyle r0 = r9.getStyle()
                androidx.compose.ui.unit.Density r1 = r9.getDensity()
                androidx.compose.ui.text.font.FontFamily$Resolver r2 = r9.getFontFamilyResolver()
                r5 = 24
                r6 = 0
                r3 = 0
                r4 = 0
                long r8 = androidx.compose.foundation.text.TextFieldDelegateKt.computeSizeForDefaultText$default(r0, r1, r2, r3, r4, r5, r6)
                androidx.compose.ui.geometry.Rect r10 = new androidx.compose.ui.geometry.Rect
                int r8 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r8)
                float r8 = (float) r8
                r9 = 0
                r13 = 1065353216(0x3f800000, float:1.0)
                r10.<init>(r9, r9, r13, r8)
                r8 = r10
            L4e:
                float r9 = r8.getLeft()
                float r10 = r8.getTop()
                long r9 = androidx.compose.ui.geometry.OffsetKt.Offset(r9, r10)
                long r9 = r11.mo5186localToRootMKHz9U(r9)
                float r11 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r9)
                float r9 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r9)
                long r9 = androidx.compose.ui.geometry.OffsetKt.Offset(r11, r9)
                float r11 = r8.getWidth()
                float r8 = r8.getHeight()
                long r13 = androidx.compose.ui.geometry.SizeKt.Size(r11, r8)
                androidx.compose.ui.geometry.Rect r8 = androidx.compose.ui.geometry.RectKt.m3639Recttz77jQw(r9, r13)
                r12.notifyFocusedRect(r8)
                return
        }

        @kotlin.jvm.JvmStatic
        public final void onBlur$foundation_release(androidx.compose.ui.text.input.TextInputSession r8, androidx.compose.ui.text.input.EditProcessor r9, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.TextFieldValue, kotlin.Unit> r10) {
                r7 = this;
                androidx.compose.ui.text.input.TextFieldValue r0 = r9.toTextFieldValue()
                r5 = 3
                r6 = 0
                r1 = 0
                r2 = 0
                r4 = 0
                androidx.compose.ui.text.input.TextFieldValue r9 = androidx.compose.ui.text.input.TextFieldValue.m6026copy3r_uNRQ$default(r0, r1, r2, r4, r5, r6)
                r10.invoke(r9)
                r8.dispose()
                return
        }

        @kotlin.jvm.JvmStatic
        public final void onEditCommand$foundation_release(java.util.List<? extends androidx.compose.ui.text.input.EditCommand> r1, androidx.compose.ui.text.input.EditProcessor r2, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.TextFieldValue, kotlin.Unit> r3, androidx.compose.ui.text.input.TextInputSession r4) {
                r0 = this;
                androidx.compose.ui.text.input.TextFieldValue r1 = r2.apply(r1)
                if (r4 == 0) goto La
                r2 = 0
                r4.updateState(r2, r1)
            La:
                r3.invoke(r1)
                return
        }

        @kotlin.jvm.JvmStatic
        public final androidx.compose.ui.text.input.TextInputSession onFocus$foundation_release(androidx.compose.ui.text.input.TextInputService r1, androidx.compose.ui.text.input.TextFieldValue r2, androidx.compose.ui.text.input.EditProcessor r3, androidx.compose.ui.text.input.ImeOptions r4, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.TextFieldValue, kotlin.Unit> r5, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.ImeAction, kotlin.Unit> r6) {
                r0 = this;
                androidx.compose.ui.text.input.TextInputSession r1 = r0.restartInput$foundation_release(r1, r2, r3, r4, r5, r6)
                return r1
        }

        @kotlin.jvm.JvmStatic
        public final androidx.compose.ui.text.input.TextInputSession restartInput$foundation_release(androidx.compose.ui.text.input.TextInputService r3, androidx.compose.ui.text.input.TextFieldValue r4, androidx.compose.ui.text.input.EditProcessor r5, androidx.compose.ui.text.input.ImeOptions r6, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.TextFieldValue, kotlin.Unit> r7, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.ImeAction, kotlin.Unit> r8) {
                r2 = this;
                kotlin.jvm.internal.Ref$ObjectRef r0 = new kotlin.jvm.internal.Ref$ObjectRef
                r0.<init>()
                androidx.compose.foundation.text.TextFieldDelegate$Companion$restartInput$1 r1 = new androidx.compose.foundation.text.TextFieldDelegate$Companion$restartInput$1
                r1.<init>(r5, r7, r0)
                kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
                androidx.compose.ui.text.input.TextInputSession r3 = r3.startInput(r4, r6, r1, r8)
                r0.element = r3
                T r3 = r0.element
                androidx.compose.ui.text.input.TextInputSession r3 = (androidx.compose.ui.text.input.TextInputSession) r3
                return r3
        }

        @kotlin.jvm.JvmStatic
        /* renamed from: setCursorOffset-ULxng0E$foundation_release  reason: not valid java name */
        public final void m1069setCursorOffsetULxng0E$foundation_release(long r8, androidx.compose.foundation.text.TextLayoutResultProxy r10, androidx.compose.ui.text.input.EditProcessor r11, androidx.compose.ui.text.input.OffsetMapping r12, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.TextFieldValue, kotlin.Unit> r13) {
                r7 = this;
                r4 = 2
                r5 = 0
                r3 = 0
                r0 = r10
                r1 = r8
                int r8 = androidx.compose.foundation.text.TextLayoutResultProxy.m1090getOffsetForPosition3MmeM6k$default(r0, r1, r3, r4, r5)
                int r8 = r12.transformedToOriginal(r8)
                androidx.compose.ui.text.input.TextFieldValue r0 = r11.toTextFieldValue()
                long r2 = androidx.compose.ui.text.TextRangeKt.TextRange(r8)
                r5 = 5
                r6 = 0
                r1 = 0
                r4 = 0
                androidx.compose.ui.text.input.TextFieldValue r8 = androidx.compose.ui.text.input.TextFieldValue.m6026copy3r_uNRQ$default(r0, r1, r2, r4, r5, r6)
                r13.invoke(r8)
                return
        }

        @kotlin.jvm.JvmStatic
        public final void updateTextLayoutResult$foundation_release(androidx.compose.ui.text.input.TextInputSession r10, androidx.compose.ui.text.input.TextFieldValue r11, androidx.compose.ui.text.input.OffsetMapping r12, androidx.compose.foundation.text.TextLayoutResultProxy r13) {
                r9 = this;
                androidx.compose.ui.layout.LayoutCoordinates r0 = r13.getInnerTextFieldCoordinates()
                if (r0 == 0) goto L2e
                boolean r1 = r0.isAttached()
                if (r1 != 0) goto Ld
                return
            Ld:
                androidx.compose.ui.layout.LayoutCoordinates r1 = r13.getDecorationBoxCoordinates()
                if (r1 == 0) goto L2e
                androidx.compose.ui.text.TextLayoutResult r5 = r13.getValue()
                androidx.compose.foundation.text.TextFieldDelegate$Companion$updateTextLayoutResult$1$1$1 r13 = new androidx.compose.foundation.text.TextFieldDelegate$Companion$updateTextLayoutResult$1$1$1
                r13.<init>(r0)
                r6 = r13
                kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
                androidx.compose.ui.geometry.Rect r7 = androidx.compose.foundation.text.selection.SelectionManagerKt.visibleBounds(r0)
                r13 = 0
                androidx.compose.ui.geometry.Rect r8 = r0.localBoundingBoxOf(r1, r13)
                r2 = r10
                r3 = r11
                r4 = r12
                r2.updateTextLayoutResult(r3, r4, r5, r6, r7, r8)
            L2e:
                return
        }
    }

    static {
            androidx.compose.foundation.text.TextFieldDelegate$Companion r0 = new androidx.compose.foundation.text.TextFieldDelegate$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.text.TextFieldDelegate.Companion = r0
            return
    }

    public TextFieldDelegate() {
            r0 = this;
            r0.<init>()
            return
    }

    @kotlin.jvm.JvmStatic
    /* renamed from: draw-Q1vqE60$foundation_release  reason: not valid java name */
    public static final void m1061drawQ1vqE60$foundation_release(androidx.compose.ui.graphics.Canvas r12, androidx.compose.ui.text.input.TextFieldValue r13, long r14, long r16, androidx.compose.ui.text.input.OffsetMapping r18, androidx.compose.ui.text.TextLayoutResult r19, androidx.compose.ui.graphics.Paint r20, long r21) {
            androidx.compose.foundation.text.TextFieldDelegate$Companion r0 = androidx.compose.foundation.text.TextFieldDelegate.Companion
            r1 = r12
            r2 = r13
            r3 = r14
            r5 = r16
            r7 = r18
            r8 = r19
            r9 = r20
            r10 = r21
            r0.m1067drawQ1vqE60$foundation_release(r1, r2, r3, r5, r7, r8, r9, r10)
            return
    }

    @kotlin.jvm.JvmStatic
    /* renamed from: layout-_EkL_-Y$foundation_release  reason: not valid java name */
    public static final kotlin.Triple<java.lang.Integer, java.lang.Integer, androidx.compose.ui.text.TextLayoutResult> m1062layout_EkL_Y$foundation_release(androidx.compose.foundation.text.TextDelegate r6, long r7, androidx.compose.ui.unit.LayoutDirection r9, androidx.compose.ui.text.TextLayoutResult r10) {
            androidx.compose.foundation.text.TextFieldDelegate$Companion r0 = androidx.compose.foundation.text.TextFieldDelegate.Companion
            r1 = r6
            r2 = r7
            r4 = r9
            r5 = r10
            kotlin.Triple r6 = r0.m1068layout_EkL_Y$foundation_release(r1, r2, r4, r5)
            return r6
    }

    @kotlin.jvm.JvmStatic
    public static final void notifyFocusedRect$foundation_release(androidx.compose.ui.text.input.TextFieldValue r8, androidx.compose.foundation.text.TextDelegate r9, androidx.compose.ui.text.TextLayoutResult r10, androidx.compose.ui.layout.LayoutCoordinates r11, androidx.compose.ui.text.input.TextInputSession r12, boolean r13, androidx.compose.ui.text.input.OffsetMapping r14) {
            androidx.compose.foundation.text.TextFieldDelegate$Companion r0 = androidx.compose.foundation.text.TextFieldDelegate.Companion
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            r7 = r14
            r0.notifyFocusedRect$foundation_release(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    @kotlin.jvm.JvmStatic
    public static final void onBlur$foundation_release(androidx.compose.ui.text.input.TextInputSession r1, androidx.compose.ui.text.input.EditProcessor r2, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.TextFieldValue, kotlin.Unit> r3) {
            androidx.compose.foundation.text.TextFieldDelegate$Companion r0 = androidx.compose.foundation.text.TextFieldDelegate.Companion
            r0.onBlur$foundation_release(r1, r2, r3)
            return
    }

    @kotlin.jvm.JvmStatic
    public static final void onEditCommand$foundation_release(java.util.List<? extends androidx.compose.ui.text.input.EditCommand> r1, androidx.compose.ui.text.input.EditProcessor r2, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.TextFieldValue, kotlin.Unit> r3, androidx.compose.ui.text.input.TextInputSession r4) {
            androidx.compose.foundation.text.TextFieldDelegate$Companion r0 = androidx.compose.foundation.text.TextFieldDelegate.Companion
            r0.onEditCommand$foundation_release(r1, r2, r3, r4)
            return
    }

    @kotlin.jvm.JvmStatic
    public static final androidx.compose.ui.text.input.TextInputSession onFocus$foundation_release(androidx.compose.ui.text.input.TextInputService r7, androidx.compose.ui.text.input.TextFieldValue r8, androidx.compose.ui.text.input.EditProcessor r9, androidx.compose.ui.text.input.ImeOptions r10, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.TextFieldValue, kotlin.Unit> r11, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.ImeAction, kotlin.Unit> r12) {
            androidx.compose.foundation.text.TextFieldDelegate$Companion r0 = androidx.compose.foundation.text.TextFieldDelegate.Companion
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            androidx.compose.ui.text.input.TextInputSession r7 = r0.onFocus$foundation_release(r1, r2, r3, r4, r5, r6)
            return r7
    }

    @kotlin.jvm.JvmStatic
    public static final androidx.compose.ui.text.input.TextInputSession restartInput$foundation_release(androidx.compose.ui.text.input.TextInputService r7, androidx.compose.ui.text.input.TextFieldValue r8, androidx.compose.ui.text.input.EditProcessor r9, androidx.compose.ui.text.input.ImeOptions r10, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.TextFieldValue, kotlin.Unit> r11, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.ImeAction, kotlin.Unit> r12) {
            androidx.compose.foundation.text.TextFieldDelegate$Companion r0 = androidx.compose.foundation.text.TextFieldDelegate.Companion
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            androidx.compose.ui.text.input.TextInputSession r7 = r0.restartInput$foundation_release(r1, r2, r3, r4, r5, r6)
            return r7
    }

    @kotlin.jvm.JvmStatic
    /* renamed from: setCursorOffset-ULxng0E$foundation_release  reason: not valid java name */
    public static final void m1063setCursorOffsetULxng0E$foundation_release(long r7, androidx.compose.foundation.text.TextLayoutResultProxy r9, androidx.compose.ui.text.input.EditProcessor r10, androidx.compose.ui.text.input.OffsetMapping r11, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.TextFieldValue, kotlin.Unit> r12) {
            androidx.compose.foundation.text.TextFieldDelegate$Companion r0 = androidx.compose.foundation.text.TextFieldDelegate.Companion
            r1 = r7
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r0.m1069setCursorOffsetULxng0E$foundation_release(r1, r3, r4, r5, r6)
            return
    }

    @kotlin.jvm.JvmStatic
    public static final void updateTextLayoutResult$foundation_release(androidx.compose.ui.text.input.TextInputSession r1, androidx.compose.ui.text.input.TextFieldValue r2, androidx.compose.ui.text.input.OffsetMapping r3, androidx.compose.foundation.text.TextLayoutResultProxy r4) {
            androidx.compose.foundation.text.TextFieldDelegate$Companion r0 = androidx.compose.foundation.text.TextFieldDelegate.Companion
            r0.updateTextLayoutResult$foundation_release(r1, r2, r3, r4)
            return
    }
}
