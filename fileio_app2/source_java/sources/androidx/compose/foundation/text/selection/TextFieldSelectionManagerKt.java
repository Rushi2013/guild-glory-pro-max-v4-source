package androidx.compose.foundation.text.selection;
/* compiled from: TextFieldSelectionManager.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a%\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\u0010\b\u001a\"\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0000ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0014\u0010\u000f\u001a\u00020\u0003*\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0010"}, d2 = {"TextFieldSelectionHandle", "", "isStartHandle", "", "direction", "Landroidx/compose/ui/text/style/ResolvedTextDirection;", "manager", "Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;", "(ZLandroidx/compose/ui/text/style/ResolvedTextDirection;Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;Landroidx/compose/runtime/Composer;I)V", "calculateSelectionMagnifierCenterAndroid", "Landroidx/compose/ui/geometry/Offset;", "magnifierSize", "Landroidx/compose/ui/unit/IntSize;", "calculateSelectionMagnifierCenterAndroid-O0kMr_c", "(Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;J)J", "isSelectionHandleInVisibleBound", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextFieldSelectionManagerKt {

    /* compiled from: TextFieldSelectionManager.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                androidx.compose.foundation.text.Handle[] r0 = androidx.compose.foundation.text.Handle.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.compose.foundation.text.Handle r1 = androidx.compose.foundation.text.Handle.Cursor     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.compose.foundation.text.Handle r1 = androidx.compose.foundation.text.Handle.SelectionStart     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.compose.foundation.text.Handle r1 = androidx.compose.foundation.text.Handle.SelectionEnd     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                androidx.compose.foundation.text.selection.TextFieldSelectionManagerKt.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    public static final void TextFieldSelectionHandle(boolean r11, androidx.compose.ui.text.style.ResolvedTextDirection r12, androidx.compose.foundation.text.selection.TextFieldSelectionManager r13, androidx.compose.runtime.Composer r14, int r15) {
            r0 = -1344558920(0xffffffffafdba8b8, float:-3.995575E-10)
            androidx.compose.runtime.Composer r14 = r14.startRestartGroup(r0)
            java.lang.String r1 = "C(TextFieldSelectionHandle)P(1)1001@38955L90,1006@39093L44,1010@39319L71,1005@39051L346:TextFieldSelectionManager.kt#eksfi3"
            androidx.compose.runtime.ComposerKt.sourceInformation(r14, r1)
            r1 = r15 & 6
            r2 = 4
            if (r1 != 0) goto L1c
            boolean r1 = r14.changed(r11)
            if (r1 == 0) goto L19
            r1 = r2
            goto L1a
        L19:
            r1 = 2
        L1a:
            r1 = r1 | r15
            goto L1d
        L1c:
            r1 = r15
        L1d:
            r3 = r15 & 48
            if (r3 != 0) goto L2d
            boolean r3 = r14.changed(r12)
            if (r3 == 0) goto L2a
            r3 = 32
            goto L2c
        L2a:
            r3 = 16
        L2c:
            r1 = r1 | r3
        L2d:
            r3 = r15 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L3d
            boolean r3 = r14.changedInstance(r13)
            if (r3 == 0) goto L3a
            r3 = 256(0x100, float:3.59E-43)
            goto L3c
        L3a:
            r3 = 128(0x80, float:1.8E-43)
        L3c:
            r1 = r1 | r3
        L3d:
            r3 = r1 & 147(0x93, float:2.06E-43)
            r4 = 146(0x92, float:2.05E-43)
            if (r3 != r4) goto L4f
            boolean r3 = r14.getSkipping()
            if (r3 != 0) goto L4a
            goto L4f
        L4a:
            r14.skipToGroupEnd()
            goto L10f
        L4f:
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L5b
            r3 = -1
            java.lang.String r4 = "androidx.compose.foundation.text.selection.TextFieldSelectionHandle (TextFieldSelectionManager.kt:1000)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r3, r4)
        L5b:
            r0 = 990782570(0x3b0e246a, float:0.0021689185)
            java.lang.String r3 = "CC(remember):TextFieldSelectionManager.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r0, r3)
            r0 = r1 & 14
            r4 = 1
            r5 = 0
            if (r0 != r2) goto L6b
            r6 = r4
            goto L6c
        L6b:
            r6 = r5
        L6c:
            boolean r7 = r14.changed(r13)
            r6 = r6 | r7
            java.lang.Object r7 = r14.rememberedValue()
            if (r6 != 0) goto L7f
            androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r6 = r6.getEmpty()
            if (r7 != r6) goto L86
        L7f:
            androidx.compose.foundation.text.TextDragObserver r7 = r13.handleDragObserver$foundation_release(r11)
            r14.updateRememberedValue(r7)
        L86:
            androidx.compose.foundation.text.TextDragObserver r7 = (androidx.compose.foundation.text.TextDragObserver) r7
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r14)
            r6 = 990786940(0x3b0e357c, float:0.002169936)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r6, r3)
            boolean r6 = r14.changedInstance(r13)
            if (r0 != r2) goto L98
            goto L99
        L98:
            r4 = r5
        L99:
            r0 = r6 | r4
            java.lang.Object r2 = r14.rememberedValue()
            if (r0 != 0) goto La9
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r2 != r0) goto Lb4
        La9:
            androidx.compose.foundation.text.selection.TextFieldSelectionManagerKt$TextFieldSelectionHandle$1$1 r0 = new androidx.compose.foundation.text.selection.TextFieldSelectionManagerKt$TextFieldSelectionHandle$1$1
            r0.<init>(r13, r11)
            r2 = r0
            androidx.compose.foundation.text.selection.OffsetProvider r2 = (androidx.compose.foundation.text.selection.OffsetProvider) r2
            r14.updateRememberedValue(r2)
        Lb4:
            r0 = r2
            androidx.compose.foundation.text.selection.OffsetProvider r0 = (androidx.compose.foundation.text.selection.OffsetProvider) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r14)
            androidx.compose.ui.text.input.TextFieldValue r2 = r13.getValue$foundation_release()
            long r4 = r2.m6031getSelectiond9O1mEE()
            boolean r4 = androidx.compose.ui.text.TextRange.m5783getReversedimpl(r4)
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            r5 = 990794199(0x3b0e51d7, float:0.002171626)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r5, r3)
            boolean r3 = r14.changedInstance(r7)
            java.lang.Object r5 = r14.rememberedValue()
            if (r3 != 0) goto Le2
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r5 != r3) goto Lee
        Le2:
            androidx.compose.foundation.text.selection.TextFieldSelectionManagerKt$TextFieldSelectionHandle$2$1 r3 = new androidx.compose.foundation.text.selection.TextFieldSelectionManagerKt$TextFieldSelectionHandle$2$1
            r5 = 0
            r3.<init>(r7, r5)
            r5 = r3
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            r14.updateRememberedValue(r5)
        Lee:
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r14)
            androidx.compose.ui.Modifier r7 = androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt.pointerInput(r2, r7, r5)
            int r1 = r1 << 3
            r9 = r1 & 1008(0x3f0, float:1.413E-42)
            r10 = 16
            r5 = 0
            r1 = r0
            r2 = r11
            r3 = r12
            r8 = r14
            androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt.m1323SelectionHandlepzduO1o(r1, r2, r3, r4, r5, r7, r8, r9, r10)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L10f
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L10f:
            androidx.compose.runtime.ScopeUpdateScope r14 = r14.endRestartGroup()
            if (r14 == 0) goto L11f
            androidx.compose.foundation.text.selection.TextFieldSelectionManagerKt$TextFieldSelectionHandle$3 r0 = new androidx.compose.foundation.text.selection.TextFieldSelectionManagerKt$TextFieldSelectionHandle$3
            r0.<init>(r11, r12, r13, r15)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r14.updateScope(r0)
        L11f:
            return
    }

    /* renamed from: calculateSelectionMagnifierCenterAndroid-O0kMr_c  reason: not valid java name */
    public static final long m1405calculateSelectionMagnifierCenterAndroidO0kMr_c(androidx.compose.foundation.text.selection.TextFieldSelectionManager r7, long r8) {
            androidx.compose.ui.geometry.Offset r0 = r7.m1400getCurrentDragPosition_m7T9E()
            if (r0 == 0) goto Lfa
            long r0 = r0.m3609unboximpl()
            androidx.compose.ui.text.AnnotatedString r2 = r7.getTransformedText$foundation_release()
            if (r2 == 0) goto Lf3
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            int r2 = r2.length()
            if (r2 != 0) goto L1a
            goto Lf3
        L1a:
            androidx.compose.foundation.text.Handle r2 = r7.getDraggingHandle()
            r3 = -1
            if (r2 != 0) goto L23
            r2 = r3
            goto L2b
        L23:
            int[] r4 = androidx.compose.foundation.text.selection.TextFieldSelectionManagerKt.WhenMappings.$EnumSwitchMapping$0
            int r2 = r2.ordinal()
            r2 = r4[r2]
        L2b:
            if (r2 == r3) goto Lec
            r3 = 1
            r4 = 2
            if (r2 == r3) goto L49
            if (r2 == r4) goto L49
            r3 = 3
            if (r2 != r3) goto L43
            androidx.compose.ui.text.input.TextFieldValue r2 = r7.getValue$foundation_release()
            long r2 = r2.m6031getSelectiond9O1mEE()
            int r2 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r2)
            goto L55
        L43:
            kotlin.NoWhenBranchMatchedException r7 = new kotlin.NoWhenBranchMatchedException
            r7.<init>()
            throw r7
        L49:
            androidx.compose.ui.text.input.TextFieldValue r2 = r7.getValue$foundation_release()
            long r2 = r2.m6031getSelectiond9O1mEE()
            int r2 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r2)
        L55:
            androidx.compose.foundation.text.LegacyTextFieldState r3 = r7.getState$foundation_release()
            if (r3 == 0) goto Le5
            androidx.compose.foundation.text.TextLayoutResultProxy r3 = r3.getLayoutResult()
            if (r3 != 0) goto L63
            goto Le5
        L63:
            androidx.compose.foundation.text.LegacyTextFieldState r5 = r7.getState$foundation_release()
            if (r5 == 0) goto Lde
            androidx.compose.foundation.text.TextDelegate r5 = r5.getTextDelegate()
            if (r5 == 0) goto Lde
            androidx.compose.ui.text.AnnotatedString r5 = r5.getText()
            if (r5 != 0) goto L76
            goto Lde
        L76:
            androidx.compose.ui.text.input.OffsetMapping r7 = r7.getOffsetMapping$foundation_release()
            int r7 = r7.originalToTransformed(r2)
            r2 = 0
            int r5 = r5.length()
            int r7 = kotlin.ranges.RangesKt.coerceIn(r7, r2, r5)
            long r0 = r3.m1093translateDecorationToInnerCoordinatesMKHz9U$foundation_release(r0)
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r0)
            androidx.compose.ui.text.TextLayoutResult r1 = r3.getValue()
            int r7 = r1.getLineForOffset(r7)
            float r2 = r1.getLineLeft(r7)
            float r3 = r1.getLineRight(r7)
            float r5 = java.lang.Math.min(r2, r3)
            float r2 = java.lang.Math.max(r2, r3)
            float r2 = kotlin.ranges.RangesKt.coerceIn(r0, r5, r2)
            androidx.compose.ui.unit.IntSize$Companion r3 = androidx.compose.ui.unit.IntSize.Companion
            long r5 = r3.m6474getZeroYbymL2g()
            boolean r3 = androidx.compose.ui.unit.IntSize.m6467equalsimpl0(r8, r5)
            if (r3 != 0) goto Lcd
            float r0 = r0 - r2
            float r0 = java.lang.Math.abs(r0)
            int r8 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r8)
            int r8 = r8 / r4
            float r8 = (float) r8
            int r8 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r8 <= 0) goto Lcd
            androidx.compose.ui.geometry.Offset$Companion r7 = androidx.compose.ui.geometry.Offset.Companion
            long r7 = r7.m3614getUnspecifiedF1C5BW0()
            return r7
        Lcd:
            float r8 = r1.getLineTop(r7)
            float r7 = r1.getLineBottom(r7)
            float r7 = r7 - r8
            float r9 = (float) r4
            float r7 = r7 / r9
            float r7 = r7 + r8
            long r7 = androidx.compose.ui.geometry.OffsetKt.Offset(r2, r7)
            return r7
        Lde:
            androidx.compose.ui.geometry.Offset$Companion r7 = androidx.compose.ui.geometry.Offset.Companion
            long r7 = r7.m3614getUnspecifiedF1C5BW0()
            return r7
        Le5:
            androidx.compose.ui.geometry.Offset$Companion r7 = androidx.compose.ui.geometry.Offset.Companion
            long r7 = r7.m3614getUnspecifiedF1C5BW0()
            return r7
        Lec:
            androidx.compose.ui.geometry.Offset$Companion r7 = androidx.compose.ui.geometry.Offset.Companion
            long r7 = r7.m3614getUnspecifiedF1C5BW0()
            return r7
        Lf3:
            androidx.compose.ui.geometry.Offset$Companion r7 = androidx.compose.ui.geometry.Offset.Companion
            long r7 = r7.m3614getUnspecifiedF1C5BW0()
            return r7
        Lfa:
            androidx.compose.ui.geometry.Offset$Companion r7 = androidx.compose.ui.geometry.Offset.Companion
            long r7 = r7.m3614getUnspecifiedF1C5BW0()
            return r7
    }

    public static final boolean isSelectionHandleInVisibleBound(androidx.compose.foundation.text.selection.TextFieldSelectionManager r1, boolean r2) {
            androidx.compose.foundation.text.LegacyTextFieldState r0 = r1.getState$foundation_release()
            if (r0 == 0) goto L1b
            androidx.compose.ui.layout.LayoutCoordinates r0 = r0.getLayoutCoordinates()
            if (r0 == 0) goto L1b
            androidx.compose.ui.geometry.Rect r0 = androidx.compose.foundation.text.selection.SelectionManagerKt.visibleBounds(r0)
            if (r0 == 0) goto L1b
            long r1 = r1.m1402getHandlePositiontuRUvjQ$foundation_release(r2)
            boolean r1 = androidx.compose.foundation.text.selection.SelectionManagerKt.m1380containsInclusiveUv8p0NA(r0, r1)
            goto L1c
        L1b:
            r1 = 0
        L1c:
            return r1
    }
}
